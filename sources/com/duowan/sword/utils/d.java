package com.duowan.sword.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @NotNull
    public final String a(@Nullable InputStream r6) throws Exception {
        StringBuilder r0 = new StringBuilder();
        BufferedReader r1 = null;
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r6, "UTF-8"));     // Catch: Throwable -> L12
    L18:
        String r7 = r2.readLine();     // Catch: Throwable -> L10
        if (r7 == null) goto L8;
        r0.append(r7);     // Catch: Throwable -> L10
        r0.append('\n');     // Catch: Throwable -> L10
        goto L18
    L8:
        r2.close();
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "sb.toString()");
        return r8;
    L10:
        th = th;
        r1 = r2;
    L13:
        if (r1 == null) goto L15;
        r1.close();
    L15:
        throw th;
    L12:
        th = th;
        goto L13
    }

    @NotNull
    public final String b(@Nullable String r3) throws Exception {
        FileInputStream r1 = new FileInputStream(new File(r3));     // Catch: Throwable -> L9
        String r4 = a(r1);     // Catch: Throwable -> L7
        r1.close();
        return r4;
    L7:
        Throwable th = th;
    L11:
        if (r1 == null) goto L13;
        r1.close();
    L13:
        throw th;
    L9:
        th = move-exception;
        r1 = null;
        th = th;
        goto L11
    }
}
