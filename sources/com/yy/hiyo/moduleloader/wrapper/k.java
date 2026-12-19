package com.yy.hiyo.moduleloader.wrapper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import com.yy.appbase.appsflyer.AppsflyerLinkData;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.AfAndFirebaseStatConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.socialplatformbase.callback.r;
import com.yy.yylite.commonbase.hiido.l;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class k implements com.yy.appbase.thirdreport.e {

    @NotNull
    public static final k a = null;
    private static boolean b;

    @Nullable
    private static WeakReference<Context> c;

    @Nullable
    private static r d;

    @NotNull
    private static final AppsflyerLinkData e = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ThirdTrackEvent.Platform.values().length];
            r0[ThirdTrackEvent.Platform.AF.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[ThirdTrackEvent.Platform.FIREBASE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[ThirdTrackEvent.Platform.All.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b implements r.a {
        final /* synthetic */ long a;

        b(long r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.r.a
        public void a(int r1) {
        }

        @Override // com.yy.socialplatformbase.callback.r.a
        public void b(int r1, @Nullable Map<String, String> r2) {
        }

        @Override // com.yy.socialplatformbase.callback.r.a
        public void c(int r5, @Nullable Map<String, ? extends Object> r6) {
            if (r5 == 0) goto L4;
            return;
        L4:
            if (r6 == null) goto L6;
            int r0 = r6.size();
        L7:
            HashMap r7 = new HashMap(r0);
            if (r6 == null) goto L18;
            Iterator<Map.Entry<String, ? extends Object>> r8 = r6.entrySet().iterator();
        L11:
            if (r8.hasNext() == false) goto L18;
            Map.Entry<String, ? extends Object> r1 = r8.next();
            String r2 = r1.getKey();
            Object r3 = r1.getValue();
            if (r3 == null) goto L16;
            String r4 = r3.toString();
            if (r4 == null) goto L16;
        L17:
            r7.put(r2, r4);
        L16:
            r4 = "";
        L18:
            r7.put("consuming_time", String.valueOf(SystemClock.uptimeMillis() - this.a));
            k.j().notifyDataChanged(r7);
            k.l(k.a, r7, this.a);
            return;
        L6:
            r0 = 0;
            goto L7
        }
    }

    public static final class c implements t {
        final /* synthetic */ long a;
        final /* synthetic */ ThirdTrackEvent b;

        c(long r1, ThirdTrackEvent r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r2, long r3) {
            k.k(k.a, this.b, null, true);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r7) {
            Intrinsics.checkNotNullParameter(r7, "userInfoList");
            if (r7.isEmpty() == true) goto L10;
            Iterator<UserInfoKS> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L10;
            UserInfoKS r0 = r8.next();
            if (r0.uid != this.a) goto L6;
        L11:
            k.k(k.a, this.b, r0, true);
            return;
        L10:
            r0 = null;
            goto L11
        }
    }

    static {
        a = new k();
        e = new AppsflyerLinkData();
    }

    private k() {
    }

    public static /* synthetic */ void g(ThirdTrackEvent r0, boolean r1, Context r2, String r3, UserInfoKS r4) {
        r(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void h(ThirdTrackEvent r0, UserInfoKS r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void i() {
        n();
    }

    public static final /* synthetic */ AppsflyerLinkData j() {
        return e;
    }

    public static final /* synthetic */ void k(k r0, ThirdTrackEvent r1, UserInfoKS r2, boolean r3) {
        r0.q(r1, r2, r3);
    }

    public static final /* synthetic */ void l(k r0, Map r1, long r2) {
        r0.t(r1, r2);
    }

    private static final void n() {
        String r0 = l.a();
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagoperf");
        r1.h("sfield", r0);
        r1.g("sfieldtwo", com.yy.appbase.account.b.n());
        r1.h("perftype", "hiidoidempty");
        com.yy.yylite.commonbase.hiido.i.M(r1);
    }

    private final void o(Context r10, ThirdTrackEvent r11) {
        m.m("ThirdTrackModel", "actual report af event: " + r11.b(), new Object[0]);
        if (Intrinsics.c(r11.b(), ThirdTrackEvent.z) == true) goto L46;
        r r12 = d;
        if (r12 == null) goto L50;
        String r2 = r11.b();
        Intrinsics.checkNotNullExpressionValue(r2, "event.eventId");
        r12.b(0, r2, r11.c());
        return;
    L50:
        return;
    L46:
        Map<String, Object> r13 = r11.c();     // Catch: Exception -> L40
        double r3 = 0.0d;
        String r5 = null;
        if (r13 == null) goto L7;
        Object r6 = r13.get("revenue");     // Catch: Exception -> L40
    L9:
        if ((r6 instanceof Double) == false) goto L12;
        r3 = ((Number) r6).doubleValue();     // Catch: Exception -> L40
    L14:
        double r7 = r3;
        if (r13 == null) goto L17;
        Object r4 = r13.get("content_id");     // Catch: Exception -> L40
    L19:
        if ((r4 instanceof String) == false) goto L22;
        String r8 = (String) r4;     // Catch: Exception -> L40
    L24:
        if (r8 != null) goto L26;
        String r9 = "";
    L27:
        if (r13 == null) goto L29;
        Object r14 = r13.get("currency");     // Catch: Exception -> L40
    L31:
        if ((r14 instanceof String) == false) goto L33;
        r5 = (String) r14;     // Catch: Exception -> L40
    L33:
        if (r5 != null) goto L35;
        String r15 = "";
    L36:
        r r16 = d;     // Catch: Exception -> L40
        if (r16 == null) goto L48;
        String r17 = r11.b();     // Catch: Exception -> L40
        Intrinsics.checkNotNullExpressionValue(r17, "event.eventId");     // Catch: Exception -> L40
        r16.c(r17, r9, r7, r15);     // Catch: Exception -> L40
        return;
    L48:
        return;
    L35:
        r15 = r5;
        goto L36
    L29:
        r14 = null;
        goto L31
    L26:
        r9 = r8;
        goto L27
    L22:
        r8 = null;
        goto L24
    L17:
        r4 = null;
        goto L19
    L12:
        if ((r6 instanceof String) == false) goto L14;
        r3 = Double.parseDouble((String) r6);     // Catch: Exception -> L40
        goto L14
    L7:
        r6 = null;
    L40:
        e = move-exception;
        m.c("ThirdTrackModel", "onActualReportAF error", e, new Object[0]);
    }

    private final void p(Context r4, ThirdTrackEvent r5) {
        m.m("ThirdTrackModel", "actual report firebase event: " + r5.b(), new Object[0]);
        r r6 = d;
        if (r6 == null) goto L6;
        String r1 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r1, "event.eventId");
        r6.b(1, r1, r5.c());
        return;
    }

    private final void q(final ThirdTrackEvent r8, final UserInfoKS r9, final boolean r10) {
        WeakReference<Context> r0 = c;
        if (r0 == null) goto L9;
        final Context r4 = r0.get();
        if (r4 == null) goto L10;
        final String r5 = r8.b();
        u.y(new j(r8, r10, r4, r5, r9));
        return;
    L10:
        return;
    }

    private static final void r(ThirdTrackEvent r8, boolean r9, Context r10, String r11, UserInfoKS r12) {
        Intrinsics.checkNotNullParameter(r8, "$event");
        Intrinsics.checkNotNullParameter(r10, "$context");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AF_FIREBASE_STAT_CONFIG);
        if ((r0 instanceof AfAndFirebaseStatConfig) == false) goto L5;
        AfAndFirebaseStatConfig r1 = (AfAndFirebaseStatConfig) r0;
    L7:
        if (r1 != null) goto L10;
        m.w("ThirdTrackModel", "onHandleReport event: " + r8.b() + " fail, config is null", new Object[0]);
        return;
    L10:
        String r3 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r3, "event.eventId");
        List<AfAndFirebaseStatConfig.b> r4 = r1.a(r3);
        if (r4 != null) goto L13;
    L16:
        boolean r5 = true;
    L17:
        if (r5 == false) goto L27;
        m.w("ThirdTrackModel", "want report event: " + r8.b() + " condition is nullOrEmpty, fromOuterCall: " + r9, new Object[0]);
        if (r9 == true) goto L21;
        return;
    L21:
        if (r1.b() == false) goto L24;
        a.o(r10, r8);
    L24:
        if (r1.c() == false) goto L67;
        a.p(r10, r8);
        return;
    L67:
        return;
    L27:
        Iterator<AfAndFirebaseStatConfig.b> r13 = r4.iterator();
    L29:
        if (r13.hasNext() == false) goto L50;
        AfAndFirebaseStatConfig.b r2 = r13.next();
        List<ThirdTrackEvent> r6 = r2.c(r8, r12);
        if (r2.g() != 1) goto L33;
    L34:
        Iterator<ThirdTrackEvent> r7 = r6.iterator();
    L36:
        if (r7.hasNext() == false) goto L41;
        ThirdTrackEvent r14 = r7.next();
        k r15 = a;
        r15.o(r10, r14);
        if (p1.k(r11, r14.b()) == true) goto L36;
        r15.q(r14, r12, false);
    L41:
        if (r2.g() == 2) goto L44;
        if (r2.g() != 0) goto L29;
    L44:
        Iterator<ThirdTrackEvent> r16 = r6.iterator();
    L46:
        if (r16.hasNext() == false) goto L29;
        ThirdTrackEvent r17 = r16.next();
        k r18 = a;
        r18.p(r10, r17);
        if (p1.k(r11, r17.b()) == true) goto L46;
        r18.q(r17, r12, false);
        goto L46
    L33:
        if (r2.g() != 0) goto L41;
    L50:
        return;
    L13:
        if (r4.isEmpty() == true) goto L16;
        r5 = false;
        goto L17
    L5:
        r1 = null;
        goto L7
    }

    private static final void s(ThirdTrackEvent r2, UserInfoKS r3) {
        Intrinsics.checkNotNullParameter(r3, "$info");
        a.q(r2, r3, true);
    }

    private final void t(Map<String, String> r4, long r5) {
        if (r4 == null) goto L16;
        String r0 = r4.get("is_first_launch");
        String r1 = "";
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        String r6 = r4.get("af_dp");
        if (r6 == null) goto L11;
        r1 = r6;
    L11:
        if (p1.k(r0, "true") == true) goto L13;
        return;
    L13:
        if (p1.E(r1) == true) goto L18;
        com.yy.yylite.commonbase.hiido.i.I("fetch_dp/af/", SystemClock.uptimeMillis() - r5, "0");
        return;
    L18:
        return;
    }

    private final void u() {
        com.yy.appbase.deeplink.f.i("2");
    }

    @Override // com.yy.appbase.thirdreport.e
    public void a(@Nullable Activity r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("model start tracking context: ");
        if (r4 == null) goto L5;
        String r1 = r4.getClass().getName();
    L6:
        r0.append(r1);
        m.b("ThirdTrackModel", r0.toString(), new Object[0]);
        r r2 = d;
        if (r2 == null) goto L12;
        if (r4 != null) goto L10;
        return;
    L10:
        r2.a(r4);
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.thirdreport.e
    public synchronized void b(@NotNull String r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "token");     // Catch: Throwable -> L11
        if (b == false) goto L8;
        r r0 = d;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        r0.e(r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L8:
        m.w("ThirdTrackModel", "setFireBaseToken: " + r4 + " ignore, not init", new Object[0]);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.thirdreport.e
    @Nullable
    public AppsflyerLinkData c() {
        return e;
    }

    @Override // com.yy.appbase.thirdreport.e
    public void d(@Nullable String r2, double r3, @Nullable String r5, @Nullable String r6) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        ThirdTrackEvent r1 = new ThirdTrackEvent(r2);
        r1.d("revenue", Double.valueOf(r3));
        r1.d("content_id", r5);
        r1.d("currency", r6);
        f(r1);
        return;
    L4:
        if (r2.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @Override // com.yy.appbase.thirdreport.e
    public void e(@Nullable ThirdTrackEvent.Platform r6, @Nullable ThirdTrackEvent r7) {
        if (r6 == null) goto L25;
        if (r7 == null) goto L30;
        int r8 = a.a[r6.ordinal()];
        if (r8 != 1) goto L8;
        r r9 = d;
        if (r9 == null) goto L29;
        String r1 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r1, "event.eventId");
        r9.b(0, r1, r7.c());
        return;
    L29:
        return;
    L8:
        if (r8 != 2) goto L10;
        r r10 = d;
        if (r10 == null) goto L27;
    L20:
        String r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "event.eventId");
        r10.b(1, r0, r7.c());
        return;
    L27:
        return;
    L10:
        if (r8 != 3) goto L31;
        r r11 = d;
        if (r11 == null) goto L15;
        String r3 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r3, "event.eventId");
        r11.b(0, r3, r7.c());
    L15:
        r10 = d;
        if (r10 != null) goto L20;
        return;
    L31:
        return;
    L30:
        return;
    }

    @Override // com.yy.appbase.thirdreport.e
    public void f(@Nullable final ThirdTrackEvent r10) {
        boolean r1 = false;
        if (r10 != null) goto L5;
    L24:
        m.w("ThirdTrackModel", "onHandleReport event or eventId is null", new Object[0]);
        return;
    L5:
        if (p1.E(r10.b()) == true) goto L24;
        if (com.yy.appbase.account.b.n() <= 0) goto L16;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 != null) goto L12;
    L14:
        if (r1 == false) goto L16;
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
    L17:
        if (r0 != null) goto L19;
        q(r10, null, true);
        return;
    L19:
        long r3 = com.yy.appbase.account.b.n();
        final UserInfoKS r4 = r0.u3(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "userInfoService.getUserInfo(uid)");
        if (r4.ver > 0) goto L22;
        r0.EB(r3, new c(r3, r10));
        return;
    L22:
        u.W(new h(r10, r4));
        return;
    L12:
        if (r2.b(g0.class) != true) goto L14;
        r1 = true;
    L16:
        r0 = null;
        goto L17
    }

    public final synchronized void m(@NotNull Application r5, @Nullable com.yy.appbase.appsflyer.a r6, @Nullable r r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "context");     // Catch: Throwable -> L30
        if (b == false) goto L9;
        m.w("ThirdTrackModel", "init ignore, has init already", new Object[0]);     // Catch: Throwable -> L30
        monitor-exit(this);
        return;
    L9:
        if (com.yy.base.utils.g.e() == true) goto L14;
        if (r7 != null) goto L14;
        throw new RuntimeException("ThirdTrackModel init fail, handler must not null！");     // Catch: Throwable -> L30
    L14:
        b = true;     // Catch: Throwable -> L30
        c = new WeakReference(r5);     // Catch: Throwable -> L30
        d = r7;     // Catch: Throwable -> L30
        String r0 = l.a();     // Catch: Throwable -> L30
        if (p1.E(r0) == true) goto L17;
    L21:
        long r1 = SystemClock.uptimeMillis();     // Catch: Throwable -> L30
        if (r6 == null) goto L24;
        String r8 = r6.a(r5);     // Catch: Throwable -> L30
    L25:
        if (r7 == null) goto L27;
        r7.d(r5, r0, r8, new b(r1));     // Catch: Throwable -> L30
    L27:
        u();     // Catch: Throwable -> L30
        monitor-exit(this);
        return;
    L24:
        r8 = null;
        goto L25
    L17:
        if (com.yy.base.g.f == true) goto L20;
        u.y(new i());     // Catch: Throwable -> L30
        goto L21
    L20:
        throw new RuntimeException("hdid is empty,but 海度同学说这个一定会有值！");     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    }
}
