package com.yy.hiyo.emotion.base.emoji;

import com.live.party.R;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum EmojiQuickManager extends Enum<EmojiQuickManager> {
    private static final /* synthetic */ EmojiQuickManager[] $VALUES = null;
    public static final EmojiQuickManager INSTANCE = null;
    private List<a> mActivityEmoji;

    static {
        EmojiQuickManager r0 = new EmojiQuickManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new EmojiQuickManager[]{r0};
    }

    private EmojiQuickManager(String r1, int r2) {
        super(r1, r2);
        this.mActivityEmoji = new ArrayList();
    }

    public static EmojiQuickManager valueOf(String r1) {
        return (EmojiQuickManager) Enum.valueOf(EmojiQuickManager.class, r1);
    }

    public static EmojiQuickManager[] values() {
        return (EmojiQuickManager[]) $VALUES.clone();
    }

    public List<a> getActivityEmojis() {
        return this.mActivityEmoji;
    }

    public List<a> getEmojiList() {
        ArrayList r0 = new ArrayList();
        a r1 = new a();
        r1.e(R.drawable.im_107_heavy_black_heart_2764);
        r1.c("❤");
        r0.add(r1);
        a r2 = new a();
        r2.e(R.drawable.im_7_face_with_tears_of_joy_1f602);
        r2.c("😂");
        r0.add(r2);
        a r3 = new a();
        r3.e(R.drawable.im_1_grinning_face_1f600);
        r3.c("😀");
        r0.add(r3);
        a r4 = new a();
        r4.e(R.drawable.im_16_smiling_face_with_heart_shaped_eyes_1f60d);
        r4.c("😍");
        r0.add(r4);
        a r5 = new a();
        r5.e(R.drawable.im_10_smiling_face_with_smiling_eyes_1f60a);
        r5.c("😊");
        r0.add(r5);
        a r6 = new a();
        r6.e(R.drawable.im_24_face_with_stuck_out_tongue_and_winking_eye_1f61c);
        r6.c("😜");
        r0.add(r6);
        a r7 = new a();
        r7.e(R.drawable.im_29_smiling_face_with_sunglasses_1f60e);
        r7.c("😎");
        r0.add(r7);
        a r8 = new a();
        r8.e(R.drawable.im_14_winking_face_1f609);
        r8.c("😉");
        r0.add(r8);
        return r0;
    }

    public void setActivityEmojis(List<a> r2) {
        this.mActivityEmoji.clear();
        if (r.f(r2) == true) goto L6;
        this.mActivityEmoji.addAll(r2);
        return;
    }
}
