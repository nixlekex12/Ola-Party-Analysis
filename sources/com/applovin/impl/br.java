package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class br {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final View c;

    public br(View r1, com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r2.L();
        this.c = r1;
    }

    public long a(ie r10) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("ViewabilityTracker", "Checking visibility...");
    L5:
        long r2 = 0;
        Point r0 = x3.b(this.c.getContext());
        if (this.c.isShown() == true) goto L12;
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.b.b("ViewabilityTracker", "View is hidden");
    L10:
        r2 = 2;
    L12:
        if (this.c.getAlpha() < r10.c0()) goto L14;
    L17:
        Animation r4 = this.c.getAnimation();
        if (r4 == null) goto L28;
        if (r4.hasStarted() == false) goto L28;
        if (r4.hasEnded() == true) goto L28;
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.b.b("ViewabilityTracker", "View is animating");
    L26:
        r2 = r2 | 8;
    L28:
        if (this.c.getParent() == null) goto L30;
    L33:
        int r5 = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getWidth());
        if (r5 < Math.min(r10.i0(), r0.x)) goto L36;
    L39:
        int r6 = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getHeight());
        if (r6 < r10.e0()) goto L42;
    L45:
        Rect r11 = new Rect(0, 0, r0.x, r0.y);
        int[] r1 = {-1, -1};
        this.c.getLocationOnScreen(r1);
        int r7 = r1[0];
        Rect r8 = new Rect(r7, r1[1], this.c.getWidth() + r7, r1[1] + this.c.getHeight());
        if (Rect.intersects(r11, r8) == false) goto L48;
    L51:
        Activity r12 = this.a.e().b();
        if (r12 == null) goto L60;
        if (ar.a(this.c, r12) == true) goto L60;
        if (com.applovin.impl.sdk.t.a() == false) goto L58;
        this.b.b("ViewabilityTracker", "View is not in top activity's view hierarchy");
    L58:
        r2 = r2 | 256;
    L60:
        if (com.applovin.impl.sdk.t.a() == false) goto L62;
        this.b.a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(r2));
    L62:
        return r2;
    L48:
        if (com.applovin.impl.sdk.t.a() == false) goto L50;
        this.b.b("ViewabilityTracker", "Rect (" + r8 + ") outside of screen's bounds (" + r11 + ")");
    L50:
        r2 = r2 | 128;
        goto L51
    L42:
        if (com.applovin.impl.sdk.t.a() == false) goto L44;
        this.b.b("ViewabilityTracker", "View has height (" + r6 + ") below threshold");
    L44:
        r2 = r2 | 64;
        goto L45
    L36:
        if (com.applovin.impl.sdk.t.a() == false) goto L38;
        this.b.b("ViewabilityTracker", "View has width (" + r5 + ") below threshold");
    L38:
        r2 = r2 | 32;
        goto L39
    L30:
        if (com.applovin.impl.sdk.t.a() == false) goto L32;
        this.b.b("ViewabilityTracker", "No parent view found");
    L32:
        r2 = r2 | 16;
        goto L33
    L14:
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.b.b("ViewabilityTracker", "View is transparent");
    L16:
        r2 = r2 | 4;
        goto L17
    }
}
