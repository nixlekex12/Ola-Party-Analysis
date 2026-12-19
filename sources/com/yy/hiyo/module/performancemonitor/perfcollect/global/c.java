package com.yy.hiyo.module.performancemonitor.perfcollect.global;

import android.app.Application;
import com.yy.appbase.data.GlobalPerItemBean;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.framework.core.e0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.module.performancemonitor.perfcollect.global.a implements w1.c {
    private static final boolean c = false;
    private j b;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ c d;

        a(c r1, int r2, String r3, boolean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            GlobalPerItemBean r0 = this.d.a.a(1, this.a, 0, this.b, this.c);
            this.d.a.b(r0);
        }
    }

    class b implements w1.b {
        b() {
        }

        @Override // com.yy.base.utils.w1.b
        public boolean a(String r7) {
            if (com.yy.base.utils.g.e() == false) goto L6;
            return true;
        L6:
            if (com.yy.appbase.unifyconfig.config.opt.task.a.d() == true) goto L8;
            return false;
        L8:
            if (com.yy.appbase.account.b.n() > 0) goto L10;
        L14:
            return false;
        L10:
            if (com.yy.base.g.d == false) goto L14;
            if (com.yy.base.g.q == true) goto L14;
            return true;
        }

        @Override // com.yy.base.utils.w1.b
        public boolean b(String r7) {
            if (com.yy.base.utils.g.e() == false) goto L6;
            return true;
        L6:
            if (com.yy.appbase.unifyconfig.config.opt.task.a.d() == true) goto L8;
            return false;
        L8:
            if (com.yy.appbase.account.b.n() > 0) goto L10;
        L14:
            return false;
        L10:
            if (com.yy.base.g.d == false) goto L14;
            if (com.yy.base.g.q == true) goto L14;
            return true;
        }

        @Override // com.yy.base.utils.w1.b
        public boolean c() {
            return com.yy.appbase.unifyconfig.config.opt.task.a.d();
        }
    }

    static {
        c = com.yy.base.utils.g.e();
    }

    public c(f r2) {
        super(r2);
        this.b = u.n(true, false);
    }

    private boolean o(boolean r1) {
        return false;
    }

    private boolean p() {
        if (d1.g("global_file_monitor", false) == false) goto L5;
    L6:
        return true;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L6;
        return false;
    }

    private void q(Runnable r4) {
        this.b.execute(r4, 0);
    }

    private static void r(String r6, boolean r7, String r8) {
        if (c == false) goto L13;
        if (r8 != null) goto L6;
        return;
    L6:
        if (r8.contains("webview/projects") == false) goto L9;
        return;
    L9:
        if (r7 == false) goto L11;
        m.d("PerfApm_FileMonitor", "%s isMainThread = %s path %s", new Object[]{r6, Boolean.TRUE, r8});
        return;
    L11:
        m.l("PerfApm_FileMonitor", "%s isMainThread = %s path %s", new Object[]{r6, Boolean.FALSE, r8});
        return;
    }

    private void s(String r8, boolean r9, String r10, int r11) {
        if (c == true) goto L5;
        return;
    L5:
        if (r9 == false) goto L7;
        m.d("PerfApm_FileMonitor", "FileMonitor %s isMainThread = %s path %s size:%d", new Object[]{r8, Boolean.TRUE, r10, Integer.valueOf(r11)});
        return;
    L7:
        m.l("PerfApm_FileMonitor", "FileMonitor %s isMainThread = %s path %s size:%d", new Object[]{r8, Boolean.FALSE, r10, Integer.valueOf(r11)});
    }

    public static void t(Application r0) {
        if (com.yy.base.utils.g.e() == false) goto L5;
    L6:
        w1.H0(new b());
        return;
    L5:
        if (com.yy.appbase.unifyconfig.config.opt.task.a.d() == true) goto L6;
    }

    private boolean u(int r3, String r4) {
        if (r4 != null) goto L4;
        return false;
    L4:
        if (r4.contains("webview/projects") == true) goto L10;
        boolean r0 = u.O();
        q(new a(this, r3, r4, r0));
        boolean r5 = com.yy.base.g.a;
        return r0;
    L10:
        return false;
    }

    @Override // com.yy.base.utils.w1.c
    public void b(String r2, String r3) {
        String r4 = r2 + "<-- onCopyFile -->" + r3;
        boolean r5 = u(4, r4);
        r("onCopyFile", r5, r4);
        if (o(r5) == false) goto L6;
        e0.b("文件复制不允许在主线程!!!!", new Throwable());
        return;
    }

    @Override // com.yy.base.utils.w1.c
    public void d(String r3) {
        String r4 = r3 + "<-- onFileExist -->";
        r("onFileExist", u(11, r4), r4);
    }

    @Override // com.yy.base.utils.w1.c
    public void e(String r2, String r3) {
        String r4 = r2 + " | " + r3;
        boolean r5 = u(3, r4);
        r("onUnZip", r5, r4);
        if (o(r5) == false) goto L6;
        e0.b("文件解压不允许在主线程!!!!", new Throwable());
        return;
    }

    @Override // com.yy.base.utils.w1.c
    public void f(String r2, String r3, String r4) {
        String r5 = r2 + " | " + r3 + " | " + r4;
        r("onRenameFile", u(7, r5), r5);
    }

    @Override // com.yy.base.utils.w1.c
    public void g(String r3) {
        r("onNewFile", u(6, r3), r3);
    }

    @Override // com.yy.base.utils.w1.c
    public void h(String r3) {
        boolean r0 = u(8, r3);
        r("onMd5ForFile", r0, r3);
        if (o(r0) == false) goto L6;
        e0.b("文件md5不允许在主线程!!!!", new Throwable());
        return;
    }

    @Override // com.yy.base.utils.w1.c
    public void i(String r3) {
        r("onCreateDir", u(9, r3), r3);
    }

    @Override // com.yy.base.utils.w1.c
    public void j(String r3, int r4) {
        boolean r0 = u(2, r3);
        s("onReadContentFromFile", r0, r3, r4);
        if (o(r0) == false) goto L6;
        e0.b("文件读取不允许在主线程!!!!", new Throwable());
        return;
    }

    @Override // com.yy.base.utils.w1.c
    public void k(String r3) {
        r("onOpenFile", u(10, r3), r3);
    }

    @Override // com.yy.base.utils.w1.c
    public void l(String r3, int r4) {
        boolean r0 = u(1, r3);
        s("onWriteContentToFile", r0, r3, r4);
        if (o(r0) == false) goto L6;
        e0.b("文件写入不允许在主线程!!!!", new Throwable());
        return;
    }

    @Override // com.yy.base.utils.w1.c
    public void m(String r2, String r3) {
        String r4 = r2 + "<-- onAssetFileAction " + r3 + " -->";
        r("onAssetFileAction", u(12, r4), r4);
    }

    @Override // com.yy.base.utils.w1.c
    public void n(String r3) {
        boolean r0 = u(5, r3);
        r("onDeleteFile", r0, r3);
        o(r0);
    }

    public void v() {
        if (p() == true) goto L5;
    L7:
        c r0 = null;
    L8:
        w1.I0(r0);
        return;
    L5:
        if (this.a == null) goto L7;
        r0 = this;
        goto L8
    }

    public void w() {
        w1.I0(null);
    }
}
