package com.yy.hiyo.share.base;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.utils.p1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public class ShareChannelIdDef {

    @Retention(RetentionPolicy.SOURCE)
    public @interface IntChannelId {
    }

    public static int a(String r1) {
        if (p1.n("fb", r1) == false) goto L5;
        return 5;
    L5:
        if (p1.n("facebook", r1) == false) goto L8;
        return 5;
    L8:
        if (p1.n("ins", r1) == false) goto L10;
        return 3;
    L10:
        if (p1.n("instagram", r1) == false) goto L13;
        return 3;
    L13:
        if (p1.n("whatsapp", r1) == false) goto L17;
        return 2;
    L17:
        if (p1.n("line", r1) == false) goto L21;
        return 1;
    L21:
        if (p1.n("messenger", r1) == false) goto L25;
        return 6;
    L25:
        if (p1.n("vk", r1) == false) goto L29;
        return 9;
    L29:
        if (p1.n("zalo", r1) == false) goto L33;
        return 11;
    L33:
        if (p1.n("snapchat", r1) == false) goto L37;
        return 7;
    L37:
        if (p1.n("copylink", r1) == false) goto L41;
        return 10;
    L41:
        if (p1.n("native", r1) == false) goto L45;
        return 13;
    L45:
        if (p1.n("native_friend", r1) == false) goto L49;
        return 18;
    L49:
        if (p1.n("native_nearby", r1) == false) goto L53;
        return 19;
    L53:
        if (p1.n("others", r1) == false) goto L57;
        return 0;
    L57:
        if (p1.n("bbs", r1) == false) goto L61;
        return 14;
    L61:
        if (p1.n("save", r1) == false) goto L65;
        return 15;
    L65:
        if (p1.n("post_room", r1) == false) goto L68;
        return 17;
    L68:
        return -1;
    }

    public static int b(int r1) {
        if (r1 != R.id.share_platform_facebook) goto L7;
        return 5;
    L7:
        if (r1 != R.id.share_platform_whatsapp) goto L11;
        return 2;
    L11:
        if (r1 != R.id.share_platform_messenger) goto L15;
        return 6;
    L15:
        if (r1 != R.id.share_platform_line) goto L19;
        return 1;
    L19:
        if (r1 != R.id.share_platform_instagram) goto L23;
        return 3;
    L23:
        if (r1 != R.id.share_platform_vk) goto L27;
        return 9;
    L27:
        if (r1 != R.id.share_copy_link) goto L31;
        return 10;
    L31:
        if (r1 != R.id.share_system) goto L33;
        return 0;
    L33:
        if (r1 != R.id.share_others) goto L36;
        return 0;
    L36:
        if (r1 != R.id.share_platform_zalo) goto L40;
        return 11;
    L40:
        if (r1 != R.id.share_platform_snapchat) goto L44;
        return 7;
    L44:
        if (r1 != R.id.share_native) goto L48;
        return 13;
    L48:
        if (r1 != R.id.share_native_friend) goto L52;
        return 18;
    L52:
        if (r1 != R.id.share_native_nearby) goto L56;
        return 19;
    L56:
        if (r1 != R.id.share_room_to_bbs) goto L59;
        return 17;
    L59:
        return -1;
    }

    @Nullable
    public static String c(int r0) {
        switch(r0) {
            case 0: goto L19;
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L3;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L3;
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L10;
            case 12: goto L3;
            case 13: goto L9;
            case 14: goto L8;
            case 15: goto L7;
            case 16: goto L3;
            case 17: goto L6;
            case 18: goto L5;
            case 19: goto L4;
            default: goto L3;
        };
    L3:
        return null;
    L4:
        return "native_nearby";
    L5:
        return "native_friend";
    L6:
        return "post_room";
    L7:
        return "save";
    L8:
        return "bbs";
    L9:
        return "native";
    L10:
        return "zalo";
    L11:
        return "copylink";
    L12:
        return "vk";
    L13:
        return "snapchat";
    L14:
        return "messenger";
    L15:
        return "facebook";
    L16:
        return "instagram";
    L17:
        return "whatsapp";
    L18:
        return "line";
    L19:
        return "others";
    }
}
