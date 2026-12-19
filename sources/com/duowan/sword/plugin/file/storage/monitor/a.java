package com.duowan.sword.plugin.file.storage.monitor;

import android.app.Application;
import androidx.annotation.WorkerThread;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.file.storage.f;
import com.duowan.sword.plugin.file.storage.g;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.yy.hiidostatis.api.StatisContent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    private final MonitorConfig.InspectConfig a;

    @NotNull
    private final MonitorConfig.Whitelist b;

    @NotNull
    private final InterfaceC0301a c;
    private long d;
    private long e;
    private long f;
    private long g;

    @NotNull
    private List<String> h;

    @NotNull
    private final b i;

    /* JADX INFO: renamed from: com.duowan.sword.plugin.file.storage.monitor.a$a, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC0301a {
        void onError(int r1);
    }

    @Metadata
    public static final class b implements f.a {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.duowan.sword.plugin.file.storage.f.a
        public void a(@NotNull File r2) {
            Intrinsics.checkNotNullParameter(r2, "file");
            a.a(this.a, r2);
        }
    }

    public a(@NotNull MonitorConfig.InspectConfig r2, @NotNull MonitorConfig.Whitelist r3, @NotNull InterfaceC0301a r4) {
        Intrinsics.checkNotNullParameter(r2, "inspectConfig");
        Intrinsics.checkNotNullParameter(r3, "whitelistConfig");
        Intrinsics.checkNotNullParameter(r4, "errorCallBack");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.h = new ArrayList();
        this.i = new b(this);
        c();
    }

    public static final /* synthetic */ void a(a r0, File r1) {
        r0.b(r1);
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    private final void b(File r22) {
        if (r22.isFile() == true) goto L5;
        return;
    L5:
        MonitorConfig.InspectConfig r13 = this.a;
        if (r13 == null) goto L60;
        long r15 = f.a.a(r22);
        if (r15 <= r13.getSingleFileMaxSize()) goto L18;
        Iterator<T> r0 = r13.getSkipBigFileSuffix().iterator();
    L11:
        if (r0.hasNext() == false) goto L15;
        String r1 = (String) r0.next();
        String r2 = r22.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "file.absolutePath");
        if (h.y(r2, r1, false, 2, null) == false) goto L11;
        return;
    L15:
        h(this, r22.getAbsolutePath(), r15, 1, com.duowan.sword.plugin.file.storage.a.a.c(), 0, r22.lastModified(), 16, null);
    L18:
        if (r15 <= 0) goto L20;
        return;
    L20:
        if (r13.getCheckEmptyFile() == false) goto L62;
        File r3 = f.a.c(com.duowan.sword.plugin.file.storage.d.a.c());     // Catch: Exception -> L35
        Intrinsics.e(r3);     // Catch: Exception -> L35
        String r4 = r3.getAbsolutePath() + "/hdstatis/hdtrace_";     // Catch: Exception -> L35
        String r5 = r22.getAbsolutePath();     // Catch: Exception -> L35
        String r6 = "file.absolutePath";
        Intrinsics.checkNotNullExpressionValue(r5, r6);     // Catch: Exception -> L33
        int r7 = 2;
        ?? r8 = 0;
    L31:
        e = e;
    L38:
        Object[] r9 = new Object[1];
        r9[r8] = e;
        s.b("FileStorageMonitor", "delete empoty hdtrace error", r9);
        Iterator<T> r10 = r13.getSkipEmptyFileSuffix().iterator();
    L40:
        if (r10.hasNext() == false) goto L44;
        String r11 = (String) r10.next();
        String r12 = r22.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r12, r6);
        if (h.y(r12, r11, r8, r7, r11) == false) goto L40;
        return;
    L44:
        h(this, r22.getAbsolutePath(), r15, 1, com.duowan.sword.plugin.file.storage.a.a.d(), 0, r22.lastModified(), 16, null);
        return;
    L26:
        if (h.P(r5, r4, false, 2, r11) == false) goto L58;
        String r14 = r22.getAbsolutePath();     // Catch: Exception -> L31
        Intrinsics.checkNotNullExpressionValue(r14, r6);     // Catch: Exception -> L31
        if (h.y(r14, "txt", false, 2, 0) == false) goto L59;
        r22.delete();     // Catch: Exception -> L31
        return;
    L59:
        return;
    L58:
        return;
    L33:
        e = e;
    L37:
        r7 = 2;
        r8 = 0;
    L35:
        e = e;
        r6 = r8;
        goto L37
    L62:
        return;
    }

    private final void c() {
        if (this.d != 0) goto L9;
        this.d = com.duowan.sword.utils.h.d();
        this.e = com.duowan.sword.utils.h.c();
        if (com.duowan.sword.utils.h.f() == false) goto L7;
        this.f = com.duowan.sword.utils.h.a();
        long r0 = com.duowan.sword.utils.h.b();
    L8:
        this.g = r0;
        goto L9
    L7:
        r0 = -1;
        this.f = -1;
    L9:
        s.a("FileStorageMonitor", "totalInternalSize = " + this.d + " , availableInternalSize = " + this.e + " , totalExternalSize = " + this.g + ", availableExternalSize = " + this.f, new Object[0]);
    }

    private final void e(g r15, boolean r16) {
        MonitorConfig.InspectConfig r0 = this.a;
        if (r0 == null) goto L32;
        if (r16 == false) goto L6;
        int r1 = r0.getSubFileMaxNum();
    L7:
        if (r16 == false) goto L9;
        long r2 = r0.getFileMaxSize();
    L10:
        s.a("FileStorageMonitor", "judgeError :" + r15, new Object[0]);
        if (r15.c() < r1) goto L20;
        if (r15.b() < r2) goto L20;
        boolean r3 = this.h.contains(r15.a());
        String r4 = r15.a();
        long r5 = r15.b();
        int r6 = r15.c();
        if (r3 == false) goto L18;
    L16:
        h(this, r4, r5, r6, com.duowan.sword.plugin.file.storage.a.a.f(), 0, 0, 48, null);
        return;
    L18:
        com.duowan.sword.plugin.file.storage.a r13 = com.duowan.sword.plugin.file.storage.a.a;
        h(this, r4, r5, r6, r13.e(), 0, 0, 48, null);
        h(this, r15.a(), r15.b(), r15.c(), r13.b(), 0, 0, 48, null);
        InterfaceC0301a r7 = this.c;
        int r8 = r13.a();
    L25:
        r7.onError(r8);
        return;
    L20:
        if (r15.c() < r1) goto L27;
        boolean r9 = this.h.contains(r15.a());
        r4 = r15.a();
        r5 = r15.b();
        r6 = r15.c();
        if (r9 == true) goto L16;
        com.duowan.sword.plugin.file.storage.a r12 = com.duowan.sword.plugin.file.storage.a.a;
        h(this, r4, r5, r6, r12.e(), 0, 0, 48, null);
        r7 = this.c;
        r8 = r12.e();
        goto L25
    L27:
        if (r15.b() < r2) goto L34;
        boolean r10 = this.h.contains(r15.a());
        r4 = r15.a();
        r5 = r15.b();
        r6 = r15.c();
        if (r10 == true) goto L16;
        com.duowan.sword.plugin.file.storage.a r14 = com.duowan.sword.plugin.file.storage.a.a;
        h(this, r4, r5, r6, r14.b(), 0, 0, 48, null);
        r7 = this.c;
        r8 = r14.b();
        goto L25
    L34:
        return;
    L9:
        r2 = r0.getEndLevelFileMaxSize();
        goto L10
    L6:
        r1 = r0.getEndLevelSubFileMaxNum();
        goto L7
    }

    static /* synthetic */ void f(a r0, g r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.e(r1, r2);
    }

    private final void g(String r6, long r7, int r9, int r10, int r11, long r12) {
        c.a r0 = c.d;
        s.f("FileStorageMonitor", "report summary: taskId = " + r0.a() + " ,rootDir = " + r6 + " ,size = " + r7 + " ,subFileNum = " + r9 + " ,errorType = " + r10, new Object[0]);
        if (t.f() == true) goto L8;
        s.f("FileStorageMonitor", "real report summary", new Object[0]);
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagofile");
        r1.f("type", com.duowan.sword.plugin.file.storage.c.a.b());
        r1.h("fp", r6);
        r1.f("rd", r11);
        r1.g("fs", r7);
        r1.f("sfn", r9);
        r1.f("et", r10);
        r1.g("tid", r0.a());
        r1.g("lm", r12);
        r1.g("aes", this.f);
        r1.g("tes", this.g);
        r1.g("ais", this.e);
        r1.g("tis", this.d);
        Issue r8 = new Issue("compact");
        r8.compactData = r1;
        com.duowan.sword.plugin.f r13 = t.h;
        if (r13 == null) goto L9;
        r13.b(r8);
        return;
    L9:
        return;
    }

    static /* synthetic */ void h(a r10, String r11, long r12, int r14, int r15, int r16, long r17, int r19, Object r20) {
        if ((r19 & 16) == 0) goto L5;
        int r7 = 0;
    L7:
        if ((r19 & 32) == 0) goto L9;
        long r8 = 0;
    L10:
        r10.g(r11, r12, r14, r15, r7, r8);
        return;
    L9:
        r8 = r17;
        goto L10
    L5:
        r7 = r16;
        goto L7
    }

    private final g i(File r24, f.a r25) {
        g r9 = new g(null, 0, 0, 7, null);
        if (r24 != null) goto L5;
    L63:
        return r9;
    L5:
        if (r24.exists() == false) goto L63;
        if (r24.isDirectory() == false) goto L63;
        LinkedList r3 = new LinkedList();     // Catch: Exception -> L61
        File[] r4 = r24.listFiles();     // Catch: Exception -> L61
        g r7 = null;
        if (r4 == null) goto L29;
        if (r4.length != 0) goto L16;
        boolean r10 = true;
    L18:
        if ((!r10) == false) goto L29;
        String r12 = r24.getAbsolutePath();     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r12, "dir.absolutePath");     // Catch: Exception -> L61
        g r11 = new g(r12, 0, 0, 6, null);     // Catch: Exception -> L61
        int r13 = r4.length;     // Catch: Exception -> L61
        int r14 = 0;
    L20:
        if (r14 >= r13) goto L28;
        File r15 = r4[r14];     // Catch: Exception -> L61
        if (r15.isDirectory() == false) goto L24;
        r3.add(r15);     // Catch: Exception -> L61
    L27:
        r14 = r14 + 1;     // Catch: Exception -> L61
        goto L20
    L24:
        r9.d(r9.b() + r15.length());     // Catch: Exception -> L61
        r9.e(r9.c() + 1);     // Catch: Exception -> L61
        r11.d(r11.b() + r15.length());     // Catch: Exception -> L61
        r11.e(r11.c() + 1);     // Catch: Exception -> L61
        if (r25 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue(r15, "file");     // Catch: Exception -> L61
        r25.a(r15);     // Catch: Exception -> L61
        goto L27
    L28:
        f(this, r11, false, 2, null);     // Catch: Exception -> L61
        goto L29
    L16:
        r10 = false;
    L29:
        if (r3.isEmpty() == true) goto L63;
        File r5 = (File) r3.removeFirst();     // Catch: Exception -> L61
        if (r5.isDirectory() == false) goto L57;
        File[] r16 = r5.listFiles();     // Catch: Exception -> L61
        if (r16 == null) goto L55;
        if (r16.length != 0) goto L38;
        boolean r17 = true;
    L39:
        if (r17 == true) goto L55;
        int r18 = r16.length;     // Catch: Exception -> L61
        g r19 = r7;
        int r110 = 0;
    L42:
        if (r110 >= r18) goto L52;
        File r111 = r16[r110];     // Catch: Exception -> L61
        if (r111.isDirectory() == false) goto L46;
        r3.add(r111);     // Catch: Exception -> L61
    L51:
        r110 = r110 + 1;     // Catch: Exception -> L61
        goto L42
    L46:
        if (r19 != null) goto L48;
        String r112 = r5.getAbsolutePath();     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r112, "tmpFile.absolutePath");     // Catch: Exception -> L61
        r19 = new g(r112, 0, 0, 6, null);     // Catch: Exception -> L61
    L48:
        r9.d(r9.b() + r111.length());     // Catch: Exception -> L61
        r9.e(r9.c() + 1);     // Catch: Exception -> L61
        r19.d(r19.b() + r111.length());     // Catch: Exception -> L61
        r19.e(r19.c() + 1);     // Catch: Exception -> L61
        if (r25 == null) goto L51;
        Intrinsics.checkNotNullExpressionValue(r111, "file");     // Catch: Exception -> L61
        r25.a(r111);     // Catch: Exception -> L61
        goto L51
    L52:
        if (r19 != null) goto L53;
        r7 = null;
        goto L29
    L53:
        g r6 = null;
        f(this, r19, false, 2, null);     // Catch: Exception -> L61
    L56:
        r7 = r6;
        goto L29
    L38:
        r17 = false;
    L55:
        r6 = r7;
        goto L56
    L57:
        r6 = r7;
        r9.d(r9.b() + r5.length());     // Catch: Exception -> L61
        r9.e(r9.c() + 1);     // Catch: Exception -> L61
        if (r25 == null) goto L56;
        r25.a(r5);     // Catch: Exception -> L61
    L61:
        e = move-exception;
        s.b("FileStorageMonitor", "traversalDir error:" + e.getMessage(), new Object[0]);
        goto L63
    }

    @WorkerThread
    public final void d() {
        s.f("FileStorageMonitor", "inspectRoot start", new Object[0]);
        MonitorConfig.Whitelist r0 = this.b;
        if (r0.getEnable() == false) goto L12;
        Iterator<T> r1 = r0.getItems().iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        MonitorConfig.WhitelistItem r2 = (MonitorConfig.WhitelistItem) r1.next();
        File r3 = new File(f.a.c(r2.getRootDir()), r2.getDirName());
        if (r3.exists() == false) goto L6;
        if (r3.isDirectory() == false) goto L6;
        List<String> r4 = this.h;
        String r5 = r3.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r5, "file.absolutePath");
        r4.add(r5);
    L12:
        g r6 = new g("root", 0, 0, 6, null);
        Application r7 = t.b;
        File r8 = null;
        if (r7 == null) goto L15;
        File r9 = r7.getCacheDir();
    L16:
        g r10 = i(r9, this.i);
        r6.d(r6.b() + r10.b());
        r6.e(r6.c() + r10.c());
        Application r11 = t.b;
        if (r11 == null) goto L19;
        File r12 = r11.getFilesDir();
    L20:
        g r13 = i(r12, this.i);
        r6.d(r6.b() + r13.b());
        r6.e(r6.c() + r13.c());
        Application r14 = t.b;
        if (r14 == null) goto L23;
        File r15 = r14.getExternalCacheDir();
    L24:
        g r16 = i(r15, this.i);
        r6.d(r6.b() + r16.b());
        r6.e(r6.c() + r16.c());
        Application r17 = t.b;
        if (r17 == null) goto L27;
        r8 = r17.getExternalFilesDir(null);
    L27:
        g r18 = i(r8, this.i);
        r6.d(r6.b() + r18.b());
        r6.e(r6.c() + r18.c());
        e(r6, true);
        h(this, r6.a(), r6.b(), r6.c(), 0, 0, 0, 48, null);
        return;
    L23:
        r15 = null;
        goto L24
    L19:
        r12 = null;
        goto L20
    L15:
        r9 = null;
        goto L16
    }
}
