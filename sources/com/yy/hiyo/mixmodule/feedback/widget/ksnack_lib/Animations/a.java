package com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.Animations;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static long a = 300;
    private static Animation b;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.Animations.a$a, reason: collision with other inner class name */
    public static class C2101a {
        public static Animation a() {
            a.b(new AlphaAnimation(0.0f, 1.0f));
            a.a().setDuration(a.c());
            a.a().setInterpolator(new AccelerateInterpolator());
            return a.a();
        }
    }

    public static class b {
        public static Animation a() {
            a.b(new AlphaAnimation(1.0f, 0.0f));
            a.a().setDuration(a.c());
            a.a().setInterpolator(new AccelerateInterpolator());
            return a.a();
        }
    }

    static {
    }

    static /* synthetic */ Animation a() {
        return b;
    }

    static /* synthetic */ Animation b(Animation r0) {
        b = r0;
        return r0;
    }

    static /* synthetic */ long c() {
        return a;
    }
}
