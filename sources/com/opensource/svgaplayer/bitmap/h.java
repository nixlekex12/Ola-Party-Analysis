package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    public static final h a = null;

    @Nullable
    private static d b;

    static {
        a = new h();
    }

    private h() {
    }

    @JvmStatic
    @Nullable
    public static final Bitmap a(int r1, int r2, @NotNull Bitmap.Config r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        d r0 = b;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        return r0.b(r1, r2, r3);
    L7:
        return Bitmap.createBitmap(r1, r2, r3);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap b(@Nullable byte[] r1, int r2, int r3, @Nullable BitmapFactory.Options r4) {
        d r0 = b;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        return r0.c(r1, r2, r3, r4);
    L7:
        return BitmapFactory.decodeByteArray(r1, r2, r3, r4);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap c(@Nullable byte[] r3, @Nullable BitmapFactory.Options r4) {
        d r0 = b;
        if (r0 == null) goto L7;
        if (r3 == null) goto L7;
        Intrinsics.e(r0);
        return r0.c(r3, 0, r3.length, r4);
    L7:
        if (r3 != null) goto L11;
        return null;
    L11:
        return BitmapFactory.decodeByteArray(r3, 0, r3.length, r4);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap d(@Nullable String r1, @Nullable BitmapFactory.Options r2) {
        d r0 = b;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        return r0.a(r1, r2);
    L7:
        return BitmapFactory.decodeFile(r1, r2);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap e(@Nullable InputStream r1, @Nullable BitmapFactory.Options r2) {
        d r0 = b;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        return r0.d(r1, r2);
    L7:
        return BitmapFactory.decodeStream(r1, null, r2);
    }

    public static /* synthetic */ Bitmap f(InputStream r0, BitmapFactory.Options r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L6;
        r1 = null;
    L6:
        return e(r0, r1);
    }
}
