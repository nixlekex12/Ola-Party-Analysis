package com.yy.appbase.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.yy.base.imageloader.p;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x1;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class m {

    @NotNull
    public static final m a = null;

    public interface a {
        void a(@Nullable Drawable r1);

        void onLoadFailed(@NotNull Exception r1);
    }

    static {
        a = new m();
    }

    private m() {
    }

    public static /* synthetic */ void a(Function0 r0) {
        e(r0);
    }

    public static /* synthetic */ void b(Function0 r0) {
        d(r0);
    }

    private static final void d(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void e(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public final void c(boolean r2, @NotNull final Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "unit");
        if (r2 == false) goto L9;
        if (u.O() == true) goto L11;
        u.W(new k(r3));
        return;
    L11:
        r3.invoke();
        return;
    L9:
        if (u.O() == false) goto L11;
        u.q(new l(r3));
    }

    @Nullable
    public final Drawable f(@Nullable Context r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "path");
        Bitmap r3 = x1.d(r9);
        Resources r10 = null;
        if (r3 == null) goto L5;
        byte[] r4 = r3.getNinePatchChunk();
    L6:
        if (r3 != null) goto L8;
        return null;
    L8:
        if (NinePatch.isNinePatchChunk(r4) == false) goto L15;
        if (r8 == null) goto L12;
        Resources r2 = r8.getResources();
    L13:
        p r11 = p.b(r4);
        Intrinsics.e(r11);
        Drawable r0 = new NinePatchDrawable(r2, r3, r4, r11.b, null);
    L19:
        return r0;
    L12:
        r2 = null;
        goto L13
    L15:
        if (r8 == null) goto L17;
        r10 = r8.getResources();
    L17:
        r0 = new BitmapDrawable(r10, r3);
        goto L19
    L5:
        r4 = null;
        goto L6
    }
}
