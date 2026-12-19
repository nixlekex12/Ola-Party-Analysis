package com.yy.hiyo.wallet.ad.v3;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i1;
import com.yy.base.utils.s1;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.ranges.l;
import kotlin.text.h;
import net.matrix.advert.api.admin.AdSceneType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AdLimiter {

    @NotNull
    private final AdConfigProviderV3 a;

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ AdLimiter a;
        final /* synthetic */ int b;

        public a(AdLimiter r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdLimiter r2 = this.a;
            monitor-enter(r2);
            long r3 = s1.l();     // Catch: Throwable -> L59
            AdLimiter.f(this.a).putLong(AdLimiter.d(this.a, this.b), r3);     // Catch: Throwable -> L59
            String r7 = AdLimiter.f(this.a).getString(AdLimiter.c(this.a, this.b), "");     // Catch: Throwable -> L59
            String r0 = s1.g(r3, "year-mon-day");     // Catch: Throwable -> L59
            int r6 = 1;
            if (r7 != null) goto L7;
        L10:
            boolean r8 = true;
        L12:
            if (r8 == false) goto L14;
            AdLimiter.f(this.a).putString(AdLimiter.c(this.a, this.b), r0 + "_1");     // Catch: Throwable -> L59
        L19:
            com.yy.hiyo.wallet.ad.v3.a r9 = AdLimiter.e(this.a).m(this.b);     // Catch: Throwable -> L59
            if (r9 == null) goto L22;
            Integer r10 = Integer.valueOf(r9.j());     // Catch: Throwable -> L59
        L23:
            if (r10 != null) goto L25;
        L56:
            Unit r1 = Unit.a;     // Catch: Throwable -> L59
            monitor-exit(r2);
            return;
        L25:
            if (r10.intValue() == AdSceneType.AdSceneTypeGame.getValue()) goto L56;
            AdLimiter.f(this.a).putLong(AdLimiter.b(this.a, r10.intValue()), r3);     // Catch: Throwable -> L59
            String r14 = AdLimiter.f(this.a).getString(AdLimiter.a(this.a, r10.intValue()), "");     // Catch: Throwable -> L59
            if (r14 != null) goto L29;
        L32:
            boolean r11 = true;
        L33:
            if (r11 == false) goto L35;
            AdLimiter.f(this.a).putString(AdLimiter.a(this.a, r10.intValue()), r0 + "_1");     // Catch: Throwable -> L59
        L40:
            int r12 = AdSceneType.AdSceneTypeAll.getValue();     // Catch: Throwable -> L59
            if (AdLimiter.e(this.a).r(r12) == null) goto L56;
            AdLimiter.f(this.a).putLong(AdLimiter.b(this.a, r12), r3);     // Catch: Throwable -> L59
            String r15 = AdLimiter.f(this.a).getString(AdLimiter.a(this.a, r12), "");     // Catch: Throwable -> L59
            if (r15 != null) goto L45;
        L48:
            boolean r4 = true;
        L49:
            if (r4 == false) goto L52;
            i1 r5 = AdLimiter.f(this.a);     // Catch: Throwable -> L59
            String r13 = AdLimiter.a(this.a, r12);     // Catch: Throwable -> L59
            String r16 = r0 + "_1";     // Catch: Throwable -> L59
        L51:
            r5.putString(r13, r16);     // Catch: Throwable -> L59
            goto L56
        L52:
            List r17 = h.J0(r15, new String[]{"_"}, false, 0, 6, null);     // Catch: Throwable -> L59
            if (Intrinsics.c(r17.get(0), r0) == false) goto L55;
            r6 = 1 + Integer.parseInt((String) r17.get(1));     // Catch: Throwable -> L59
        L55:
            r5 = AdLimiter.f(this.a);     // Catch: Throwable -> L59
            r13 = AdLimiter.a(this.a, r12);     // Catch: Throwable -> L59
            r16 = r0 + '_' + r6;     // Catch: Throwable -> L59
            goto L51
        L45:
            if (r15.length() == 0) goto L48;
            r4 = false;
            goto L49
        L35:
            List r18 = h.J0(r14, new String[]{"_"}, false, 0, 6, null);     // Catch: Throwable -> L59
            if (Intrinsics.c(r18.get(0), r0) == false) goto L38;
            int r19 = Integer.parseInt((String) r18.get(1)) + 1;     // Catch: Throwable -> L59
        L39:
            AdLimiter.f(this.a).putString(AdLimiter.a(this.a, r10.intValue()), r0 + '_' + r19);     // Catch: Throwable -> L59
            goto L40
        L38:
            r19 = 1;
            goto L39
        L29:
            if (r14.length() == 0) goto L32;
            r11 = false;
            goto L33
        L22:
            r10 = null;
            goto L23
        L14:
            List r20 = h.J0(r7, new String[]{"_"}, false, 0, 6, null);     // Catch: Throwable -> L59
            if (Intrinsics.c(r20.get(0), r0) == false) goto L17;
            int r21 = Integer.parseInt((String) r20.get(1)) + 1;     // Catch: Throwable -> L59
        L18:
            AdLimiter.f(this.a).putString(AdLimiter.c(this.a, this.b), r0 + '_' + r21);     // Catch: Throwable -> L59
            goto L19
        L17:
            r21 = 1;
            goto L18
        L7:
            if (r7.length() == 0) goto L10;
            r8 = false;
        L59:
            th = move-exception;
            throw th;
        }
    }

    public AdLimiter(@NotNull AdConfigProviderV3 r2) {
        Intrinsics.checkNotNullParameter(r2, "configProviderV3");
        this.a = r2;
        this.b = "FTAdv.AdManagerV3.adLimit";
        this.c = k.b(AdLimiter$setting$2.INSTANCE);
    }

    public static final /* synthetic */ String a(AdLimiter r0, int r1) {
        return r0.k(r1);
    }

    public static final /* synthetic */ String b(AdLimiter r0, int r1) {
        return r0.l(r1);
    }

    public static final /* synthetic */ String c(AdLimiter r0, int r1) {
        return r0.m(r1);
    }

    public static final /* synthetic */ String d(AdLimiter r0, int r1) {
        return r0.n(r1);
    }

    public static final /* synthetic */ AdConfigProviderV3 e(AdLimiter r0) {
        return r0.a;
    }

    public static final /* synthetic */ i1 f(AdLimiter r0) {
        return r0.p();
    }

    private final boolean i(int r10, String r11, String r12, e r13, String r14) {
        if (r13 != null) goto L5;
    L20:
        return false;
    L5:
        if (r13.a() <= 0) goto L20;
        if (r11 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == true) goto L20;
        List r15 = h.J0(r11, new String[]{"_"}, false, 0, 6, null);
        if (Intrinsics.c(r15.get(0), r12) == false) goto L20;
        long r16 = Long.parseLong((String) r15.get(1));
        if (r16 < r13.a()) goto L20;
        m.l(this.b, r10 + ' ' + r14 + " show to much time one day, cur" + r16 + " limit:" + r13.a(), new Object[0]);
        return true;
    L9:
        if (r11.length() == 0) goto L12;
        r2 = false;
        goto L13
    }

    private final boolean j(int r7, long r8, long r10, e r12, String r13) {
        if (r12 != null) goto L5;
    L12:
        return false;
    L5:
        if (r12.b() <= 0) goto L12;
        if (r8 <= 0) goto L12;
        if ((r10 - r8) >= r12.b()) goto L12;
        m.l(this.b, r7 + ' ' + r13 + " show too frequently", new Object[0]);
        return true;
    }

    private final String k(int r4) {
        return com.yy.appbase.account.b.n() + "_s_show_date_" + r4;
    }

    private final String l(int r4) {
        return com.yy.appbase.account.b.n() + "_s_show_time_" + r4;
    }

    private final String m(int r4) {
        return com.yy.appbase.account.b.n() + "_show_date_" + r4;
    }

    private final String n(int r4) {
        return com.yy.appbase.account.b.n() + "_show_time_" + r4;
    }

    private final i1 p() {
        return (i1) this.c.getValue();
    }

    @NotNull
    public final AdLimitStatus g(int r13) {
        com.yy.hiyo.wallet.ad.v3.a r0 = this.a.m(r13);
        if (r0 == null) goto L24;
        e r5 = r0.h();
        if (r5 == null) goto L24;
        int r1 = r0.j();
        String r4 = s1.g(s1.l(), "year-mon-day");
        if (r1 == AdSceneType.AdSceneTypeGame.getValue()) goto L13;
        int r2 = AdSceneType.AdSceneTypeAll.getValue();
        e r10 = this.a.r(r2);
        String r8 = p().getString(k(r2), "");
        Intrinsics.checkNotNullExpressionValue(r4, "currentDate");
        if (i(r13, r8, r4, r10, "global") == false) goto L13;
        return AdLimitStatus.DAY_LIMIT;
    L13:
        e r11 = this.a.r(r1);
        String r9 = p().getString(k(r1), "");
        Intrinsics.checkNotNullExpressionValue(r4, "currentDate");
        if (i(r13, r9, r4, r11, "scene:" + r1) == false) goto L18;
        return AdLimitStatus.DAY_LIMIT;
    L18:
        if (i(r13, p().getString(m(r13), ""), r4, r5, "ad") == false) goto L22;
        return AdLimitStatus.DAY_LIMIT;
    L22:
        return AdLimitStatus.NONE;
    L24:
        return AdLimitStatus.NONE;
    }

    @NotNull
    public final AdLimitStatus h(int r22) {
        com.yy.hiyo.wallet.ad.v3.a r0 = this.a.m(r22);
        if (r0 == null) goto L37;
        e r10 = r0.h();
        if (r10 == null) goto L37;
        int r11 = r0.j();
        long r12 = s1.l();
        String r14 = s1.g(r12, "year-mon-day");
        if (r11 == AdSceneType.AdSceneTypeGame.getValue()) goto L17;
        int r6 = AdSceneType.AdSceneTypeAll.getValue();
        e r16 = this.a.r(r6);
        String r13 = "";
        if (j(r22, p().getLong(l(r6), 0), r12, r16, "global") == true) goto L12;
        String r2 = p().getString(k(r6), r13);
        Intrinsics.checkNotNullExpressionValue(r14, "currentDate");
        if (i(r22, r2, r14, r16, "global") == true) goto L16;
    L18:
        e r9 = this.a.r(r11);
        if (j(r22, p().getLong(l(r11), 0), r12, r9, "scene:" + r11) == true) goto L21;
        String r3 = p().getString(k(r11), r13);
        Intrinsics.checkNotNullExpressionValue(r14, "currentDate");
        if (i(r22, r3, r14, r9, "scene:" + r11) == false) goto L27;
        return AdLimitStatus.DAY_LIMIT;
    L27:
        if (j(r22, p().getLong(n(r22), 0), r12, r10, "ad") == false) goto L31;
        return AdLimitStatus.TIME_LIMIT;
    L31:
        if (i(r22, p().getString(m(r22), r13), r14, r10, "ad") == false) goto L35;
        return AdLimitStatus.DAY_LIMIT;
    L35:
        return AdLimitStatus.NONE;
    L21:
        return AdLimitStatus.TIME_LIMIT;
    L16:
        return AdLimitStatus.DAY_LIMIT;
    L12:
        return AdLimitStatus.TIME_LIMIT;
    L17:
        r13 = "";
    L37:
        return AdLimitStatus.NONE;
    }

    public final long o(int r14) {
        com.yy.hiyo.wallet.ad.v3.a r0 = this.a.m(r14);
        long r1 = -1;
        if (r0 == null) goto L29;
        e r3 = r0.h();
        if (r3 == null) goto L29;
        e r4 = this.a.r(r0.j());
        if (r4 == null) goto L13;
        long r7 = p().getLong(l(r0.j()), 0);
        if (r7 == 0) goto L13;
        long r8 = r7 + r4.b();
    L15:
        if (r0.j() == AdSceneType.AdSceneTypeGame.getValue()) goto L22;
        AdConfigProviderV3 r2 = this.a;
        AdSceneType r5 = AdSceneType.AdSceneTypeAll;
        e r6 = r2.r(r5.getValue());
        if (r6 == null) goto L22;
        long r9 = p().getLong(l(r5.getValue()), 0);
        if (r9 == 0) goto L22;
        long r10 = r9 + r6.b();
    L23:
        long r11 = p().getLong(n(r14), 0);
        if (r11 == 0) goto L28;
        r1 = r11 + r3.b();
    L28:
        return l.d(l.d(r1, r8), r10);
    L22:
        r10 = -1;
    L13:
        r8 = -1;
    L29:
        return -1;
    }

    public final void q(int r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this, r5), 0, r0.a());
    }
}
