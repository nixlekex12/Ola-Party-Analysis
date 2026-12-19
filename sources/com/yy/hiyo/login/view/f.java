package com.yy.hiyo.login.view;

import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.hiyo.login.bean.LoginSmallIconInfo;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            a = r0;
            r0[LoginTypeData.FACEBOOK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L28:
            a[LoginTypeData.GOOGLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L34:
            a[LoginTypeData.LINE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L46:
            a[LoginTypeData.VK.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L30:
            a[LoginTypeData.ZALO.ordinal()] = 5;     // Catch: NoSuchFieldError -> L19
        L36:
            a[LoginTypeData.PHONE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L20
        L40:
            a[LoginTypeData.WHATSAPP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L21
        L42:
            a[LoginTypeData.SNAPCHAT.ordinal()] = 8;     // Catch: NoSuchFieldError -> L22
        L26:
            a[LoginTypeData.GUEST.ordinal()] = 9;     // Catch: NoSuchFieldError -> L23
        L32:
            a[LoginTypeData.HUAWEI.ordinal()] = 10;     // Catch: NoSuchFieldError -> L24
        L38:
            a[LoginTypeData.TIKTOK.ordinal()] = 11;     // Catch: NoSuchFieldError -> L25
            return;
        }
    }

    public static com.yy.hiyo.login.bean.d a(LoginTypeData r2) {
        com.yy.hiyo.login.bean.d r0 = new com.yy.hiyo.login.bean.d(r2);
        switch(a.a[r2.ordinal()]) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            case 9: goto L7;
            case 10: goto L6;
            case 11: goto L5;
            default: goto L18;
        };
    L5:
        r0.c = R.string.login_tiktok;
        r0.a = R.drawable.login_tiktok_bg;
        r0.d = R.drawable.login_tiktok;
        r0.e = R.color.white;
        goto L18
    L6:
        r0.c = R.string.login_huawei;
        r0.a = R.drawable.login_huawei_bg;
        int r3 = R.drawable.login_huawei;
    L17:
        r0.d = r3;
        goto L18
    L7:
        r0.c = R.string.login_fail_take_a_tour;
        r0.a = R.drawable.login_guest_bg;
        r3 = R.drawable.login_guest;
        goto L17
    L8:
        r0.c = R.string.snapchat;
        r0.a = R.drawable.login_snapchat_bg;
        int r4 = R.drawable.login_snapchat;
    L15:
        r0.d = r4;
        r0.e = R.color.login_big_btn_text_color_gl;
        goto L18
    L9:
        r0.c = R.string.login_whatsapp_btn;
        r0.a = R.drawable.login_whatsapp_bg;
        r3 = R.drawable.login_whatsapp;
        goto L17
    L10:
        r0.c = R.string.phone_number;
        r0.a = R.drawable.login_phone_bg;
        r3 = R.drawable.login_phone;
        goto L17
    L11:
        r0.c = R.string.share_platform_zalo;
        r0.a = R.drawable.login_zalo_bg;
        r3 = R.drawable.login_zalo;
        goto L17
    L12:
        r0.c = R.string.share_platform_vk;
        r0.a = R.drawable.login_vk_bg;
        r3 = R.drawable.login_vk;
        goto L17
    L13:
        r0.c = R.string.share_platform_line;
        r0.a = R.drawable.login_line_bg;
        r3 = R.drawable.login_line;
        goto L17
    L14:
        r0.c = R.string.login_google_btn;
        r0.a = R.drawable.login_google_bg;
        r4 = R.drawable.login_google;
        goto L15
    L16:
        r0.c = R.string.fb;
        r0.a = R.drawable.login_facebook_bg;
        r3 = R.drawable.login_facebook;
    L18:
        return r0;
    }

    public static LoginSmallIconInfo b(LoginTypeData r2) {
        LoginSmallIconInfo r0 = new LoginSmallIconInfo(r2);
        switch(a.a[r2.ordinal()]) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            case 9: goto L7;
            case 10: goto L6;
            case 11: goto L5;
            default: goto L17;
        };
    L5:
        int r3 = R.drawable.login_tiktok;
    L16:
        r0.a = r3;
        goto L17
    L6:
        r3 = R.drawable.login_huawei;
        goto L16
    L7:
        r3 = R.drawable.login_guest;
        goto L16
    L8:
        r3 = R.drawable.login_snapchat;
        goto L16
    L9:
        r3 = R.drawable.login_whatsapp;
        goto L16
    L10:
        r3 = R.drawable.login_phone;
        goto L16
    L11:
        r3 = R.drawable.login_zalo;
        goto L16
    L12:
        r3 = R.drawable.login_vk;
        goto L16
    L13:
        r3 = R.drawable.login_line;
        goto L16
    L14:
        r3 = R.drawable.login_google;
        goto L16
    L15:
        r3 = R.drawable.login_facebook;
    L17:
        return r0;
    }
}
