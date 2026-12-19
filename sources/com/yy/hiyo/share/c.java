package com.yy.hiyo.share;

import com.live.party.R;

/* JADX INFO: loaded from: classes9.dex */
public class c extends com.yy.hiyo.share.base.a {
    private c(int r1) {
        this.a = r1;
    }

    public static c f(int r1) {
        c r0 = new c(r1);
        switch(r1) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L17;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L17;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L5;
            default: goto L17;
        };
    L5:
        int r2 = R.string.short_tips_share_platform_xender;
    L16:
        r0.b = r2;
        goto L17
    L6:
        r2 = R.string.share_platform_zalo;
        goto L16
    L7:
        r2 = R.string.title_share_copy_link;
        goto L16
    L8:
        r2 = R.string.share_platform_vk;
        goto L16
    L9:
        r2 = R.string.share_platform_snapchat;
        goto L16
    L10:
        r2 = R.string.share_platform_messenger;
        goto L16
    L11:
        r2 = R.string.share_platform_facebook;
        goto L16
    L12:
        r2 = R.string.share_platform_instagram;
        goto L16
    L13:
        r2 = R.string.share_platform_whatsapp;
        goto L16
    L14:
        r2 = R.string.share_platform_line;
        goto L16
    L15:
        r2 = R.string.title_share_others;
    L17:
        return r0;
    }
}
