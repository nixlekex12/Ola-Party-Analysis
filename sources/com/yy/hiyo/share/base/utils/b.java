package com.yy.hiyo.share.base.utils;

import com.live.party.R;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final int a(int r2) {
        switch(r2) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L16;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L16;
            case 8: goto L16;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L16;
            case 13: goto L5;
            case 14: goto L16;
            case 15: goto L16;
            default: goto L16;
        };
    L5:
        return R.drawable.icon_public_msg_avatar;
    L6:
        return R.drawable.ico_share_zalo;
    L7:
        return R.drawable.ico_share_copy_link;
    L8:
        return R.drawable.ico_share_vk;
    L9:
        return R.drawable.ico_share_messenger;
    L10:
        return R.drawable.ico_share_facebook;
    L11:
        return R.drawable.ico_share_ins;
    L12:
        return R.drawable.ico_share_whatsapp;
    L13:
        return R.drawable.ico_share_line;
    L14:
        return R.drawable.icon_share_platform_more;
    L16:
        return R.drawable.icon_share_platform_save;
    }

    public final int b(int r2) {
        switch(r2) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L15;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L15;
            case 13: goto L15;
            case 14: goto L15;
            case 15: goto L5;
            default: goto L15;
        };
    L5:
        return R.string.save_as;
    L6:
        return R.string.share_platform_zalo;
    L7:
        return R.string.title_share_copy_link;
    L8:
        return R.string.share_platform_vk;
    L9:
        return R.string.share_platform_messenger;
    L10:
        return R.string.share_platform_facebook;
    L11:
        return R.string.share_platform_instagram;
    L12:
        return R.string.share_platform_whatsapp;
    L13:
        return R.string.share_platform_line;
    L15:
        return R.string.hago;
    }
}
