package downloader;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.env.l;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    public static boolean g;
    private com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
    private e b;
    public boolean c;
    public int d;
    public boolean e;
    public boolean f;

    public static class a {
        private e a;
        private com.yy.mobile.backgroundprocess.services.downloadcenter.base.a b;

        public a(String r2, File r3) {
            c(r2, r3.getParent(), r3.getName());
        }

        public a(String r2, String r3) {
            File r0 = new File(r3);
            c(r2, r0.getParent(), r0.getName());
        }

        public a(String r1, String r2, String r3) {
            c(r1, r2, r3);
        }

        private void b() {
            this.b.o("tgabove", 0);
            this.b.o("ctrans", 0);
            this.b.o("mrtimes", 2);
            this.b.p("ctime", System.currentTimeMillis());
            this.b.o(RemoteMessageConst.Notification.PRIORITY, 50);
            this.b.o("dgroup", 100);
            this.b.n("maxconcurrency", String.valueOf(1));
        }

        private void c(String r1, String r2, String r3) {
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.a.j(r1, r2, r3);
            if (r4 == null) goto L7;
            this.b = r4;
            b();
            return;
        L7:
            throw new IllegalStateException("params error:please check url or filePath");
        }

        public c a() {
            return new c(this.b, this.a);
        }

        public void d(String r2, boolean r3) {
            this.b.m(r2, r3);
        }

        public void e(String r2, String r3) {
            this.b.n(r2, r3);
        }

        public void f(e r1) {
            this.a = r1;
        }

        public void g(int r3) {
            this.b.n("download_type", r3 + "");
        }

        public void h(String r3, String r4) {
            if (p1.E(r4) == true) goto L6;
            this.b.q("etagkey", r3);
            this.b.n("etagcontent", r4);
            return;
        }

        public void i(int r3) {
            if (r3 < 0) goto L5;
            this.b.o("mrtimes", r3);
            return;
        }

        public void j(int r3) {
            this.b.o(RemoteMessageConst.Notification.PRIORITY, r3);
        }

        public void k(long r2) {
            this.b.n("progressinterval", String.valueOf(r2));
        }

        public void l(boolean r3) {
            this.b.m("progresssupportbytes", r3);
        }

        public void m(boolean r3) {
            this.b.o("ctrans", r3 ? 1 : 0);
        }

        public void n(int r3) {
            this.b.o("dgroup", r3);
        }

        public void o(String r3) {
            this.b.n("maxconcurrency", r3);
        }

        public void p(long r2) {
            this.b.n("speedlimit", String.valueOf(r2));
        }

        public void q(String r3) {
            this.b.n("subgroup", r3);
        }

        public void r(boolean r3) {
            this.b.o("unzip", r3 ? 1 : 0);
        }
    }

    static {
    }

    private c() {
    }

    c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, e r2) {
        this.a = r1;
        this.b = r2;
    }

    public void a() {
        b.u().C(this);
    }

    public e b() {
        return this.b;
    }

    public String c() {
        return this.a.i("path");
    }

    public String d() {
        return new File(this.a.i("path"), this.a.i("filename")).getAbsolutePath();
    }

    public int e() {
        return this.a.e(RemoteMessageConst.Notification.PRIORITY);
    }

    com.yy.mobile.backgroundprocess.services.downloadcenter.base.a f() {
        return this.a;
    }

    public int g() {
        return this.a.f("dgroup", -1);
    }

    public String h() {
        return this.a.i(RemoteMessageConst.Notification.URL);
    }

    public boolean i() {
        if (b.u().s(h()) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void j(e r1) {
        this.b = r1;
    }

    public void k() {
        b.u().F(this);
        if (g == true) goto L5;
        return;
    L5:
        if (l.z0 == false) goto L12;
        String r0 = h();
        if (TextUtils.isEmpty(r0) == false) goto L9;
        return;
    L9:
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagoperf");
        r1.h("sfield", r0);
        r1.h("perftype", "download_stat_while_team_up");
        i.M(r1);
        return;
    }
}
