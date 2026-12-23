package lehjr.powersuits.common.config.module;

import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.event.config.ModConfigEvent;

public class WeaponModuleConfig {
    // Blade Launcher
    private static final ForgeConfigSpec.Builder BLADE_LAUNCHER_MODULE__SETTINGS_BUILDER = new ForgeConfigSpec.Builder().push("Weapon_Modules").push("Blade_Launcher");
    private static final ForgeConfigSpec.BooleanValue BLADE_LAUNCHER_MODULE__IS_ALLOWED = BLADE_LAUNCHER_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue BLADE_LAUNCHER_MODULE__ENERGY_CONSUMPTION_BASE = BLADE_LAUNCHER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 5000, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue BLADE_LAUNCHER_MODULE__SPINNING_BLADE_DAMAGE = BLADE_LAUNCHER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.BLADE_DAMAGE, 6, 0, 100000.0D);

    // Lightning Summoner
    private static final ForgeConfigSpec.Builder LIGHTNING_SUMMONER_MODULE__SETTINGS_BUILDER = BLADE_LAUNCHER_MODULE__SETTINGS_BUILDER.pop().push("Lightning_Summoner_Launcher");
    private static final ForgeConfigSpec.BooleanValue LIGHTNING_SUMMONER_MODULE__IS_ALLOWED = LIGHTNING_SUMMONER_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue LIGHTNING_SUMMONER__ENERGY_CONSUMPTION_BASE = LIGHTNING_SUMMONER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 4900000.0, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue LIGHTNING_SUMMONER__HEAT_EMISSION = LIGHTNING_SUMMONER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.HEAT_EMISSION, 100, 0, 100000.0D);

    // Melee Assist
    private static final ForgeConfigSpec.Builder MELEE_ASSIST_MODULE__SETTINGS_BUILDER = LIGHTNING_SUMMONER_MODULE__SETTINGS_BUILDER.pop().push("Melee_Assist");
    private static final ForgeConfigSpec.BooleanValue MELEE_ASSIST_MODULE__IS_ALLOWED = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue MELEE_ASSIST__ENERGY_CONSUMPTION_BASE = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 10.0, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue MELEE_ASSIST__ENERGY_CONSUMPTION_IMPACT_MULTIPLIER = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_IMPACT_MULTIPLIER, 1000, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue MELEE_ASSIST__ENERGY_CONSUMPTION_CARRY_THROUGH_MULTIPLIER = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_CARRY_THROUGH_MULTIPLIER, 200, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue MELEE_ASSIST__PUNCH_DAMAGE_BASE = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.PUNCH_DAMAGE_BASE, 2, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue MELEE_ASSIST__PUNCH_DAMAGE_IMPACT_MULTIPLIER = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.PUNCH_DAMAGE_IMPACT_MULTIPLIER, 2, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue MELEE_ASSIST__PUNCH_KNOCKBACK_CARRY_THROUGH_MULTIPLIER = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.PUNCH_KNOCKBACK_CARRY_THROUGH_MULTIPLIER, 1, 0, 100000.0D);

    // Plasma Cannon
    private static final ForgeConfigSpec.Builder PLASMA_CANNON_MODULE__SETTINGS_BUILDER = MELEE_ASSIST_MODULE__SETTINGS_BUILDER.pop().push("Plasma_Cannon");
    private static final ForgeConfigSpec.BooleanValue PLASMA_CANNON_MODULE__IS_ALLOWED = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue PLASMA_CANNON__ENERGY_PER_TICK_BASE = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_PER_TICK_BASE, 100, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue PLASMA_CANNON__ENERGY_PER_TICK_VOLTAGE_MULTIPLIER = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_PER_TICK_VOLTAGE_MULTIPLIER, 500, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue PLASMA_CANNON__ENERGY_PER_TICK_AMPERAGE_MULTIPLIER = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_PER_TICK_AMPERAGE_MULTIPLIER, 1500, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue PLASMA_CANNON__DAMAGE_AT_FULL_CHARGE_BASE = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE_BASE, 2, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue PLASMA_CANNON__DAMAGE_AT_FULL_CHARGE_AMPERAGE_MULTIPLIER = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE_AMPERAGE_MULTIPLIER, 38, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue PLASMA_CANNON__EXPLOSIVENESS_VOLTAGE_MULTIPLIER = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS_VOLTAGE_MULTIPLIER, 0.5, 0, 100000.0D);

    // RailGun
    private static final ForgeConfigSpec.Builder RAILGUN_MODULE__SETTINGS_BUILDER = PLASMA_CANNON_MODULE__SETTINGS_BUILDER.pop().push("Railgun");
    private static final ForgeConfigSpec.BooleanValue RAILGUN_MODULE__IS_ALLOWED = RAILGUN_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue RAILGUN_MODULE__TOTAL_IMPULSE_BASE= RAILGUN_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.TOTAL_IMPULSE_BASE, 500, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue RAILGUN_MODULE__ENERGY_CONSUMPTION_BASE= RAILGUN_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 500, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue RAILGUN_MODULE__HEAT_EMISSION_BASE= RAILGUN_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.HEAT_EMISSION_BASE, 2, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue RAILGUN_MODULE__TOTAL_IMPULSE_VOLTAGE_MULTIPLIER = RAILGUN_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.TOTAL_IMPULSE_VOLTAGE_MULTIPLIER, 2500, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue RAILGUN_MODULE__ENERGY_CONSUMPTION_VOLTAGE_MULTIPLIER = RAILGUN_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_VOLTAGE_MULTIPLIER, 2500, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue RAILGUN_MODULE__HEAT_EMISSION_VOLTAGE_MULTIPLIER = RAILGUN_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.HEAT_EMISSION_VOLTAGE_MULTIPLIER, 10, 0, 100000.0D);

    // Sonic Weapon
    private static final ForgeConfigSpec.Builder SONIC_WEAPON_MODULE__SETTINGS_BUILDER = RAILGUN_MODULE__SETTINGS_BUILDER.pop().push("SonicWeapon");
    private static final ForgeConfigSpec.BooleanValue SONIC_WEAPON__IS_ALLOWED = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue SONIC_WEAPON__ENERGY_PER_TICK_BASE = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_PER_TICK_BASE, 250.0, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SONIC_WEAPON__ENERGY_PER_TICK_AMPERAGE_MULTIPLIER = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_PER_TICK_AMPERAGE_MULTIPLIER, 750.0, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SONIC_WEAPON__TOTAL_IMPULSE_BASE = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.TOTAL_IMPULSE_BASE, 1600.0, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SONIC_WEAPON__TOTAL_IMPULSE_AMPERAGE_MULTIPLIER = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.TOTAL_IMPULSE + ModuleProperties.AMPERAGE + ModuleProperties.MULTIPLIER, 2400.0, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SONIC_WEAPON__HEAT_EMISSION_BASE = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.HEAT_EMISSION_BASE, 1.5, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SONIC_WEAPON__HEAT_EMISSION_AMPERAGE_MULTIPLIER = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.HEAT_EMISSION + ModuleProperties.AMPERAGE + ModuleProperties.MULTIPLIER, 3.5, 0, 100000.0D);

    public static final ForgeConfigSpec MPS_WEAPON_MODULE_SPEC = SONIC_WEAPON_MODULE__SETTINGS_BUILDER.build();

    // Blade Launcher
    public static boolean bladeLauncherIsAllowed;
    public static double bladeLauncherEnergyConsumption;
    public static double bladeLauncherSpinningBladeDamage;

    // Lightning Summoner
    public static boolean lightningSummonerIsAllowed;
    public static double lightningSummonerEnergyConsumption;
    public static double lightningSummonerHeatEmission;

    // Melee Assist
    public static boolean meleeAssistIsAllowed;
    public static double meleeAssistEnergyConsumptionBase;
    public static double meleeAssistEnergyConsumptionImpactMultiplier;
    public static double meleeAssistEnergyConsumptionCarryThroughMultiplier;
    public static double meleeAssistPunchDamageImpactMultiplier;
    public static double meleeAssistPunchDamageBase;
    public static double meleeAssistPunchKnockBackCarryThroughMultiplier;

    // Plasma Cannon
    public static boolean plasmaCannonIsAllowed;
    public static double plasmaCannonEnergyPerTickBase;
    public static double plasmaCannonEnergyPerTickVoltageMultiplier;
    public static double plasmaCannonEnergyPerTickAmperageMultiplier;
    public static double plasmaCannonDamageAtFullChargeBase;
    public static double plasmaCannonDamageAtFullChargeAmperageMultiplier;
    public static double plasmaCannonExplosivenessVoltageMultiplier;

    // Railgun
    public static boolean railgunIsAllowed;
    public static double railgunEnergyConsumptionBase;
    public static double railgunEnergyConsumptionVoltageMultiplier;
    public static double railgunTotalImpulseBase;
    public static double railgunTotalImpulseVoltageMultiplier;
    public static double railgunHeatEmissionBase;
    public static double railgunHeatEmissionVoltageMultiplier;

    // Sonic Weapon
    public static boolean sonicWeaponIsAllowed;
    public static double sonicWeaponEnergyPerTickBase;
    public static double sonicWeaponEnergyPerTickAmperageMultiplier;
    public static double sonicWeaponTotalImpulseBase;
    public static double sonicWeaponTotalImpulseAmperageMultiplier;
    public static double sonicWeaponHeatEmissionBase;
    public static double sonicWeaponHeatEmissionAmperageMultiplier;

    public static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() == MPS_WEAPON_MODULE_SPEC) {
            // Blade Launcher
            bladeLauncherIsAllowed = BLADE_LAUNCHER_MODULE__IS_ALLOWED.get();
            bladeLauncherEnergyConsumption = BLADE_LAUNCHER_MODULE__ENERGY_CONSUMPTION_BASE.get();
            bladeLauncherSpinningBladeDamage = BLADE_LAUNCHER_MODULE__SPINNING_BLADE_DAMAGE.get();

            // Lightining Summoner
            lightningSummonerIsAllowed = LIGHTNING_SUMMONER_MODULE__IS_ALLOWED.get();
            lightningSummonerEnergyConsumption = LIGHTNING_SUMMONER__ENERGY_CONSUMPTION_BASE.get();
            lightningSummonerHeatEmission = LIGHTNING_SUMMONER__HEAT_EMISSION.get();

            // Melee Assist
            meleeAssistIsAllowed = MELEE_ASSIST_MODULE__IS_ALLOWED.get();
            meleeAssistEnergyConsumptionBase = MELEE_ASSIST__ENERGY_CONSUMPTION_BASE.get();
            meleeAssistEnergyConsumptionImpactMultiplier = MELEE_ASSIST__ENERGY_CONSUMPTION_IMPACT_MULTIPLIER.get();
            meleeAssistEnergyConsumptionCarryThroughMultiplier = MELEE_ASSIST__ENERGY_CONSUMPTION_CARRY_THROUGH_MULTIPLIER.get();
            meleeAssistPunchDamageImpactMultiplier = MELEE_ASSIST__PUNCH_DAMAGE_IMPACT_MULTIPLIER.get();
            meleeAssistPunchDamageBase = MELEE_ASSIST__PUNCH_DAMAGE_BASE.get();
            meleeAssistPunchKnockBackCarryThroughMultiplier = MELEE_ASSIST__PUNCH_KNOCKBACK_CARRY_THROUGH_MULTIPLIER.get();

            // Plasma Cannon
            plasmaCannonIsAllowed = PLASMA_CANNON_MODULE__IS_ALLOWED.get();
            plasmaCannonEnergyPerTickBase = PLASMA_CANNON__ENERGY_PER_TICK_BASE.get();
            plasmaCannonEnergyPerTickVoltageMultiplier = PLASMA_CANNON__ENERGY_PER_TICK_VOLTAGE_MULTIPLIER.get();
            plasmaCannonEnergyPerTickAmperageMultiplier = PLASMA_CANNON__ENERGY_PER_TICK_AMPERAGE_MULTIPLIER.get();
            plasmaCannonDamageAtFullChargeBase = PLASMA_CANNON__DAMAGE_AT_FULL_CHARGE_BASE.get();
            plasmaCannonDamageAtFullChargeAmperageMultiplier = PLASMA_CANNON__DAMAGE_AT_FULL_CHARGE_AMPERAGE_MULTIPLIER.get();
            plasmaCannonExplosivenessVoltageMultiplier = PLASMA_CANNON__EXPLOSIVENESS_VOLTAGE_MULTIPLIER.get();

            // Railgun
            railgunIsAllowed = RAILGUN_MODULE__IS_ALLOWED.get();
            railgunEnergyConsumptionBase = RAILGUN_MODULE__ENERGY_CONSUMPTION_BASE.get();
            railgunEnergyConsumptionVoltageMultiplier = RAILGUN_MODULE__ENERGY_CONSUMPTION_VOLTAGE_MULTIPLIER.get();
            railgunTotalImpulseBase = RAILGUN_MODULE__TOTAL_IMPULSE_BASE.get();
            railgunTotalImpulseVoltageMultiplier = RAILGUN_MODULE__TOTAL_IMPULSE_VOLTAGE_MULTIPLIER.get();
            railgunHeatEmissionBase = RAILGUN_MODULE__HEAT_EMISSION_BASE.get();
            railgunHeatEmissionVoltageMultiplier = RAILGUN_MODULE__HEAT_EMISSION_VOLTAGE_MULTIPLIER.get();

            // Sonic Weapon
            sonicWeaponIsAllowed = SONIC_WEAPON__IS_ALLOWED.get();
            sonicWeaponEnergyPerTickBase = SONIC_WEAPON__ENERGY_PER_TICK_BASE.get();
            sonicWeaponEnergyPerTickAmperageMultiplier = SONIC_WEAPON__ENERGY_PER_TICK_AMPERAGE_MULTIPLIER.get();
            sonicWeaponTotalImpulseBase = SONIC_WEAPON__TOTAL_IMPULSE_BASE.get();
            sonicWeaponTotalImpulseAmperageMultiplier = SONIC_WEAPON__TOTAL_IMPULSE_AMPERAGE_MULTIPLIER.get();
            sonicWeaponHeatEmissionBase = SONIC_WEAPON__HEAT_EMISSION_BASE.get();
            sonicWeaponHeatEmissionAmperageMultiplier = SONIC_WEAPON__HEAT_EMISSION_AMPERAGE_MULTIPLIER.get();
        }
    }
}
