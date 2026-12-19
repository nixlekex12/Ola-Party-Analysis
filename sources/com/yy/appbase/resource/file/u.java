package com.yy.appbase.resource.file;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.appbase.data.ResourcePreLoadDBBean;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.resource.ResourcePreLoadDB;
import com.yy.appbase.unifyconfig.config.da;
import com.yy.base.download.pause.DownloadPauseBusiness;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
class u implements com.yy.base.download.pause.d {
    private static String n;
    private Map<ResPersistUtils.Dir, Set<com.yy.appbase.resource.file.c>> a;
    private com.yy.base.taskexecutor.j b;
    private String c;
    private final Map<String, String> d;
    private final Set<com.yy.appbase.resource.file.c> f;
    private final Set<d> g;
    private com.yy.framework.core.t h;
    private com.yy.framework.core.t i;
    private com.yy.base.download.pause.c j;
    private boolean k;
    private int l;
    private Map<ResPersistUtils.Dir, Integer> m;

    class a implements com.yy.appbase.common.b<com.yy.appbase.resource.file.c, com.yy.appbase.resource.file.c> {
        final /* synthetic */ com.yy.appbase.resource.file.a a;
        final /* synthetic */ ResPersistUtils.Dir b;
        final /* synthetic */ e c;
        final /* synthetic */ u d;

        a(u r1, com.yy.appbase.resource.file.a r2, ResPersistUtils.Dir r3, e r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(com.yy.appbase.resource.file.c r1) {
            b(r1);
        }

        public void b(com.yy.appbase.resource.file.c r3) {
            u.r(this.d, this.a, null);
        }

        public void c(com.yy.appbase.resource.file.c r5) {
            u r6 = this.d;
            u.r(r6, this.a, r6.A(this.b, this.c.h(), this.c.b()));
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.appbase.resource.file.c r1) {
            c(r1);
        }
    }

    class b implements com.yy.appbase.common.b<com.yy.appbase.resource.file.c, com.yy.appbase.resource.file.c> {
        final /* synthetic */ u a;

        b(u r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(com.yy.appbase.resource.file.c r1) {
            b(r1);
        }

        public void b(com.yy.appbase.resource.file.c r2) {
            u.o(this.a, r2);
        }

        public void c(com.yy.appbase.resource.file.c r2) {
            u.n(this.a, r2);
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.appbase.resource.file.c r1) {
            c(r1);
        }
    }

    class c implements downloader.e {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.appbase.common.b c;
        final /* synthetic */ com.yy.appbase.resource.file.c d;
        final /* synthetic */ long e;
        final /* synthetic */ u f;

        c(u r1, String r2, String r3, com.yy.appbase.common.b r4, com.yy.appbase.resource.file.c r5, long r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public static /* synthetic */ void g(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
            j(r0, r1);
        }

        public static /* synthetic */ void h(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
            i(r0, r1);
        }

        private static /* synthetic */ void i(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
            r0.onSuccess(r1);
        }

        private static /* synthetic */ void j(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
            r0.a(r1);
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r1) {
        }

        @Override // downloader.e
        public void c(downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(downloader.c r3, int r4, String r5) {
            com.yy.base.logger.m.d("ResourcePersist", "onError downloadRes url: %s, path: %s error:%s", new Object[]{this.a, this.b, r5});
            u.q(this.f, r3);
            u r6 = this.f;
            final com.yy.appbase.common.b r7 = this.c;
            final com.yy.appbase.resource.file.c r8 = this.d;
            u.p(r6, new v(r7, r8));
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r4) {
            com.yy.base.logger.m.l("ResourcePersist", "download dynamic resource success url: %s, path: %s", new Object[]{this.a, this.b});
            u.q(this.f, r4);
            u r5 = this.f;
            final com.yy.appbase.common.b r0 = this.c;
            final com.yy.appbase.resource.file.c r1 = this.d;
            u.p(r5, new w(r0, r1));
        }
    }

    private static class d {
        downloader.c a;
        int b;

        public d(downloader.c r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    u() {
        this.d = new HashMap();
        this.f = new CopyOnWriteArraySet();
        this.g = new CopyOnWriteArraySet();
        this.j = null;
        this.k = false;
        this.l = 0;
        this.m = null;
    }

    private String D(ResPersistUtils.Dir r2, String r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return I(r2) + j0(r3) + r4;
    L7:
        return I(r2) + j0(r3);
    }

    @Nullable
    private Set<com.yy.appbase.resource.file.c> E(ResPersistUtils.Dir r7, Set<com.yy.appbase.resource.file.c> r8) {
        s();
        String r9 = I(r7);
        File r0 = new File(r9);
        int r3 = 0;
        if (r0.exists() == true) goto L5;
    L27:
        com.yy.base.logger.m.l("ResourcePersist", "filterFiles dirPath: %s", new Object[]{r9});
        return r8;
    L5:
        if (r0.isDirectory() == false) goto L27;
        String[] r10 = r0.list();
        if (com.yy.base.utils.r.j(r10) == false) goto L11;
        com.yy.base.logger.m.l("ResourcePersist", "filterFiles fileName list is empty", new Object[0]);
        return r8;
    L11:
        int r1 = r10.length;
    L12:
        if (r3 >= r1) goto L26;
        String r2 = r10[r3];
        if (TextUtils.isEmpty(r2) == true) goto L25;
        Iterator<com.yy.appbase.resource.file.c> r4 = r8.iterator();
    L18:
        if (r4.hasNext() == false) goto L25;
        String r5 = r4.next().h();
        if (TextUtils.isEmpty(r5) == true) goto L21;
        if (r2.equals(j0(r5)) == false) goto L18;
        r4.remove();
        goto L25
    L21:
        r4.remove();
    L25:
        r3 = r3 + 1;
        goto L12
    L26:
        return r8;
    }

    private void F(ResPersistUtils.Dir r9, final Set<com.yy.appbase.resource.file.c> r10, final com.yy.appbase.resource.file.d r11) {
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.appbase.resource.file.c> r1 = r10.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next().h();
        if (TextUtils.isEmpty(r2) == true) goto L4;
        r0.add(j0(r2));
        goto L4
    L8:
        final long r3 = da.b.a(r9);
        ResourcePreLoadDB.a.c(r0, new j(this, r3, r10, r11));
    }

    private com.yy.appbase.resource.file.c G() {
        com.yy.base.download.pause.c r0 = this.j;
        if (r0 != null) goto L5;
        return null;
    L5:
        String r1 = r0.e0().a();
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return null;
    L8:
        Iterator<com.yy.appbase.resource.file.c> r2 = this.f.iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        com.yy.appbase.resource.file.c r3 = r2.next();
        List<String> r4 = r3.k().a();
        if (com.yy.base.utils.r.f(r4) == true) goto L10;
        if (r4.contains(r1) == false) goto L10;
        return r3;
    L16:
        return null;
    }

    private com.yy.base.taskexecutor.j H() {
        if (this.b != null) goto L15;
        monitor-enter(u.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.b != null) goto L9;
        this.b = com.yy.base.taskexecutor.u.k();     // Catch: Throwable -> L11
    L9:
        monitor-exit(u.class);     // Catch: Throwable -> L11
    L15:
        return this.b;
    }

    public static String I(ResPersistUtils.Dir r2) {
        return g0() + r2.dir + "/";
    }

    private void J() {
        if (com.yy.base.utils.r.g(this.a) == false) goto L5;
        return;
    L5:
        Iterator<Map.Entry<ResPersistUtils.Dir, Set<com.yy.appbase.resource.file.c>>> r0 = this.a.entrySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        Map.Entry<ResPersistUtils.Dir, Set<com.yy.appbase.resource.file.c>> r1 = r0.next();
        X(r1.getKey(), r1.getValue());
        goto L7
    L9:
        this.a = null;
    }

    private boolean K(ResPersistUtils.Dir r6) {
        da.a r0 = da.b;
        if (r0.d() == true) goto L6;
        return false;
    L6:
        if (r6 != ResPersistUtils.Dir.GIFT_SVGA) goto L8;
    L14:
        Map<ResPersistUtils.Dir, Integer> r1 = this.m;
        if (r1 != null) goto L18;
        this.m = new HashMap();
    L22:
        int r2 = 0;
    L24:
        if (r2 >= r0.b(r6)) goto L28;
        this.m.put(r6, Integer.valueOf(r2 + 1));
        return false;
    L28:
        if (this.l >= r0.c()) goto L31;
        this.l++;
        return false;
    L31:
        return true;
    L18:
        if (r1.containsKey(r6) == false) goto L22;
        Integer r3 = this.m.get(r6);
        if (r3 == null) goto L22;
        r2 = r3.intValue();
        goto L24
    L8:
        if (r6 == ResPersistUtils.Dir.GIFT_VIDEO) goto L14;
        if (r6 == ResPersistUtils.Dir.AR_GIFT) goto L14;
        if (r6 == ResPersistUtils.Dir.PROPS_3D_Url) goto L14;
        return false;
    }

    private /* synthetic */ void L(ResPersistUtils.Dir r1, String r2, String r3) {
        w1.C(new File(D(r1, r2, r3)));
    }

    private static /* synthetic */ void M(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
        r0.a(r1);
    }

    private static /* synthetic */ void N(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
        r0.a(r1);
    }

    private /* synthetic */ void O(ResPersistUtils.Dir r3, e r4, boolean r5, com.yy.appbase.resource.file.a r6) {
        String r0 = A(r3, r4.h(), r4.b());
        if (p1.E(r0) == false) goto L6;
        if (r5 == false) goto L6;
        com.yy.appbase.resource.file.c r7 = new com.yy.appbase.resource.file.c(r3, r4);
        f0(r4.h());
        x(r7, 1, new a(this, r6, r3, r4));
        return;
    L6:
        Y(r6, r0);
        SwordHelper.INSTANCE.extendLife(r0);
    }

    private /* synthetic */ void P(long r8, Set r10, com.yy.appbase.resource.file.d r11, ArrayList r12) {
        if (r12 != null) goto L4;
    L21:
        r11.a(r10);
        return;
    L4:
        if (r12.isEmpty() == true) goto L21;
        Iterator r13 = r12.iterator();
        int r1 = 0;
    L7:
        if (r13.hasNext() == false) goto L20;
        ResourcePreLoadDBBean r2 = (ResourcePreLoadDBBean) r13.next();
        if (Math.abs(System.currentTimeMillis() - r2.getLastUpdatedTime()) > r8) goto L7;
        Iterator r3 = r10.iterator();
    L13:
        if (r3.hasNext() == false) goto L7;
        String r4 = ((com.yy.appbase.resource.file.c) r3.next()).h();
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if (p1.k(j0(r4), r2.getUrl()) == false) goto L13;
        r3.remove();
        r1 = r1 + 1;
        goto L7
    L20:
        com.yy.base.logger.m.l(ResPersistUtils.a, "filterUrls skip count:%d", new Object[]{Integer.valueOf(r1)});
        goto L21
    }

    private /* synthetic */ void Q(Set r4) {
        if (com.yy.base.utils.r.f(r4) == false) goto L5;
        return;
    L5:
        this.f.addAll(r4);
        com.yy.base.logger.m.l(ResPersistUtils.a, "loadResource real url count:%d", new Object[]{Integer.valueOf(r4.size())});
        w();
    }

    private static /* synthetic */ void R(com.yy.appbase.resource.file.a r0, String r1) {
        r0.a(r1);
    }

    private /* synthetic */ void S(ResPersistUtils.Dir r1, Set r2) {
        X(r1, r2);
    }

    private /* synthetic */ void T(y r3) {
        if (r3.a != com.yy.framework.core.e.p) goto L8;
        Object r4 = r3.b;
        if ((r4 instanceof Integer) == false) goto L9;
        Z(((Integer) r4).intValue());
        return;
    L9:
        return;
    }

    private /* synthetic */ void U() {
        z.i().p(com.yy.framework.core.e.p, this.i);
    }

    private /* synthetic */ void V(y r3) {
        int r4 = r3.a;
        int r0 = com.yy.framework.core.e.j;
        if (r4 != r0) goto L6;
        z.i().t(r0, this.h);
        z(new k(this));
        this.h = null;
        return;
    }

    private /* synthetic */ void W() {
        z.i().p(com.yy.framework.core.e.j, this.h);
    }

    private void X(ResPersistUtils.Dir r3, Set<com.yy.appbase.resource.file.c> r4) {
        Set<com.yy.appbase.resource.file.c> r5 = E(r3, r4);
        if (com.yy.base.utils.r.f(r5) == false) goto L6;
        return;
    L6:
        if (da.b.d() == false) goto L8;
        F(r3, r5, new o(this));
        return;
    L8:
        this.f.addAll(r5);
        com.yy.base.logger.m.l(ResPersistUtils.a, "loadResource real url count:%d", new Object[]{Integer.valueOf(r5.size())});
        w();
    }

    private void Y(final com.yy.appbase.resource.file.a r2, @Nullable final String r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L7;
        r2.a(r3);
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new r(r2, r3));
    }

    private void Z(int r2) {
        if (r2 != 1) goto L5;
        i0(true);
        w();
        return;
    L5:
        i0(false);
    }

    public static /* synthetic */ void a(u r0) {
        r0.J();
    }

    public static /* synthetic */ void b(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
        M(r0, r1);
    }

    private void b0() {
        if (da.b.d() == true) goto L9;
        if (this.i == null) goto L17;
        z.i().t(com.yy.framework.core.e.p, this.i);
        this.i = null;
        return;
    L17:
        return;
    L9:
        if (this.i != null) goto L11;
        this.i = new s(this);
        com.yy.base.taskexecutor.u.W(new t(this));
    L11:
        boolean r1 = true;
        if (com.yy.base.utils.network.g.G(com.yy.base.g.b) == 1) goto L15;
        r1 = false;
    L15:
        i0(r1);
    }

    public static /* synthetic */ void c(u r0, Set r1) {
        r0.Q(r1);
    }

    private void c0() {
        if (this.j != null) goto L6;
        this.j = DownloadPauseManager.a.e(this);
        return;
    }

    public static /* synthetic */ void d(com.yy.appbase.common.b r0, com.yy.appbase.resource.file.c r1) {
        N(r0, r1);
    }

    private void d0() {
        if (this.h != null) goto L6;
        this.h = new p(this);
        com.yy.base.taskexecutor.u.W(new q(this));
        return;
    }

    public static /* synthetic */ void e(u r0, ResPersistUtils.Dir r1, Set r2) {
        r0.S(r1, r2);
    }

    private void e0(downloader.c r4) {
        Iterator<d> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        d r1 = r0.next();
        if (r1.a != r4) goto L4;
    L9:
        if (r1 == null) goto L15;
        this.g.remove(r1);
        return;
    L15:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public static /* synthetic */ void f(u r0, long r1, Set r3, com.yy.appbase.resource.file.d r4, ArrayList r5) {
        r0.P(r1, r3, r4, r5);
    }

    public static /* synthetic */ void g(u r0, ResPersistUtils.Dir r1, e r2, boolean r3, com.yy.appbase.resource.file.a r4) {
        r0.O(r1, r2, r3, r4);
    }

    private static String g0() {
        if (p1.G(n) == true) goto L5;
        String r0 = com.yy.base.utils.filestorage.b.l().n() + "/persist/";
        n = r0;
        return r0;
    L5:
        return n;
    }

    public static /* synthetic */ void h(u r0) {
        r0.U();
    }

    private String h0() {
        if (p1.G(this.c) == true) goto L5;
        String r0 = com.yy.base.utils.filestorage.b.l().h() + "/persist/";
        this.c = r0;
        return r0;
    L5:
        return this.c;
    }

    public static /* synthetic */ void i(com.yy.appbase.resource.file.a r0, String r1) {
        R(r0, r1);
    }

    private void i0(boolean r1) {
        this.k = !r1;
    }

    public static /* synthetic */ void j(u r0) {
        r0.W();
    }

    private String j0(String r3) {
        if (this.d.containsKey(r3) == true) goto L5;
        String r0 = n0.i(r3);
        this.d.put(r3, r0);
        return r0;
    L5:
        return this.d.get(r3);
    }

    public static /* synthetic */ void k(u r0, y r1) {
        r0.V(r1);
    }

    public static /* synthetic */ void l(u r0, y r1) {
        r0.T(r1);
    }

    public static /* synthetic */ void m(u r0, ResPersistUtils.Dir r1, String r2, String r3) {
        r0.L(r1, r2, r3);
    }

    static /* synthetic */ void n(u r0, com.yy.appbase.resource.file.c r1) {
        r0.y(r1);
    }

    static /* synthetic */ void o(u r0, com.yy.appbase.resource.file.c r1) {
        r0.v(r1);
    }

    static /* synthetic */ void p(u r0, Runnable r1) {
        r0.z(r1);
    }

    static /* synthetic */ void q(u r0, downloader.c r1) {
        r0.e0(r1);
    }

    static /* synthetic */ void r(u r0, com.yy.appbase.resource.file.a r1, String r2) {
        r0.Y(r1, r2);
    }

    private void s() {
        if (d1.g("key_had_move_gift_pre_source_dir", false) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(com.yy.base.env.l.t()) == false) goto L9;
        d1.u("key_had_move_gift_pre_source_dir", true);
        return;
    L9:
        String r3 = h0();
        if (w1.g0(r3) == true) goto L18;
        d1.u("key_had_move_gift_pre_source_dir", true);
        return;
    L18:
        long r5 = System.currentTimeMillis();     // Catch: Exception -> L15
        File r7 = new File(r3);     // Catch: Exception -> L15
        w1.r(r7, g0(), true);     // Catch: Exception -> L15
        d1.u("key_had_move_gift_pre_source_dir", true);     // Catch: Exception -> L15
        w1.C(r7);     // Catch: Exception -> L15
        com.yy.base.logger.m.l("ResourcePersist", "move dir success, duration: %d", new Object[]{Long.valueOf(System.currentTimeMillis() - r5)});     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("ResourcePersist", "checkMoveDire", e, new Object[0]);
    }

    private void v(com.yy.appbase.resource.file.c r2) {
        this.f.remove(r2);
        w();
    }

    private void w() {
        if (com.yy.base.utils.r.f(this.f) == false) goto L5;
        return;
    L5:
        if (this.g.isEmpty() == false) goto L28;
        com.yy.base.download.pause.c r0 = this.j;
        if (r0 != null) goto L10;
    L12:
        com.yy.appbase.resource.file.c r1 = G();
        if (r1 != null) goto L17;
        Iterator<com.yy.appbase.resource.file.c> r2 = this.f.iterator();
        if (r2.hasNext() == false) goto L17;
        r1 = r2.next();
    L17:
        if (r1 != null) goto L19;
        return;
    L19:
        if (this.k == true) goto L21;
    L24:
        x(r1, 0, new b(this));
        return;
    L21:
        if (K(r1.j()) == false) goto L24;
        com.yy.base.logger.m.l(ResPersistUtils.a, "downloadNext " + r1.j() + " isPreloadPause return!", new Object[0]);
        return;
    L10:
        if (r0.d0() == false) goto L12;
        return;
    }

    private void x(com.yy.appbase.resource.file.c r8, int r9, com.yy.appbase.common.b<com.yy.appbase.resource.file.c, com.yy.appbase.resource.file.c> r10) {
        String r1 = r8.h();
        ResPersistUtils.Dir r0 = r8.j();
        if (r8.e() == false) goto L5;
        String r2 = ResPersistUtils.g(r1);
    L6:
        u(r1, D(r0, r1, r2), r8.c(), r8, r9, r10);
        return;
    L5:
        r2 = "";
        goto L6
    }

    private void y(com.yy.appbase.resource.file.c r3) {
        this.f.remove(r3);
        w();
        if (TextUtils.isEmpty(r3.h()) == false) goto L5;
        return;
    L5:
        if (da.b.d() == false) goto L9;
        ResourcePreLoadDB.a.d(r3.h(), j0(r3.h()));
        return;
    }

    private void z(Runnable r4) {
        H().execute(r4, 0);
    }

    public String A(ResPersistUtils.Dir r5, String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        com.yy.base.logger.m.d("ResourcePersist", "fetchFilePath url is empty, dir: %s", new Object[]{r5});
        return "";
    L6:
        s();
        String r8 = D(r5, r6, r7);
        File r9 = new File(r8);
        if (r9.exists() == true) goto L9;
    L11:
        return "";
    L9:
        if (r9.length() <= 0) goto L11;
        return r8;
    }

    public void B(ResPersistUtils.Dir r2, e r3, com.yy.appbase.resource.file.a r4) {
        C(r2, r3, true, r4);
    }

    public void C(final ResPersistUtils.Dir r8, final e r9, final boolean r10, final com.yy.appbase.resource.file.a r11) {
        if (r11 != null) goto L5;
        com.yy.base.logger.m.d("ResourcePersist", "fetchFilePath callback is null", new Object[0]);
        return;
    L5:
        if (r9 == null) goto L12;
        if (r8 == null) goto L12;
        if (TextUtils.isEmpty(r9.h()) == true) goto L12;
        z(new l(this, r8, r9, r10, r11));
        return;
    L12:
        Y(r11, null);
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public Set<PauseStrategy> EK() {
        HashSet r0 = new HashSet();
        r0.add(PauseStrategy.CHANNEL_BACKGROUND);
        r0.add(PauseStrategy.DRESS_MALL);
        r0.add(PauseStrategy.CLOUD_GAME);
        r0.add(PauseStrategy.CHANNEL_GAME_DOWNLOADING);
        return r0;
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public DownloadPauseBusiness FJ() {
        return DownloadPauseBusiness.ResourcePersist;
    }

    @Override // com.yy.base.download.pause.d
    public void Ml() {
    }

    @Override // com.yy.base.download.pause.d
    public void Wc() {
        w();
    }

    public synchronized void a0(final ResPersistUtils.Dir r7, Set<e> r8) {
        monitor-enter(this);
        if (r7 != null) goto L35;
    L29:
        com.yy.base.logger.m.d("ResourcePersist", "preLoad dir: %s, urls.size: %d", new Object[]{r7, Integer.valueOf(com.yy.base.utils.r.t(r8))});     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L35:
    L32:
        th = move-exception;
        throw th;
    L6:
        if (com.yy.base.utils.r.f(r8) == true) goto L29;
        if (r7.needPreload() == true) goto L13;
        com.yy.base.logger.m.l("ResourcePersist", "preLoad not need to preload dir: %s, urls.size: %d", new Object[]{r7, Integer.valueOf(com.yy.base.utils.r.t(r8))});     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L13:
        c0();     // Catch: Throwable -> L32
        b0();     // Catch: Throwable -> L32
        final HashSet r0 = new HashSet(r8.size());     // Catch: Throwable -> L32
        Iterator<e> r9 = r8.iterator();     // Catch: Throwable -> L32
    L15:
        if (r9.hasNext() == false) goto L21;
        e r3 = r9.next();     // Catch: Throwable -> L32
        if (TextUtils.isEmpty(r3.h()) == true) goto L18;
        r0.add(new com.yy.appbase.resource.file.c(r7, r3));     // Catch: Throwable -> L32
        goto L15
    L18:
        com.yy.base.logger.m.d("ResourcePersist", "preLoad url is empty, dir: %s", new Object[]{r7});     // Catch: Throwable -> L32
        goto L15
    L21:
        if (com.yy.base.g.q == false) goto L24;
        z(new h(this, r7, r0));     // Catch: Throwable -> L32
    L27:
        monitor-exit(this);
        return;
    L24:
        if (this.a != null) goto L26;
        this.a = new HashMap();     // Catch: Throwable -> L32
    L26:
        this.a.put(r7, r0);     // Catch: Throwable -> L32
        d0();     // Catch: Throwable -> L32
        goto L27
    }

    public e f0(String r5) {
        Iterator<com.yy.appbase.resource.file.c> r0 = this.f.iterator();
        com.yy.appbase.resource.file.c r1 = null;
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.appbase.resource.file.c r2 = r0.next();
        if (r2.h().equals(r5) == false) goto L4;
        this.f.remove(r2);
        r1 = r2;
        goto L4
    L8:
        return r1;
    }

    public void t(final ResPersistUtils.Dir r2, final String r3, final String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        z(new i(this, r2, r3, r4));
        return;
    }

    void u(String r14, String r15, String r16, final com.yy.appbase.resource.file.c r17, int r18, final com.yy.appbase.common.b<com.yy.appbase.resource.file.c, com.yy.appbase.resource.file.c> r19) {
        if (p1.E(r14) == false) goto L6;
        com.yy.base.logger.m.d("ResourcePersist", "downloadByDownloadCenter url is empty, %s", new Object[]{r17.j()});
        z(new m(r19, r17));
        return;
    L6:
        File r0 = new File(r15);
        String r7 = r0.getParent();
        String r1 = r0.getName();
        if (p1.E(r7) == false) goto L9;
    L16:
        com.yy.base.logger.m.d("ResourcePersist", "downloadByDownloadCenter path is empty, %s", new Object[]{r15});
        z(new n(r19, r17));
        return;
    L9:
        if (p1.E(r1) == true) goto L16;
        long r9 = ResDefine.a.a(r17.k().g());
        downloader.c.a r11 = new downloader.c.a(r14, r15);
        r11.p(r9);
        r11.n(DownloadBussinessGroup.o);
        r11.m(true);
        if (p1.G(r16) == false) goto L14;
        r11.h("md5", r16);
    L14:
        r11.f(new c(this, r14, r15, r19, r17, r9));
        downloader.c r2 = r11.a();
        this.g.add(new d(r2, r18));
        r2.k();
    }
}
