package com.yy.hiyo.mixmodule.feedback;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.dns.HTTPDnsUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.appbase.ui.country.CountrySelectWindow;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.j1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ReportAppealBean;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.im.base.FeedbackBean;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.UploadRequestInfo;
import ikxd.informAgainst.FeedbackNotify;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class g extends com.yy.framework.core.l implements r {
    private static boolean q;
    private static boolean r;
    private static boolean s;
    private static volatile boolean t;
    private static volatile boolean u;
    private FeedbackWindow a;
    private long b;
    private CountrySelectWindow c;
    private final com.yy.appbase.ui.country.a d;
    private String f;
    private final com.yy.appbase.service.callback.m g;
    private boolean h;
    private boolean i;
    private ReportRepealController j;
    private int k;
    private String l;
    private String m;
    private final Runnable n;
    private final com.yy.hiyo.login.base.j o;
    private final com.yy.hiyo.login.base.b p;

    class a implements FeedbackUploader.i {
        final /* synthetic */ g a;

        /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.g$a$a, reason: collision with other inner class name */
        class RunnableC2093a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2093a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("FeedbackController", "onReportBug success!", new Object[0]);
                j1.e(g.HO(this.a.a), "提bug成功，谢谢");
                g.IO(this.a.a).a();
                this.a.a.sendMessage(com.yy.hiyo.mixmodule.base.b.j);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;

            b(a r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("FeedbackController", "onfeedback onError!", new Object[0]);
                g.JO(this.b.a).a();
                if (this.a == 2) goto L5;
            L7:
                Context r0 = g.MO(this.b.a);
                int r1 = R.string.feedback_error;
            L8:
                j1.e(r0, x0.k(r1));
                return;
            L5:
                if (com.yy.base.g.f == false) goto L7;
                r0 = g.KO(this.b.a);
                r1 = R.string.feedback_compress_log_fail;
                goto L8
            }
        }

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void onError(int r1, String r2) {
            u.Z(g.GO(this.a));
            u.W(new b(this, r1));
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void success() {
            u.Z(g.GO(this.a));
            u.W(new RunnableC2093a(this));
        }
    }

    class b implements FeedbackUploader.i {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ g d;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j1.e(g.NO(this.a.d), x0.k(R.string.short_tips_feedback_success));
                g.OO(this.a.d).a();
                this.a.d.sendMessage(com.yy.hiyo.mixmodule.base.b.j);
                if (g.PO(this.a.d) == false) goto L6;
                this.a.d.sendMessage(com.yy.hiyo.login.base.k.c, 3, -1, null);
                g.QO(this.a.d, false);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.g$b$b, reason: collision with other inner class name */
        class RunnableC2094b implements Runnable {
            final /* synthetic */ b a;

            RunnableC2094b(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j1.e(g.VO(this.a.d), x0.k(R.string.feedback_success));
                g.WO(this.a.d).a();
                this.a.d.sendMessage(com.yy.hiyo.mixmodule.base.b.j);
                if (g.PO(this.a.d) == false) goto L6;
                this.a.d.sendMessage(com.yy.hiyo.login.base.k.c, 3, -1, null);
                g.QO(this.a.d, false);
                return;
            }
        }

        b(g r1, int r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void onError(int r8, String r9) {
            u.Z(g.GO(this.d));
            u.W(new RunnableC2094b(this));
            g r0 = this.d;
            g.SO(r0, this.a, this.b, this.c, "", "", g.RO(r0).a);
            g r10 = this.d;
            g.UO(r10, g.TO(r10));
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void success() {
            com.yy.base.logger.m.l("FeedbackController", "uploadRepeal success", new Object[0]);
            u.Z(g.GO(this.d));
            u.W(new a(this));
            g r1 = this.d;
            g.SO(r1, this.a, this.b, this.c, "", "", g.RO(r1).a);
            g r0 = this.d;
            g.UO(r0, g.TO(r0));
        }
    }

    class c implements FeedbackUploader.i {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.yy.hiyo.wallet.base.feedback.a b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ g f;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(a r0, com.yy.hiyo.channel.base.l r1) {
                r0.f(r1);
            }

            public static /* synthetic */ com.yy.hiyo.channel.base.service.j b(Unit r0) {
                return d(r0);
            }

            public static /* synthetic */ void c(com.yy.hiyo.channel.base.service.j r0) {
                e(r0);
            }

            private static /* synthetic */ com.yy.hiyo.channel.base.service.j d(Unit r0) {
                com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
                Objects.requireNonNull(r1);
                return r1.T0();
            }

            private static /* synthetic */ void e(com.yy.hiyo.channel.base.service.j r3) {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gangupfeedback_submit").p("room_id", r3.e()).p("gid", r3.R2().yf().getPluginId()).p("User_role", String.valueOf(r3.t3().d4())));
            }

            private /* synthetic */ void f(com.yy.hiyo.channel.base.l r5) {
                com.yy.hiyo.channel.base.service.j r6 = r5.T0();
                if (r6 != null) goto L5;
                return;
            L5:
                if (g.aP(this.a.f) == null) goto L10;
                String r0 = r6.s3().T2();
                com.yy.base.logger.m.l("FeedbackController", "唤起游戏 gotoGame pkgName: " + r0, new Object[0]);
                r6.s3().j6(true);
                g.cP(this.a.f).startActivity(g.bP(this.a.f).getPackageManager().getLaunchIntentForPackage(r0));
                return;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("FeedbackController", "onfeedback success! silent: %b", new Object[]{Boolean.valueOf(this.a.a)});
                c r0 = this.a;
                if (r0.a == false) goto L7;
                com.yy.hiyo.wallet.base.feedback.a r1 = r0.b;
                if (r1 == null) goto L20;
                r1.onSuccess();
                return;
            L20:
                return;
            L7:
                com.yy.hiyo.wallet.base.feedback.a r2 = r0.b;
                if (r2 == null) goto L10;
                r2.onSuccess();
            L11:
                g.ZO(this.a.f).a();
                this.a.f.sendMessage(com.yy.hiyo.mixmodule.base.b.j);
                c r3 = this.a;
                g r4 = r3.f;
                g.SO(r4, r3.c, r3.d, r3.e, "", "", g.RO(r4).a);
                if (g.TO(this.a.f) != 13) goto L14;
            L15:
                com.yy.base.taskexecutor.job.a.e(Unit.a).f(new com.yy.hiyo.mixmodule.feedback.h()).c(new com.yy.hiyo.mixmodule.feedback.i()).g();
            L17:
                if (g.TO(this.a.f) != 13) goto L22;
                ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.l.class, new com.yy.hiyo.mixmodule.feedback.j(this));
                return;
            L22:
                return;
            L14:
                if (g.TO(this.a.f) != 12) goto L17;
            L10:
                j1.e(g.YO(r0.f), x0.k(R.string.short_tips_feedback_success));
                goto L11
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ c c;

            b(c r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("FeedbackController", "onfeedback onError errorCode:%d errorDes:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                c r1 = this.c;
                if (r1.a == false) goto L7;
                com.yy.hiyo.wallet.base.feedback.a r0 = r1.b;
                if (r0 == null) goto L16;
            L6:
                r0.onError(this.a, this.b);
                return;
            L16:
                return;
            L7:
                g.dP(r1.f).a();
                if (this.a == 2) goto L10;
            L12:
                Context r2 = g.fP(this.c.f);
                int r3 = R.string.feedback_error;
            L13:
                j1.e(r2, x0.k(r3));
                r0 = this.c.b;
                if (r0 != null) goto L6;
                return;
            L10:
                if (com.yy.base.g.f == false) goto L12;
                r2 = g.eP(this.c.f);
                r3 = R.string.feedback_compress_log_fail;
                goto L13
            }
        }

        c(g r1, boolean r2, com.yy.hiyo.wallet.base.feedback.a r3, int r4, String r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void onError(int r2, String r3) {
            u.W(new b(this, r2, r3));
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void success() {
            u.W(new a(this));
            g r0 = this.f;
            g.UO(r0, g.TO(r0));
        }
    }

    class d implements com.yy.appbase.service.callback.m {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r2) {
            if (g.wO(this.a, r2) == false) goto L6;
            g.xO(this.a, r2);
            return;
        L6:
            if (g.LO(this.a) != null) goto L8;
            return;
        L8:
            if (p1.G(r2) == false) goto L13;
            g.LO(this.a).xc(r2);
            return;
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ g b;

        class a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.oos.b
            public void b(UploadObjectRequest r3, int r4, Exception r5) {
                if (g.LO(this.a.b) == null) goto L5;
                g.LO(this.a.b).hideProgress();
            L5:
                ToastUtils.m(com.yy.base.g.b, R.string.tips_feedback_video_report_fail, 0);
                com.yy.base.logger.m.l("FeedbackController", "上传视频失败，错误码:%s, 错误:%s", new Object[]{Integer.valueOf(r4), r5});
            }

            @Override // com.yy.appbase.service.oos.b
            public /* synthetic */ boolean c() {
                return com.yy.appbase.service.oos.a.a(this);
            }

            @Override // com.yy.appbase.service.oos.b
            public void d(UploadObjectRequest r4) {
                if (g.LO(this.a.b) == null) goto L5;
                g.LO(this.a.b).hideProgress();
            L5:
                com.yy.base.logger.m.l("FeedbackController", "上传视频:%s", new Object[]{r4.mUrl});
                if (g.LO(this.a.b) != null) goto L8;
                return;
            L8:
                if (p1.G(this.a.a) == false) goto L12;
                g.LO(this.a.b).Bc(this.a.a, r4.mUrl);
                return;
            }
        }

        e(g r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = g.XO(this.b, "feedback/video/", this.a, ".mp4");
            if (com.yy.base.utils.r.e(r0) == true) goto L6;
            ((y) ServiceManagerProxy.c().U(y.class)).bf(r0, this.a, new a(this));
            return;
        L6:
            if (g.LO(this.b) == null) goto L10;
            g.LO(this.b).hideProgress();
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ g a;

        f(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.gP(this.a) != null) goto L5;
            return;
        L5:
            if (g.hP(this.a).m() == false) goto L9;
            g.iP(this.a).a();
            j1.e(g.jP(this.a), x0.k(R.string.feedback_error));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.g$g, reason: collision with other inner class name */
    class C2095g extends u.i {
        final /* synthetic */ g a;

        C2095g(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.sendMessageSync(com.yy.hiyo.mixmodule.base.b.s);
        }
    }

    class h implements Runnable {
        final /* synthetic */ g a;

        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ boolean b;
            final /* synthetic */ boolean c;
            final /* synthetic */ h d;

            a(h r1, boolean r2, boolean r3, boolean r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r1 = "ping";
                if (this.a == false) goto L6;
                g.nP(com.yy.base.utils.network.g.Z("m.facebook.com"));
                r1 = "ping facebook:" + (g.mP() ? 1 : 0);
            L6:
                if (this.b == false) goto L9;
                g.zO(com.yy.base.utils.network.g.Z("www.baidu.com"));
                r1 = r1 + " baidu:" + (g.yO() ? 1 : 0);
            L9:
                if (this.c == false) goto L11;
                g.BO(com.yy.base.utils.network.g.Z("www.google.com"));
                r1 = r1 + " google:" + (g.AO() ? 1 : 0);
            L11:
                com.yy.base.logger.m.d("FeedbackController", r1, new Object[0]);
                g.lP(false);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ h b;

            b(h r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder r2 = new StringBuilder("dns ips:");     // Catch: Exception -> L9
                Iterator<String> r3 = HTTPDnsUtils.INSTANCE.lookupAsString(this.a).iterator();     // Catch: Exception -> L9
            L5:
                if (r3.hasNext() == false) goto L7;
                String r4 = r3.next();     // Catch: Exception -> L9
                r2.append(" ");     // Catch: Exception -> L9
                r2.append(r4);     // Catch: Exception -> L9
                goto L5
            L7:
                com.yy.base.logger.m.d("FeedbackController", r2.toString(), new Object[0]);     // Catch: Exception -> L9
            L11:
                g.DO(false);
                return;
            L9:
                e = move-exception;
                com.yy.base.logger.m.e("FeedbackController", e);
                goto L11
            }
        }

        class c implements Runnable {
            final /* synthetic */ h a;

            c(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hago.xlog.g.g();
            }
        }

        h(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r1 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
            int r2 = com.yy.base.utils.network.g.G(com.yy.base.g.b);
            String r3 = com.yy.base.utils.network.g.H(com.yy.base.g.b);
            String r4 = com.yy.base.utils.network.g.C(com.yy.base.g.b);
            String r5 = SystemUtils.g();
            String r6 = Build.MODEL;
            String r7 = Build.MANUFACTURER;
            String r8 = com.yy.base.guid.a.a().a();
            String r9 = UriProvider.n();
            boolean r10 = com.yy.hiyo.proto.r.o().v();
            boolean r11 = HTTPDnsUtils.INSTANCE.isSmartResolveEnable();
            long r12 = com.yy.appbase.account.b.n();
            if (r12 > 0) goto L5;
        L8:
            boolean r14 = true;
        L9:
            if (r1 == true) goto L11;
        L13:
            boolean r0 = false;
        L15:
            if (r1 != true) goto L18;
            if (r14 == true) goto L18;
            boolean r15 = true;
        L19:
            com.yy.appbase.service.app.a r19 = (com.yy.appbase.service.app.a) ServiceManagerProxy.getService(com.yy.appbase.service.app.a.class);
            boolean r20 = r0;
            Object[] r13 = new Object[12];
            r13[0] = VersionUtils.f();
            r13[1] = CommonHttpHeader.getOsVer();
            r13[2] = r8;
            r13[3] = Integer.valueOf(r1 ? 1 : 0);
            r13[4] = Integer.valueOf(r2);
            r13[5] = r3;
            r13[6] = r4;
            r13[7] = r5;
            r13[8] = r6;
            r13[9] = r7;
            if (r19 == null) goto L22;
            String r16 = r19.xm();
        L23:
            r13[10] = r16;
            r13[11] = TimeZone.getDefault().getDisplayName();
            com.yy.base.logger.m.d("FeedbackController", "appver:%s,osVer:%srun info guid:%s,netok:%d,netType:%d,simOp:%s,netOp:%s,\nlangC:%s,dModel:%s,Carrier:%s,branch:%s,timeZone:%s", r13);
            if (r12 > 0) goto L26;
            com.yy.base.logger.m.d("FeedbackController", "run info registerHost:%s useDns:%d uid:%s wsConnect:%d installF:%d", new Object[]{r9, Integer.valueOf(r11 ? 1 : 0), String.valueOf(r12), Integer.valueOf(r10 ? 1 : 0), 0});
        L28:
            if (g.kP() == true) goto L33;
            if (r14 == true) goto L32;
            if (r15 == true) goto L32;
            if (r20 == false) goto L33;
        L32:
            boolean r17 = true;
            g.lP(true);
            h r18 = this;
            u.q(new a(r18, r14, r15, r20));
        L34:
            if (r11 == true) goto L36;
        L40:
            u.r(new c(r18), 10000);
            return;
        L36:
            if (p1.G(r9) == false) goto L40;
            if (g.CO() == true) goto L40;
            g.DO(r17);
            u.q(new b(r18, r9));
        L33:
            r17 = true;
            r18 = this;
            goto L34
        L26:
            com.yy.base.logger.m.d("FeedbackController", "run info registerHost:%s useDns:%d uid:%s wsConnect:%d", new Object[]{r9, Integer.valueOf(r11 ? 1 : 0), String.valueOf(r12), Integer.valueOf(r10 ? 1 : 0)});
            goto L28
        L22:
            r16 = "";
        L18:
            r15 = false;
            goto L19
        L11:
            if (p1.n(SystemUtils.e(), "CN") == true) goto L13;
            r0 = true;
            goto L15
        L5:
            if (com.yy.appbase.account.b.r() == true) goto L8;
            r14 = false;
            goto L9
        }
    }

    class i implements com.yy.socialplatformbase.callback.g {
        final /* synthetic */ g a;

        class a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ i b;

            /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.g$i$a$a, reason: collision with other inner class name */
            class C2096a implements com.yy.appbase.user.a {
                final /* synthetic */ a a;

                C2096a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.appbase.user.a
                public void b(ArrayList<com.yy.appbase.data.p> r3) {
                    if (r3 == null) goto L5;
                    com.yy.base.logger.m.l("Llll", r3.toString(), new Object[0]);
                    return;
                }

                @Override // com.yy.appbase.user.a
                public void c(String r1, Exception r2) {
                }
            }

            a(i r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.appbase.user.b.c((g0) this.b.a.getServiceManager().U(g0.class), this.a, new C2096a(this));
            }
        }

        class b implements Runnable {
            final /* synthetic */ i a;

            b(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.EO(this.a.a);
            }
        }

        i(g r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void a(int r2, Exception r3) {
            com.yy.base.logger.m.e("FeedbackController", r3);
            if (r2 != 101) goto L6;
            u.W(new b(this));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void b(ArrayList<com.yy.socialplatformbase.data.f> r2) {
            u.W(new a(this, r2));
        }
    }

    class j extends com.yy.hiyo.login.base.j {
        final /* synthetic */ g d;

        j(g r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r1) {
            g.FO(this.d);
        }
    }

    class k implements com.yy.hiyo.login.base.b {
        final /* synthetic */ g a;

        class a implements Runnable {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.FO(this.a.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ k a;

            b(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        k(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r1, Exception r2) {
            u.W(new b(this));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            u.W(new a(this));
        }
    }

    static {
    }

    public g(com.yy.framework.core.m r1) {
        super(r1);
        this.d = com.yy.appbase.ui.country.a.a();
        this.g = new d(this);
        this.h = false;
        this.i = false;
        this.j = null;
        this.n = new f(this);
        this.o = new j(this);
        this.p = new k(this);
    }

    static /* synthetic */ boolean AO() {
        return r;
    }

    private void AP() {
        vP();
    }

    static /* synthetic */ boolean BO(boolean r0) {
        r = r0;
        return r0;
    }

    private void BP(String r4) {
        FeedbackWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.Ac();
    L5:
        ToastUtils.m(com.yy.base.g.b, R.string.tips_feedback_video_report_upload, 0);
        u.q(new e(this, r4));
    }

    static /* synthetic */ boolean CO() {
        return u;
    }

    static /* synthetic */ boolean DO(boolean r0) {
        u = r0;
        return r0;
    }

    static /* synthetic */ void EO(g r0) {
        r0.AP();
    }

    static /* synthetic */ void FO(g r0) {
        r0.qP();
    }

    static /* synthetic */ Runnable GO(g r0) {
        return r0.n;
    }

    static /* synthetic */ Context HO(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h IO(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h JO(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context KO(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ FeedbackWindow LO(g r0) {
        return r0.a;
    }

    static /* synthetic */ Context MO(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context NO(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h OO(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ boolean PO(g r0) {
        return r0.h;
    }

    static /* synthetic */ boolean QO(g r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.yy.appbase.ui.country.a RO(g r0) {
        return r0.d;
    }

    static /* synthetic */ void SO(g r0, int r1, String r2, String r3, String r4, String r5, String r6) {
        r0.zP(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ int TO(g r0) {
        return r0.k;
    }

    static /* synthetic */ void UO(g r0, int r1) {
        r0.yP(r1);
    }

    static /* synthetic */ Context VO(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h WO(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ String XO(g r0, String r1, String r2, String r3) {
        return r0.pP(r1, r2, r3);
    }

    static /* synthetic */ Context YO(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h ZO(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context aP(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context bP(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context cP(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h dP(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context eP(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context fP(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h gP(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h hP(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h iP(g r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context jP(g r0) {
        return r0.mContext;
    }

    static /* synthetic */ boolean kP() {
        return t;
    }

    static /* synthetic */ boolean lP(boolean r0) {
        t = r0;
        return r0;
    }

    static /* synthetic */ boolean mP() {
        return q;
    }

    static /* synthetic */ boolean nP(boolean r0) {
        q = r0;
        return r0;
    }

    private void oP() {
        u.q(new h(this));
    }

    private String pP(String r10, String r11, String r12) {
        File r3 = new File(r11);     // Catch: Exception -> L15
        if (r3.length() <= 62914560) goto L7;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_feedback_video_report_too_large, 0);     // Catch: Exception -> L15
        return "";
    L7:
        String r1 = w1.N(r3, 1000);     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r1) == false) goto L10;
        r1 = com.yy.appbase.account.b.n() + "_" + n0.g(r11) + "_" + System.currentTimeMillis();     // Catch: Exception -> L15
    L10:
        int r0 = r11.lastIndexOf(".");     // Catch: Exception -> L15
        if (r0 < 0) goto L14;
        r12 = r11.substring(r0);     // Catch: Exception -> L15
    L14:
        return r10 + r1 + r12;
    L15:
        e = move-exception;
        com.yy.base.logger.m.l("FeedbackController", "getFileName error:%s", new Object[]{e.toString()});
        return "";
    }

    private void qP() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
        if (r0 == null) goto L6;
        r0.d(new i(this));
        return;
    }

    private boolean rP(String r3) {
        if (com.yy.base.utils.r.e(r3) == false) goto L5;
        return false;
    L5:
        String r4 = r3.toLowerCase();
        if (r4.endsWith(".3gp") == false) goto L8;
    L11:
        return true;
    L8:
        if (r4.endsWith(".mp4") == true) goto L11;
        if (r4.endsWith(".mkv") == true) goto L11;
        return false;
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.j sP(Unit r0) {
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Objects.requireNonNull(r1);
        return r1.T0();
    }

    public static /* synthetic */ void tO(g r0, FeedbackBean r1) {
        r0.uP(r1);
    }

    private static /* synthetic */ void tP(com.yy.hiyo.channel.base.service.j r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gangupfeedback_show_click").p("room_id", r3.e()).p("gid", r3.R2().yf().getPluginId()).p("User_role", String.valueOf(r3.t3().d4())));
    }

    public static /* synthetic */ void uO(com.yy.hiyo.channel.base.service.j r0) {
        tP(r0);
    }

    private /* synthetic */ void uP(FeedbackBean r4) {
        com.yy.hiyo.im.base.m r5 = com.yy.hiyo.im.n.a.q(10, r4);
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().a(r5, null);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.j vO(Unit r0) {
        return sP(r0);
    }

    private void vP() {
        sendMessage(com.yy.framework.core.d.MSG_FACEBOOK_AUTHORIZATION, -1, -1, this.o);
    }

    static /* synthetic */ boolean wO(g r0, String r1) {
        return r0.rP(r1);
    }

    private void wP(int r11, String r12, String r13, String r14, String r15, com.yy.hiyo.wallet.base.feedback.a r16, long r17) {
        xP(r11, r12, r13, r14, r15, false, r16, r17);
    }

    static /* synthetic */ void xO(g r0, String r1) {
        r0.BP(r1);
    }

    private void xP(int r22, String r23, String r24, String r25, String r26, boolean r27, com.yy.hiyo.wallet.base.feedback.a r28, long r29) {
        UploadRequestInfo r6 = new UploadRequestInfo(com.yy.base.utils.m.l(Long.valueOf(this.b), com.yy.base.utils.xml.a.a("yyyy-MM-dd HH:mm:ss")), r25, r26, r23, 0, 0, FeedbackProxyManager.d().e(), 0, r24, String.valueOf(r29));
        r6.perfPath = this.f;
        FeedbackProxyManager.d().f(r6, new c(this, r27, r28, r22, r25, r26));
    }

    static /* synthetic */ boolean yO() {
        return s;
    }

    private void yP(int r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r4);
        r0.h("perftype", "feedbackf");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    static /* synthetic */ boolean zO(boolean r0) {
        s = r0;
        return r0;
    }

    private void zP(int r4, String r5, String r6, String r7, String r8, String r9) {
        final FeedbackBean r0 = new FeedbackBean();
        r0.setType(r4);
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setPlatform("Android");
        r0.setVersion(VersionUtils.f());
        r0.setPhoneType(Build.MODEL);
        r0.setSystem(Build.VERSION.RELEASE);
        r0.setContent(r5);
        r0.setContact(r6);
        r0.setLogUrl(r7);
        r0.setPicUrl(r8);
        r0.setCountry(r9);
        u.q(new com.yy.hiyo.mixmodule.feedback.f(this, r0));
    }

    @Override // com.yy.hiyo.mixmodule.feedback.r
    public void Av() {
        AlbumConfig r0 = new AlbumConfig();
        r0.maxCount = 1;
        r0.type = 1;
        r0.styleType = 4;
        r0.mMediaMode = 4;
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js openCameraOrAlbum and type: %d", new Object[]{4});
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.camera.base.a.class)).iJ("FTCustomerServiceBase", 6, r0, this.g);
    }

    @Override // com.yy.hiyo.mixmodule.feedback.r
    public void PB(int r24, String r25, String r26, String r27, String r28) {
        String r0 = r26;
        com.yy.base.logger.m.l("FeedbackController", "onReportBtnClicked!", new Object[0]);
        if (this.mDialogLinkManager.m() == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030237").p("function_id", "feedback_pg_sub_but_click"));
        this.mDialogLinkManager.x(new m0());
        u.X(this.n, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        int r2 = this.k;
        if (r2 != 10) goto L9;
        r0 = r0 + "(kf)";
        String r3 = "2";
    L13:
        if (TextUtils.isEmpty(this.m) == true) goto L15;
        r0 = r0 + this.m;
    L15:
        String r12 = r0;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "feedback_submit_click").p("feedback_enter_type", r3));
        if (this.i == false) goto L20;
        FeedbackUploader.u().E(new UploadRequestInfo(com.yy.base.utils.m.l(Long.valueOf(this.b), com.yy.base.utils.xml.a.a("yyyy-MM-dd HH:mm:ss")), r12, r27, r25, 0, 0, FeedbackProxyManager.d().e(), 0, r28, String.valueOf(com.yy.appbase.account.b.n())), new a(this));
        return;
    L20:
        if (r24 == 6) goto L22;
        wP(r24, r25, r28, r12, r27, null, com.yy.appbase.account.b.n());
        return;
    L22:
        if (this.j != null) goto L24;
        this.j = new ReportRepealController(getEnvironment());
    L24:
        this.j.zO(r25, r12, r27, new b(this, r24, r12, r27));
        return;
    L9:
        if (r2 != 3) goto L11;
        r0 = r0 + "(kf)";
        r3 = "1";
        goto L13
    L11:
        r3 = "";
        goto L13
    }

    @Override // com.yy.appbase.ui.country.b
    public void c1(CountryHelper.CountryInfo r4) {
        CountrySelectWindow r0 = this.c;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
        this.c = null;
    L5:
        com.yy.appbase.ui.country.a r1 = this.d;
        String r2 = r4.numberCode;
        r1.b = r2;
        String r5 = r4.code;
        r1.a = r5;
        FeedbackWindow r3 = this.a;
        if (r3 == null) goto L11;
        if (r2 == null) goto L12;
        if (r5 == null) goto L13;
        r3.Cc(this.d.a + " +" + this.d.b);
        return;
    L13:
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r13) {
        int r1 = r13.what;
        int r5 = 0;
        if (r1 != com.yy.hiyo.mixmodule.base.b.i) goto L34;
        Bundle r2 = r13.getData();
        this.l = "";
        if (r2 != null) goto L7;
        this.h = false;
        this.i = false;
    L21:
        this.b = System.currentTimeMillis();
        if (this.a != null) goto L29;
        FeedbackWindow r3 = new FeedbackWindow(this.mContext, r5, this, this.i);
        this.a = r3;
        com.yy.appbase.ui.country.a r4 = this.d;
        if (r4.b != null) goto L26;
    L28:
        oP();
        goto L29
    L26:
        if (r4.a == null) goto L28;
        r3.Cc(this.d.a + " +" + this.d.b);
    L29:
        int r6 = r13.arg1;
        if (r6 <= 0) goto L32;
        this.a.Fc(r6, p1.E(this.l));
    L32:
        this.f = r13.getData().getString("feedback_perf_path");
        this.a.Ec(this.l);
        this.k = r13.arg2;
        this.mWindowMgr.r(this.a, true);
        u.X(new C2095g(this), 1000);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030237").p("function_id", "feedback_pg_show"));
        com.yy.base.taskexecutor.job.a.e(Unit.a).f(new com.yy.hiyo.mixmodule.feedback.d()).c(new com.yy.hiyo.mixmodule.feedback.e()).g();
        return;
    L7:
        if (r2.containsKey("fromBanned") == false) goto L9;
        int r7 = r2.getInt("fromBanned", 0);
        this.h = true;
    L11:
        if (r2.containsKey("reportBug") == false) goto L13;
        this.i = true;
        r5 = 3;
    L15:
        if (r2.containsKey("feedback_content") == false) goto L18;
        this.l = r2.getString("feedback_content");
    L18:
        if (r2.containsKey("reportMsgSuffix") == false) goto L21;
        this.m = r2.getString("reportMsgSuffix");
        goto L21
    L13:
        this.i = false;
        r5 = r7;
        goto L15
    L9:
        r7 = 0;
        goto L11
    L34:
        if (r1 != com.yy.hiyo.mixmodule.base.b.j) goto L39;
        FeedbackWindow r0 = this.a;
        if (r0 == null) goto L87;
        this.mWindowMgr.p(true, r0);
        return;
    L87:
        return;
    L39:
        if (com.yy.framework.core.d.MSG_FEED_BACK_AUTO_REPORT_LOG != r1) goto L44;
        Object r8 = r13.obj;
        if ((r8 instanceof FeedbackNotify) == false) goto L89;
        FeedbackNotify r9 = (FeedbackNotify) r8;
        com.yy.hiyo.mixmodule.feedback.autoreport.b.d(r9.title, r9.begin.longValue(), r9.end.longValue());
        return;
    L89:
        return;
    L44:
        if (com.yy.framework.core.d.MSG_FEED_BACK != r1) goto L53;
        Bundle r10 = r13.getData();
        if (r10 == null) goto L91;
        String r11 = r10.getString("feedback_content");
        Object r12 = r13.obj;
        if ((r12 instanceof com.yy.hiyo.wallet.base.feedback.a) == false) goto L50;
        com.yy.hiyo.wallet.base.feedback.a r14 = (com.yy.hiyo.wallet.base.feedback.a) r12;
    L51:
        int r15 = r13.arg1;
        this.mDialogLinkManager.x(new m0());
        wP(r15, null, "", r11, null, r14, com.yy.appbase.account.b.n());
        return;
    L50:
        r14 = null;
        goto L51
    L91:
        return;
    L53:
        if (com.yy.framework.core.d.APPEAL_EVENT != r1) goto L59;
        ReportAppealBean r16 = (ReportAppealBean) r13.obj;
        if (this.j != null) goto L57;
        this.j = new ReportRepealController(getEnvironment());
    L57:
        this.j.xO(r16);
        return;
    L59:
        if (com.yy.framework.core.d.REPORT_FEEDBACK != r1) goto L81;
        Bundle r17 = r13.getData();
        if (r17 == null) goto L94;
        String r18 = r17.getString("feedback_content");
        String r19 = r17.getString("feedback_image_path");
        String r20 = r17.getString("feedback_contact");
        String r21 = r17.getString("feedback_video_path");
        long r22 = r17.getLong("uid", com.yy.appbase.account.b.n());
        boolean r110 = r17.getBoolean("feedback_silent", false);
        int r23 = r17.getInt("feedback_from_type");
        int r24 = r17.getInt("feedback_type");
        if (r23 != 10) goto L66;
        r18 = r18 + "(kf)";
    L66:
        if (r24 != 2) goto L69;
        r18 = r18 + "(game)";
    L69:
        if (TextUtils.isEmpty(this.m) == true) goto L71;
        String r25 = r18 + this.m;
    L72:
        Object r26 = r13.obj;
        if ((r26 instanceof com.yy.hiyo.wallet.base.feedback.a) == false) goto L75;
        com.yy.hiyo.wallet.base.feedback.a r111 = (com.yy.hiyo.wallet.base.feedback.a) r26;
    L76:
        int r27 = r13.arg1;
        if (r110 == true) goto L79;
        this.mDialogLinkManager.x(new m0());
    L79:
        xP(r27, r19, r21, r25, r20, r110, r111, r22);
        return;
    L75:
        r111 = null;
        goto L76
    L71:
        r25 = r18;
        goto L72
    L94:
        return;
    L81:
        if (r1 == com.yy.hiyo.mixmodule.base.b.k) goto L83;
        return;
    L83:
        if (this.a != null) goto L97;
        oP();
        return;
    }

    @Override // com.yy.hiyo.mixmodule.feedback.r
    public void m1() {
        FeedbackWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.p(true, r0);
        if (this.h == false) goto L9;
        com.yy.base.logger.m.l("FeedbackController", "comeFormBanned logout!", new Object[0]);
        sendMessage(com.yy.hiyo.login.base.k.c, 3, -1, null);
        this.h = false;
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        if (this.mWindowMgr.f() != this.a) goto L7;
        m1();
        return true;
    L7:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.f = null;
        this.a = null;
        this.l = "";
        this.k = 0;
        this.m = "";
        this.i = false;
        this.h = false;
        return;
    }

    @Override // com.yy.appbase.ui.country.b
    public void pL(AbstractWindow r3) {
        CountrySelectWindow r0 = this.c;
        if (r3 != r0) goto L6;
        this.mWindowMgr.p(true, r0);
        this.c = null;
        return;
    }
}
