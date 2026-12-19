package com.duowan.sword.plugin.file.storage.monitor;

import androidx.annotation.WorkerThread;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.f;
import com.duowan.sword.plugin.file.storage.e;
import com.duowan.sword.plugin.file.storage.g;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.utils.m;
import com.yy.hiidostatis.api.StatisContent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    private final MonitorConfig.FullReportConfig a;

    @NotNull
    private final MonitorConfig.InspectConfig b;
    private int c;
    private File d;
    private String e;
    private List<String> f;
    private boolean g;

    public b(@NotNull MonitorConfig.FullReportConfig r2, @NotNull MonitorConfig.InspectConfig r3) {
        Intrinsics.checkNotNullParameter(r2, "fullReportConfig");
        Intrinsics.checkNotNullParameter(r3, "inspectConfig");
        this.a = r2;
        this.b = r3;
    }

    private final void b(e r6) {
        if (h(r6) == true) goto L20;
        return;
    L20:
        s.a("FileStorageMonitor", "report detail: " + r6.s(c.d.a()), new Object[0]);     // Catch: JSONException -> L8
    L11:
        if (t.f() == true) goto L22;
        s.f("FileStorageMonitor", "real report detail", new Object[0]);
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagofile");
        r0.f("type", com.duowan.sword.plugin.file.storage.c.a.a());
        r0.h("fn", r6.b());
        r0.h("fp", r6.c());
        r0.f("rd", r6.h());
        r0.f("ft", r6.e());
        r0.g("fs", r6.d());
        r0.g("lm", r6.f());
        r0.f("fw", r6.j());
        r0.f("fr", r6.g());
        r0.f("fe", r6.a());
        r0.f("sfn", r6.i());
        if (this.g == false) goto L15;
        long r1 = c.d.a() + 1;
    L16:
        r0.g("tid", r1);
        Issue r7 = new Issue("compact");
        r7.compactData = r0;
        f r2 = t.h;
        if (r2 == null) goto L23;
        r2.b(r7);
        return;
    L23:
        return;
    L15:
        r1 = c.d.a();
        goto L16
    L22:
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    private final g c(File r26) {
        g r9 = new g(null, 0, 0, 7, null);
        if (r26 != null) goto L5;
        return r9;
    L5:
        com.duowan.sword.plugin.file.storage.f r2 = com.duowan.sword.plugin.file.storage.f.a;
        r9.d(r2.a(r26));
        String r11 = r26.getName();
        Intrinsics.checkNotNullExpressionValue(r11, "file.name");
        String r12 = r26.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r12, "file.absolutePath");
        e r3 = new e(r11, r12, 0, 0, 0, 0, 0, 0, 0, 0, 1020, null);
        r3.p(this.c);
        r3.m(r2.b(r26));
        r3.n(r26.lastModified());
        r3.l(r2.a(r26));
        r3.o(r26.canRead() ? 1 : 0);
        r3.r(r26.canWrite() ? 1 : 0);
        r3.k(r26.canExecute() ? 1 : 0);
        if (r26.isFile() == false) goto L8;
        r3.l(r2.a(r26));
        r9.d(r3.d());
        r3.q(1);
        r9.e(r3.i());
    L8:
        b(r3);
        return r9;
    }

    private final void d(File r20, g r21) {
        if (r20 == null) goto L6;
        String r3 = r20.getName();
        Intrinsics.checkNotNullExpressionValue(r3, "it.name");
        String r4 = r20.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r4, "it.absolutePath");
        e r15 = new e(r3, r4, 0, 0, 0, 0, 0, 0, 0, 0, 1020, null);
        r15.p(this.c);
        r15.n(r20.lastModified());
        r15.m(com.duowan.sword.plugin.file.storage.f.a.b(r20));
        r15.l(r21.b());
        r15.o(r20.canRead() ? 1 : 0);
        r15.r(r20.canWrite() ? 1 : 0);
        r15.k(r20.canExecute() ? 1 : 0);
        r15.q(r21.c());
        b(r15);
        return;
    }

    private final g e(File r9) {
        g r7 = new g(null, 0, 0, 7, null);
        if (r9 != null) goto L6;
        return r7;
    L6:
        if (r9.isFile() == false) goto L9;
        return c(r9);
    L9:
        if (r9.isDirectory() == true) goto L11;
        return r7;
    L11:
        return com.duowan.sword.plugin.file.storage.f.f(com.duowan.sword.plugin.file.storage.f.a, r9, null, 2, null);
    }

    private final g f(File r9, int r10) {
        g r7 = new g(null, 0, 0, 7, null);
        if (r9 != null) goto L5;
        return r7;
    L5:
        if (r9.isDirectory() == false) goto L25;
        if (r10 < 0) goto L20;
        File[] r11 = r9.listFiles();
        if (r11 == null) goto L23;
        int r1 = 0;
        if (r11.length != 0) goto L13;
        boolean r0 = true;
    L15:
        if ((!r0) == false) goto L24;
        int r12 = r10 - 1;
        int r2 = r11.length;
    L17:
        if (r1 >= r2) goto L26;
        g r3 = g(r11[r1], r12);
        r7.d(r7.b() + r3.b());
        r7.e(r7.c() + r3.c());
        r1 = r1 + 1;
        goto L17
    L26:
        return r7;
    L24:
        return r7;
    L13:
        r0 = false;
        goto L15
    L23:
        return r7;
    L20:
        return e(r9);
    L25:
        return r7;
    }

    private final g g(File r9, int r10) {
        g r7 = new g(null, 0, 0, 7, null);
        if (r9 != null) goto L6;
        return r7;
    L6:
        if (r9.isFile() == false) goto L9;
        return c(r9);
    L9:
        if (r9.isDirectory() == false) goto L15;
        if (r10 < 0) goto L13;
        g r8 = f(r9, r10 - 1);
        d(r9, r8);
        return r8;
    L13:
        return e(r9);
    L15:
        return r7;
    }

    private final boolean h(e r9) {
        MonitorConfig.FullReportConfig r0 = this.a;
        if (r0 == null) goto L21;
        boolean r2 = this.g;
        long r3 = r0.getFileMinSize();
        long r4 = r9.d();
        boolean r5 = this.g;
        if (r4 >= r3) goto L14;
        if (r5 == false) goto L8;
        boolean r1 = r0.getDirIgnoreMinSizeLimit();
    L10:
        if (r9.e() != com.duowan.sword.plugin.file.storage.b.a.a()) goto L13;
        if (r1 == false) goto L13;
        return true;
    L13:
        return false;
    L8:
        r1 = this.b.getDirIgnoreMinSizeLimit();
        goto L10
    L14:
        if (r5 == false) goto L16;
        boolean r6 = r0.getOnlyReportDir();
    L17:
        if (r6 == false) goto L21;
        if (r9.e() == com.duowan.sword.plugin.file.storage.b.a.a()) goto L21;
        return false;
    L16:
        r6 = this.b.getOnlyReportDir();
    L21:
        return true;
    }

    @WorkerThread
    public final void a(@NotNull File r9, int r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r9, "rootDir");
        if (r9.exists() == false) goto L5;
        int r1 = 0;
        s.f("FileStorageMonitor", "FileInfoTask execute: rootDir = " + r9.getAbsolutePath() + " ,fullReport = " + r11, new Object[0]);
        this.d = r9;
        String r0 = r9.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r0, "rootDir.absolutePath");
        this.e = r0;
        File[] r2 = r9.listFiles();
        Intrinsics.checkNotNullExpressionValue(r2, "rootDir.listFiles()");
        ArrayList r3 = new ArrayList(r2.length);
        int r4 = r2.length;
    L10:
        if (r1 >= r4) goto L12;
        r3.add(r2[r1].getAbsolutePath());
        r1 = r1 + 1;
        goto L10
    L12:
        this.f = r3;
        this.c = r10;
        this.g = r11;
        MonitorConfig.FullReportConfig r12 = this.a;
        if (r12 == null) goto L41;
        g r7 = new g(null, 0, 0, 7, null);
        if (r11 == false) goto L17;
        int r13 = r12.getDepth();
    L18:
        List<String> r14 = this.f;
        if (r14 != null) goto L21;
        Intrinsics.x("fileDirs");
        r14 = null;
    L21:
        Iterator<String> r15 = r14.iterator();
    L23:
        if (r15.hasNext() == false) goto L31;
        String r5 = r15.next();
        if (m.a.a(r5) == true) goto L23;
        File r6 = new File(r5);
        if (r6.exists() == false) goto L23;
        g r8 = g(r6, r13);
        r7.e(r7.c() + r8.c());
        r7.d(r7.b() + r8.b());
        goto L23
    L31:
        d(r9, r7);
        return;
    L17:
        r13 = this.b.getDepth();
        goto L18
    L41:
        return;
    L5:
        if (t.f() == true) goto L8;
        return;
    L8:
        throw new RuntimeException("rootDir not exist");
    }
}
