package zettasword.wizardry_require;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

    private static final ForgeConfigSpec.BooleanValue LOG_ARMOR = BUILDER
            .comment("Enabled if we log casting spells with armor. Gives information about pieces you wear.")
            .define("logArmor", false);

    // a list of strings that are treated as resource locations for items
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_MAGIC = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementMagic", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_SORCERY = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementSorcery", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_FIRE = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementFire", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_ICE = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementIce", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_EARTH = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementEarth", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_LIGHTNING = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementLightning", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_HEALING = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementHealing", List.of(""), Config::validateItemName);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CONSIDER_ELEMENT_NECROMANCY = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("considerElementNecromancy", List.of(""), Config::validateItemName);



    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static boolean requireMatchingElementArmor;
    public static boolean requireOnlyHat;
    public static boolean logArmor;
    public static int requireAtLeast;
    public static Set<Item> considerElementMagic;
    public static Set<Item> considerElementSorcery;
    public static Set<Item> considerElementFire;
    public static Set<Item> considerElementIce;
    public static Set<Item> considerElementEarth;
    public static Set<Item> considerElementLightning;
    public static Set<Item> considerElementHealing;
    public static Set<Item> considerElementNecromancy;

    private static boolean validateItemName(final Object obj)
    {
        return obj instanceof final String itemName && ForgeRegistries.ITEMS.containsKey(ResourceLocation.tryParse(itemName));
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        requireMatchingElementArmor = REQUIRE_MATCHING_ELEMENT_ARMOR.get();
        requireOnlyHat = REQUIRE_ONLY_HAT.get();
        logArmor = LOG_ARMOR.get();
        requireAtLeast = REQUIRE_AT_LEAST.get();

        considerElementMagic = CONSIDER_ELEMENT_MAGIC.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementSorcery = CONSIDER_ELEMENT_SORCERY.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementFire = CONSIDER_ELEMENT_FIRE.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementIce = CONSIDER_ELEMENT_ICE.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementEarth = CONSIDER_ELEMENT_EARTH.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementLightning = CONSIDER_ELEMENT_LIGHTNING.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementHealing = CONSIDER_ELEMENT_HEALING.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());

        considerElementNecromancy = CONSIDER_ELEMENT_NECROMANCY.get().stream()
                .map(itemName -> ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse(itemName)))
                .collect(Collectors.toSet());
    }
}
