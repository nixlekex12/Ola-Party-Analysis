package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class vg {
    private final Activity a;
    private final int b;
    private final int c;
    private final boolean d;
    private final boolean e;

    public vg(Activity r3) {
        this.a = r3;
        int r0 = zp.c(r3);
        this.c = r0;
        boolean r1 = AppLovinSdkUtils.isTablet(r3);
        this.d = r1;
        this.b = a(r0, r1);
        if (r1 == true) goto L5;
    L7:
        boolean r4 = false;
    L8:
        this.e = r4;
        return;
    L5:
        if (2 != a(r3)) goto L7;
        r4 = true;
        goto L8
    }

    private int a(int r7, boolean r8) {
        if (r8 == true) goto L5;
    L14:
        if (r7 != 0) goto L16;
        return 1;
    L16:
        if (r7 != 1) goto L18;
        return 0;
    L18:
        if (r7 != 2) goto L20;
        return 9;
    L20:
        if (r7 != 3) goto L24;
        return 8;
    L24:
        return -1;
    L5:
        if (this.e == false) goto L14;
        if (r7 != 0) goto L8;
        return 0;
    L8:
        if (r7 != 1) goto L10;
        return 9;
    L10:
        if (r7 != 2) goto L12;
        return 8;
    L12:
        if (r7 != 3) goto L22;
        return 1;
    L22:
        return -1;
    }

    private static int a(Context r4) {
        Configuration r0 = r4.getResources().getConfiguration();
        int r5 = ((WindowManager) r4.getSystemService("window")).getDefaultDisplay().getRotation();
        if (r5 == 0) goto L6;
        if (r5 == 2) goto L6;
    L8:
        if (r5 == 1) goto L12;
        if (r5 == 3) goto L12;
    L14:
        return 1;
    L12:
        if (r0.orientation != 1) goto L14;
    L15:
        return 2;
    L6:
        if (r0.orientation == 2) goto L15;
        goto L15
    }

    private void a(int r2) {
        this.a.setRequestedOrientation(r2);     // Catch: Throwable -> L4
        return;
    }

    private void a(com.applovin.impl.sdk.ad.b.c r6) {
        int r3 = 1;
        if (r6 != com.applovin.impl.sdk.ad.b.c.b) goto L22;
        int r0 = 9;
        if (this.d == true) goto L7;
    L14:
        int r7 = this.c;
        if (r7 == 0) goto L18;
        if (r7 == 2) goto L18;
    L17:
        a(r3);
        return;
    L18:
        if (r7 == 0) goto L17;
        r3 = 9;
        goto L17
    L7:
        if (this.e == false) goto L14;
        int r8 = this.c;
        if (r8 == 1) goto L12;
        if (r8 != 3) goto L17;
    L12:
        if (r8 != 1) goto L17;
    L13:
        a(r0);
        return;
    L22:
        if (r6 != com.applovin.impl.sdk.ad.b.c.c) goto L42;
        r0 = 8;
        if (this.d == true) goto L26;
    L34:
        int r9 = this.c;
        if (r9 == 1) goto L38;
        if (r9 == 3) goto L38;
    L37:
        a(0);
        return;
    L38:
        if (r9 != 1) goto L13;
    L33:
        r0 = 0;
        goto L13
    L26:
        if (this.e == false) goto L34;
        int r10 = this.c;
        if (r10 == 0) goto L31;
        if (r10 != 2) goto L37;
    L31:
        if (r10 != 2) goto L33;
    }

    public void a(com.applovin.impl.sdk.ad.b r3) {
        if (r3.C0() == false) goto L7;
        int r0 = this.b;
        if (r0 == (-1)) goto L7;
        a(r0);
        return;
    L7:
        a(r3.d0());
    }
}
