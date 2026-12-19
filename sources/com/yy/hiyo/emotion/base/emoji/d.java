package com.yy.hiyo.emotion.base.emoji;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static Map<String, Integer> b;

    @NotNull
    private static Map<String, Integer> c;

    static {
        a = new d();
        b = new LinkedHashMap();
        c = new LinkedHashMap();
        b.put("😀", Integer.valueOf(R.drawable.im_1_grinning_face_1f600));
        b.put("😄", Integer.valueOf(R.drawable.im_3_smiling_face_1f604));
        b.put("😁", Integer.valueOf(R.drawable.im_4_grinning_face_1f601));
        b.put("😆", Integer.valueOf(R.drawable.im_5_smiling_face__1f606));
        b.put("😅", Integer.valueOf(R.drawable.im_6_smiling_face_1f605));
        b.put("😂", Integer.valueOf(R.drawable.im_7_face_with_tears_of_joy_1f602));
        b.put("🤣", Integer.valueOf(R.drawable.im_8_rolling_on_the_floor_laughing_1f923));
        b.put("😊", Integer.valueOf(R.drawable.im_10_smiling_face_with_smiling_eyes_1f60a));
        b.put("😇", Integer.valueOf(R.drawable.im_11_smiling_face_with_halo_1f607));
        b.put("🙂", Integer.valueOf(R.drawable.im_12_slightly_smiling_face_1f642));
        b.put("🙃", Integer.valueOf(R.drawable.im_13_upside_down_face_1f643));
        b.put("😉", Integer.valueOf(R.drawable.im_14_winking_face_1f609));
        b.put("😌", Integer.valueOf(R.drawable.im_15_relieved_face_1f60c));
        b.put("😍", Integer.valueOf(R.drawable.im_16_smiling_face_with_heart_shaped_eyes_1f60d));
        b.put("😘", Integer.valueOf(R.drawable.im_17_face_throwing_a_kiss_1f618));
        b.put("😚", Integer.valueOf(R.drawable.im_20_kissing_face_1f61a));
        b.put("😋", Integer.valueOf(R.drawable.im_21_face_savouring_delicious_food_1f60b));
        b.put("😝", Integer.valueOf(R.drawable.im_23_face_with_stuck_out_tongue_and_tightly_closed_eyes_1f61d));
        b.put("😜", Integer.valueOf(R.drawable.im_24_face_with_stuck_out_tongue_and_winking_eye_1f61c));
        b.put("🤪", Integer.valueOf(R.drawable.im_25_grinning_face_with_one_large_and_one_small_eye_1f92a));
        b.put("🤨", Integer.valueOf(R.drawable.im_26_face_with_one_eyebrow_raised_1f928));
        b.put("🧐", Integer.valueOf(R.drawable.im_27_face_with_monocle_1f9d0));
        b.put("🤓", Integer.valueOf(R.drawable.im_28_nerd_face_1f913));
        b.put("😎", Integer.valueOf(R.drawable.im_29_smiling_face_with_sunglasses_1f60e));
        b.put("🤩", Integer.valueOf(R.drawable.im_30_grinning_face_with_star_eyes_1f929));
        b.put("😏", Integer.valueOf(R.drawable.im_31_smirking_face_1f60f));
        b.put("😒", Integer.valueOf(R.drawable.im_32_unamused_face_1f612));
        b.put("😞", Integer.valueOf(R.drawable.im_33_disappointed_face_1f61e));
        b.put("😔", Integer.valueOf(R.drawable.im_34_pensive_face_1f614));
        b.put("😟", Integer.valueOf(R.drawable.im_35_worried_face_1f61f));
        b.put("🙁", Integer.valueOf(R.drawable.im_37_slightly_frowning_face_1f641));
        b.put("😣", Integer.valueOf(R.drawable.im_39_persevering_face_1f623));
        b.put("😖", Integer.valueOf(R.drawable.im_40_confounded_face_1f616));
        b.put("😫", Integer.valueOf(R.drawable.im_41_tired_face_1f62b));
        b.put("😢", Integer.valueOf(R.drawable.im_43_crying_face_1f622));
        b.put("😭", Integer.valueOf(R.drawable.im_44_loudly_crying_face_1f62d));
        b.put("😤", Integer.valueOf(R.drawable.im_45_face_with_look_of_triumph_1f624));
        b.put("😠", Integer.valueOf(R.drawable.im_46_angry_face_1f620));
        b.put("😡", Integer.valueOf(R.drawable.im_47_pouting_face_1f621));
        b.put("🤬", Integer.valueOf(R.drawable.im_48_serious_face_with_symbols_covering_mouth_1f92c));
        b.put("🤯", Integer.valueOf(R.drawable.im_49_shocked_face_with_exploding_head_1f92f));
        b.put("😳", Integer.valueOf(R.drawable.im_50_flushed_face_1f633));
        b.put("😱", Integer.valueOf(R.drawable.im_51_face_screaming_in_fear_1f631));
        b.put("😨", Integer.valueOf(R.drawable.im_52_fearful_face_1f628));
        b.put("😰", Integer.valueOf(R.drawable.im_53_face_with_open_mouth_and_cold_sweat_1f630));
        b.put("😓", Integer.valueOf(R.drawable.im_55_face_with_cold_sweat_1f613));
        b.put("🤗", Integer.valueOf(R.drawable.im_56_hugging_face_1f917));
        b.put("🤔", Integer.valueOf(R.drawable.im_57_thinking_face_1f914));
        b.put("🤭", Integer.valueOf(R.drawable.im_58_smiling_face_1f92d));
        b.put("🤫", Integer.valueOf(R.drawable.im_59_face_with_finger_covering_closed_lips_1f92b));
        b.put("🤥", Integer.valueOf(R.drawable.im_60_lying_face_1f925));
        b.put("😶", Integer.valueOf(R.drawable.im_61_face_without_mouth_1f636));
        b.put("😐", Integer.valueOf(R.drawable.im_62_neutral_face_1f610));
        b.put("😬", Integer.valueOf(R.drawable.im_64_grimacing_face_1f62c));
        b.put("🙄", Integer.valueOf(R.drawable.im_65_face_with_rolling_eyes_1f644));
        b.put("😧", Integer.valueOf(R.drawable.im_68_anguished_face_1f627));
        b.put("😲", Integer.valueOf(R.drawable.im_70_astonished_face_1f632));
        b.put("😴", Integer.valueOf(R.drawable.im_71_sleeping_face_1f634));
        b.put("🤤", Integer.valueOf(R.drawable.im_72_drooling_face_1f924));
        b.put("😪", Integer.valueOf(R.drawable.im_73_sleepy_face_1f62a));
        b.put("😵", Integer.valueOf(R.drawable.im_74_dizzy_face_1f635));
        b.put("🤐", Integer.valueOf(R.drawable.im_75_zipper_mouth_face_1f910));
        b.put("🤢", Integer.valueOf(R.drawable.im_76_nauseated_face_1f922));
        b.put("🤮", Integer.valueOf(R.drawable.im_77_face_with_open_mouth_vomiting_1f92e));
        b.put("🤧", Integer.valueOf(R.drawable.im_78_sneezing_face_1f927));
        b.put("😷", Integer.valueOf(R.drawable.im_79_face_with_medical_mask_1f637));
        b.put("🤒", Integer.valueOf(R.drawable.im_80_face_with_thermometer_1f912));
        b.put("🤕", Integer.valueOf(R.drawable.im_81_face_with_head_bandage_1f915));
        b.put("🤑", Integer.valueOf(R.drawable.im_82_money_mouth_face_1f911));
        b.put("🤠", Integer.valueOf(R.drawable.im_83_face_with_cowboy_hat_1f920));
        b.put("👿", Integer.valueOf(R.drawable.im_84_imp_1f47f));
        b.put("💩", Integer.valueOf(R.drawable.im_85_pile_of_poo_1f4a9));
        b.put("👻", Integer.valueOf(R.drawable.im_86_ghost_1f47b));
        b.put("🙈", Integer.valueOf(R.drawable.im_88_see_no_evil_monkey_1f648));
        b.put("👆", Integer.valueOf(R.drawable.im_89_up_pointing_1f446));
        b.put("👇", Integer.valueOf(R.drawable.im_90_down_pointing_1f447));
        b.put("👈", Integer.valueOf(R.drawable.im_91_left_pointing_1f448));
        b.put("👉", Integer.valueOf(R.drawable.im_92_right_pointing_1f449));
        b.put("👌", Integer.valueOf(R.drawable.im_93_ok_hand_sign_1f44c));
        b.put("👍", Integer.valueOf(R.drawable.im_94_thumbs_up_sign_1f44d));
        b.put("👎", Integer.valueOf(R.drawable.im_95_thumbs_down_sign_1f44e));
        b.put("👊", Integer.valueOf(R.drawable.im_96_fisted_hand_sign_1f44a));
        b.put("👋", Integer.valueOf(R.drawable.im_97_waving_hand_sign_1f44b));
        b.put("🙌", Integer.valueOf(R.drawable.im_98_person_raising_both_hands_in_celebration_1f64c));
        b.put("👐", Integer.valueOf(R.drawable.im_99_open_hands_sign_1f450));
        b.put("🤟", Integer.valueOf(R.drawable.im_100_i_love_you_hand_sign_1f91f));
        b.put("👏", Integer.valueOf(R.drawable.im_101_clapping_hands_sign_1f44f));
        b.put("🙏", Integer.valueOf(R.drawable.im_102_person_with_folded_hands_1f64f));
        b.put("🤝", Integer.valueOf(R.drawable.im_103_handshake_1f91d));
        b.put("💪", Integer.valueOf(R.drawable.im_104_flexed_biceps_1f4aa));
        b.put("💅", Integer.valueOf(R.drawable.im_105_nail_polish_1f485));
        b.put("💋", Integer.valueOf(R.drawable.im_106_kiss_mark_1f48b));
        b.put("❤", Integer.valueOf(R.drawable.im_107_heavy_black_heart_2764));
        b.put("💔", Integer.valueOf(R.drawable.im_108_broken_heart_1f494));
        b.put("💢", Integer.valueOf(R.drawable.im_109_anger_symbol_1f4a2));
        b.put("❗", Integer.valueOf(R.drawable.im_110_heavy_exclamation_mark_symbol_2757));
        b.put("❓", Integer.valueOf(R.drawable.im_111_black_question_mark_ornament_2753));
        b.put("⭕", Integer.valueOf(R.drawable.im_112_heavy_large_circle_2b55));
        b.put("❌", Integer.valueOf(R.drawable.im_113_cross_mark_274c));
        b.put("🚫", Integer.valueOf(R.drawable.im_115_no_entry_sign_1f6ab));
        b.put("🔥", Integer.valueOf(R.drawable.im_116_fire_1f525));
        b.put("🎉", Integer.valueOf(R.drawable.im_117_party_popper_1f389));
        b.put("✨", Integer.valueOf(R.drawable.im_118_sparkles_2728));
        b.put("🎶", Integer.valueOf(R.drawable.im_119_multiple_musical_notes_1f3b6));
        b.put("🎮", Integer.valueOf(R.drawable.im_119_video_game_1f3ae));
        b.put("👙", Integer.valueOf(R.drawable.im_120_bikini_1f459));
        b.put("🏊", Integer.valueOf(R.drawable.im_121_swimmer_1f3ca));
        b.put("🚶", Integer.valueOf(R.drawable.im_122_pedestrian_1f6b6));
        b.put("🏃", Integer.valueOf(R.drawable.im_123_runner_1f3c3));
        b.put("👦", Integer.valueOf(R.drawable.im_124_boy_1f466));
        b.put("👧", Integer.valueOf(R.drawable.im_125_girl_1f467));
        b.put("🧑", Integer.valueOf(R.drawable.im_126_adult_1f9d1));
        b.put("👩", Integer.valueOf(R.drawable.im_127_woman_1f469));
        b.put("🙇", Integer.valueOf(R.drawable.im_128_person_bowing_deeply_1f647));
        b.put("💏", Integer.valueOf(R.drawable.im_129_kiss_1f48f));
        b.put("👪", Integer.valueOf(R.drawable.im_130_family_1f46a));
        b.put("🌹", Integer.valueOf(R.drawable.im_131_rose_1f339));
        b.put("🍀", Integer.valueOf(R.drawable.im_132_four_leaf_clover_1f340));
        b.put("🌵", Integer.valueOf(R.drawable.im_133_cactus_1f335));
        c.put("/Smile/", Integer.valueOf(R.drawable.im_emoji_0000));
        c.put("/Frown/", Integer.valueOf(R.drawable.im_emoji_0001));
        c.put("/Drool/", Integer.valueOf(R.drawable.im_emoji_0002));
        c.put("/Scowl/", Integer.valueOf(R.drawable.im_emoji_0003));
        c.put("/CoolGuy/", Integer.valueOf(R.drawable.im_emoji_0004));
        c.put("/Sob/", Integer.valueOf(R.drawable.im_emoji_0005));
        c.put("/Shy/", Integer.valueOf(R.drawable.im_emoji_0006));
        c.put("/Silent/", Integer.valueOf(R.drawable.im_emoji_0007));
        c.put("/Sleep/", Integer.valueOf(R.drawable.im_emoji_0008));
        c.put("/Hey/", Integer.valueOf(R.drawable.im_emoji_0009));
        c.put("/Awkward/", Integer.valueOf(R.drawable.im_emoji_0010));
        c.put("/Angry/", Integer.valueOf(R.drawable.im_emoji_0011));
        c.put("/Tongue/", Integer.valueOf(R.drawable.im_emoji_0012));
        c.put("/Grin/", Integer.valueOf(R.drawable.im_emoji_0013));
        c.put("/Facepalm/", Integer.valueOf(R.drawable.im_emoji_0014));
        c.put("/Grimace/", Integer.valueOf(R.drawable.im_emoji_0015));
        c.put("/Casual/", Integer.valueOf(R.drawable.im_emoji_0016));
        c.put("/Shame/", Integer.valueOf(R.drawable.im_emoji_0017));
        c.put("/Scream/", Integer.valueOf(R.drawable.im_emoji_0018));
        c.put("/Puke/", Integer.valueOf(R.drawable.im_emoji_0019));
        c.put("/Chuckle/", Integer.valueOf(R.drawable.im_emoji_0020));
        c.put("/Proud/", Integer.valueOf(R.drawable.im_emoji_0021));
        c.put("/Slight/", Integer.valueOf(R.drawable.im_emoji_0022));
        c.put("/Smug/", Integer.valueOf(R.drawable.im_emoji_0023));
        c.put("/Hunger/", Integer.valueOf(R.drawable.im_emoji_0024));
        c.put("/Drowsy/", Integer.valueOf(R.drawable.im_emoji_0025));
        c.put("/Panic/", Integer.valueOf(R.drawable.im_emoji_0026));
        c.put("/Sweat/", Integer.valueOf(R.drawable.im_emoji_0027));
        c.put("/Sneer/", Integer.valueOf(R.drawable.im_emoji_0028));
        c.put("/Joyful/", Integer.valueOf(R.drawable.im_emoji_0029));
        c.put("/Determined/", Integer.valueOf(R.drawable.im_emoji_0030));
        c.put("/Curse/", Integer.valueOf(R.drawable.im_emoji_0031));
        c.put("/Doubt/", Integer.valueOf(R.drawable.im_emoji_0032));
        c.put("/Shhh/", Integer.valueOf(R.drawable.im_emoji_0033));
        c.put("/Gosh/", Integer.valueOf(R.drawable.im_emoji_0034));
        c.put("/Cry/", Integer.valueOf(R.drawable.im_emoji_0035));
        c.put("/Toasted/", Integer.valueOf(R.drawable.im_emoji_0036));
        c.put("/Skull/", Integer.valueOf(R.drawable.im_emoji_0037));
        c.put("/Hammer/", Integer.valueOf(R.drawable.im_emoji_0038));
        c.put("/Bye-Bye/", Integer.valueOf(R.drawable.im_emoji_0039));
        c.put("/Speechless/", Integer.valueOf(R.drawable.im_emoji_0040));
        c.put("/NosePick/", Integer.valueOf(R.drawable.im_emoji_0041));
        c.put("/Applaud/", Integer.valueOf(R.drawable.im_emoji_0042));
        c.put("/Blush/", Integer.valueOf(R.drawable.im_emoji_0043));
        c.put("/Smirk/", Integer.valueOf(R.drawable.im_emoji_0044));
        c.put("/Left Bah!/", Integer.valueOf(R.drawable.im_emoji_0045));
        c.put("/Right Bah!/", Integer.valueOf(R.drawable.im_emoji_0046));
        c.put("/Yawn/", Integer.valueOf(R.drawable.im_emoji_0047));
        c.put("/Pooh-pooh/", Integer.valueOf(R.drawable.im_emoji_0048));
        c.put("/Grievance/", Integer.valueOf(R.drawable.im_emoji_0049));
        c.put("/Scare/", Integer.valueOf(R.drawable.im_emoji_0050));
        c.put("/Sly/", Integer.valueOf(R.drawable.im_emoji_0051));
        c.put("/Kiss/", Integer.valueOf(R.drawable.im_emoji_0052));
        c.put("/Whimper/", Integer.valueOf(R.drawable.im_emoji_0053));
        c.put("/Cleaver/", Integer.valueOf(R.drawable.im_emoji_0054));
        c.put("/Watermalon/", Integer.valueOf(R.drawable.im_emoji_0055));
        c.put("/Beer/", Integer.valueOf(R.drawable.im_emoji_0056));
        c.put("/Coffee/", Integer.valueOf(R.drawable.im_emoji_0057));
        c.put("/Rice/", Integer.valueOf(R.drawable.im_emoji_0058));
        c.put("/Rose/", Integer.valueOf(R.drawable.im_emoji_0059));
        c.put("/Wilt/", Integer.valueOf(R.drawable.im_emoji_0060));
        c.put("/Cake/", Integer.valueOf(R.drawable.im_emoji_0061));
        c.put("/Bomb/", Integer.valueOf(R.drawable.im_emoji_0062));
        c.put("/Moon/", Integer.valueOf(R.drawable.im_emoji_0063));
        c.put("/Sun/", Integer.valueOf(R.drawable.im_emoji_0064));
        c.put("/Gift/", Integer.valueOf(R.drawable.im_emoji_0065));
        c.put("/Hug/", Integer.valueOf(R.drawable.im_emoji_0066));
    }

    private d() {
    }

    public final boolean a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        return c.containsKey(r2);
    }

    @NotNull
    public final Map<String, Integer> b() {
        return c;
    }

    @NotNull
    public final Map<String, Integer> c() {
        return b;
    }
}
