package zettasword.wizardry_require;

import com.binaris.wizardry.api.content.event.SpellCastEvent;
import com.binaris.wizardry.api.content.spell.Element;
import com.binaris.wizardry.content.item.armor.WizardArmorItem;
import com.binaris.wizardry.core.event.WizardryEventBus;
import com.binaris.wizardry.setup.registries.Elements;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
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
                if (stack.getItem() instanceof WizardArmorItem wizardArmorItem){ // If Wizardry armor
                    if (Config.requireMatchingElementArmor &&
                            ((wizardArmorItem.getElement() == null
                                    && (element != Elements.MAGIC)) || (wizardArmorItem.getElement() != element && wizardArmorItem.getElement() != null))){
                        event.setCanceled(true);
                        cause = 1;
                        break;
                    }

                    if (Config.requireOnlyHat && stack.getEquipmentSlot() == EquipmentSlot.HEAD){
                        count++;
                        break;
                    }

                    count++;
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
