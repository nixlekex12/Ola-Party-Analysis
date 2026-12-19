package com.yy.hiyo.channel.base;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.yy.base.utils.x1;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 {

    @NotNull
    public static final d0 a = null;

    @NotNull
    private static final y b = null;

    static {
        a = new d0();
        y r0 = new y();
        b = r0;
        r0.c();
    }

    private d0() {
    }

    public static /* synthetic */ void a(File r0, com.yy.base.callback.a r1, Resources r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(com.yy.base.callback.a r0, Resources r1, Bitmap r2) {
        e(r0, r1, r2);
    }

    private static final void d(File r3, final com.yy.base.callback.a r4, final Resources r5) {
        final Bitmap r0 = x1.d(r3.getAbsolutePath());
        y r1 = b;
        String r6 = r3.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r6, "file.absolutePath");
        Intrinsics.checkNotNullExpressionValue(r0, "tempBitmap");
        r1.a(r6, r0);
        com.yy.base.taskexecutor.u.W(new c0(r4, r5, r0));
    }

    private static final void e(com.yy.base.callback.a r1, Resources r2, Bitmap r3) {
        if (r1 == null) goto L5;
        r1.onResponse(a.f(r2, r3));
        return;
    }

    private final Drawable f(Resources r8, Bitmap r9) {
        if (r9 == null) goto L4;
        byte[] r0 = r9.getNinePatchChunk();
    L5:
        byte[] r4 = r0;
        if (NinePatch.isNinePatchChunk(r4) == false) goto L9;
        return new NinePatchDrawable(r8, r9, r4, a0.b(r4).a, null);
    L9:
        return new BitmapDrawable(r8, r9);
    L4:
        r0 = null;
        goto L5
    }

    public final void c(@Nullable final File r4, @Nullable final Resources r5, @Nullable final com.yy.base.callback.a<Drawable> r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.exists() == false) goto L12;
        y r0 = b;
        String r1 = r4.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r1, "file.absolutePath");
        Bitmap r2 = r0.b(r1);
        if (r2 != null) goto L8;
        com.yy.base.taskexecutor.u.q(new b0(r4, r6, r5));
        return;
    L8:
        if (r6 == null) goto L14;
        r6.onResponse(f(r5, r2));
        return;
    L14:
        return;
    }
}
