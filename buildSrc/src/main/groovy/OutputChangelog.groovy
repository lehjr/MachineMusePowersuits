import org.ajoberstar.grgit.gradle.GrgitService
import org.gradle.api.DefaultTask
import org.gradle.api.file.ProjectLayout
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Provider
import org.gradle.api.provider.ProviderFactory
import org.gradle.api.tasks.*

import javax.inject.Inject

abstract class OutputChangelog extends DefaultTask {

    private final Provider<GrgitService> grgitService

    @Input
    final Provider<String> releaseType
    @Input
    final Provider<String> modVersion
    @Input
    @Optional
    final Provider<String> currentCommit
    @Input
    @Optional
    final Provider<String> previousCommit
    @Optional
    @InputFile
    final RegularFileProperty releaseNotes
    @OutputFile
    final RegularFileProperty outputFile

    @Inject
    OutputChangelog(Provider<GrgitService> grgitService) {
        this.grgitService = grgitService
        usesService(grgitService)
        releaseType = providerFactory.gradleProperty('release_type').orElse('release')
        modVersion = providerFactory.gradleProperty('mod_version')
        currentCommit = providerFactory.environmentVariable('GIT_COMMIT')
        previousCommit = providerFactory.environmentVariable('GIT_PREVIOUS_SUCCESSFUL_COMMIT')
                .orElse(providerFactory.environmentVariable('GIT_PREVIOUS_COMMIT'))
        releaseNotes = objectFactory.fileProperty()
        outputFile = objectFactory.fileProperty().convention(projectLayout.buildDirectory.file('changelog.md'))
    }

    @Inject
    protected abstract ProviderFactory getProviderFactory()

    @Inject
    protected abstract ObjectFactory getObjectFactory()

    @Inject
    protected abstract ProjectLayout getProjectLayout()

    @TaskAction
    void execute() {
        String generatedChangelog = ''

        try {
            def grgit = grgitService.get().grgit
            String endRev = currentCommit.getOrElse('HEAD')
            String startRev = previousCommit.orNull

            if (startRev == null) {
                def tags = grgit.tag.list()
                if (!tags.isEmpty()) {
                    startRev = tags.last().name
                }
            }

            def commits = (startRev != null
                    ? grgit.log { range(startRev, endRev) }
                    : grgit.log { maxCommits = 15 }
            ).reverse()

            for (def commit : commits) {
                String message = commit.fullMessage.trim()
                if (!message.startsWith('Merge branch') && !message.startsWith('Merge pull request') && !message.contains('[no-changelog]')) {
                    message = message.replaceAll('\\n', '  \n\t')
                    if (!generatedChangelog.isEmpty()) {
                        generatedChangelog += '  \n'
                    }
                    generatedChangelog += "- `${commit.getAbbreviatedId()}` - ${message}"
                }
            }
            logger.lifecycle('Changelog generated ({} commits)', commits.size())
        } catch (Exception e) {
            logger.warn('Could not read git history for changelog: {}', e.message)
        }

        if (generatedChangelog.isEmpty()) {
            generatedChangelog = "Release ${modVersion.get()}"
        }

        if (releaseNotes.isPresent()) {
            generatedChangelog = releaseNotes.get().asFile.text + '\n\n' + generatedChangelog
        }

        if (releaseType.get() == 'alpha') {
            generatedChangelog = "Warning: This is an alpha build of Modular Powersuits / Numina. Make sure to back up your world before updating.\n\n" +
                    generatedChangelog
        }

        outputFile.get().asFile.text = generatedChangelog
    }
}
