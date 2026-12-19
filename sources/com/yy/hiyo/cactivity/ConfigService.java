package com.yy.hiyo.cactivity;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.s1;
import com.yy.hiyo.cactivity.base.bean.Theme;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetConfigReq;
import net.ihago.channel.srv.callact.GetConfigRes;
import net.ihago.channel.srv.callact.GetPermitReq;
import net.ihago.channel.srv.callact.GetPermitRes;
import net.ihago.channel.srv.callact.PermitCheckSource;
import net.ihago.channel.srv.callact.ThemeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ConfigService implements com.yy.hiyo.cactivity.base.service.e {

    @NotNull
    public static final a c = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private GetPermitRes b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public ConfigService() {
        this.a = kotlin.k.b(ConfigService$configCache$2.INSTANCE);
    }

    public static /* synthetic */ void e(Function1 r0, com.yy.hiyo.cactivity.base.bean.d r1, Throwable r2) {
        p(r0, r1, r2);
    }

    public static /* synthetic */ com.yy.hiyo.cactivity.base.bean.d f(com.yy.hiyo.cactivity.base.bean.d r0, com.yy.hiyo.cactivity.base.bean.d r1, GetPermitRes r2) {
        return n(r0, r1, r2);
    }

    public static /* synthetic */ void g(Function1 r0, com.yy.hiyo.cactivity.base.bean.d r1, com.yy.hiyo.cactivity.base.bean.d r2) {
        o(r0, r1, r2);
    }

    public static final /* synthetic */ void h(ConfigService r0, String r1, com.yy.appbase.callback.b r2) {
        r0.k(r1, r2);
    }

    public static final /* synthetic */ void i(ConfigService r0, GetConfigRes r1) {
        r0.q(r1);
    }

    public static final /* synthetic */ void j(ConfigService r0, GetPermitRes r1) {
        r0.b = r1;
    }

    private final void k(String r4, com.yy.appbase.callback.b<Theme> r5) {
        Iterator<T> r0 = com.yy.hiyo.cactivity.base.bean.d.c.a().m().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((Theme) r1).getId(), r4) == false) goto L4;
    L9:
        Theme r2 = (Theme) r1;
        if (r2 != null) goto L13;
        if (r5 == null) goto L19;
        r5.W8(-1, "not found", new Object[0]);
        return;
    L19:
        return;
    L13:
        if (r5 == null) goto L21;
        r5.O1(r2, new Object[0]);
        return;
    L21:
        return;
    L8:
        r1 = null;
        goto L9
    }

    private final com.yy.base.cache.e<com.yy.hiyo.cactivity.base.bean.d> l() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-configCache>(...)");
        return (com.yy.base.cache.e) r0;
    }

    private static final com.yy.hiyo.cactivity.base.bean.d n(com.yy.hiyo.cactivity.base.bean.d r0, com.yy.hiyo.cactivity.base.bean.d r1, GetPermitRes r2) {
        Intrinsics.checkNotNullParameter(r0, "$configData");
        r0.d(true);
        return r0;
    }

    private static final void o(Function1 r0, com.yy.hiyo.cactivity.base.bean.d r1, com.yy.hiyo.cactivity.base.bean.d r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "$configData");
        r0.invoke(r1);
    }

    private static final void p(Function1 r0, com.yy.hiyo.cactivity.base.bean.d r1, Throwable r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "$configData");
        r0.invoke(r1);
    }

    private final void q(GetConfigRes r9) {
        com.yy.hiyo.cactivity.base.bean.c r0 = com.yy.hiyo.cactivity.base.bean.d.c.a();
        r0.z(true);
        Long r1 = r9.notify_before_start;
        Intrinsics.checkNotNullExpressionValue(r1, "configRes.notify_before_start");
        r0.x(r1.longValue());
        Long r2 = r9.act_last_max_hours;
        Intrinsics.checkNotNullExpressionValue(r2, "configRes.act_last_max_hours");
        r0.o(s1.b.a(r2.longValue()));
        Long r3 = r9.act_last_min;
        Intrinsics.checkNotNullExpressionValue(r3, "configRes.act_last_min");
        r0.p(r3.longValue());
        Long r4 = r9.act_less_start;
        Intrinsics.checkNotNullExpressionValue(r4, "configRes.act_less_start");
        r0.q(r4.longValue());
        Long r5 = r9.modify_limit_time;
        Intrinsics.checkNotNullExpressionValue(r5, "configRes.modify_limit_time");
        r0.s(r5.longValue());
        Long r6 = r9.desc_length_min;
        Intrinsics.checkNotNullExpressionValue(r6, "configRes.desc_length_min");
        r0.v(r6.longValue());
        Long r7 = r9.desc_length_max;
        Intrinsics.checkNotNullExpressionValue(r7, "configRes.desc_length_max");
        r0.t(r7.longValue());
        Long r8 = r9.act_more_start;
        Intrinsics.checkNotNullExpressionValue(r8, "configRes.act_more_start");
        r0.u(s1.f.c(r8.longValue()));
        r0.m().clear();
        List<Theme> r10 = r0.m();
        List<ThemeInfo> r11 = r9.theme_infos;
        Intrinsics.checkNotNullExpressionValue(r11, "configRes.theme_infos");
        ArrayList r12 = new ArrayList(r.w(r11, 10));
        Iterator<T> r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        ThemeInfo r14 = (ThemeInfo) r13.next();
        String r15 = r14.id;
        Intrinsics.checkNotNullExpressionValue(r15, "it.id");
        String r16 = r14.name;
        Intrinsics.checkNotNullExpressionValue(r16, "it.name");
        r12.add(new Theme(r15, r16));
        goto L4
    L6:
        r10.addAll(r12);
        Boolean r17 = r9.is_resident_entrance;
        Intrinsics.checkNotNullExpressionValue(r17, "configRes.is_resident_entrance");
        r0.y(r17.booleanValue());
        Boolean r18 = r9.disable_brief_notify;
        Intrinsics.checkNotNullExpressionValue(r18, "configRes.disable_brief_notify");
        r0.r(r18.booleanValue());
        String r19 = r9.official_label;
        if (r19 != null) goto L9;
        r19 = "";
    L9:
        r0.w(r19);
    }

    @Override // com.yy.hiyo.cactivity.base.service.e
    public void a(@NotNull final String r4, @Nullable final com.yy.appbase.callback.b<Theme> r5) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        if (com.yy.hiyo.cactivity.base.bean.d.c.a().n() == false) goto L5;
        k(r4, r5);
        return;
    L5:
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        GetConfigReq r2 = new GetConfigReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().build()");
        ((net.ihago.channel.srv.callact.a) ((l) r1)).k(r2).a().a(new ConfigService$getThemeById$1(this, r4, r5)).a(new ConfigService$getThemeById$2(r5));
    }

    @Override // com.yy.hiyo.cactivity.base.service.e
    public void b(@Nullable final com.yy.appbase.callback.b<GetPermitRes> r4) {
        GetPermitReq r0 = new GetPermitReq.Builder().source(Integer.valueOf(PermitCheckSource.PCS_DDL_CREATE.getValue())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r2)).q(r0).a().a(new ConfigService$getDDLCreatePermit$1(r4)).a(new ConfigService$getDDLCreatePermit$2(r4));
    }

    @Override // com.yy.hiyo.cactivity.base.service.e
    public void c(@NotNull String r4, @NotNull Function1<? super com.yy.hiyo.cactivity.base.bean.d, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.hiyo.cactivity.base.bean.d r0 = l().m(com.yy.base.cache.h.a(new Object[]{r4}));
        Intrinsics.checkNotNullExpressionValue(r0, "configCache.get(JCacheKey.buildCacheKey(cid))");
        com.yy.hiyo.cactivity.base.bean.d r1 = r0;
        if (r1.c() == false) goto L5;
        r5.invoke(r1);
        return;
    L5:
        m(r4, r5);
    }

    @Override // com.yy.hiyo.cactivity.base.service.e
    @NotNull
    public com.yy.hiyo.cactivity.base.bean.d d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.hiyo.cactivity.base.bean.d r5 = l().m(com.yy.base.cache.h.a(new Object[]{r4}));
        Intrinsics.checkNotNullExpressionValue(r5, "configCache.get(JCacheKey.buildCacheKey(cid))");
        return r5;
    }

    @Override // com.yy.hiyo.cactivity.base.service.e
    @NotNull
    public com.yy.hiyo.cactivity.base.bean.c getData() {
        return com.yy.hiyo.cactivity.base.service.e.a.a(this);
    }

    public void m(@NotNull final String r6, @NotNull final Function1<? super com.yy.hiyo.cactivity.base.bean.d, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.hiyo.cactivity.base.bean.d r0 = l().m(com.yy.base.cache.h.a(new Object[]{r6}));
        Intrinsics.checkNotNullExpressionValue(r0, "configCache.get(JCacheKey.buildCacheKey(cid))");
        final com.yy.hiyo.cactivity.base.bean.d r1 = r0;
        Unit r2 = Unit.a;
        com.yy.base.taskexecutor.job.a r3 = com.yy.base.taskexecutor.job.a.e(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "just(Unit)");
        com.yy.base.taskexecutor.job.a r4 = com.yy.base.taskexecutor.job.d.c(r3, new ConfigService$getConfigForceServer$configTask$1(r1, this));
        com.yy.base.taskexecutor.job.a r5 = com.yy.base.taskexecutor.job.a.e(r2);
        Intrinsics.checkNotNullExpressionValue(r5, "just(Unit)");
        com.yy.base.taskexecutor.job.a.k(r4, com.yy.base.taskexecutor.job.d.c(r5, new ConfigService$getConfigForceServer$permitTask$1(r6, r1)), new g(r1)).c(new h(r7, r1)).b(new i(r7, r1)).g();
    }
}
