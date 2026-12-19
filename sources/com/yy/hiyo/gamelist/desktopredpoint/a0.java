package com.yy.hiyo.gamelist.desktopredpoint;

import android.content.Context;
import android.os.Build;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.returnusers.ActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements com.yy.hiyo.gamelist.desktopredpoint.b, com.yy.appbase.unifyconfig.e<h5> {
    private volatile int a;
    private volatile int b;
    private volatile int c;
    private volatile int d;
    private volatile int f;
    private int g;
    private boolean h;

    @Nullable
    private h5.b i;
    private int j;

    @NotNull
    private final Runnable k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[UnreadType.values().length];
            r0[UnreadType.IM.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[UnreadType.PUSH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[UnreadType.SERVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[UnreadType.AUTO.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[UnreadType.FIXED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<k> {
        b() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(k r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.d("UnreadDelegate", "reportLogin error.", new Object[0]);
        }

        public void a(@Nullable k r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L10;
            ActionType r4 = r2.a();
            ActionType r0 = ActionType.kActionTypeChannelDiamond;
            if (r4 != r0) goto L7;
        L8:
            com.yy.framework.core.v.r().a(com.yy.appbase.a.g.a);
            return;
        L7:
            if (r2.a() == r0) goto L8;
            return;
        }
    }

    public a0() {
        this.g = 20;
        this.j = 100000000;
        r();
        this.k = new s(this);
    }

    private final void A() {
        d1.w("badger_im_unread", this.a);
        d1.w("badger_push_unread", this.b);
        d1.w("server_unread", this.c);
        d1.w("auto_unread", this.d);
    }

    private static final void B(a0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A();
        r1.b();
    }

    private static final void C(final a0 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r0 = d1.o("auto_badger_config");     // Catch: Exception -> L7
        if (p1.G(r0) == false) goto L8;
        r3.i = (h5.b) com.yy.base.utils.json.a.j(r0, h5.b.class);     // Catch: Exception -> L7
    L8:
        com.yy.base.taskexecutor.u.W(new z(r3));
        return;
    L7:
        com.yy.base.logger.m.d("UnreadDelegate", "updateAutoTriggerCount parse data error", new Object[0]);
        goto L8
    }

    private static final void D(a0 r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        h5.b r0 = r9.i;
        if (r0 == null) goto L10;
        Iterator<Map.Entry<String, Integer>> r1 = r0.b().entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        Map.Entry<String, Integer> r2 = r1.next();
        String r3 = r2.getKey();
        int r4 = r2.getValue().intValue();
        List r5 = kotlin.text.h.J0(r3, new String[]{":"}, false, 0, 6, null);
        Calendar r6 = Calendar.getInstance();
        r6.get(11);
        r6.get(12);
        Calendar r7 = Calendar.getInstance();
        r7.set(11, Integer.parseInt((String) kotlin.collections.r.h0(r5)));
        r7.set(12, Integer.parseInt((String) kotlin.collections.r.t0(r5)));
        if (Math.abs(r7.getTimeInMillis() - r6.getTimeInMillis()) >= 120000) goto L6;
        r9.a(UnreadType.AUTO, r4);
        goto L6
    L16:
        return;
    }

    private final void E() {
        int r0 = this.c;
        int r1 = this.g;
        if (r0 <= r1) goto L5;
        this.c = r1;
    L5:
        int r2 = this.d;
        h5.b r3 = this.i;
        int r4 = 20;
        if (r3 == null) goto L8;
        int r5 = r3.a();
    L9:
        if (r2 <= r5) goto L14;
        h5.b r6 = this.i;
        if (r6 == null) goto L13;
        r4 = r6.a();
    L13:
        this.d = r4;
    L14:
        com.yy.base.taskexecutor.u.Z(this.k);
        com.yy.base.taskexecutor.u.r(this.k, 1000);
        return;
    L8:
        r5 = 20;
        goto L9
    }

    public static /* synthetic */ void j(a0 r0) {
        z(r0);
    }

    public static /* synthetic */ void k(h5.b r0, a0 r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void l(a0 r0) {
        w(r0);
    }

    public static /* synthetic */ void m(a0 r0) {
        y(r0);
    }

    public static /* synthetic */ void n(a0 r0) {
        C(r0);
    }

    public static /* synthetic */ void o(h5.b r0, a0 r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void p(a0 r0) {
        D(r0);
    }

    public static /* synthetic */ void q(a0 r0) {
        B(r0);
    }

    private final void r() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        BssCode r1 = BssCode.GROWTH_BUSINESS;
        com.yy.appbase.unifyconfig.config.a r2 = r0.getConfigData(r1);
        if ((r2 instanceof h5) == false) goto L19;
        h5 r3 = (h5) r2;
        h5.f0 r4 = r3.a().u();
        if ((!r4.a().isEmpty()) == false) goto L12;
        Iterator<String> r5 = r4.a().iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        if (kotlin.text.h.z(r5.next(), Build.MANUFACTURER, true) == false) goto L8;
        this.h = true;
        this.g = 0;
    L12:
        final h5.b r6 = r3.a().b();
        this.i = r6;
        if (r6 != null) goto L15;
        return;
    L15:
        if (r6.c() != 1) goto L17;
    L18:
        com.yy.base.taskexecutor.u.q(new t(r6, this));
        return;
    L17:
        if (r6.c() == 2) goto L18;
        return;
    L19:
        r0.registerListener(r1, this);
    }

    private static final void s(final h5.b r2, final a0 r3) {
        Intrinsics.checkNotNullParameter(r2, "$it");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        d1.y("auto_badger_config", com.yy.base.utils.json.a.o(r2));
        com.yy.base.taskexecutor.u.W(new w(r2, r3));
    }

    private static final void t(h5.b r1, a0 r2) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r3 = r1.c();
        if (r3 == 1) goto L11;
        if (r3 == 2) goto L8;
        return;
    L8:
        if (com.yy.appbase.account.b.s() == true) goto L14;
    L12:
        r2.v();
        return;
    L14:
        return;
    L11:
        if (com.yy.appbase.account.b.s() == true) goto L12;
    }

    private final void v() {
        h5.b r0 = this.i;
        if (r0 == null) goto L12;
        Iterator<Map.Entry<String, Integer>> r1 = r0.b().entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        Map.Entry<String, Integer> r2 = r1.next();
        String r3 = r2.getKey();
        r2.getValue().intValue();
        Calendar r4 = Calendar.getInstance();
        Calendar r5 = Calendar.getInstance();
        List r6 = kotlin.text.h.J0(r3, new String[]{":"}, false, 0, 6, null);
        r5.set(11, Integer.parseInt((String) kotlin.collections.r.h0(r6)));
        r5.set(12, Integer.parseInt((String) kotlin.collections.r.t0(r6)));
        if (r4.getTimeInMillis() <= r5.getTimeInMillis()) goto L10;
        long r7 = ((long) 86400000) - (r4.getTimeInMillis() - r5.getTimeInMillis());
    L11:
        com.yy.hiyo.gamelist.base.alerm.f r8 = com.yy.hiyo.gamelist.base.alerm.f.a;
        Context r9 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r9, "sApplicationContext");
        int r10 = this.j;
        this.j = r10 + 1;
        r8.i(r9, "action_alarm_red_point", r7, r10);
        goto L6
    L10:
        r7 = r5.getTimeInMillis() - r4.getTimeInMillis();
        goto L11
    L16:
        return;
    }

    private static final void w(a0 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        i.a.a(r4.a, r4.b, r4.c, r4.d);
    }

    private static final void y(a0 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        i.a.b(r4.a, r4.b, r4.c, r4.d);
    }

    private static final void z(a0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a = d1.k("badger_im_unread");
        r1.b = d1.k("badger_push_unread");
        r1.c = d1.k("server_unread");
        r1.d = d1.k("auto_unread");
        r1.b();
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void a(@Nullable UnreadType r3, int r4) {
        if (r3 != null) goto L4;
        int r5 = -1;
    L6:
        if (r5 != 1) goto L8;
        this.a += r4;
    L36:
        E();
        return;
    L8:
        if (r5 != 2) goto L10;
        this.b += r4;
        goto L36
    L10:
        if (r5 == 3) goto L31;
        if (r5 == 4) goto L20;
        if (r5 != 5) goto L36;
        this.f += r4;
        if (this.f >= 0) goto L36;
        this.f = 0;
        goto L36
    L20:
        if (this.h == false) goto L23;
    L21:
        this.d = 0;
        goto L36
    L23:
        if (this.a > 0) goto L21;
        if (this.b > 0) goto L21;
        if (this.c > 0) goto L21;
        this.d += r4;
        goto L36
    L31:
        if (this.h == false) goto L33;
        this.c = 0;
        goto L36
    L33:
        this.c += r4;
        goto L36
    L4:
        r5 = a.a[r3.ordinal()];
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void b() {
        com.yy.appbase.badger.e.b(com.yy.base.g.b, (((this.a + this.b) + this.c) + this.d) + this.f);
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void c() {
        if (com.yy.base.env.l.y() < 1) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new y(this));
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void d() {
        x();
        i(UnreadType.SERVER, 0);
        i(UnreadType.PUSH, 0);
        i(UnreadType.AUTO, 0);
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void e() {
        com.yy.base.taskexecutor.u.q(new x(this));
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void f(int r2) {
        if (this.h == false) goto L5;
        r2 = 0;
    L5:
        this.g = r2;
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void g() {
        com.yy.base.taskexecutor.u.q(new u(this));
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void h() {
        com.yy.base.taskexecutor.u.q(new v(this));
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.b
    public void i(@NotNull UnreadType r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "type");
        int r5 = a.a[r3.ordinal()];
        if (r5 != 1) goto L5;
        this.a = r4;
    L31:
        E();
        return;
    L5:
        if (r5 != 2) goto L7;
        this.b = r4;
        goto L31
    L7:
        if (r5 == 3) goto L26;
        if (r5 == 4) goto L15;
        if (r5 != 5) goto L31;
        this.f = r4;
        goto L31
    L15:
        if (this.h == false) goto L18;
    L16:
        r4 = 0;
    L24:
        this.d = r4;
        goto L31
    L18:
        if (this.a > 0) goto L16;
        if (this.b > 0) goto L16;
        if (this.c <= 0) goto L24;
    L26:
        if (this.h == false) goto L28;
        r4 = 0;
    L28:
        this.c = r4;
        goto L31
    }

    @Override // com.yy.appbase.unifyconfig.e
    public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
        u((h5) r1);
    }

    public void u(@Nullable h5 r2) {
        if (r2 == null) goto L5;
        UnifyConfig.INSTANCE.unregisterListener(BssCode.GROWTH_BUSINESS, this);
        r();
        return;
    }

    public void x() {
        if (this.a <= 0) goto L5;
        return;
    L5:
        if (this.b <= 0) goto L8;
        return;
    L8:
        if (com.yy.base.env.l.R == 1) goto L11;
        return;
    L11:
        if (this.c <= 0) goto L13;
    L15:
        j.a.a(true, new b());
        return;
    L13:
        if (this.d > 0) goto L15;
    }
}
