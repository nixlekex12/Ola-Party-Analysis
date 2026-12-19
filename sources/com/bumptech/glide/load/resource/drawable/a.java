package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.g;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.k;
import com.hiyo.hgimage.glide.l;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static volatile boolean a = true;

    static {
    }

    public static Drawable a(Context r0, @DrawableRes int r1, @Nullable Resources.Theme r2) {
        return c(r0, r0, r1, r2);
    }

    public static Drawable b(Context r1, Context r2, @DrawableRes int r3) {
        return c(r1, r2, r3, null);
    }

    private static Drawable c(Context r1, Context r2, @DrawableRes int r3, @Nullable Resources.Theme r4) {
    L7:
        e = move-exception;
        if (r1.getPackageName().equals(r2.getPackageName()) == false) goto L11;
        throw e;
    L11:
        return ContextCompat.getDrawable(r2, r3);
    L13:
        a = false;
        goto L14
    L3:
        if (a == false) goto L14;
        return e(r2, r3, r4);
    L14:
        if (r4 != null) goto L18;
        r4 = r2.getTheme();
    L18:
        return d(r2, r3, r4);
    }

    private static Drawable d(Context r2, @DrawableRes int r3, @Nullable Resources.Theme r4) {
        Resources r0 = r2.getResources();
        k r1 = RuntimeContextKt.c();
        if (r1 == null) goto L9;
        l r5 = r1.b();
        if (r5 == null) goto L9;
        return r5.a(r2, r3, r4);
    L9:
        return g.e(r0, r3, r4);
    }

    private static Drawable e(Context r1, @DrawableRes int r2, @Nullable Resources.Theme r3) {
        if (r3 == null) goto L5;
        r1 = new androidx.appcompat.view.d(r1, r3);
    L5:
        return androidx.appcompat.content.res.a.b(r1, r2);
    }
}
