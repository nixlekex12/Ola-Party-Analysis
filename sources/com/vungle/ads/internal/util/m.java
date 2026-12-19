package com.vungle.ads.internal.util;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class m {

    @NotNull
    public static final m INSTANCE = null;

    static {
        INSTANCE = new m();
    }

    private m() {
    }

    @NotNull
    public final String convertForSending(@NotNull String r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "stringToConvert");
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(r4.length());
        GZIPOutputStream r1 = new GZIPOutputStream(r0);     // Catch: Throwable -> L14
        byte[] r5 = r4.getBytes(kotlin.text.b.b);     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L9
        r1.write(r5);     // Catch: Throwable -> L9
        r1.close();     // Catch: Throwable -> L9
        String r6 = Base64.encodeToString(r0.toByteArray(), 2);     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r6, "encodeToString(compressed, Base64.NO_WRAP)");     // Catch: Throwable -> L9
    L6:
        kotlin.io.b.a(r1, null);     // Catch: Throwable -> L14
        kotlin.io.b.a(r0, null);
        return r6;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        kotlin.io.b.a(r1, th);     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    }
}
