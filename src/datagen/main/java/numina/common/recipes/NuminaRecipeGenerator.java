package numina.common.recipes;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;

public class NuminaRecipeGenerator extends RecipeProvider {
    public NuminaRecipeGenerator(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput, NuminaConstants.MOD_ID);
    }

    @Override
    protected void buildRecipes() {
        // Charging base
        this.shaped(RecipeCategory.MISC, NuminaItems.CHARGING_BASE_ITEM.get())
            .pattern("WBW")
            .pattern("WCW")
            .pattern("PPP")
            .define('P', Items.OAK_PRESSURE_PLATE)
            .define('B', NuminaItems.CAPACITOR_1.get())
            .define('C', NuminaItems.CONTROL_CIRCUIT_1.get())
            .define('W', NuminaItems.WIRING_COPPER.get())
            .unlockedBy(getHasName(Items.OAK_PRESSURE_PLATE), has(Items.OAK_PRESSURE_PLATE))
            .save(this.output);

        // Armor Stand
        this.shapeless(RecipeCategory.MISC, NuminaItems.ARMOR_STAND_ITEM.get())
            .requires(Items.ARMOR_STAND)
            .requires(Items.COAL, 2)
            .unlockedBy(getHasName(Items.ARMOR_STAND), has(Items.ARMOR_STAND))
            .save(this.output);

        // Upgrades -----------------------------------------------------------------------------------
        this.shaped(RecipeCategory.MISC, NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get())
            .pattern("WIW")
            .pattern("WCW")
            .pattern("WWW")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('I', Items.IRON_INGOT)
            .define('C', NuminaItems.CONTROL_CIRCUIT_2.get())
            .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
            .unlockedBy(getHasName(NuminaItems.WIRING_COPPER.get()), has(NuminaItems.WIRING_COPPER.get()))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get())
            .pattern("WIW")
            .pattern("WCW")
            .pattern("WWW")
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('I', Items.GOLD_INGOT)
            .define('C', NuminaItems.CONTROL_CIRCUIT_3.get())
            .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
            .unlockedBy(getHasName(NuminaItems.WIRING_GOLD.get()), has(NuminaItems.WIRING_GOLD.get()))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get())
            .pattern("WIW")
            .pattern("WCW")
            .pattern("WWW")
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('I', Items.NETHERITE_INGOT)
            .define('C', NuminaItems.CONTROL_CIRCUIT_4.get())
            .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
            .unlockedBy(getHasName(NuminaItems.WIRING_GOLD.get()), has(NuminaItems.WIRING_GOLD.get()))
            .save(this.output);

        // Modules ------------------------------------------------------------------------------------
        // Energy Storage
        ShapedEnergyRecipeBuilder.shaped(this.items, RecipeCategory.MISC, NuminaItems.BATTERY_1.get())
            .pattern("WRW")
            .pattern("ICI")
            .pattern("IWI")
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('I', Tags.Items.INGOTS_IRON)
            .define('C', NuminaItems.CONTROL_CIRCUIT_1.get())
            .unlockedBy(getHasName(NuminaItems.CONTROL_CIRCUIT_1.get()), has(NuminaItems.CONTROL_CIRCUIT_1.get()))
            .save(this.output);

        ShapedEnergyRecipeBuilder.shaped(this.items, RecipeCategory.MISC, NuminaItems.BATTERY_2.get())
            .pattern("WBW")
            .pattern("BCB")
            .pattern("BWB")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('C', NuminaItems.CONTROL_CIRCUIT_2.get())
            .define('B', NuminaItems.BATTERY_1.get())
            .unlockedBy(getHasName(NuminaItems.CONTROL_CIRCUIT_2.get()), has(NuminaItems.CONTROL_CIRCUIT_2.get()))
            .save(this.output);

        ShapedEnergyRecipeBuilder.shaped(this.items, RecipeCategory.MISC, NuminaItems.BATTERY_3.get())
            .pattern("WBW")
            .pattern("BCB")
            .pattern("BWB")
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('C', NuminaItems.CONTROL_CIRCUIT_3.get())
            .define('B', NuminaItems.BATTERY_2.get())
            .unlockedBy(getHasName(NuminaItems.CONTROL_CIRCUIT_3.get()), has(NuminaItems.CONTROL_CIRCUIT_3.get()))
            .save(this.output);

        ShapedEnergyRecipeBuilder.shaped(this.items, RecipeCategory.MISC, NuminaItems.BATTERY_4.get())
            .pattern("WBW")
            .pattern("BCB")
            .pattern("BWB")
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('C', NuminaItems.CONTROL_CIRCUIT_4.get())
            .define('B', NuminaItems.BATTERY_3.get())
            .unlockedBy(getHasName(NuminaItems.CONTROL_CIRCUIT_4.get()), has(NuminaItems.CONTROL_CIRCUIT_4.get()))
            .save(this.output);

        // Components ---------------------------------------------------------------------------------
        this.shaped(RecipeCategory.MISC, NuminaItems.ARTIFICIAL_MUSCLE.get())
            .pattern("CCC")
            .pattern("CCC")
            .pattern("CCC")
            .define('C', NuminaItems.CARBON_MYOFIBER.get())
            .unlockedBy(getHasName(NuminaItems.CARBON_MYOFIBER.get()), has(NuminaItems.CARBON_MYOFIBER.get()))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CARBON_MYOFIBER.get())
            .pattern("CCC")
            .pattern("CCC")
            .pattern("CCC")
            .define('C', Items.COAL_BLOCK)
            .unlockedBy(getHasName(Items.COAL_BLOCK), has(Items.COAL_BLOCK))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CAPACITOR_1.get())
            .pattern("WPI")
            .pattern("WCW")
            .define('I', Tags.Items.INGOTS_IRON)
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('P', Items.PAPER)
            .define('C', Items.CHARCOAL)
            .unlockedBy(getHasName(Items.CHARCOAL), has(Items.CHARCOAL))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CAPACITOR_2.get())
            .pattern("WPI")
            .pattern("WLW")
            .define('I', Tags.Items.INGOTS_IRON)
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('P', Items.PAPER)
            .define('L', Tags.Items.GEMS_LAPIS)
            .unlockedBy(getHasName(Items.LAPIS_LAZULI), has(Items.LAPIS_LAZULI))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CAPACITOR_3.get())
            .pattern("WGD")
            .pattern("WEW")
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('G', Tags.BlockItems.GLASS_PANES.item())
            .define('D', Tags.Items.DUSTS_GLOWSTONE)
            .define('E', Tags.Items.ENDER_PEARLS)
            .unlockedBy(getHasName(Items.ENDER_PEARL), has(Items.ENDER_PEARL))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CAPACITOR_4.get())
            .pattern("WCW")
            .pattern("W!W")
            .pattern("WCW")
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('C', NuminaItems.CAPACITOR_3.get())
            .define('!', NuminaItems.COMPUTER_CHIP.get())
            .unlockedBy(getHasName(NuminaItems.CAPACITOR_3.get()), has(NuminaItems.CAPACITOR_3.get()))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.COMPUTER_CHIP.get())
            .pattern("RSR")
            .pattern("CDC")
            .pattern("RLR")
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .define('S', Items.DAYLIGHT_DETECTOR)
            .define('C', Items.COMPARATOR)
            .define('D', Tags.Items.GEMS_DIAMOND)
            .define('L', NuminaItems.LASER_EMITTER.get())
            .unlockedBy(getHasName(Items.DAYLIGHT_DETECTOR), has(Items.DAYLIGHT_DETECTOR))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CONTROL_CIRCUIT_1.get())
            .pattern("WCW")
            .pattern("R O")
            .pattern("ERW")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('C', NuminaItems.CAPACITOR_1.get())
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .define('E', Tags.Items.INGOTS_COPPER)
            .define('O', Tags.Items.DYES_YELLOW)
            .unlockedBy(getHasName(NuminaItems.WIRING_COPPER.get()), has(NuminaItems.WIRING_COPPER.get()))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CONTROL_CIRCUIT_2.get())
            .pattern("WCW")
            .pattern("RGO")
            .pattern("ERW")
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .define('C', NuminaItems.CAPACITOR_2.get())
            .define('E', Tags.Items.INGOTS_COPPER)
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('G', Tags.Items.DUSTS_GLOWSTONE)
            .define('O', Tags.Items.DYES_RED)
            .unlockedBy(getHasName(NuminaItems.WIRING_COPPER.get()), has(NuminaItems.WIRING_COPPER.get()))
            .save(this.output);

        this.shaped(RecipeCategory.MISC, NuminaItems.CONTROL_CIRCUIT_3.get())
            .pattern("WCW")
            .pattern("RGO")
            .pattern("ERW")
            .define('C', NuminaItems.CAPACITOR_3.get())
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .define('E', Tags.Items.INGOTS_GOLD)
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('G', Tags.Items.DUSTS_GLOWSTONE)
            .define('O', Tags.Items.DYES_BLUE)
            .unlockedBy(getHasName(NuminaItems.WIRING_GOLD.get()), has(NuminaItems.WIRING_GOLD.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.CONTROL_CIRCUIT_4.get())
            .pattern("WCW")
            .pattern("RGO")
            .pattern("ERW")
            .define('C', NuminaItems.CAPACITOR_4.get())
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .define('E', Tags.Items.INGOTS_GOLD)
            .define('W', NuminaItems.WIRING_GOLD.get())
            .define('G', Tags.Items.ENDER_PEARLS)
            .define('O', Tags.Items.DYES_PURPLE)
            .unlockedBy(getHasName(NuminaItems.WIRING_GOLD.get()), has(NuminaItems.WIRING_GOLD.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.FIELD_EMITTER.get())
            .pattern("SES")
            .pattern("ESE")
            .pattern("SES")
            .define('E', Items.ENDER_PEARL)
            .define('S', NuminaItems.SOLENOID.get())
            .unlockedBy(getHasName(Items.ENDER_PEARL), has(Items.ENDER_PEARL))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.GLIDER_WING.get())
            .pattern(" II")
            .pattern("IIS")
            .pattern("I  ")
            .define('I', Tags.Items.INGOTS_IRON)
            .define('S', NuminaItems.SOLENOID.get())
            .unlockedBy(getHasName(NuminaItems.SOLENOID.get()), has(NuminaItems.SOLENOID.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.LASER_EMITTER.get())
            .pattern("#G!")
            .pattern("GWG")
            .pattern("@G&")
            .define('G', Tags.BlockItems.GLASS_BLOCKS.item())
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('#', Tags.Items.DUSTS_GLOWSTONE)
            .define('!', Tags.Items.DYES_GREEN)
            .define('@', Tags.Items.DYES_BLUE)
            .define('&', Tags.Items.DYES_RED)
            .unlockedBy(getHasName(NuminaItems.SOLENOID.get()), has(NuminaItems.SOLENOID.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.ION_THRUSTER.get())
            .pattern(" FS")
            .pattern(" IG")
            .pattern("WFS")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('F', NuminaItems.FIELD_EMITTER.get())
            .define('S', NuminaItems.SOLENOID.get())
            .define('I', Tags.Items.INGOTS_IRON)
            .define('G', Tags.Items.DUSTS_GLOWSTONE)
            .unlockedBy(getHasName(NuminaItems.SOLENOID.get()), has(NuminaItems.SOLENOID.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.MAGNET.get())
            .pattern("III")
            .pattern("SSS")
            .pattern("III")
            .define('S', NuminaItems.SOLENOID.get())
            .define('I', Tags.Items.INGOTS_IRON)
            .unlockedBy(getHasName(NuminaItems.SOLENOID.get()), has(NuminaItems.SOLENOID.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.MYOFIBER_GEL.get())
            .pattern(" M ")
            .pattern("IMI")
            .pattern("IMI")
            .define('M', Items.MAGMA_CREAM)
            .define('I', Tags.Items.INGOTS_IRON)
            .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.PARACHUTE.get())
            .pattern("WWW")
            .pattern("S S")
            .pattern("I I")
            .define('S', Items.STRING)
            .define('W', ItemTags.WOOL)
            .define('I', Tags.Items.INGOTS_IRON)
            .unlockedBy("has_wool", has(ItemTags.WOOL))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.PLATING_IRON.get())
            .pattern("II")
            .pattern("WI")
            .pattern("II")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('I', Tags.Items.INGOTS_IRON)
            .unlockedBy(getHasName(NuminaItems.WIRING_COPPER.get()), has(NuminaItems.WIRING_COPPER.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.PLATING_DIAMOND.get())
            .pattern("DD")
            .pattern("WD")
            .pattern("DD")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('D', Tags.Items.GEMS_DIAMOND)
            .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.PLATING_NETHERITE.get())
            .pattern("NN")
            .pattern("WN")
            .pattern("NN")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('N', Tags.Items.INGOTS_NETHERITE)
            .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.RUBBER_HOSE.get())
            .pattern("WWW")
            .pattern("G G")
            .pattern("WWW")
            .define('W', ItemTags.WOOL)
            .define('G', Tags.BlockItems.GLASS_BLOCKS.item())
            .unlockedBy("has_wool", has(ItemTags.WOOL))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.SERVO.get())
            .pattern(" S ")
            .pattern("WCW")
            .pattern(" S ")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('S', NuminaItems.SOLENOID.get())
            .define('C', NuminaItems.CONTROL_CIRCUIT_2.get())
            .unlockedBy(getHasName(NuminaItems.SOLENOID.get()), has(NuminaItems.SOLENOID.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.SOLAR_PANEL.get())
            .pattern("BGB")
            .pattern("GLG")
            .pattern("III")
            .define('B', Tags.Items.DYES_BLUE)
            .define('G', Tags.BlockItems.GLASS_PANES.item())
            .define('L', Tags.BlockItems.STORAGE_BLOCKS_LAPIS.item())
            .define('I', Tags.Items.INGOTS_IRON)
            .unlockedBy(getHasName(Items.GLASS_PANE), has(Tags.BlockItems.STORAGE_BLOCKS_LAPIS.item()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.SOLENOID.get())
            .pattern("WIW")
            .pattern("WIW")
            .pattern("WIW")
            .define('W', NuminaItems.WIRING_COPPER.get())
            .define('I', Tags.Items.INGOTS_IRON)
            .unlockedBy(getHasName(NuminaItems.WIRING_COPPER.get()), has(NuminaItems.WIRING_COPPER.get()))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.WIRING_COPPER.get(), 8)
            .pattern("CCC")
            .define('C', Tags.Items.INGOTS_COPPER)
            .unlockedBy(getHasName(Items.COPPER_INGOT), has(Tags.Items.DUSTS_REDSTONE))
            .save(this.output);
        this.shaped(RecipeCategory.MISC, NuminaItems.WIRING_GOLD.get(), 8)
            .pattern("GRG")
            .define('G', Tags.Items.INGOTS_GOLD)
            .define('R', Tags.Items.DUSTS_REDSTONE)
            .unlockedBy(getHasName(Items.GOLD_INGOT), has(Tags.Items.INGOTS_GOLD))
            .save(this.output);
    }
}
