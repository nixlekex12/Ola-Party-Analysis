package com.yy.game.main.moudle.gameicon;

import com.yy.appbase.data.GameIConNotifyDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.game.service.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e implements h, t {

    @NotNull
    private static final a i = null;

    @NotNull
    private final List<GameIConNotifyDBBean> a;
    private int b;

    @NotNull
    private final Map<String, List<GameIConNotifyDBBean>> c;

    @NotNull
    private final Map<String, b> d;

    @NotNull
    private final Comparator<GameIConNotifyDBBean> f;

    @NotNull
    private final Runnable g;

    @NotNull
    private final c h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b {
        private final int a;
        private int b;

        @NotNull
        private final String c;
        private final int d;
        private long e;

        public b(int r2, int r3, @NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "templateKey");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public final void a(long r2) {
            this.b++;
            this.e = r2;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L20;
            return false;
        L20:
            return true;
        }

        public int hashCode() {
            return (((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d;
        }

        @NotNull
        public String toString() {
            return "NotifyLimit(limit=" + this.a + ", currentReceive=" + this.b + ", templateKey=" + this.c + ", intervalLimitMinus=" + this.d + ')';
        }
    }

    public static final class c extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(@Nullable j r10) {
            super.onPreloadGame(r10);
            if (r10 == null) goto L7;
            GameInfo r11 = r10.getGameInfo();
            if (r11 == null) goto L7;
            String r12 = r11.gid;
        L8:
            Object r0 = e.h(this.a).get(r12);
            e r1 = this.a;
            List r2 = (List) r0;
            if (r2 != null) goto L11;
        L27:
            boolean r3 = false;
        L28:
            m.l("GameIconController", "handle update game icon,handle:" + r3 + ", gid:" + r12, new Object[0]);
            return;
        L11:
            if (r2.size() <= 0) goto L27;
            r3 = true;
            monitor-enter(this);
            List r4 = (List) e0.d(e.h(r1)).remove(r12);     // Catch: Throwable -> L24
            if (com.yy.appbase.account.b.n() <= 0) goto L21;
            o r5 = (o) ServiceManagerProxy.getService(o.class);     // Catch: Throwable -> L24
            if (r5 == null) goto L21;
            com.yy.appbase.data.j r6 = r5.Pk(GameIConNotifyDBBean.class);     // Catch: Throwable -> L24
            if (r6 == null) goto L21;
            r6.A(r4);     // Catch: Throwable -> L24
        L21:
            Unit r7 = Unit.a;     // Catch: Throwable -> L24
            monitor-exit(this);
            e.l(r1);
        L24:
            th = move-exception;
            throw th;
        L7:
            r12 = null;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ e a;

        public d(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.i(this.a);
        }
    }

    static {
        i = new a(null);
    }

    public e() {
        this.a = new ArrayList();
        this.b = 1;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.f = new com.yy.game.main.moudle.gameicon.a();
        this.g = new com.yy.game.main.moudle.gameicon.b(this);
        this.h = new c(this);
        if (g.o == false) goto L5;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this), 0, r2.a());
    L5:
        z.i().p(com.yy.framework.core.e.h, this);
        z.i().p(com.yy.framework.core.e.s, this);
        ServiceManagerProxy.c().d(f.class, new com.yy.game.main.moudle.gameicon.c(this));
    }

    public static /* synthetic */ void b(e r0) {
        u(r0);
    }

    public static /* synthetic */ void c(e r0, f r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void d(e r0, ArrayList r1) {
        q(r0, r1);
    }

    public static /* synthetic */ int e(GameIConNotifyDBBean r0, GameIConNotifyDBBean r1) {
        return n(r0, r1);
    }

    private static final void f(e r1, f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.registerGameLifecycle(r1.h);
    }

    public static final /* synthetic */ Map h(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ void i(e r0) {
        r0.p();
    }

    public static final /* synthetic */ void l(e r0) {
        r0.s();
    }

    private static final int n(GameIConNotifyDBBean r5, GameIConNotifyDBBean r6) {
        if (r5.g() == r6.g()) goto L9;
        if (r5.g() <= r6.g()) goto L7;
        return -1;
    L7:
        return 1;
    L9:
        if (r5.h() <= r6.h()) goto L11;
        return -1;
    L11:
        return 1;
    }

    private final void p() {
        Object[] r0 = new Object[0];
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        m.l("GameIconController", "loadDataFromDb not login", r0);
        return;
    L6:
        m.l("GameIconController", "loadDataFromDb begin", r0);
        o r1 = (o) ServiceManagerProxy.getService(o.class);
        if (r1 != null) goto L10;
        m.d("GameIconController", "loadDataFromDb service null!", new Object[0]);
        return;
    L10:
        com.yy.appbase.data.j r2 = r1.Pk(GameIConNotifyDBBean.class);
        if (r2 != null) goto L14;
        m.d("GameIconController", "loadDataFromDb boxForCurUser null!", new Object[0]);
        return;
    L14:
        this.b = 2;
        r2.F(new com.yy.game.main.moudle.gameicon.d(this));
    }

    private static final void q(e r11, ArrayList r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        r11.c.clear();
        m.l("GameIconController", "get all data callback,size:" + r12.size(), new Object[0]);
        LinkedHashMap r0 = new LinkedHashMap();
        ArrayList r1 = new ArrayList();
        long r3 = System.currentTimeMillis();
        monitor-enter(r11);
    L45:
        th = move-exception;
        throw th;
    L5:
        if ((!r11.a.isEmpty()) == false) goto L7;
        r12.addAll(r11.a);     // Catch: Throwable -> L45
        m.l("GameIconController", "add input datas:" + r11.a, new Object[0]);     // Catch: Throwable -> L45
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "it");     // Catch: Throwable -> L45
        Iterator r13 = r12.iterator();     // Catch: Throwable -> L45
    L9:
        if (r13.hasNext() == false) goto L27;
        Object r5 = r13.next();     // Catch: Throwable -> L45
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.data.GameIConNotifyDBBean");     // Catch: Throwable -> L45
        GameIConNotifyDBBean r6 = (GameIConNotifyDBBean) r5;     // Catch: Throwable -> L45
        if (((GameIConNotifyDBBean) r5).i() == true) goto L25;
        if (((GameIConNotifyDBBean) r5).a() < r3) goto L25;
        List r7 = (List) r0.get(((GameIConNotifyDBBean) r5).b());     // Catch: Throwable -> L45
        if (r7 != null) goto L19;
        r7 = new ArrayList();     // Catch: Throwable -> L45
        String r8 = ((GameIConNotifyDBBean) r5).b();     // Catch: Throwable -> L45
        Intrinsics.checkNotNullExpressionValue(r8, "it.gameId");     // Catch: Throwable -> L45
        r0.put(r8, r7);     // Catch: Throwable -> L45
    L19:
        if (s1.r(r3, ((GameIConNotifyDBBean) r5).f()) == false) goto L24;
        b r9 = r11.d.get(((GameIConNotifyDBBean) r5).d());     // Catch: Throwable -> L45
        if (r9 != null) goto L23;
        int r10 = ((GameIConNotifyDBBean) r5).e();     // Catch: Throwable -> L45
        String r14 = ((GameIConNotifyDBBean) r5).d();     // Catch: Throwable -> L45
        Intrinsics.checkNotNullExpressionValue(r14, "it.key");     // Catch: Throwable -> L45
        r9 = new b(r10, 0, r14, ((GameIConNotifyDBBean) r5).c());     // Catch: Throwable -> L45
        Map<String, b> r15 = r11.d;     // Catch: Throwable -> L45
        String r16 = ((GameIConNotifyDBBean) r5).d();     // Catch: Throwable -> L45
        Intrinsics.checkNotNullExpressionValue(r16, "it.key");     // Catch: Throwable -> L45
        r15.put(r16, r9);     // Catch: Throwable -> L45
    L23:
        r9.a(((GameIConNotifyDBBean) r5).f());     // Catch: Throwable -> L45
    L24:
        r7.add(r5);     // Catch: Throwable -> L45
    L25:
        r1.add(r5);     // Catch: Throwable -> L45
        goto L9
    L27:
        if ((!r1.isEmpty()) == false) goto L35;
        m.l("GameIconController", "delete invalid notify size:" + r1.size(), new Object[0]);     // Catch: Throwable -> L45
        if (com.yy.appbase.account.b.n() <= 0) goto L35;
        o r17 = (o) ServiceManagerProxy.getService(o.class);     // Catch: Throwable -> L45
        if (r17 == null) goto L35;
        com.yy.appbase.data.j r18 = r17.Pk(GameIConNotifyDBBean.class);     // Catch: Throwable -> L45
        if (r18 == null) goto L35;
        r18.A(r1);     // Catch: Throwable -> L45
    L35:
        Iterator r19 = r0.entrySet().iterator();     // Catch: Throwable -> L45
    L37:
        if (r19.hasNext() == false) goto L42;
        Map.Entry r2 = (Map.Entry) r19.next();     // Catch: Throwable -> L45
        if (((List) r2.getValue()).size() < 2) goto L41;
        Collections.sort((List) r2.getValue(), r11.f);     // Catch: Throwable -> L45
    L41:
        r11.c.put((String) r2.getKey(), (List<GameIConNotifyDBBean>) r2.getValue());     // Catch: Throwable -> L45
        goto L37
    L42:
        r11.b = 4;     // Catch: Throwable -> L45
        r11.s();     // Catch: Throwable -> L45
        Unit r110 = Unit.a;     // Catch: Throwable -> L45
        monitor-exit(r11);
    }

    private final void s() {
        LinkedHashMap r0 = new LinkedHashMap();
        monitor-enter(this);
        Iterator<Map.Entry<String, List<GameIConNotifyDBBean>>> r1 = this.c.entrySet().iterator();     // Catch: Throwable -> L22
        long r4 = 0;
    L5:
        boolean r7 = false;
        if (r1.hasNext() == false) goto L16;
        Map.Entry<String, List<GameIConNotifyDBBean>> r6 = r1.next();     // Catch: Throwable -> L22
        GameIConNotifyDBBean r8 = r6.getValue().get(0);     // Catch: Throwable -> L22
        r0.put(r6.getKey(), r8);     // Catch: Throwable -> L22
        if (r4 == 0) goto L15;
        long r11 = r4 - 1;     // Catch: Throwable -> L22
        long r13 = r8.a();     // Catch: Throwable -> L22
        if (1 <= r13) goto L12;
    L14:
        if (r7 == false) goto L5;
    L12:
        if (r13 > r11) goto L14;
        r7 = true;
    L15:
        r4 = r8.a();     // Catch: Throwable -> L22
        goto L5
    L16:
        Unit r2 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(this);
        m.l("GameIconController", "notifyDataChange " + r0 + ", nearest end ts:" + r4, new Object[0]);
        long r3 = System.currentTimeMillis();
        if (r4 < r3) goto L33;
        u.X(this.g, (r4 - r3) + ((long) 100));
        return;
    L33:
        return;
    L22:
        th = move-exception;
        throw th;
    }

    private final void t() {
        monitor-enter(this);
        this.c.clear();     // Catch: Throwable -> L6
        this.d.clear();     // Catch: Throwable -> L6
        this.b = 1;     // Catch: Throwable -> L6
        u.Y(this.g);     // Catch: Throwable -> L6
        Unit r0 = Unit.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private static final void u(e r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("GameIconController", "reload data from db,some data time out", new Object[0]);
        r3.p();
    }

    @Override // com.yy.hiyo.game.service.h
    @NotNull
    public String ad(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "contentId");
        String r0 = "";
        monitor-enter(this);
        List<GameIConNotifyDBBean> r4 = this.c.get(r3);     // Catch: Throwable -> L14
        if (r4 != null) goto L7;
    L11:
        Unit r5 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r0;
    L7:
        if (r4.size() <= 0) goto L11;
        String r6 = r4.get(0).d();     // Catch: Throwable -> L14
        if (p1.G(r6) == false) goto L11;
        Intrinsics.checkNotNullExpressionValue(r6, "key");     // Catch: Throwable -> L14
        r0 = r6;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 == null) goto L4;
        Integer r6 = Integer.valueOf(r5.a);
    L5:
        int r0 = com.yy.framework.core.e.h;
        if (r6 != null) goto L9;
    L11:
        int r1 = com.yy.framework.core.e.s;
        if (r6 != null) goto L15;
        return;
    L15:
        if (r6.intValue() == r1) goto L17;
        return;
    L17:
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        t();
        return;
    L10:
        p();
        return;
    L9:
        if (r6.intValue() != r0) goto L11;
    L4:
        r6 = null;
        goto L5
    }
}
