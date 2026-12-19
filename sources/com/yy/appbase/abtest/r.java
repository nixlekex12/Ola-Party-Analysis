package com.yy.appbase.abtest;

import android.net.NetworkInfo;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.p0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import net.ihago.rec.srv.home.GetGrayReq;
import net.ihago.rec.srv.home.GetGrayRes;
import net.ihago.rec.srv.home.GrayConfig;

/* JADX INFO: loaded from: classes5.dex */
public class r extends com.yy.framework.core.k implements m {
    private final Map<String, ABConfig> a;
    private final List<com.yy.appbase.callback.b<Map<String, ABConfig>>> b;
    private boolean c;
    private b d;
    private Runnable f;

    class a implements Runnable {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.appbase.account.b.n() <= 0) goto L6;
            this.a.EH();
            return;
        }
    }

    public static final class b {
        private int a;
        private int b;
        private Runnable c;
        private com.yy.base.utils.network.a d;

        class a implements com.yy.base.utils.network.a {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.base.utils.network.a
            public void a(int r1, NetworkInfo r2) {
                if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L6;
                com.yy.base.utils.network.g.b0(this);
                this.a.c();
                return;
            }
        }

        public b() {
            this.b = 3;
            this.d = new a(this);
        }

        public void a() {
            com.yy.base.utils.network.g.b0(this.d);
        }

        public void b() {
            this.a = 0;
        }

        public void c() {
            if (this.a <= this.b) goto L6;
            return;
        L6:
            if (this.c != null) goto L8;
            return;
        L8:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L10;
            this.a++;
            this.c.run();
            return;
        L10:
            com.yy.base.utils.network.g.m(this.d);
        }

        public void d(Runnable r1) {
            this.c = r1;
        }
    }

    public r(com.yy.framework.core.m r9) {
        super(r9);
        this.a = new ConcurrentHashMap();
        this.b = new CopyOnWriteArrayList();
        this.c = false;
        this.d = new b();
        this.f = new a(this);
        String[] r0 = o.a;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        String r3 = r0[r2];
        this.a.put(r3, ABConfig.obtain(r3, new i[]{com.yy.appbase.abtest.oldab.a.d, com.yy.appbase.abtest.oldab.a.f}));
        r2 = r2 + 1;
        goto L3
    L5:
        this.d.d(this.f);
    }

    public static /* synthetic */ Unit tO(r r0, GetGrayRes r1) {
        return r0.vO(r1);
    }

    public static /* synthetic */ Unit uO(r r0, GetGrayRes r1, Long r2, String r3) {
        return r0.wO(r1, r2, r3);
    }

    private /* synthetic */ Unit vO(GetGrayRes r9) {
        List<GrayConfig> r10 = r9.Configs;
        if (r10 != null) goto L5;
    L26:
        Iterator<com.yy.appbase.callback.b<Map<String, ABConfig>>> r11 = this.b.iterator();
    L28:
        if (r11.hasNext() == false) goto L30;
        r11.next().O1(this.a, new Object[0]);
        goto L28
    L30:
        this.c = true;
        this.d.a();
        return null;
    L5:
        if (r10.isEmpty() == true) goto L26;
        Iterator<GrayConfig> r12 = r10.iterator();
    L8:
        if (r12.hasNext() == false) goto L26;
        GrayConfig r2 = r12.next();
        if (r2 == null) goto L8;
        String r3 = r2.Group;
        String r4 = r2.Name;
        com.yy.base.logger.m.l("UserAbTestController", "requestUserAbTest name:%s, group:%s", new Object[]{r4, r3});
        if (p1.E(r4) == true) goto L8;
        if (p1.E(r3) == true) goto L8;
        com.yy.yylite.commonbase.hiido.i.E(r4, r3);
        Map<String, ABConfig> r5 = this.a;
        monitor-enter(r5);
        ABConfig r6 = this.a.get(r2.Name);     // Catch: Throwable -> L23
        if (r6 == null) goto L21;
        r6.setTest(com.yy.appbase.abtest.oldab.a.a(r3));     // Catch: Throwable -> L23
    L21:
        monitor-exit(r5);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ Unit wO(GetGrayRes r4, Long r5, String r6) {
        com.yy.base.logger.m.d("UserAbTestController", "requestUserAbTest onError, reason:%s, code:%d", new Object[]{r6, r5});
        Iterator<com.yy.appbase.callback.b<Map<String, ABConfig>>> r7 = this.b.iterator();
    L4:
        if (r7.hasNext() == false) goto L7;
        r7.next().W8(-3, "retryWhenError!!!", new Object[0]);
        goto L4
    L7:
        if (this.c == true) goto L12;
        this.d.c();
        return null;
    L12:
        return null;
    }

    @Override // com.yy.appbase.abtest.m
    public void EH() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        return;
    L6:
        if (this.c == false) goto L8;
        return;
    L8:
        GetGrayReq r0 = new GetGrayReq.Builder().Names(Arrays.asList(o.a)).build();
        ((net.ihago.rec.srv.home.a) p0.a(net.ihago.rec.srv.home.a.class)).e(r0).a().a(new p(this)).a(new q(this));
    }

    @Override // com.yy.appbase.abtest.m
    public void GN(com.yy.appbase.callback.b<Map<String, ABConfig>> r2) {
        if (r2 == null) goto L5;
        this.b.remove(r2);
        return;
    }

    @Override // com.yy.appbase.abtest.m
    public ABConfig Ii(String r2) {
        if (p1.E(r2) == false) goto L7;
        return null;
    L7:
        return this.a.get(r2);
    }

    @Override // com.yy.appbase.abtest.m
    public boolean X0() {
        return this.c;
    }

    @Override // com.yy.appbase.abtest.m
    public void ug(com.yy.appbase.callback.b<Map<String, ABConfig>> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.b.contains(r2) == true) goto L8;
        this.b.add(r2);
        return;
    }

    @Override // com.yy.appbase.abtest.m
    public void w() {
        if (com.yy.appbase.account.b.n() > 0) goto L15;
        com.yy.yylite.commonbase.hiido.i.G(o.a);
        Map<String, ABConfig> r0 = this.a;
        monitor-enter(r0);
        Iterator<ABConfig> r1 = this.a.values().iterator();     // Catch: Throwable -> L12
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().setTest(null);     // Catch: Throwable -> L12
        goto L8
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        this.c = false;
        this.d.b();
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        EH();
    }
}
