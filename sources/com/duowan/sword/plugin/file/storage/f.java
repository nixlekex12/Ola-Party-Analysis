package com.duowan.sword.plugin.file.storage;

import android.app.Application;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.yy.pushsvc.BuildConfig;
import java.io.File;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f {

    @NotNull
    public static final f a = null;

    @Metadata
    public interface a {
        void a(@NotNull File r1);
    }

    static {
        a = new f();
    }

    private f() {
    }

    public static /* synthetic */ g f(f r0, File r1, a r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.e(r1, r2);
    }

    public final long a(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "file");
        return r3.length();
    }

    public final int b(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "f");
        if (r2.isDirectory() == false) goto L6;
        return b.a.a();
    L6:
        if (r2.isFile() == false) goto L9;
        return b.a.b();
    L9:
        return b.a.c();
    }

    @Nullable
    public final File c(int r4) {
        d r0 = d.a;
        if (r4 != r0.a()) goto L8;
        Application r5 = t.b;
        if (r5 != null) goto L26;
        return null;
    L26:
        return r5.getCacheDir();
    L8:
        if (r4 != r0.b()) goto L13;
        Application r6 = t.b;
        if (r6 != null) goto L28;
        return null;
    L28:
        return r6.getFilesDir();
    L13:
        if (r4 != r0.c()) goto L18;
        Application r7 = t.b;
        if (r7 != null) goto L30;
        return null;
    L30:
        return r7.getExternalCacheDir();
    L18:
        if (r4 != r0.d()) goto L24;
        Application r8 = t.b;
        if (r8 != null) goto L22;
        return null;
    L22:
        return r8.getExternalFilesDir(null);
    L24:
        throw new RuntimeException("rootDirType not match");
    }

    public final boolean d(long r3, int r5) {
        if (((((System.currentTimeMillis() - r3) / ((long) 1000)) / ((long) BuildConfig.VERSION_CODE)) / ((long) 24)) <= r5) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final g e(@Nullable File r13, @Nullable a r14) {
        g r7 = new g(null, 0, 0, 7, null);
        if (r13 != null) goto L5;
    L55:
        return r7;
    L5:
        if (r13.exists() == false) goto L55;
        if (r13.isDirectory() == false) goto L55;
        LinkedList r1 = new LinkedList();     // Catch: Exception -> L53
        File[] r15 = r13.listFiles();     // Catch: Exception -> L53
        if (r15 == null) goto L28;
        if (r15.length != 0) goto L16;
        boolean r4 = true;
    L18:
        if ((!r4) == false) goto L28;
        int r5 = r15.length;     // Catch: Exception -> L53
        int r6 = 0;
    L20:
        if (r6 >= r5) goto L28;
        File r8 = r15[r6];     // Catch: Exception -> L53
        if (r8.isDirectory() == false) goto L24;
        r1.add(r8);     // Catch: Exception -> L53
    L27:
        r6 = r6 + 1;     // Catch: Exception -> L53
        goto L20
    L24:
        r7.d(r7.b() + r8.length());     // Catch: Exception -> L53
        r7.e(r7.c() + 1);     // Catch: Exception -> L53
        if (r14 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue(r8, "file");     // Catch: Exception -> L53
        r14.a(r8);     // Catch: Exception -> L53
        goto L27
    L16:
        r4 = false;
    L28:
        if (r1.isEmpty() == true) goto L55;
        File r16 = (File) r1.removeFirst();     // Catch: Exception -> L53
        if (r16.isDirectory() == true) goto L32;
        r7.d(r7.b() + r16.length());     // Catch: Exception -> L53
        r7.e(r7.c() + 1);     // Catch: Exception -> L53
        if (r14 == null) goto L28;
        r14.a(r16);     // Catch: Exception -> L53
        goto L28
    L32:
        File[] r17 = r16.listFiles();     // Catch: Exception -> L53
        if (r17 == null) goto L28;
        if (r17.length != 0) goto L37;
        boolean r9 = true;
    L38:
        if (r9 == true) goto L28;
        int r10 = r17.length;     // Catch: Exception -> L53
        int r11 = 0;
    L41:
        if (r11 >= r10) goto L28;
        File r12 = r17[r11];     // Catch: Exception -> L53
        if (r12.isDirectory() == false) goto L45;
        r1.add(r12);     // Catch: Exception -> L53
    L48:
        r11 = r11 + 1;     // Catch: Exception -> L53
        goto L41
    L45:
        r7.d(r7.b() + r12.length());     // Catch: Exception -> L53
        r7.e(r7.c() + 1);     // Catch: Exception -> L53
        if (r14 == null) goto L48;
        Intrinsics.checkNotNullExpressionValue(r12, "file");     // Catch: Exception -> L53
        r14.a(r12);     // Catch: Exception -> L53
        goto L48
    L37:
        r9 = false;
    L53:
        e = move-exception;
        s.b("FileStorageMonitor", "traversalDir error:" + e.getMessage(), new Object[0]);
        goto L55
    }

    @NotNull
    public final g g(@Nullable File r11) {
        g r7 = new g(null, 0, 0, 7, null);
        if (r11 != null) goto L5;
    L27:
        return r7;
    L5:
        if (r11.exists() == false) goto L27;
        if (r11.isDirectory() == false) goto L27;
        File[] r12 = r11.listFiles();     // Catch: Exception -> L25
        if (r12 == null) goto L27;
        if (r12.length != 0) goto L15;
        boolean r1 = true;
    L17:
        if ((!r1) == false) goto L27;
        int r2 = r12.length;     // Catch: Exception -> L25
        int r3 = 0;
    L19:
        if (r3 >= r2) goto L27;
        File r4 = r12[r3];     // Catch: Exception -> L25
        if (r4.isDirectory() == true) goto L24;
        r7.d(r7.b() + r4.length());     // Catch: Exception -> L25
        r7.e(r7.c() + 1);     // Catch: Exception -> L25
    L24:
        r3 = r3 + 1;
        goto L19
    L15:
        r1 = false;
    L25:
        e = move-exception;
        s.b("FileStorageMonitor", "traversalDir error:" + e.getMessage(), new Object[0]);
        goto L27
    }
}
