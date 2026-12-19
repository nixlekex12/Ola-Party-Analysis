package com.yy.hiyo.mixmodule.feedback.request.uploadUtil;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hiyo.grace.Grace;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.logger.k;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mixmodule.feedback.reportbug.ReportBug;
import com.yy.hiyo.mixmodule.feedback.request.builder.FeedbackUploadFilePost;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okio.Segment;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class FeedbackUploader {
    private static volatile FeedbackUploader e;
    private volatile Grace a;
    private com.yy.hiyo.mixmodule.feedback.request.builder.f b;
    private final long c;
    private int d;

    public class UploadLogException extends Exception {
        public int code;
        public String desc;
        final /* synthetic */ FeedbackUploader this$0;

        public UploadLogException(FeedbackUploader r2, int r3, String r4) {
            this.this$0 = r2;
            super("upload log fail, code: " + r3 + ", desc: " + r4);
            this.code = r3;
            this.desc = r4;
        }
    }

    class a implements h {
        final /* synthetic */ UploadRequestInfo a;
        final /* synthetic */ com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a b;
        final /* synthetic */ i c;
        final /* synthetic */ FeedbackUploader d;

        /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader$a$a, reason: collision with other inner class name */
        class RunnableC2097a implements Runnable {
            final /* synthetic */ File a;
            final /* synthetic */ a b;

            /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader$a$a$a, reason: collision with other inner class name */
            class C2098a implements com.yy.hiyo.mixmodule.feedback.request.builder.g {
                final /* synthetic */ String a;
                final /* synthetic */ String b;
                final /* synthetic */ long c;
                final /* synthetic */ RunnableC2097a d;

                C2098a(RunnableC2097a r1, String r2, String r3, long r4) {
                    this.d = r1;
                    this.a = r2;
                    this.b = r3;
                    this.c = r4;
                }

                @Override // com.yy.hiyo.mixmodule.feedback.request.builder.g
                public void a(int r12, @Nullable Throwable r13) {
                    if (r13 != null) goto L9;
                    a r14 = this.d.b;
                    FeedbackUploader.f(r14.d, r14.c);
                    com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r2 = this.d.b.b;
                    String r4 = "" + this.d.a + " ## " + this.d.b.a + " ## " + this.a + " ## " + this.b;
                    File r15 = this.d.a;
                    if (r15 != null) goto L7;
                    int r6 = 0;
                L8:
                    r2.g("upload log to platform", r4, 170, r6, (int) (System.currentTimeMillis() - this.c), -1);
                L14:
                    FeedbackUploader.h(this.d.a);
                    return;
                L7:
                    r6 = (int) r15.length();
                    goto L8
                L9:
                    a r3 = this.d.b;
                    FeedbackUploader.g(r3.d, r3.c, 3, r13.toString(), r13);
                    com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r5 = this.d.b.b;
                    String r7 = "" + this.d.a + " ## " + this.d.b.a + " ## " + this.a + " ## " + this.b;
                    File r0 = this.d.a;
                    if (r0 != null) goto L12;
                    int r8 = 0;
                L13:
                    r5.c("upload log to platform", r7, r13, 160, r8, (int) (System.currentTimeMillis() - this.c), -1);
                    goto L14
                L12:
                    r8 = (int) r0.length();
                    goto L13
                }

                @Override // com.yy.hiyo.mixmodule.feedback.request.builder.g
                public void b(int r11) {
                    com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r1 = this.d.b.b;
                    String r3 = "" + this.d.a + " ## " + this.d.b.a + " ## " + this.a + " ## " + this.b;
                    File r0 = this.d.a;
                    if (r0 != null) goto L5;
                    int r5 = 0;
                L6:
                    r1.g("upload file", r3, 150, r5, (int) (System.currentTimeMillis() - this.c), r11);
                    return;
                L5:
                    r5 = (int) r0.length();
                    goto L6
                }
            }

            RunnableC2097a(a r1, File r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r2 = this.b;     // Catch: Exception -> L15
                com.yy.hiyo.mixmodule.feedback.request.builder.f r3 = FeedbackUploader.d(r2.d, r2.a);     // Catch: Exception -> L15
                m.l("FeedbackUploader", "requestBuilder type: " + r3.type(), new Object[0]);     // Catch: Exception -> L15
                long r10 = System.currentTimeMillis();     // Catch: Exception -> L15
                String r4 = FeedbackUploader.e(this.b.d);     // Catch: Exception -> L15
                if (d1.g("useoldfeedback", false) == false) goto L6;
                r4 = "https://isoda-inforeceiver.olaparty.com/userFeedback";
            L6:
                String r5 = BackupHostConfig.h("FeedBack");     // Catch: Exception -> L15
                if (p1.G(r5) == false) goto L9;
                r4 = r5;
            L9:
                String r8 = "requestBuilderInfo: [" + r3.type() + ']';     // Catch: Exception -> L15
                String r9 = "networkName: [" + com.yy.base.utils.network.g.F(com.yy.base.g.b) + "]";     // Catch: Exception -> L15
                com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r6 = this.b.b;     // Catch: Exception -> L15
                String r1 = "" + this.a + " ## " + this.b.a + " ## " + r8 + " ## " + r9;     // Catch: Exception -> L15
                File r12 = this.a;     // Catch: Exception -> L15
                if (r12 != null) goto L12;
                int r13 = 0;
            L13:
                r6.f("begin upload", r1, 130, r13);     // Catch: Exception -> L15
                r3.a(r4, this.a, this.b.a, new C2098a(this, r8, r9, r10));     // Catch: Exception -> L15
                m.l("FeedbackUploader", "collectLogBySize() : Logs packing task finished", new Object[0]);     // Catch: Exception -> L15
                return;
            L12:
                r13 = (int) r12.length();     // Catch: Exception -> L15
            L15:
                e = move-exception;
                a r7 = this.b;
                r7.b.b("compress file exception", String.valueOf(r7.a), e, 140);
                a r11 = this.b;
                FeedbackUploader.g(r11.d, r11.c, 4, e.toString(), e);
            }
        }

        a(FeedbackUploader r1, UploadRequestInfo r2, com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r3, i r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.h
        public void a(File r2) {
            u.q(new RunnableC2097a(this, r2));
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.h
        public void onFail(int r4, String r5) {
            FeedbackUploader.g(this.d, this.c, r4, r5, null);
        }
    }

    class b implements h {
        final /* synthetic */ UploadRequestInfo a;
        final /* synthetic */ i b;
        final /* synthetic */ FeedbackUploader c;

        b(FeedbackUploader r1, UploadRequestInfo r2, i r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.h
        public void a(File r4) {
            ReportBug.a.m(r4, this.a, this.b);
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.h
        public void onFail(int r4, String r5) {
            FeedbackUploader.g(this.c, this.b, r4, r5, null);
        }
    }

    class c implements com.yy.hago.xlog.b {
        final /* synthetic */ List a;
        final /* synthetic */ List b;
        final /* synthetic */ List c;
        final /* synthetic */ UploadRequestInfo d;
        final /* synthetic */ com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a e;
        final /* synthetic */ h f;
        final /* synthetic */ FeedbackUploader g;

        class a implements Runnable {
            final /* synthetic */ c a;

            /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader$c$a$a, reason: collision with other inner class name */
            class RunnableC2099a implements Runnable {
                final /* synthetic */ a a;

                RunnableC2099a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ToastUtils.q(com.yy.base.g.b, x0.k(R.string.feedback_app_log_error), 0);
                }
            }

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                File[] r1 = com.yy.hago.xlog.g.n();
                if (r1 == null) goto L16;
                if (r1.length == 0) goto L16;
                int r3 = r1.length;
                int r4 = 0;
            L8:
                if (r4 >= r3) goto L73;
                File r5 = r1[r4];
                if (r5 == null) goto L14;
                if (r5.isFile() == false) goto L14;
                this.a.a.add(r5);
            L14:
                r4 = r4 + 1;
            L73:
                c r2 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                FeedbackUploader.i(r2.g, r2.a, r2.b, r2.c, r2.d, r2.e);     // Catch: Throwable -> L59 UploadLogException -> L61
                String r6 = null;
                File r7 = null;
                r7 = null;
                if (this.a.c.size() <= 0) goto L35;
                androidx.core.util.d<Integer, String> r8 = k.i().a(this.a.c, Collections.emptyList(), com.yy.appbase.account.b.n());     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r8 == null) goto L30;
                Integer r9 = r8.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r9 == null) goto L30;
                if (r9.intValue() != 0) goto L30;
                if (com.yy.base.utils.f.a(r8.b) == true) goto L30;
                File r10 = new File(r8.b);     // Catch: Throwable -> L59 UploadLogException -> L61
            L36:
                if (r10 != null) goto L38;
            L47:
                c r11 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r12 = r11.e;     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r12 == null) goto L50;
                r12.e("compress file not exist", String.valueOf(r11.d), 120);     // Catch: Throwable -> L59 UploadLogException -> L61
            L50:
                Object[] r13 = new Object[1];     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r10 == null) goto L54;
                r6 = r10.getPath();     // Catch: Throwable -> L59 UploadLogException -> L61
            L54:
                r13[0] = r6;     // Catch: Throwable -> L59 UploadLogException -> L61
                m.l("FeedbackUploader", "upload file no exits: %s", r13);     // Catch: Throwable -> L59 UploadLogException -> L61
            L55:
                r7 = r10;
            L56:
                c r14 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                FeedbackUploader.k(r14.g, r7, r14.f);     // Catch: Throwable -> L59 UploadLogException -> L61
                FeedbackUploader.h(new File(FeedbackUploader.m(this.a.g)));     // Catch: Exception -> L65
                return;
            L38:
                if (r10.exists() == false) goto L47;
                c r15 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r16 = r15.e;     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r16 == null) goto L42;
                r16.e("compress file exist", String.valueOf(r15.d), 100);     // Catch: Throwable -> L59 UploadLogException -> L61
            L42:
                c r17 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                if (FeedbackUploader.j(r17.g, r17.d, r10) == false) goto L55;
                c r18 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r19 = r18.e;     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r19 == null) goto L56;
                r19.f("compress file oversize", String.valueOf(r18.d), 110, (int) r10.length());     // Catch: Throwable -> L59 UploadLogException -> L61
            L30:
                c r20 = this.a;     // Catch: Throwable -> L59 UploadLogException -> L61
                com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r21 = r20.e;     // Catch: Throwable -> L59 UploadLogException -> L61
                if (r21 == null) goto L34;
                r21.e("compress error", String.valueOf(r20.d), 90);     // Catch: Throwable -> L59 UploadLogException -> L61
            L34:
                throw new UploadLogException(this.a.g, 2, "");     // Catch: Throwable -> L59 UploadLogException -> L61
            L35:
                r10 = null;
            L65:
                e = move-exception;
                e.printStackTrace();
                return;
            L59:
                th = move-exception;
                FeedbackUploader.h(new File(FeedbackUploader.m(this.a.g)));     // Catch: Exception -> L70
            L72:
                throw th;
            L70:
                e = move-exception;
                e.printStackTrace();
            L61:
                e = move-exception;
                m.c("FeedbackUploader", "findUploadLogFile fail", e, new Object[0]);     // Catch: Throwable -> L59
                c r0 = this.a;     // Catch: Throwable -> L59
                FeedbackUploader.l(r0.g, r0.f, e.code, e.desc, e);     // Catch: Throwable -> L59
                FeedbackUploader.h(new File(FeedbackUploader.m(this.a.g)));     // Catch: Exception -> L65
                return;
            L16:
                if (com.yy.base.g.f == false) goto L73;
                u.W(new RunnableC2099a(this));
                goto L73
            }
        }

        c(FeedbackUploader r1, List r2, List r3, List r4, UploadRequestInfo r5, com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r6, h r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.hago.xlog.b
        public void a(boolean r1) {
            u.q(new a(this));
        }
    }

    class d implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ FeedbackUploader d;

        d(FeedbackUploader r1, h r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(this.b, this.c);
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ File b;
        final /* synthetic */ FeedbackUploader c;

        e(FeedbackUploader r1, h r2, File r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ i a;
        final /* synthetic */ FeedbackUploader b;

        f(FeedbackUploader r1, i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            i r0 = this.a;
            if (r0 == null) goto L6;
            r0.success();
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ i a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ FeedbackUploader d;

        g(FeedbackUploader r1, i r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            i r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(this.b, this.c);
            return;
        }
    }

    public interface h {
        void a(File r1);

        void onFail(int r1, String r2);
    }

    public interface i {
        void onError(int r1, String r2);

        void success();
    }

    private FeedbackUploader() {
        this.c = d1.n("key_feedback_timeout", 0);
        if (com.yy.base.g.f == false) goto L5;
        int r0 = 6;
    L6:
        this.d = r0;
        return;
    L5:
        r0 = 3;
        goto L6
    }

    private boolean A() {
        if (p1.n(Build.BRAND + Build.DEVICE, "Xiaomikenzo") == false) goto L6;
        return true;
    L6:
        return false;
    }

    private /* synthetic */ void B(float r7, List r8, List r9) {
        int r0 = 0;
    L4:
        if (r0 >= r8.size()) goto L19;
        File r1 = (File) r8.get(r0);
        if (r1 == null) goto L18;
        if (r1.isFile() == false) goto L18;
        boolean r2 = n(r1.getName());
        long r4 = r1.length();
        if (r2 == false) goto L15;
        if ((r7 - r4) < 0.0f) goto L18;
        float r3 = r1.length();
    L17:
        r7 = r7 - r3;
        r9.add(r1);
        goto L18
    L15:
        if ((r7 - (r4 * 0.2f)) < 0.0f) goto L26;
        r3 = r1.length() * 0.2f;
        goto L17
    L26:
        return;
    L18:
        r0 = r0 + 1;
        goto L4
    }

    private /* synthetic */ void C(UploadRequestInfo r1, i r2) {
        F(r1, r2);
    }

    private /* synthetic */ void D(UploadRequestInfo r1, i r2) {
        I(r1, r2);
    }

    private void F(UploadRequestInfo r2, i r3) {
        r(r2, null, new b(this, r2, r3));
    }

    private void G(i r1, int r2, String r3, Throwable r4) {
        u.W(new g(this, r1, r2, r3));
    }

    private void I(UploadRequestInfo r5, i r6) {
        com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r0 = com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.a("feedback3");
        r0.e("begin", String.valueOf(r5), 5);
        r(r5, r0, new a(this, r5, r0, r6));
    }

    private void J(h r1, int r2, String r3, Throwable r4) {
        u.W(new d(this, r1, r2, r3));
    }

    private void K(File r2, h r3) {
        u.W(new e(this, r3, r2));
    }

    private void L(i r2) {
        u.W(new f(this, r2));
    }

    private String N() {
        String r0 = w1.d0();
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        String r2 = File.separator;
        r1.append(r2);
        r1.append("tempLog");
        r1.append(r2);
        return r1.toString();
    }

    private String O() {
        return com.yy.base.utils.filestorage.b.l().d(true, com.yy.base.env.b.a).getAbsolutePath() + File.separator + "uncaught_exception.txt";
    }

    public static /* synthetic */ void a(FeedbackUploader r0, UploadRequestInfo r1, i r2) {
        r0.C(r1, r2);
    }

    public static /* synthetic */ void b(FeedbackUploader r0, UploadRequestInfo r1, i r2) {
        r0.D(r1, r2);
    }

    public static /* synthetic */ void c(FeedbackUploader r0, float r1, List r2, List r3) {
        r0.B(r1, r2, r3);
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.feedback.request.builder.f d(FeedbackUploader r0, UploadRequestInfo r1) {
        return r0.v(r1);
    }

    static /* synthetic */ String e(FeedbackUploader r0) {
        return r0.s();
    }

    static /* synthetic */ void f(FeedbackUploader r0, i r1) {
        r0.L(r1);
    }

    static /* synthetic */ void g(FeedbackUploader r0, i r1, int r2, String r3, Throwable r4) {
        r0.G(r1, r2, r3, r4);
    }

    static /* synthetic */ boolean h(File r0) {
        return p(r0);
    }

    static /* synthetic */ void i(FeedbackUploader r0, List r1, List r2, List r3, UploadRequestInfo r4, com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r5) throws UploadLogException {
        r0.z(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ boolean j(FeedbackUploader r0, UploadRequestInfo r1, File r2) {
        return r0.o(r1, r2);
    }

    static /* synthetic */ void k(FeedbackUploader r0, File r1, h r2) {
        r0.K(r1, r2);
    }

    static /* synthetic */ void l(FeedbackUploader r0, h r1, int r2, String r3, Throwable r4) {
        r0.J(r1, r2, r3, r4);
    }

    static /* synthetic */ String m(FeedbackUploader r0) {
        return r0.N();
    }

    private boolean n(String r2) {
        if (r2.endsWith(".zip") == false) goto L5;
        return true;
    L5:
        if (r2.endsWith(".7z") == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean o(@NonNull UploadRequestInfo r8, File r9) {
        if (r8.mUploadRequestType != 1) goto L5;
        return false;
    L5:
        long r3 = (long) (((double) ((r8.mUploadSizeMB * 1024.0f) * 1024.0f)) * 1.1d);
        long r10 = r9.length();
        if (r10 <= r3) goto L9;
        m.l("FeedbackUploader", "upload file sizes: %d bigger maxSize: %d", new Object[]{Long.valueOf(r10), Long.valueOf(r3)});
        return true;
    L9:
        return false;
    }

    private static boolean p(File r5) {
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r5.isDirectory() == false) goto L19;
        String[] r0 = r5.list();
        if (r0 == null) goto L19;
        if (r0.length <= 0) goto L19;
        int r2 = 0;
    L13:
        if (r2 >= r0.length) goto L19;
        if (p(new File(r5, r0[r2])) == false) goto L16;
        r2 = r2 + 1;
        goto L13
    L16:
        return false;
    L19:
        return r5.delete();
    }

    private void q(@NonNull List<File> r18, @NonNull final List<File> r19, long r20, long r22, final float r24) {
        final List<File> r1 = r18;
        Runnable r4 = new com.yy.hiyo.mixmodule.feedback.request.uploadUtil.c(this, r24, r1, r19);
        if (r20 > 0) goto L7;
        r4.run();
        return;
    L7:
        if (r22 > r20) goto L9;
        long r5 = r20 + 8640000;
    L10:
        SimpleDateFormat r7 = new SimpleDateFormat("yyyy_MM_dd_HH_mm", Locale.US);
        Calendar r8 = Calendar.getInstance();
        r8.setTimeInMillis(r20 * 1000);
        String r11 = r7.format(r8.getTime());
        r8.setTimeInMillis(r5 * 1000);
        String r6 = r7.format(r8.getTime());
        int r9 = r18.size() - 1;
        float r10 = r24;
    L11:
        if (r9 < 0) goto L60;
        File r12 = r1.get(r9);
        if (r12 == null) goto L58;
        if (TextUtils.isEmpty(r12.getName()) == true) goto L58;
        String r13 = r12.getName();
        int r14 = 0;
        byte r15 = 0;
        byte r16 = 0;
        int r17 = -1;
    L19:
        if (r14 >= r13.length()) goto L46;
        char r21 = r13.charAt(r14);
        if (r17 < 0) goto L23;
    L27:
        if (r17 < 0) goto L45;
        int r110 = r14 - r17;
        if (r110 >= r11.length()) goto L46;
        char r2 = r11.charAt(r110);
        char r111 = r6.charAt(r110);
        if (r21 == r2) goto L37;
        if (r15 != 0) goto L37;
        if (r21 <= r2) goto L36;
        r15 = 1;
        goto L37
    L36:
        r15 = -1;
    L37:
        if (r21 == r111) goto L42;
        if (r16 != 0) goto L42;
        if (r21 <= r111) goto L41;
        r16 = 1;
        goto L42
    L41:
        r16 = -1;
    L42:
        if (r15 == 0) goto L45;
        if (r16 != 0) goto L46;
    L45:
        r14 = r14 + 1;
        goto L19
    L23:
        if (r21 < '0') goto L27;
        if (r21 > '9') goto L27;
        r17 = r14;
    L46:
        if (r15 < 0) goto L58;
        if (r16 > 0) goto L58;
        boolean r3 = n(r13);
        long r112 = r12.length();
        if (r3 == false) goto L55;
        if ((r10 - r112) < 0.0f) goto L58;
        float r23 = r12.length();
    L57:
        r10 = r10 - r23;
        r19.add(r12);
        goto L58
    L55:
        if ((r10 - (r112 * 0.2f)) < 0.0f) goto L60;
        r23 = r12.length() * 0.2f;
    L58:
        r9 = r9 - 1;
        r1 = r18;
    L60:
        if (r10 != r24) goto L77;
        r4.run();
        return;
    L77:
        return;
    L9:
        r5 = r22;
        goto L10
    }

    private void r(UploadRequestInfo r10, @androidx.annotation.Nullable com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r11, h r12) {
        com.yy.hago.xlog.g.h(new c(this, new ArrayList(), new ArrayList(), new ArrayList(), r10, r11, r12));
    }

    private String s() {
        return "https://imobfeedback-report.olaparty.com/userFeedbackSec";
    }

    @androidx.annotation.Nullable
    private Grace t() {
        if (this.a != null) goto L17;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if (this.a != null) goto L11;
        Grace.a r0 = com.yy.base.okhttp.g.r().R();     // Catch: Throwable -> L13
        long r1 = this.c;     // Catch: Throwable -> L13
        if (r1 <= 1000) goto L10;
        r0.h(r1).A(this.c).y(this.c);     // Catch: Throwable -> L13
    L10:
        this.a = r0.f();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
    L17:
        return this.a;
    }

    public static FeedbackUploader u() {
        if (e != null) goto L15;
        monitor-enter(FeedbackUploader.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = new FeedbackUploader();     // Catch: Throwable -> L11
    L9:
        monitor-exit(FeedbackUploader.class);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    private com.yy.hiyo.mixmodule.feedback.request.builder.f v(@NonNull UploadRequestInfo r4) {
        int r5 = r4.mUploadRequestType;
        if (r5 == 1) goto L18;
        if (r5 == 2) goto L16;
        com.yy.hiyo.mixmodule.feedback.request.builder.f r6 = this.b;
        if (r6 == null) goto L10;
        return r6;
    L10:
        if (y0.b() != 1) goto L12;
        com.yy.hiyo.mixmodule.feedback.request.builder.f r7 = new com.yy.hiyo.mixmodule.feedback.request.builder.d(t(), this.c);
    L13:
        this.b = r7;
        return this.b;
    L12:
        r7 = new FeedbackUploadFilePost(t(), this.c);
        goto L13
    L16:
        return new FeedbackUploadFilePost(t(), this.c);
    L18:
        return new com.yy.hiyo.mixmodule.feedback.request.builder.d(t(), this.c);
    }

    private long w() {
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L5
        return ((long) r1.getAvailableBlocks()) * r1.getBlockSize();
    L5:
        e = move-exception;
        m.c("FeedbackUploader", "getSDFreeSize fail", e, new Object[0]);
        return 0;
    }

    private File x() {
        File[] r0 = new File(com.yy.base.utils.filestorage.b.l().d(false, CrashHianalyticsData.EVENT_ID_CRASH).getAbsolutePath()).listFiles();
        if (r0 != null) goto L5;
    L23:
        return null;
    L5:
        if (r0.length == 0) goto L23;
        ArrayList r3 = new ArrayList();
        int r4 = r0.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L14;
        File r6 = r0[r5];
        if (r6.getName().endsWith(".dmp") == false) goto L12;
        r3.add(r6);
    L12:
        r5 = r5 + 1;
        goto L8
    L14:
        if (r3.isEmpty() == false) goto L16;
        return null;
    L16:
        File r1 = (File) r3.get(0);
        Iterator r2 = r3.iterator();
    L18:
        if (r2.hasNext() == false) goto L22;
        File r7 = (File) r2.next();
        if (r7.lastModified() <= r1.lastModified()) goto L18;
        r1 = r7;
        goto L18
    L22:
        return r1;
    }

    private void z(List<File> r21, List<File> r22, List<File> r23, UploadRequestInfo r24, @androidx.annotation.Nullable com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r25) throws UploadLogException {
        if (r25 == null) goto L5;
        r25.e("begin transaction", String.valueOf(r24), 10);
    L5:
        if (r24 != null) goto L7;
    L92:
        if (r25 == null) goto L109;
        r25.e("has been request", String.valueOf(r24), 20);
        return;
    L109:
        return;
    L7:
        if (r24.hasReport == true) goto L92;
        r24.hasReport = true;
        int r13 = (((int) r24.mUploadSizeMB) * Segment.SHARE_MINIMUM) * Segment.SHARE_MINIMUM;
        String r14 = N();
        if (com.yy.base.utils.f.a(r24.mImagePath) == false) goto L12;
    L14:
        m.l("FeedbackUploader", "collectLogBySize() : collecting UNCAUGHT_EXCEPTIONS log", new Object[0]);
        File r1 = new File(O());
        if (r1.exists() == false) goto L17;
        r23.add(r1);
        m.l("FeedbackUploader", "uncaughtExceptionFile exist:%s", new Object[]{r1.getAbsolutePath()});
    L18:
        File r2 = x();
        if (r2 == null) goto L22;
        r23.add(r2);
    L22:
        if (r25 == null) goto L28;
        StringBuilder r3 = new StringBuilder();
        Iterator<File> r4 = r23.iterator();
    L25:
        if (r4.hasNext() == false) goto L27;
        r3.append(r4.next().getName());
        r3.append(',');
        goto L25
    L27:
        r25.e("img and dump", r3.toString() + " ## " + r24, 30);
    L28:
        m.l("FeedbackUploader", "collectLogBySize() : collecting normal logs around this time point(" + r24.mUploadStartTime + ")", new Object[0]);
        q(r21, r22, r24.mLogStartTime, r24.mLogEndTime, (float) r13);
        if (r25 == null) goto L36;
        StringBuilder r5 = new StringBuilder();
        Iterator<File> r6 = r22.iterator();
    L32:
        if (r6.hasNext() == false) goto L34;
        r5.append(r6.next().getName());
        r5.append(',');
        goto L32
    L34:
        r25.e("log file", r5.toString() + " ## " + r24, 40);
    L36:
        if (w() > r13) goto L41;
        if (r25 == null) goto L40;
        r25.e("no space", String.valueOf(r24), 50);
    L40:
        throw new UploadLogException(this, 1, "");
    L41:
        File r0 = new File(r14);
        if (r0.exists() == true) goto L44;
    L48:
        m.l("FeedbackUploader", "collectLogBySize() : Logs packing task started", new Object[0]);
        if (r25 == null) goto L51;
        r25.e("copy and compress start", String.valueOf(r24), 70);
    L51:
        boolean r7 = A();
        if (r22.size() <= 0) goto L70;
        Iterator<File> r8 = r22.iterator();
    L55:
        if (r8.hasNext() == false) goto L70;
        File r9 = r8.next();
        if (r7 == false) goto L59;
    L68:
        r23.add(r9);
        goto L55
    L59:
        if (n(r9.getName()) == false) goto L68;
        if (r9.length() >= 200) goto L63;
        r9.delete();     // Catch: Exception -> L65
        goto L55
    L63:
        k.i().d(r9, r14);     // Catch: Exception -> L65
    L65:
        e = move-exception;
        m.c("FeedbackUploader", "printStackTrace", e, new Object[0]);
    L70:
        File[] r10 = new File(r14).listFiles();
        if (r10 == null) goto L80;
        int r11 = r10.length;
        int r15 = 0;
    L73:
        if (r15 >= r11) goto L80;
        File r12 = r10[r15];
        if (r23.contains(r12) == true) goto L79;
        if (r12.isFile() == false) goto L79;
        r23.add(r12);
    L79:
        r15 = r15 + 1;
    L80:
        if (r25 == null) goto L87;
        StringBuilder r16 = new StringBuilder();
        Iterator<File> r17 = r23.iterator();
    L83:
        if (r17.hasNext() == false) goto L85;
        r16.append(r17.next().getName());
        r16.append(',');
        goto L83
    L85:
        r25.e("tobe compress file", r16.toString(), 80);
    L87:
        if (TextUtils.isEmpty(r24.perfPath) == true) goto L107;
        File r18 = new File(r24.perfPath);
        if (r18.exists() == false) goto L108;
        r23.add(r18);
        return;
    L108:
        return;
    L107:
        return;
    L44:
        if (r0.isDirectory() == false) goto L48;
        if (r25 == null) goto L47;
        r25.e("delete temp file", String.valueOf(r24), 60);
    L47:
        p(r0);
        goto L48
    L17:
        m.l("FeedbackUploader", "uncaughtExceptionFile not exist:%s", new Object[]{r1.getAbsolutePath()});
        goto L18
    L12:
        if (new File(r24.mImagePath).exists() == false) goto L14;
        r23.add(new File(r24.mImagePath));
        goto L14
    }

    public void E(final UploadRequestInfo r2, final i r3) {
        u.q(new com.yy.hiyo.mixmodule.feedback.request.uploadUtil.b(this, r2, r3));
    }

    public void H(final UploadRequestInfo r2, final i r3) {
        u.q(new com.yy.hiyo.mixmodule.feedback.request.uploadUtil.d(this, r2, r3));
    }

    public void M(int r1) {
        this.d = r1;
    }

    public int y() {
        return this.d;
    }
}
