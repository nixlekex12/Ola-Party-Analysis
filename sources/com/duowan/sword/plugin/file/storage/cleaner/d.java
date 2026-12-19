package com.duowan.sword.plugin.file.storage.cleaner;

import android.content.Context;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.file.storage.f;
import com.duowan.sword.plugin.h;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.plugin.u;
import com.duowan.sword.utils.m;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d extends u<FileStorageCleanPlugin> implements h {

    @NotNull
    private final Map<String, com.duowan.sword.plugin.file.storage.cleaner.strategy.c> b;

    @Nullable
    private Map<String, a> c;
    private List<CleanConfig.FileStorageConfig> d;
    private volatile boolean f;
    private volatile boolean g;

    public d(@NotNull FileStorageCleanPlugin r2) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        super(r2);
        this.b = new LinkedHashMap();
    }

    public static /* synthetic */ void c(d r0) {
        j(r0);
    }

    public static /* synthetic */ void d(d r0, a r1, String r2) {
        m(r0, r1, r2);
    }

    private final void e() {
        if (i() == true) goto L5;
        return;
    L5:
        if (b().getConfig().getForeground() == false) goto L10;
        s.f("FileStorageCleaner", " clean in foreground ", new Object[0]);
        f();
        return;
    }

    private final void f() {
        s.f("FileStorageCleaner", " cleanInner ", new Object[0]);
        if (i() == true) goto L5;
        return;
    L5:
        k();
    }

    private final void g(File r8) {
        if (i() == true) goto L6;
        return;
    L6:
        if (r8.exists() == true) goto L10;
        s.b("FileStorageCleaner", " file not exist: " + r8.getAbsolutePath(), new Object[0]);
        return;
    L10:
        if (r8.isFile() == true) goto L18;
        if (t.f() == true) goto L16;
        s.b("FileStorageCleaner", " file is not file: " + r8.getAbsolutePath(), new Object[0]);
        return;
    L16:
        throw new IllegalArgumentException("file is not file: " + r8.getAbsolutePath());
    L18:
        if (r8.getParent() != null) goto L26;
        if (t.f() == true) goto L24;
        s.b("FileStorageCleaner", " file " + r8.getAbsolutePath() + " parent null", new Object[0]);
        return;
    L24:
        throw new IllegalArgumentException("file " + r8.getAbsolutePath() + " parent null");
    L26:
        if (this.b.containsKey(r8.getParent()) == true) goto L36;
        n();
        if (t.f() == true) goto L30;
    L34:
        s.b("FileStorageCleaner", " file " + r8.getParent() + " is not in  clean strategies", new Object[0]);
        return;
    L30:
        if (this.b.containsKey(r8.getParent()) == true) goto L34;
        throw new IllegalArgumentException("file " + r8.getParent() + " is not in  clean strategies");
    L36:
        com.duowan.sword.plugin.file.storage.cleaner.strategy.c r0 = this.b.get(r8.getParent());
        if (r0 == null) goto L40;
        r0.a(r8);
        return;
    }

    private static final void j(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f();
    }

    private final void k() {
        s.f("FileStorageCleaner", " clean actually start ", new Object[0]);
        n();     // Catch: Throwable -> L9
        this.g = true;     // Catch: Throwable -> L9
        Iterator<Map.Entry<String, com.duowan.sword.plugin.file.storage.cleaner.strategy.c>> r1 = this.b.entrySet().iterator();     // Catch: Throwable -> L9
    L5:
        if (r1.hasNext() == false) goto L7;
        Map.Entry<String, com.duowan.sword.plugin.file.storage.cleaner.strategy.c> r3 = r1.next();     // Catch: Throwable -> L9
        s.f("FileStorageCleaner", r3.getValue() + "  running", new Object[0]);     // Catch: Throwable -> L9
        r3.getValue().b();     // Catch: Throwable -> L9
        goto L5
    L7:
        this.g = false;     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        s.b("FileStorageCleaner", "clean error: " + th.getMessage(), new Object[0]);
        if (t.f() == true) goto L14;
        return;
    L14:
        throw new RuntimeException(th);
    }

    private static final void m(d r1, a r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$config");
        Intrinsics.checkNotNullParameter(r3, "$dir");
        if (r1.i() == false) goto L5;
        r1.o(r2, r3);
        return;
    L5:
        if (t.f() == true) goto L9;
        s.b("FileStorage", "clean task is not valid", new Object[0]);
        return;
    L9:
        throw new RuntimeException("clean task is not valid");
    }

    private final void n() {
        if ((!this.b.isEmpty()) == false) goto L5;
        return;
    L5:
        s.f("FileStorageCleaner", " registerDirsInternal... ", new Object[0]);
        Map<String, a> r2 = this.c;
        if (r2 == null) goto L11;
        Iterator<Map.Entry<String, a>> r3 = r2.entrySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<String, a> r4 = r3.next();
        o(r4.getValue(), r4.getKey());
    L11:
        List<CleanConfig.FileStorageConfig> r5 = this.d;
        if (r5 != null) goto L14;
        Intrinsics.x("storageItems");
        r5 = null;
    L14:
        Iterator<T> r6 = r5.iterator();
    L16:
        if (r6.hasNext() == false) goto L26;
        CleanConfig.FileStorageConfig r7 = (CleanConfig.FileStorageConfig) r6.next();
        if (r7.getMaxSize() <= 0) goto L20;
    L21:
        File r8 = f.a.c(r7.getRootDir());
        if (r8 == null) goto L16;
        o(new a(r7.getExpiredDays(), r7.getMaxSize(), r7.getMaxSubFile(), r7.getSkipSubDir(), false, null, 48, null), r8.getAbsolutePath() + File.separator + r7.getDirName());
        goto L16
    L20:
        if (r7.getMaxSubFile() <= 0) goto L16;
    L26:
        if (t.f() == false) goto L31;
        Iterator<Map.Entry<String, com.duowan.sword.plugin.file.storage.cleaner.strategy.c>> r1 = this.b.entrySet().iterator();
    L29:
        if (r1.hasNext() == false) goto L38;
        Map.Entry<String, com.duowan.sword.plugin.file.storage.cleaner.strategy.c> r9 = r1.next();
        s.a("FileStorageCleaner", "strategyMap: [" + r9.getKey() + "]-->[" + r9.getValue() + "]", new Object[0]);
        goto L29
    L38:
        return;
    }

    @Override // com.duowan.sword.plugin.h
    public void a(@Nullable Context r4, boolean r5) {
        s.a("FileStorageCleaner", "notify N_FOREGROUND_CHANGE ", new Object[0]);
        if (i() == true) goto L5;
        return;
    L5:
        if (r5 == false) goto L7;
        return;
    L7:
        if (b().getConfig().getForeground() == true) goto L11;
        s.f("FileStorageCleaner", " clean in background ", new Object[0]);
        SwordExecutor.a.execute(new c(this), 2000);
        return;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        if (i() == true) goto L5;
        return;
    L5:
        g(new File(r2));
    }

    public final boolean i() {
        if (this.f == true) goto L5;
    L9:
        return false;
    L5:
        if (this.g == true) goto L9;
        if (b().getConfig().getEnable() == false) goto L9;
        return true;
    }

    public final void l(@NotNull final String r3, @NotNull final a r4) {
        Intrinsics.checkNotNullParameter(r3, "dir");
        Intrinsics.checkNotNullParameter(r4, "config");
        if (m.a.a(r3) == true) goto L5;
        SwordExecutor.a.execute(new b(this, r4, r3));
        return;
    L5:
        if (t.f() == true) goto L9;
        s.f("FileStorage", "registerDir dir is null", new Object[0]);
        return;
    L9:
        throw new IllegalArgumentException("dir is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(@NotNull a r15, @NotNull String r16) {
        Intrinsics.checkNotNullParameter(r15, "config");
        Intrinsics.checkNotNullParameter(r16, "dirPath");
        s.f("FileStorageCleaner", "registerStrategy: dirPath = " + r16 + ", config = " + r15, new Object[0]);
        if (r15.b() == null) goto L7;
        Map<String, com.duowan.sword.plugin.file.storage.cleaner.strategy.c> r2 = this.b;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.c r1 = r15.b();
        Intrinsics.e(r1);
        r2.put(r16, r1);
        return;
    L7:
        if (r15.a() == false) goto L9;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.a r10 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.a(r16, r15.f(), 0, 4, null);
    L11:
        if (r15.d() <= 0) goto L20;
        if (r15.e() <= 0) goto L20;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.f r13 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.f(r16, r15.c(), r15.d(), r15.f());
        com.duowan.sword.plugin.file.storage.cleaner.strategy.e r3 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.e(r16, r15.c(), r15.e(), r15.f());
        if (r10 == null) goto L17;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.d r4 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.d(r.p(new com.duowan.sword.plugin.file.storage.cleaner.strategy.b[]{r13, r3, r10}));
    L18:
        this.b.put(r16, r4);
        return;
    L17:
        r4 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.d(r.p(new com.duowan.sword.plugin.file.storage.cleaner.strategy.b[]{r13, r3}));
    L20:
        if (r15.d() <= 0) goto L26;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.c r7 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.f(r16, r15.c(), r15.d(), r15.f());
        if (r10 == null) goto L24;
        r7 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.d(r.p(new com.duowan.sword.plugin.file.storage.cleaner.strategy.b[]{r7, r10}));
    L24:
        this.b.put(r16, r7);
        return;
    L26:
        if (r15.e() <= 0) goto L34;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.c r5 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.e(r16, r15.c(), r15.e(), r15.f());
        if (r10 == null) goto L30;
        r5 = new com.duowan.sword.plugin.file.storage.cleaner.strategy.d(r.p(new com.duowan.sword.plugin.file.storage.cleaner.strategy.b[]{r5, r10}));
    L30:
        this.b.put(r16, r5);
        return;
    L34:
        return;
    L9:
        r10 = null;
        goto L11
    }

    public final void p(@Nullable Map<String, a> r1) {
        this.c = r1;
    }

    public void q() {
        this.f = false;
        com.duowan.sword.plugin.d r0 = t.f;
        if (r0 == null) goto L6;
        r0.b(this);
        return;
    }

    public void r() {
        this.d = b().getConfig().getStorageItems();
        this.f = true;
        com.duowan.sword.plugin.d r0 = t.f;
        if (r0 == null) goto L5;
        r0.c(this);
    L5:
        e();
    }
}
