package com.yy.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class g1 {

    @NotNull
    public static final g1 a = null;

    @NotNull
    private static final ConcurrentHashMap<String, SharedPreferences> b = null;

    @Nullable
    private static volatile File c;

    @Nullable
    private static SharedPreferences d;

    static {
        a = new g1();
        b = new ConcurrentHashMap();
    }

    private g1() {
    }

    private final void a(File r10, File r11) throws IOException {
        if (r10.isDirectory() == false) goto L12;
        String[] r0 = r10.list();
        int r1 = 0;
        Intrinsics.e(r0);
        int r2 = r0.length;
    L5:
        if (r1 >= r2) goto L10;
        String r3 = r0[r1];
        Intrinsics.checkNotNullExpressionValue(r3, "fileNames[i]");
        String r4 = kotlin.text.h.J(r3, ".xml", "", false, 4, null);
        File r5 = new File(r10.getAbsolutePath(), r4);
        if (r5.exists() == false) goto L9;
        w1.n(r5, new File(r11, r4));
    L9:
        r1 = r1 + 1;
        goto L5
    L10:
        return;
    L12:
        throw new IllegalArgumentException("Cannot copy contents of the file [" + r10.getAbsolutePath() + "]: specify a directory instead.");
    }

    @NotNull
    public static final SharedPreferences d() {
        if (d == null) goto L5;
    L15:
        SharedPreferences r0 = d;
        Intrinsics.e(r0);
        return r0;
    L5:
        monitor-enter(g1.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = a.e(com.yy.base.b.a(), "default", 0);     // Catch: Throwable -> L12
    L9:
        Unit r1 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(g1.class);
        goto L15
    }

    public static /* synthetic */ SharedPreferences g(g1 r0, Context r1, String r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = com.yy.base.b.a();
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = null;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = 0;
    L12:
        return r0.e(r1, r2, r3);
    }

    private final File h(Context r3, String r4) {
        if (c != null) goto L5;
        Context r0 = r3.getApplicationContext();
        if (r0 == null) goto L10;
        r3 = r0;
    L10:
        File r1 = new File(r3.getFilesDir(), "/sharepref");
        if (r1.exists() == false) goto L13;
    L14:
        c = r1;
    L16:
        return new File(r1, r4);
    L13:
        if (r1.mkdir() == false) goto L16;
    L5:
        return new File(c, r4);
    }

    public final void b(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        if (d1.q() == true) goto L5;
        d1.s(r5);
    L5:
        monitor-enter(this);
        boolean r0 = false;
        r0 = d1.g("key_update_sp", false);     // Catch: Throwable -> L9 Exception -> L11
    L13:
        if (r0 == false) goto L27;
    L19:
        Unit r6 = Unit.a;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L27:
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L9 Exception -> L17
        r1.append(r5.getFilesDir().getParent());     // Catch: Throwable -> L9 Exception -> L17
        String r2 = File.separator;     // Catch: Throwable -> L9 Exception -> L17
        r1.append(r2);     // Catch: Throwable -> L9 Exception -> L17
        r1.append("shared_prefs");     // Catch: Throwable -> L9 Exception -> L17
        a.a(new File(r1.toString()), new File(r5.getFilesDir().getPath() + r2 + "sharepref"));     // Catch: Throwable -> L9 Exception -> L17
        d1.u("key_update_sp", true);     // Catch: Throwable -> L9 Exception -> L17
    L17:
        e = move-exception;
        d1.u("key_update_sp", true);     // Catch: Throwable -> L9
        com.yy.base.a.d("SharedPreferencesUtils", e);     // Catch: Throwable -> L9
        goto L19
    L11:
        e = move-exception;
        com.yy.base.a.d("SharedPreferencesUtils", e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final void c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        b(r2);
    }

    @NotNull
    public final SharedPreferences e(@NotNull Context r2, @Nullable String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return f(r2, r3, r4, false);
    }

    @NotNull
    public final SharedPreferences f(@NotNull Context r3, @Nullable String r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (TextUtils.isEmpty(r4) == false) goto L5;
        r4 = "null";
    L5:
        ConcurrentHashMap<String, SharedPreferences> r0 = b;
        SharedPreferences r1 = r0.get(r4);
        if (r1 != null) goto L13;
        Intrinsics.e(r4);
        File r7 = h(r3, r4);
        if (r6 == true) goto L10;
        SharedPreferences r8 = new e1(r7, r5);
    L11:
        r0.put(r4, r8);
        return r8;
    L10:
        r8 = new c0(r7, r5);
        goto L11
    L13:
        return r1;
    }
}
