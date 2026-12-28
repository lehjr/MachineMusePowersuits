/*
 * Copyright (c) 2021. MachineMuse, Lehjr
 *  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *      Redistributions of source code must retain the above copyright notice, this
 *      list of conditions and the following disclaimer.
 *
 *     Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 *  ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package lehjr.numina.common.constants;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class NuminaConstants {
  /**
   * Mod ----------------------------------------------------------------------------------------
   */
  public static final String MOD_ID = "numina";
  public static final String CREATIVE_TAB_TRANSLATION_KEY = MOD_ID + ".creative.tab";

  /**
   * Common Config ------------------------------------------------------------------------------
   */
  public static final String CONFIG_IS_ALLOWED = "isAllowed";
  public static final String CONFIG_MAX_TRANSFER = "maxEnergyTransfer";
  public static final String CONFIG_MAX_ENERGY = "maxEnergy";
  public static final String KEEP_MODULAR_ITEMS_ON_DEATH = "keepModularItemsOnDeath";

  /**
   * Client Config ------------------------------------------------------------------------------
   */
  public static final String CONFIG_PREFIX = "config." + MOD_ID + ".";
  public static final String CONFIG_USE_FOV_FIX = CONFIG_PREFIX + "useFOVFix";
  public static final String CONFIG_USE_FOV_NORMALIZE = CONFIG_PREFIX + "normalizeFOV";
  public static final String CONFIG_FOV_FIX_DEAULT_STATE = CONFIG_PREFIX + "FOVFixDefaultState";
  public static final String CONFIG_USE_SOUNDS = CONFIG_PREFIX + "useSounds";
  public static final String CONFIG_DEBUGGING_INFO = CONFIG_PREFIX + "useDebuggingInfo";

  /**
   * Textures -----------------------------------------------------------------------------------
   */
  public static final String TEXTURE_PREFIX = "textures/";
  public static final ResourceLocation BLANK_ARMOR_MODEL_PATH = ResourceLocation.fromNamespaceAndPath(MOD_ID,TEXTURE_PREFIX + "item/armor/blankarmor.png");
  public static final ResourceLocation TEXTURE_WHITE = ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/models/white.png");
  public static final ResourceLocation TEXTURE_ARMOR_STAND = ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/models/armorstand2.png");

  /**
   * Tag Constants ------------------------------------------------------------------------------
   */
  public static final String MODULE_TRADEOFF_PREFIX = "module.tradeoff.";

  public static final String MODULAR_ITEM_TAG = "MMModItem";// Machine Muse Mod

  // Energy Storage -----------------------------------------------------------------------------
  public static final String ENERGY_TAG = "energy";
  public static final String MAX_ENERGY = "maxEnergy";
  public static final String MAX_TRAMSFER = "maxTransfer";

  // Heat Storage -------------------------------------------------------------------------------
  public static final String MAXIMUM_HEAT = "maxHeat";

  // Inventory ----------------------------------------------------------------------------------
  public static final String MODULES_TAG ="Modules";

  // Misc ---------------------------------------------------------------------------------------
  public static final String BLOCK = "block";

  // Model Stuff --------------------------------------------------------------------------------
  public static final String BINDING = "binding";
  public static final String BINDINGS = "bindings";
  public static final String BODY = "body";
  public static final String COLOR = "color"; // single color, like LuxCapacitor
  public static final String COLORS = "colors";
  public static final String COLOUR_INDEX = "colorindex";
  public static final String DEFAULT = "default";
  public static final String DISPLAY = "display";
  public static final String FILE = "file";
  public static final String GLOW = "glow";
  public static final String ITEM_SLOT = "itemSlot";
  public static final String LEGS = "legs";
  public static final String MODEL = "model";
  public static final String MODEL_SPEC = "modelSpec";
  public static final String MODELS = "models";
  public static final String NAME = "name";
  public static final String PART = "part";
  public static final String PARTS = "parts";
  public static final String RENDER_TAG = "render";
  public static final String ROTATION = "rotation";
  public static final String SCALE = "scale";
  public static final String SPEC_NAME = "specName";
  public static final String SPECLIST = "specList";
  public static final String TARGET = "target";
  public static final String TEXTURE = "texture";
  public static final String TRANSFORMATION_MATRIX = "transformationMatrix";
  public static final String TRANSLATION = "translation";
  public static final String TYPE = "type";

  /**
   * Smithing Upgrades --------------------------------------------------------------------------
   */
  static final ChatFormatting DESCRIPTION_FORMAT = ChatFormatting.BLUE;
  static final ChatFormatting TITLE_FORMAT = ChatFormatting.GRAY;

  public static final ResourceLocation TIER_2_SMITHING_TEMPLATE = getRegName("tier_2_smithing_template");
  public static final Component TIER_2_UPGRADE = Component.translatable(Util.makeDescriptionId("upgrade", ResourceLocation.withDefaultNamespace("tier_2_upgrade"))).withStyle(TITLE_FORMAT);
  public static final Component TIER_2_UPGRADE_APPLIES_TO = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_2_upgrade.applies_to"))).withStyle(DESCRIPTION_FORMAT);
  public static final Component TIER_2_UPGRADE_INGREDIENTS = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_2_upgrade.ingredients"))).withStyle(DESCRIPTION_FORMAT);
  public static final Component TIER_2_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_2_upgrade.base_slot_description")));
  public static final Component TIER_2_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_2_upgrade.additions_slot_description")));

  public static final ResourceLocation TIER_3_SMITHING_TEMPLATE = getRegName("tier_3_smithing_template");
  public static final Component TIER_3_UPGRADE = Component.translatable(Util.makeDescriptionId("upgrade", ResourceLocation.withDefaultNamespace("tier_3_upgrade"))).withStyle(TITLE_FORMAT);
  public static final Component TIER_3_UPGRADE_APPLIES_TO = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_3_upgrade.applies_to"))).withStyle(DESCRIPTION_FORMAT);
  public static final Component TIER_3_UPGRADE_INGREDIENTS = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_3_upgrade.ingredients"))).withStyle(DESCRIPTION_FORMAT);
  public static final Component TIER_3_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_3_upgrade.base_slot_description")));
  public static final Component TIER_3_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_3_upgrade.additions_slot_description")));

  public static final ResourceLocation TIER_4_SMITHING_TEMPLATE =  getRegName("tier_4_smithing_template");
  public static final Component TIER_4_UPGRADE = Component.translatable(Util.makeDescriptionId("upgrade", ResourceLocation.withDefaultNamespace("tier_4_upgrade"))).withStyle(TITLE_FORMAT);
  public static final Component TIER_4_UPGRADE_APPLIES_TO = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_4_upgrade.applies_to"))).withStyle(DESCRIPTION_FORMAT);
  public static final Component TIER_4_UPGRADE_INGREDIENTS = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_4_upgrade.ingredients"))).withStyle(DESCRIPTION_FORMAT);
  public static final Component TIER_4_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_4_upgrade.base_slot_description")));
  public static final Component TIER_4_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.tier_4_upgrade.additions_slot_description")));

  /**
   *  Tooltips -----------------------------------------------------------------------------------------
   */
  public static final String TOOLTIP_MODULE_TIER = "tooltip.numina.module_tier";
  public static final String TOOLTIP_MODE = getTooltip("mode");
  public static final String TOOLTIP_CHANGE_MODES = getTooltip(  "changeModes");
  public static final String TOOLTIP_INSTALLED_MODULES = getTooltip("installedModules");
  public static final String TOOLTIP_NO_MODULES = getTooltip("noModules");
  public static final String TOOLTIP_CHARGING_BASE = getTooltip(NuminaRegistryNames.CHARGING_BASE_REGNAME.getPath());
  public static final String TOOLTIP_BATTERY_ENERGY = getTooltip("battery.energy");
  public static final String TOOLTIP_PRESS_SHIFT = getTooltip("pressShift");
  public static final String TOOLTIP_ENERGY = getTooltip("energy");

  static String getTooltip(String tooltipName) {
    return new StringBuilder("tooltip.").append(NuminaConstants.MOD_ID).append(".").append(tooltipName).toString();
  }

  /**
   * GUI ------------------------------------------------------------------------------------------------------------
   */
  public static final String GUI_CREATIVE_INSTALL = getGUI("creative.install");
  public static final String GUI_CREATIVE_INSTALL_DESC = getGUI("creative.install.desc");

  public static final String GUI_CREATIVE_INSTALL_ALL = getGUI("creative.install.all");
  public static final String GUI_CREATIVE_INSTALL_ALL_DESC = getGUI("creative.install.all.desc");

  static String getGUI(String guiString) {
    return "gui." + MOD_ID + "." + guiString;
  }

  public static ResourceLocation getRegName(String regNameString) {
    return ResourceLocation.fromNamespaceAndPath(MOD_ID, regNameString);
  }
}
