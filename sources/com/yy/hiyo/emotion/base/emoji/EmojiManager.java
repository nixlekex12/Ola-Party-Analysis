package com.yy.hiyo.emotion.base.emoji;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final enum EmojiManager extends Enum<EmojiManager> implements t {
    private static final /* synthetic */ EmojiManager[] $VALUES = null;
    public static final int DEFAULT_EMOJI_WIDTH = 0;
    private static final Pattern EMOJI_MATCHER = null;
    public static final EmojiManager INSTANCE = null;
    public static final int PARTY_3D_EMOJI_WIDTH = 0;
    private static final Pattern TEXT_EMOJI_MATCHER = null;
    static Map<String, String> sContentForCodeMap;
    static Map<String, Integer> sContentResIds;
    static Map<String, Integer> sNewResIds;
    static Map<String, Integer> sResIds;
    private Map<String, a> emojiMap;
    private List<a> emojis;

    static {
        EmojiManager r0 = new EmojiManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new EmojiManager[]{r0};
        d r1 = d.a;
        sResIds = r1.c();
        sNewResIds = r1.b();
        sContentForCodeMap = new HashMap();
        sContentResIds = new HashMap();
        sContentForCodeMap.put("/laughing/", "🤣");
        sContentForCodeMap.put("/grinning face/", "🤪");
        sContentForCodeMap.put("/eyebrow raised/", "🤨");
        sContentForCodeMap.put("/face with monocle/", "🧐");
        sContentForCodeMap.put("/nerd face/", "🤓");
        sContentForCodeMap.put("/grinning face with star/", "🤩");
        sContentForCodeMap.put("/serious face/", "🤬");
        sContentForCodeMap.put("/shocked face/", "🤯");
        sContentForCodeMap.put("/hugging face/", "🤗");
        sContentForCodeMap.put("/thinking face/", "🤔");
        sContentForCodeMap.put("/smiling face/", "🤭");
        sContentForCodeMap.put("/shush/", "🤫");
        sContentForCodeMap.put("/lying face/", "🤥");
        sContentForCodeMap.put("/drooling face/", "🤤");
        sContentForCodeMap.put("/zipper mouth/", "🤐");
        sContentForCodeMap.put("/nauseated face/", "🤢");
        sContentForCodeMap.put("/vomiting/", "🤮");
        sContentForCodeMap.put("/sneezing face/", "🤧");
        sContentForCodeMap.put("/thermometer/", "🤒");
        sContentForCodeMap.put("/head bandage/", "🤕");
        sContentForCodeMap.put("/money mouth/", "🤑");
        sContentForCodeMap.put("/cowboy hat/", "🤠");
        sContentForCodeMap.put("/hand sign of love/", "🤟");
        sContentForCodeMap.put("/handshake/", "🤝");
        sContentForCodeMap.put("/adult/", "🧑");
        sContentResIds.put("/laughing/", Integer.valueOf(R.drawable.im_8_rolling_on_the_floor_laughing_1f923));
        sContentResIds.put("/grinning face/", Integer.valueOf(R.drawable.im_25_grinning_face_with_one_large_and_one_small_eye_1f92a));
        sContentResIds.put("/eyebrow raised/", Integer.valueOf(R.drawable.im_26_face_with_one_eyebrow_raised_1f928));
        sContentResIds.put("/face with monocle/", Integer.valueOf(R.drawable.im_27_face_with_monocle_1f9d0));
        sContentResIds.put("/nerd face/", Integer.valueOf(R.drawable.im_28_nerd_face_1f913));
        sContentResIds.put("/grinning face with star/", Integer.valueOf(R.drawable.im_30_grinning_face_with_star_eyes_1f929));
        sContentResIds.put("/serious face/", Integer.valueOf(R.drawable.im_48_serious_face_with_symbols_covering_mouth_1f92c));
        sContentResIds.put("/shocked face/", Integer.valueOf(R.drawable.im_49_shocked_face_with_exploding_head_1f92f));
        sContentResIds.put("/hugging face/", Integer.valueOf(R.drawable.im_56_hugging_face_1f917));
        sContentResIds.put("/thinking face/", Integer.valueOf(R.drawable.im_57_thinking_face_1f914));
        sContentResIds.put("/smiling face/", Integer.valueOf(R.drawable.im_58_smiling_face_1f92d));
        sContentResIds.put("/shush/", Integer.valueOf(R.drawable.im_59_face_with_finger_covering_closed_lips_1f92b));
        sContentResIds.put("/lying face/", Integer.valueOf(R.drawable.im_60_lying_face_1f925));
        sContentResIds.put("/drooling face/", Integer.valueOf(R.drawable.im_72_drooling_face_1f924));
        sContentResIds.put("/zipper mouth/", Integer.valueOf(R.drawable.im_75_zipper_mouth_face_1f910));
        sContentResIds.put("/nauseated face/", Integer.valueOf(R.drawable.im_76_nauseated_face_1f922));
        sContentResIds.put("/vomiting/", Integer.valueOf(R.drawable.im_77_face_with_open_mouth_vomiting_1f92e));
        sContentResIds.put("/sneezing face/", Integer.valueOf(R.drawable.im_78_sneezing_face_1f927));
        sContentResIds.put("/thermometer/", Integer.valueOf(R.drawable.im_80_face_with_thermometer_1f912));
        sContentResIds.put("/head bandage/", Integer.valueOf(R.drawable.im_81_face_with_head_bandage_1f915));
        sContentResIds.put("/money mouth/", Integer.valueOf(R.drawable.im_82_money_mouth_face_1f911));
        sContentResIds.put("/cowboy hat/", Integer.valueOf(R.drawable.im_83_face_with_cowboy_hat_1f920));
        sContentResIds.put("/hand sign of love/", Integer.valueOf(R.drawable.im_100_i_love_you_hand_sign_1f91f));
        sContentResIds.put("/handshake/", Integer.valueOf(R.drawable.im_103_handshake_1f91d));
        sContentResIds.put("/adult/", Integer.valueOf(R.drawable.im_126_adult_1f9d1));
        DEFAULT_EMOJI_WIDTH = w0.d(20.0f);
        PARTY_3D_EMOJI_WIDTH = w0.d(15.0f);
        EMOJI_MATCHER = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]|[🤀-🧿]|/[^/]+/", 2);
        TEXT_EMOJI_MATCHER = Pattern.compile("/[^/]+/", 2);
    }

    private EmojiManager(String r1, int r2) {
        super(r1, r2);
        this.emojiMap = new HashMap();
        this.emojis = new ArrayList();
        u.W(new f(this));
    }

    public static /* synthetic */ void a(EmojiManager r0) {
        r0.lambda$new$0();
    }

    public static /* synthetic */ void b(EmojiManager r0) {
        r0.lambda$notify$1();
    }

    private void dealExpression(SpannableString r8, int r9) throws Exception {
        Matcher r0 = EMOJI_MATCHER.matcher(r8);
        int r2 = 0;
    L4:
        if (r0.find() == false) goto L20;
        String r3 = r0.group();
        if (r0.start() < r2) goto L4;
        if (sContentResIds.containsKey(r3) == true) goto L10;
        a r4 = this.emojiMap.get(r3);
        if (r4 == null) goto L4;
        int r5 = r4.b();
    L16:
        if (r5 == (-1)) goto L4;
        Drawable r6 = x0.e(r5);
        r6.setBounds(0, 0, r9, r9);
        g r7 = new g(r6, 0);
        int r10 = r0.start() + r3.length();
        r8.setSpan(r7, r0.start(), r10, 17);
        if (r10 >= r8.length()) goto L4;
        r2 = r10;
        goto L4
    L10:
        r5 = sContentResIds.get(r3).intValue();
        goto L16
    }

    private void initNewResIds() {
        m.l("EmojiManager", "initNewResIds", new Object[0]);
        Iterator<String> r0 = sNewResIds.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        String r1 = r0.next();
        if (TextUtils.isEmpty(r1) == true) goto L4;
        a r2 = new a();
        r2.e(sNewResIds.get(r1).intValue());
        r2.c(r1);
        this.emojis.add(r2);
        this.emojiMap.put(r1, r2);
        goto L4
    }

    private void initResIds() {
        Iterator<String> r0 = sResIds.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        String r1 = r0.next();
        if (TextUtils.isEmpty(r1) == true) goto L4;
        a r2 = new a();
        r2.e(sResIds.get(r1).intValue());
        r2.c(r1);
        this.emojis.add(r2);
        this.emojiMap.put(r1, r2);
        goto L4
    }

    private /* synthetic */ void lambda$new$0() {
        z.i().p(com.yy.framework.core.e.s, this);
    }

    private /* synthetic */ void lambda$notify$1() {
        this.emojis.clear();
        this.emojiMap.clear();
        parseData();
    }

    private synchronized void parseData() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.emojiMap.size() <= 0) goto L7;
        monitor-exit(this);
        return;
    L7:
        m.l("EmojiManager", "parseData", new Object[0]);     // Catch: Throwable -> L14
        initNewResIds();     // Catch: Exception -> L10 Throwable -> L14
        initResIds();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L10:
        e = move-exception;
        m.l("EmojiManager", "parseData error=%s", new Object[]{e});     // Catch: Throwable -> L14
        goto L12
    }

    public static EmojiManager valueOf(String r1) {
        return (EmojiManager) Enum.valueOf(EmojiManager.class, r1);
    }

    public static EmojiManager[] values() {
        return (EmojiManager[]) $VALUES.clone();
    }

    public List<a> getEmojiData() {
        return this.emojis;
    }

    public SpannableString getExpressionString(String r2) {
        return getExpressionString(r2, DEFAULT_EMOJI_WIDTH);
    }

    public SpannableString getExpressionString(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        parseData();
        SpannableString r0 = new SpannableString(r3);
        dealExpression(r0, r4);     // Catch: Exception -> L9
    L11:
        return r0;
    L9:
        e = move-exception;
        m.d("EmojiManager", "dealExpression %s", new Object[]{e.getMessage()});
        goto L11
    L5:
        return new SpannableString("");
    }

    public SpannableString getNewEmojiImage(String r5) {
        a r0 = this.emojiMap.get(r5);
        SpannableString r1 = new SpannableString(r5);
        if (r0 == null) goto L5;
        Drawable r2 = x0.e(r0.b());
        int r3 = DEFAULT_EMOJI_WIDTH;
        r2.setBounds(0, 0, r3, r3);
        r1.setSpan(new g(r2, 0), 0, r5.length(), 33);
    L5:
        return r1;
    }

    public void init() {
        parseData();
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.s) goto L8;
        u.r(new e(this), 2000);
        return;
    }

    public String removeTextEmoji(String r4) {
        Matcher r0 = TEXT_EMOJI_MATCHER.matcher(r4);
    L4:
        if (r0.find() == false) goto L13;
        String r1 = r0.group();
        if (r0.start() < 0) goto L4;
        if (sContentResIds.containsKey(r1) == true) goto L12;
        if (this.emojiMap.get(r1) == null) goto L4;
    L12:
        r4 = r4.replace(r1, " ");
        goto L4
    L13:
        return r4;
    }

    public String replaceSelfEmojiForCode(String r5) {
        Matcher r0 = TEXT_EMOJI_MATCHER.matcher(r5);
    L4:
        if (r0.find() == false) goto L15;
        String r1 = r0.group();
        if (r0.start() < 0) goto L4;
        if (sContentForCodeMap.containsKey(r1) == false) goto L11;
        String r2 = sContentForCodeMap.get(r1);
    L13:
        if (TextUtils.isEmpty(r2) == true) goto L4;
        r5 = r5.replace(r1, r2);
        goto L4
    L11:
        r2 = "";
        goto L13
    L15:
        return r5;
    }
}
