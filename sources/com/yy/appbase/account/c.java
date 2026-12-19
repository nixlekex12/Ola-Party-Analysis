package com.yy.appbase.account;

import com.live.party.R;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static String a(int r0) {
        switch(r0) {
            case 1: goto L25;
            case 2: goto L23;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L3;
            case 7: goto L15;
            case 8: goto L13;
            case 9: goto L11;
            case 10: goto L9;
            case 11: goto L3;
            case 12: goto L7;
            case 13: goto L5;
            default: goto L3;
        };
    L3:
        return "";
    L5:
        return "tiktok";
    L7:
        return "huawei";
    L9:
        return "guest";
    L11:
        return "snapchat";
    L13:
        return "wa";
    L15:
        return "zalo";
    L17:
        return "vk";
    L19:
        return "line";
    L21:
        return "google";
    L23:
        return "phone";
    L25:
        return "facebook";
    }

    public static String b(int r0) {
        switch(r0) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L3;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L3;
            case 12: goto L8;
            case 13: goto L5;
            default: goto L3;
        };
    L3:
        return "";
    L5:
        int r1 = R.string.login_tiktok;
    L7:
        return x0.k(r1);
    L8:
        r1 = R.string.login_huawei;
        goto L7
    L9:
        r1 = R.string.title_guest;
        goto L7
    L10:
        r1 = R.string.snapchat;
        goto L7
    L11:
        r1 = R.string.share_platform_whatsapp;
        goto L7
    L12:
        r1 = R.string.share_platform_zalo;
        goto L7
    L13:
        r1 = R.string.share_platform_vk;
        goto L7
    L14:
        r1 = R.string.share_platform_line;
        goto L7
    L15:
        r1 = R.string.login_google_btn;
        goto L7
    L16:
        r1 = R.string.phone_number;
        goto L7
    L17:
        r1 = R.string.fb;
        goto L7
    }
}
