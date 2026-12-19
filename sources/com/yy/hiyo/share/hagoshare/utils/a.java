package com.yy.hiyo.share.hagoshare.utils;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.share.hagoshare.data.BbsCardData;
import com.yy.hiyo.share.hagoshare.data.BigCardData;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.data.ImageCardData;
import com.yy.hiyo.share.hagoshare.data.SmallCardData;
import com.yy.hiyo.share.hagoshare.data.TextCardData;
import com.yy.socialplatformbase.data.HagoShareData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final CardData a(@NotNull HagoShareData r49) {
        Intrinsics.checkNotNullParameter(r49, "shareData");
        int r1 = r49.getCardType();
        if (r1 != 0) goto L5;
        int r3 = r49.getSource();
        String r4 = r49.getType();
        Intrinsics.e(r4);
        String r5 = r49.getId();
        Intrinsics.e(r5);
        long r6 = r49.getFromUid();
        a r8 = a;
        String r9 = r8.c(r49);
        String r10 = r49.getSubTitle();
        Intrinsics.e(r10);
        String r11 = r8.b(r49);
        String r12 = r49.getImage();
        Intrinsics.e(r12);
        String r13 = r49.getJumpUrl();
        Intrinsics.e(r13);
        String r14 = r49.getPluginId();
        if (r14 != null) goto L48;
        String r18 = "";
    L49:
        boolean r19 = r49.isCircleIcon();
        String r20 = r49.getSmallUrl();
        Intrinsics.e(r20);
        String r0 = r49.getInvitationCode();
        if (r0 != null) goto L52;
        r0 = "";
    L52:
        CardData r2 = new SmallCardData(r3, r4, r5, r6, r9, r10, r11, r12, r13, null, 0, null, r18, r19, r20, r0, 3584, null);
    L53:
        return r2;
    L48:
        r18 = r14;
        goto L49
    L5:
        if (r1 != 1) goto L7;
        int r29 = r49.getSource();
        String r30 = r49.getType();
        Intrinsics.e(r30);
        String r31 = r49.getId();
        Intrinsics.e(r31);
        long r32 = r49.getFromUid();
        String r34 = r49.getTitle();
        Intrinsics.e(r34);
        String r35 = r49.getSubTitle();
        Intrinsics.e(r35);
        String r36 = r49.getContent();
        Intrinsics.e(r36);
        String r37 = r49.getImage();
        Intrinsics.e(r37);
        String r38 = r49.getJumpUrl();
        Intrinsics.e(r38);
        boolean r43 = r49.getShowBtn();
        String r44 = r49.getBtnText();
        Intrinsics.e(r44);
        String r7 = r49.getInvitationCode();
        if (r7 != null) goto L43;
        String r46 = "";
    L44:
        r2 = new BigCardData(r29, r30, r31, r32, r34, r35, r36, r37, r38, null, 0, null, r43, r44, null, r46, 19968, null);
        goto L53
    L43:
        r46 = r7;
        goto L44
    L7:
        if (r1 != 2) goto L9;
        int r16 = r49.getSource();
        String r17 = r49.getType();
        Intrinsics.e(r17);
        String r110 = r49.getContent();
        Intrinsics.e(r110);
        String r15 = r49.getInvitationCode();
        if (r15 != null) goto L38;
        String r25 = "";
    L39:
        r2 = new TextCardData(r16, r17, null, r110, 0, null, null, null, r25, 244, null);
        goto L53
    L38:
        r25 = r15;
        goto L39
    L9:
        if (r1 != 3) goto L11;
        int r21 = r49.getSource();
        String r22 = r49.getType();
        Intrinsics.e(r22);
        String r23 = r49.getImage();
        Intrinsics.e(r23);
        String r24 = r49.getInvitationCode();
        if (r24 != null) goto L33;
        String r111 = "";
    L34:
        r2 = new ImageCardData(r21, r22, null, r23, 0, null, null, null, r111, 244, null);
        goto L53
    L33:
        r111 = r24;
        goto L34
    L11:
        if (r1 == 4) goto L17;
        int r26 = r49.getSource();
        String r27 = r49.getType();
        Intrinsics.e(r27);
        String r28 = r49.getContent();
        Intrinsics.e(r28);
        String r33 = r49.getInvitationCode();
        if (r33 != null) goto L15;
        String r112 = "";
    L16:
        r2 = new TextCardData(r26, r27, null, r28, 0, null, null, null, r112, 244, null);
        goto L53
    L15:
        r112 = r33;
        goto L16
    L17:
        int r113 = r49.getSource();
        String r114 = r49.getType();
        Intrinsics.e(r114);
        String r210 = r49.getId();
        Intrinsics.e(r210);
        long r211 = r49.getFromUid();
        a r39 = a;
        String r212 = r39.c(r49);
        String r213 = r49.getSubTitle();
        Intrinsics.e(r213);
        String r214 = r39.b(r49);
        String r215 = r49.getImage();
        Intrinsics.e(r215);
        String r216 = r49.getJumpUrl();
        Intrinsics.e(r216);
        boolean r310 = r49.isCircleIcon();
        String r311 = r49.getSmallUrl();
        Intrinsics.e(r311);
        String r40 = r49.getExtra();
        if (r40 != null) goto L20;
        String r312 = "";
    L21:
        String r41 = r49.getReverse();
        if (r41 != null) goto L24;
        String r313 = "";
    L25:
        String r42 = r49.getInvitationCode();
        if (r42 != null) goto L28;
        String r314 = "";
    L29:
        r2 = new BbsCardData(r113, r114, r210, r211, r212, r213, r214, r215, r216, null, 0, null, null, r310, r311, r312, r313, r314, 7680, null);
        goto L53
    L28:
        r314 = r42;
        goto L29
    L24:
        r313 = r41;
        goto L25
    L20:
        r312 = r40;
        goto L21
    }

    private final String b(HagoShareData r2) {
        if (TextUtils.isEmpty(r2.getContent()) == true) goto L5;
        String r3 = r2.getContent();
        Intrinsics.e(r3);
        return r3;
    L5:
        String r4 = r2.getType();
        if (Intrinsics.c(r4, "text_channel") == false) goto L10;
        int r5 = R.string.desc_group_chat_together;
    L8:
        String r6 = x0.k(r5);
    L13:
        Intrinsics.checkNotNullExpressionValue(r6, "{\n            when (shar…}\n            }\n        }");
        return r6;
    L10:
        if (Intrinsics.c(r4, "voice_channel") == false) goto L12;
        r5 = R.string.desc_voice_chat_together;
        goto L8
    L12:
        r6 = "";
        goto L13
    }

    private final String c(HagoShareData r3) {
        if (TextUtils.isEmpty(r3.getTitle()) == true) goto L5;
        String r4 = r3.getTitle();
        Intrinsics.e(r4);
        return r4;
    L5:
        String r5 = r3.getType();
        if (r5 == null) goto L27;
        int r0 = r5.hashCode();
        if (r0 == (-1655966961)) goto L23;
        if (r0 == (-1530663951)) goto L19;
        if (r0 != 138064630) goto L27;
        if (r5.equals("voice_channel") == false) goto L27;
        int r6 = R.string.title_share_invite_to_voice_channle;
    L26:
        String r7 = x0.k(r6);
    L28:
        Intrinsics.checkNotNullExpressionValue(r7, "{\n            when (shar…}\n            }\n        }");
        return r7;
    L19:
        if (r5.equals("text_channel") == false) goto L27;
        r6 = R.string.title_share_invite_to_text_channle;
        goto L26
    L23:
        if (r5.equals("activity") == false) goto L27;
        r6 = R.string.title_share_link;
    L27:
        r7 = "";
        goto L28
    }
}
