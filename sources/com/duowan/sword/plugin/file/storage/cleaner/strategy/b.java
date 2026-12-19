package com.duowan.sword.plugin.file.storage.cleaner.strategy;

import com.duowan.sword.plugin.file.storage.g;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class b implements c {

    @NotNull
    private String a;
    private final int b;
    private boolean c;
    protected File d;
    protected g e;
    protected List<File> f;

    @Metadata
    public static final class a implements com.duowan.sword.plugin.file.storage.f.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.duowan.sword.plugin.file.storage.f.a
        public void a(@NotNull File r2) {
            Intrinsics.checkNotNullParameter(r2, "file");
            this.a.g().add(r2);
        }
    }

    public b(@NotNull String r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "parentDirPath");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    private final void k() {
        j(new ArrayList());
        if (this.c == false) goto L5;
        g r0 = com.duowan.sword.plugin.file.storage.f.a.g(f());
    L6:
        h(r0);
        if (this.c == true) goto L20;
        return;
    L20:
        File[] r1 = f().listFiles();     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r1, "parentDir.listFiles()");     // Catch: Exception -> L17
        ArrayList r2 = new ArrayList();     // Catch: Exception -> L17
        int r3 = r1.length;     // Catch: Exception -> L17
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L15;
        File r5 = r1[r4];     // Catch: Exception -> L17
        if (r5.isFile() == false) goto L14;
        r2.add(r5);     // Catch: Exception -> L17
    L14:
        r4 = r4 + 1;     // Catch: Exception -> L17
        goto L10
    L15:
        j(r.X0(r2));     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        s.b("FileStorageCleaner", " listFiles error=%s", new Object[]{e.getMessage()});
        return;
    L5:
        r0 = com.duowan.sword.plugin.file.storage.f.a.e(f(), new a(this));
        goto L6
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.strategy.c
    public void a(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "file");
        r3.setLastModified(System.currentTimeMillis());
        s.f("FileStorageCleaner", " extendLife: " + r3.getAbsolutePath(), new Object[0]);
    }

    @Override // com.duowan.sword.plugin.file.storage.cleaner.strategy.c
    public void b() {
        i(new File(this.a));
        if (f().exists() == true) goto L7;
        s.b("FileStorageCleaner", " dir not exist: " + f().getAbsolutePath(), new Object[0]);
        return;
    L7:
        if (f().isDirectory() == false) goto L9;
        s.f("FileStorageCleaner", " clean start : " + this.a + " --> " + this, new Object[0]);
        k();
        c();
        return;
    L9:
        if (t.f() == true) goto L13;
        s.b("FileStorageCleaner", "dir is not Directory: " + f().getAbsolutePath(), new Object[0]);
        return;
    L13:
        throw new IllegalArgumentException("dir is not Directory: " + f().getAbsolutePath());
    }

    protected abstract void c();

    public final int d() {
        return this.b;
    }

    @NotNull
    protected final g e() {
        g r0 = this.e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("liteFileInfo");
        return null;
    }

    @NotNull
    protected final File f() {
        File r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("parentDir");
        return null;
    }

    @NotNull
    protected final List<File> g() {
        List<File> r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("subFiles");
        return null;
    }

    protected final void h(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    protected final void i(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    protected final void j(@NotNull List<File> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }
}
