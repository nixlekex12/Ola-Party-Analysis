package com.handmark.pulltorefresh.library.internal;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    @TargetApi(16)
    static class a {
        public static void a(View r0, Runnable r1) {
            r0.postOnAnimation(r1);
        }

        public static void b(View r0, Drawable r1) {
            r0.setBackground(r1);
        }
    }

    public static void a(View r0, Runnable r1) {
        a.a(r0, r1);
    }

    public static void b(View r0, Drawable r1) {
        a.b(r0, r1);
    }
}
