package com.yy.hiyo.camera.album.subscaleview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements c {
    public f() {
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.c
    @NotNull
    public Bitmap a(@NotNull Context r7, @NotNull Uri r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "uri");
        String r0 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "uri.toString()");
        BitmapFactory.Options r1 = new BitmapFactory.Options();
        r1.inPreferredConfig = Bitmap.Config.RGB_565;
        InputStream r5 = null;
        if (h.P(r0, "file:///android_asset/", false, 2, null) == false) goto L23;
        String r9 = r0.substring(22);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
        Bitmap r10 = com.yy.base.memoryrecycle.b.o(r7.getAssets().open(r9), null, r1);
    L12:
        if (r10 == null) goto L15;
        return r10;
    L15:
        throw new RuntimeException("Skia image region decoder returned null bitmap - image format may not be supported");
    L23:
        InputStream r11 = r7.getContentResolver().openInputStream(r8);     // Catch: Throwable -> L18
        Bitmap r12 = com.yy.base.memoryrecycle.b.o(r11, null, r1);     // Catch: Throwable -> L16
        if (r11 != null) goto L29;
    L11:
        r10 = r12;
        goto L12
    L29:
        r11.close();     // Catch: Exception -> L10
    L16:
        th = th;
        r5 = r11;
    L19:
        if (r5 != null) goto L25;
    L21:
        throw th;
    L25:
        r5.close();     // Catch: Exception -> L22
    L18:
        th = th;
        goto L19
    }
}
