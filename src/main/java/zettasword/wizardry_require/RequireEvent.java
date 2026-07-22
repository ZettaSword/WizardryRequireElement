package zettasword.wizardry_require;

import com.binaris.wizardry.api.content.event.SpellCastEvent;
import com.binaris.wizardry.api.content.spell.Element;
import com.binaris.wizardry.content.item.armor.WizardArmorItem;
import com.binaris.wizardry.core.event.WizardryEventBus;
import com.binaris.wizardry.setup.registries.Elements;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WizardryRequire.MODID)
public class RequireEvent {

    public static void registerWiz(){
        WizardryEventBus bus = WizardryEventBus.getInstance();
        bus.register(SpellCastEvent.Pre.class, RequireEvent::preCast);
    }

    public static void preCast(SpellCastEvent.Pre event){
        if (event.getSource() != SpellCastEvent.Source.WAND) return;
        if (!event.isCanceled() && event.getCaster() != null){
            Element element = event.getSpell().getElement();
            int count = 0;
            int cause = 0; // 0 Is that one does not wear enough wizard armor, 1 is not matching element of the spell.
            for(ItemStack stack : event.getCaster().getArmorSlots()){
                String translation = stack.getItem().getDescriptionId();
                if (stack.getItem() instanceof ArmorItem item) {
                    Element item_element = null;
                    boolean counted = false;

                    if(Config.logArmor) {
                        WizardryRequire.LOGGER.warn("ARMOR PIECE IS....");
                        WizardryRequire.LOGGER.warn(translation);
                    }

                    if (stack.getItem() instanceof WizardArmorItem wizardArmorItem){
                        item_element = wizardArmorItem.getElement();
                        if(Config.logArmor) WizardryRequire.LOGGER.warn(wizardArmorItem.getElement().getName());
                        counted=true;
                    }

                    if (Config.considerElementMagic.contains(item)) {
                        //item_element = Elements.MAGIC;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("MAGIC");
                        counted=true;
                    }
                    if (Config.considerElementSorcery.contains(item)) {
                        item_element = Elements.SORCERY;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("SORCERY");
                        counted=true;
                    }
                    if (Config.considerElementFire.contains(item)) {
                        item_element = Elements.FIRE;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("FIRE");
                        counted=true;
                    }
                    if (Config.considerElementIce.contains(item)) {
                        item_element = Elements.ICE;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("ICE");
                        counted=true;
                    }
                    if (Config.considerElementEarth.contains(item)) {
                        item_element = Elements.EARTH;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("EARTH");
                        counted=true;
                    }
                    if (Config.considerElementLightning.contains(item)) {
                        item_element = Elements.LIGHTNING;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("LIGHTNING");
                        counted=true;
                    }
                    if (Config.considerElementHealing.contains(item)) {
                        item_element = Elements.HEALING;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("HEALING");
                        counted=true;
                    }
                    if (Config.considerElementNecromancy.contains(item)) {
                        item_element = Elements.NECROMANCY;
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("NECROMANCY");
                        counted=true;
                    }

                    if (counted) {
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("COUNTED!");
                        if (Config.requireMatchingElementArmor &&
                                ((item_element == null
                                        && (element != Elements.MAGIC)) || (item_element != element && item_element != null))) {
                            event.setCanceled(true);
                            cause = 1;
                            break;
                        }

                        if (Config.requireOnlyHat && item.getEquipmentSlot() == EquipmentSlot.HEAD){
                            count++;
                            break;
                        }

                        count++;
                    }else{
                        if(Config.logArmor) WizardryRequire.LOGGER.warn("NOT COUNTED!");

                    }
                }
            }

            if (count < Config.requireAtLeast){
                event.setCanceled(true);
            }

            if (event.isCanceled() && !event.getLevel().isClientSide){
                Component component = Component.translatable("wizardry_require.cant_cast").withStyle(ChatFormatting.GOLD);
                if (cause == 1) component = Component.translatable("wizardry_require.cant_cast_must_element").withStyle(ChatFormatting.GOLD);
                event.getCaster().sendSystemMessage(component);
            }
        }
    }
}
