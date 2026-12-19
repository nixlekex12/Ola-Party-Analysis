package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public abstract class ar {

    class a implements Animation.AnimationListener {
        final /* synthetic */ View a;
        final /* synthetic */ Runnable b;

        a(View r1, Runnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r1) {
            Runnable r2 = this.b;
            if (r2 == null) goto L6;
            r2.run();
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            this.a.setVisibility(0);
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ View a;
        final /* synthetic */ Runnable b;

        b(View r1, Runnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.setVisibility(4);
            Runnable r3 = this.b;
            if (r3 == null) goto L6;
            r3.run();
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            this.a.setVisibility(0);
        }
    }

    public static Activity a(View r4, com.applovin.impl.sdk.k r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= 1000) goto L21;
        Context r2 = r4.getContext();     // Catch: Throwable -> L17
        if ((r2 instanceof Activity) == true) goto L10;
        Object r6 = r4.getParent();     // Catch: Throwable -> L17
        if ((r6 instanceof View) == false) goto L16;
        r4 = (View) r6;     // Catch: Throwable -> L17
        r1 = r1 + 1;
        goto L7
    L16:
        return null;
    L10:
        return (Activity) r2;
    L17:
        th = move-exception;
        r5.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L21;
        r5.L().a("ViewUtils", "Encountered error while retrieving activity from view", th);
    L21:
        return null;
    }

    public static String a(int r1) {
        if (r1 != 0) goto L6;
        return "VISIBLE";
    L6:
        if (r1 != 4) goto L10;
        return "INVISIBLE";
    L10:
        if (r1 != 8) goto L14;
        return "GONE";
    L14:
        return String.valueOf(r1);
    }

    public static String a(View r2) {
        return r2.getClass().getName() + '@' + Integer.toHexString(r2.hashCode());
    }

    public static void a(View r1, long r2) {
        a(r1, r2, null);
    }

    public static void a(View r3, long r4, Runnable r6) {
        r3.setVisibility(4);
        r3.bringToFront();
        AlphaAnimation r0 = new AlphaAnimation(0.0f, 1.0f);
        r0.setDuration(r4);
        r0.setAnimationListener(new a(r3, r6));
        r3.startAnimation(r0);
    }

    public static boolean a(int r0, int r1) {
        if (b(r0) == b(r1)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean a(View r2, Activity r3) {
        if (r3 == null) goto L14;
        if (r2 == null) goto L14;
        Window r1 = r3.getWindow();
        if (r1 == null) goto L11;
        View r4 = r1.getDecorView();
    L10:
        return a(r2, r4);
    L11:
        View r5 = r3.findViewById(R.id.content);
        if (r5 == null) goto L14;
        r4 = r5.getRootView();
    L14:
        return false;
    }

    private static boolean a(View r4, View r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ViewGroup) == false) goto L14;
        ViewGroup r6 = (ViewGroup) r5;
        int r1 = 0;
    L9:
        if (r1 >= r6.getChildCount()) goto L14;
        if (a(r4, r6.getChildAt(r1)) == true) goto L12;
        r1 = r1 + 1;
        goto L9
    L12:
        return true;
    L14:
        return false;
    }

    public static int[] a(int r5, int r6, int r7) {
        if (r5 != 0) goto L7;
        return new int[]{r6, r7};
    L7:
        if ((r5 & 119) != 119) goto L11;
        return new int[]{13};
    L11:
        if ((r5 & 112) != 112) goto L14;
    L21:
        r6 = 15;
    L23:
        if ((r5 & 7) != 7) goto L26;
    L43:
        r7 = 14;
    L45:
        return new int[]{r7, r6};
    L26:
        if (x3.d() == false) goto L31;
        if ((r5 & 8388611) != 8388611) goto L31;
        r7 = 20;
    L31:
        if ((r5 & 3) != 3) goto L34;
        r7 = 9;
        goto L45
    L34:
        if (x3.d() == false) goto L39;
        if ((r5 & 8388613) != 8388613) goto L39;
        r7 = 21;
    L39:
        if ((r5 & 5) != 5) goto L42;
        r7 = 11;
        goto L45
    L42:
        if ((r5 & 1) != 1) goto L45;
    L14:
        if ((r5 & 48) != 48) goto L17;
        r6 = 10;
        goto L23
    L17:
        if ((r5 & 80) != 80) goto L20;
        r6 = 12;
        goto L23
    L20:
        if ((r5 & 16) != 16) goto L23;
        goto L21
    }

    public static View b(View r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        View r2 = r1.getRootView();
        if (r2 != null) goto L8;
        return null;
    L8:
        View r0 = r2.findViewById(R.id.content);
        if (r0 != null) goto L11;
        return r2;
    L11:
        return r0;
    }

    public static void b(View r3, long r4, Runnable r6) {
        AlphaAnimation r0 = new AlphaAnimation(1.0f, 0.0f);
        r0.setDuration(r4);
        r0.setAnimationListener(new b(r3, r6));
        r3.startAnimation(r0);
    }

    public static boolean b(int r0) {
        if (r0 != 0) goto L4;
        return true;
    L4:
        return false;
    }

    public static void c(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ViewParent r0 = r2.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r0).removeView(r2);
        return;
    }
}
