package com.yy.base.ani;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Build;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    @Nullable
    public static String a(Animator r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if ((r2 instanceof AnimatorSet) == false) goto L11;
        if (Build.VERSION.SDK_INT >= 24) goto L11;
        return r2.getClass().getName() + "@" + Integer.toHexString(r2.hashCode());
    L11:
        return r2.toString();
    }

    public static void b(Animator r1, Object r2, String r3) {
        if ((r2 instanceof com.yy.base.memoryrecycle.views.g) == false) goto L6;
        b.b(r1, (com.yy.base.memoryrecycle.views.g) r2, r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Animator r1, View r2, String r3) {
        if ((r2 instanceof com.yy.base.memoryrecycle.views.g) == false) goto L6;
        b.b(r1, (com.yy.base.memoryrecycle.views.g) r2, r3);
        return;
    }
}
