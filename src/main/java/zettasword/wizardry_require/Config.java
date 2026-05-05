package zettasword.wizardry_require;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.ForgeRegistries;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = WizardryRequire.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.BooleanValue REQUIRE_MATCHING_ELEMENT_ARMOR = BUILDER
            .comment("Require matching elemental armor (spell element)")
            .define("requireMatchingElementArmor", false);

    private static final ForgeConfigSpec.BooleanValue REQUIRE_ONLY_HAT = BUILDER
            .comment("Require only wizardry hat to be present to cast spells")
            .define("requireOnlyHat", false);

    private static final ForgeConfigSpec.IntValue REQUIRE_AT_LEAST = BUILDER
            .comment("Require at least X armor pieces to be wizardry ones to cast spells.")
            .defineInRange("requireAtLeast", 4, 1, 4);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static boolean requireMatchingElementArmor;
    public static boolean requireOnlyHat;
    public static int requireAtLeast;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        requireMatchingElementArmor = REQUIRE_MATCHING_ELEMENT_ARMOR.get();
        requireOnlyHat = REQUIRE_ONLY_HAT.get();
        requireAtLeast = REQUIRE_AT_LEAST.get();
    }
}
