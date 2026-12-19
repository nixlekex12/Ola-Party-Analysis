package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.plugin;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.UnzipError;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.plugin.a {

    class a implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        a(b r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.d(this.c, this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.plugin.b$b, reason: collision with other inner class name */
    class RunnableC2659b implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        final /* synthetic */ int b;
        final /* synthetic */ Throwable c;
        final /* synthetic */ int d;
        final /* synthetic */ b f;

        RunnableC2659b(b r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, int r3, Throwable r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.o("state", 4);
            int r0 = this.b;
            if (r0 < 0) goto L5;
            this.a.o("errortype", r0);
        L5:
            Throwable r1 = this.c;
            if (r1 == null) goto L8;
            this.a.q("errorinfo", r1.toString());
        L8:
            com.yy.mobile.backgroundprocess.services.downloadcenter.service.b r2 = this.f.c;
            if (r2 == null) goto L12;
            r2.c(this.a, this.d);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        c(b r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.o("state", 5);
            com.yy.mobile.backgroundprocess.services.downloadcenter.service.b r0 = this.c.c;
            if (r0 == null) goto L6;
            r0.c(this.a, this.b);
            return;
        }
    }

    public b(com.yy.mobile.backgroundprocess.services.downloadcenter.service.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.service.b r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ void d(b r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, int r2) {
        r0.g(r1, r2);
    }

    private void e(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r10, int r11, int r12, Throwable r13) {
        Object[] r0 = new Object[3];
        String r1 = "";
        if (r10 == null) goto L5;
        String r2 = r10.toString();
    L6:
        r0[0] = r2;
        r0[1] = Integer.valueOf(r12);
        if (r13 == null) goto L9;
        r1 = r13.toString();
    L9:
        r0[2] = r1;
        m.d("DifferenceCombinationPlugin", "notifyError task:%s, errorType:%d, error:%s!", r0);
        if (r10.b("incremental_deletepatch_when_error") == true) goto L12;
    L14:
        u.W(new RunnableC2659b(this, r10, r12, r13, r11));
        return;
    L12:
        if (r12 == 22) goto L14;
        w1.B(new File(r10.i("path"), r10.i("filename")));
        goto L14
    L5:
        r2 = "";
        goto L6
    }

    private void f(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r7, int r8) {
        if (r7.e("unzip") != 1) goto L5;
        boolean r0 = true;
    L6:
        String r3 = r7.d("incremental_composedfile");
        m.l("DifferenceCombinationPlugin", "notifySucess task:%s, composedFilePath:%s!", new Object[]{r7.toString(), r3});
        if (r0 == true) goto L14;
    L9:
        u.W(new c(this, r7, r8));     // Catch: UnzipError -> L11
        return;
    L11:
        e = move-exception;
        e(r7, r8, 26, e);
        return;
    L14:
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.m(r3, r3);     // Catch: UnzipError -> L11
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    private void g(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r12, int r13) {
        String r0 = r12.d("incremental_oldfile");
        String r1 = r12.d("incremental_oldfilemd5");
        String r2 = r12.d("incremental_composedfile");
        String r3 = r12.d("incremental_composedfilemd5");
        m.l("DifferenceCombinationPlugin", "startCompose oldFilePath:%s,oldFileMd5:%s,composedFilePath:%s,composedFileMd5:%s!", new Object[]{r0, r1, r2, r3});
        File r4 = new File(r0);
        File r5 = new File(r12.i("path"), r12.i("filename"));
        File r8 = new File(r2);
        String r10 = null;
        if (r4.isDirectory() == false) goto L5;
    L44:
        int r6 = 20;
    L45:
        e(r12, r13, r6, null);
        return;
    L5:
        if (r4.exists() == false) goto L44;
        if (r5.isDirectory() == false) goto L10;
    L43:
        r6 = 22;
        goto L45
    L10:
        if (r5.exists() == false) goto L43;
        if (p1.E(r2) == false) goto L15;
        r6 = 23;
        goto L45
    L15:
        int r7 = 24;
        int r9 = downloader.bspatch.a.a(r4, r8, r5, 0);     // Catch: Throwable -> L18
    L20:
        if (r9 == 1) goto L24;
        if (r9 == (-1)) goto L52;
        e = new Exception("Compose Happen File error, code:" + r9);
    L23:
        e(r12, r13, r7, e);
        return;
    L52:
        return;
    L24:
        r7 = 25;
        String r11 = n0.e(r8);     // Catch: Exception -> L41
        if (p1.k(r11, r3) == false) goto L29;
        w1.B(r4);     // Catch: Exception -> L41
        w1.B(r5);     // Catch: Exception -> L41
        f(r12, r13);     // Catch: Exception -> L41
        return;
    L29:
        if (p1.G(r1) == false) goto L35;
        r10 = n0.e(r4);     // Catch: Exception -> L32
    L32:
        e = move-exception;
        m.e("DifferenceCombinationPlugin", e);     // Catch: Exception -> L41
    L35:
        if (r10 != null) goto L37;
    L39:
        e(r12, r13, 25, new Exception("md5ToCompare:" + r3 + ", but file md5:" + r11));     // Catch: Exception -> L41
        return;
    L37:
        if (p1.k(r10, r1) == true) goto L39;
        e(r12, r13, 21, new Exception("md5ToCompare:" + r1 + ", but file md5:" + r10));     // Catch: Exception -> L41
        return;
    L41:
        e = e;
    L18:
        th = move-exception;
        e(r12, r13, 24, th);
        r9 = -1;
        goto L20
    }

    @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.b
    public boolean c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r6, int r7) {
        if (r6 != null) goto L5;
    L12:
        return false;
    L5:
        if (r6.b("incremental_download") == false) goto L12;
        if (r6.f("state", 1) == 5) goto L10;
        return false;
    L10:
        r6.o("state", 3);
        u.q(new a(this, r6, r7));
        return true;
    }
}
