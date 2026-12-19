package com.yy.hiyo.channel.plugins.family.service;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.plugins.family.base.f;
import com.yy.hiyo.channel.plugins.family.base.l;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.o;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.family.base.s;
import com.yy.hiyo.channel.plugins.family.home.FamilyInfoPage;
import com.yy.hiyo.channel.plugins.family.widget.FamilyInfoCardView;
import com.yy.hiyo.proto.p0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetRedPointBannerIdsReq;
import net.ihago.money.api.family.GetEnterRankReq;
import net.ihago.money.api.family.GetFamilyInfoReq;
import net.ihago.money.api.family.GetUpgradeRewardReq;
import net.ihago.money.api.familymall.GetEntryInfoReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyService implements n, t {

    @NotNull
    private final net.ihago.money.api.family.d a;

    @Nullable
    private q b;

    @NotNull
    private final o c;

    @NotNull
    private final l d;

    @NotNull
    private final ConcurrentHashMap<Long, q> f;

    @Nullable
    private String g;
    private boolean h;
    private boolean i;
    private long j;

    @NotNull
    private final CopyOnWriteArrayList<WeakReference<Function1<Boolean, Unit>>> k;
    private boolean l;

    public static final class a implements com.yy.appbase.callback.b<List<? extends FamilyTheme>> {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.appbase.callback.b<String> c;

        a(int r1, int r2, com.yy.appbase.callback.b<String> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        private final String a(int r3, int r4, List<FamilyTheme> r5) {
            Iterator<FamilyTheme> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L22;
            FamilyTheme r0 = r6.next();
            Integer r1 = r0.first_type.type;
            if (r1 == null) goto L4;
            if (r1.intValue() != r3) goto L4;
            Iterator<FamilyThemeInfo> r7 = r0.second_types.iterator();
        L12:
            if (r7.hasNext() == false) goto L21;
            FamilyThemeInfo r8 = r7.next();
            Integer r2 = r8.type;
            if (r2 == null) goto L12;
            if (r2.intValue() != r4) goto L12;
            return r8.name;
        L21:
            return r0.first_type.name;
        L22:
            m.d("FamilyService", "findThemeName not found, firstType %d, secondType %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
            return null;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends FamilyTheme> r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.c.W8(-1, "request error", new Object[0]);
        }

        public void b(@NotNull List<FamilyTheme> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, "themes");
            Intrinsics.checkNotNullParameter(r4, "ext");
            String r5 = a(this.a, this.b, r3);
            if (r5 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == false) goto L11;
            this.c.W8(-1, "not found", new Object[0]);
            return;
        L11:
            this.c.O1(r5, new Object[0]);
            return;
        L5:
            if (r5.length() == 0) goto L8;
            r0 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ FamilyService b;

        public b(String r1, FamilyService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean r3 = false;
            m.l("FamilyService", "banner click " + this.a, new Object[0]);
            Result.a r2 = Result.Companion;     // Catch: Throwable -> L19
            String r4 = d1.p("key_family_external_ids_clicked", "");     // Catch: Throwable -> L19
            if (r4 != null) goto L6;
        L7:
            r3 = true;
        L8:
            if (r3 == false) goto L10;
            d1.y("key_family_external_ids_clicked", this.a);     // Catch: Throwable -> L19
        L17:
            Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L19
            return;
        L10:
            List r5 = h.J0(this.a, new String[]{","}, false, 0, 6, null);     // Catch: Throwable -> L19
            Intrinsics.checkNotNullExpressionValue(r4, "localValue");     // Catch: Throwable -> L19
            List r0 = h.J0(r4, new String[]{","}, false, 0, 6, null);     // Catch: Throwable -> L19
            Iterator r6 = r5.iterator();     // Catch: Throwable -> L19
        L12:
            if (r6.hasNext() == false) goto L16;
            String r7 = (String) r6.next();     // Catch: Throwable -> L19
            if (r0.contains(r7) == true) goto L12;
            r4 = r4 + ',' + r7;     // Catch: Throwable -> L19
            goto L12
        L16:
            d1.y("key_family_external_ids_clicked", r4);     // Catch: Throwable -> L19
            goto L17
        L6:
            if (r4.length() != 0) goto L8;
        L19:
            th = move-exception;
            Result.a r1 = Result.Companion;
            Result.m826constructorimpl(kotlin.n.a(th));
        }
    }

    public static final class c implements y.c {
        final /* synthetic */ com.yy.hiyo.channel.base.l a;
        final /* synthetic */ String b;

        public static final class a implements com.yy.hiyo.channel.base.service.d1.f {
            final /* synthetic */ ChannelDetailInfo a;

            a(ChannelDetailInfo r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
                m.d("FamilyService", "getRoleService error=" + r3 + ", msg=" + r4 + ", cid=" + r2, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(@Nullable String r2, int r3) {
                Message r4 = Message.obtain();
                r4.what = com.yy.appbase.a.d.s;
                r4.obj = this.a;
                r4.arg1 = r3;
                v.r().v(r4);
            }
        }

        c(com.yy.hiyo.channel.base.l r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            m.d("FamilyService", "getChannelDetailInfo error=" + r3 + ", msg=" + r4 + ", cid=" + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            m.l("FamilyService", "getChannelDetailInfo: " + r4, new Object[0]);
            this.a.tm(this.b).t3().wd(new a(r4));
        }
    }

    public static final class d implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ FamilyService a;

        d(FamilyService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull q r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2.b() == true) goto L5;
            Message r4 = Message.obtain();
            r4.what = com.yy.hiyo.channel.b.H;
            v.r().v(r4);
            return;
        L5:
            if (r2.c() == false) goto L7;
            com.yy.hiyo.channel.plugins.family.base.c r5 = r2.a();
            Intrinsics.e(r5);
            s r6 = new s(r5.b());
            r6.f("5");
            this.a.Gp(r6);
            return;
        L7:
            FamilyService r7 = this.a;
            com.yy.hiyo.channel.plugins.family.base.c r8 = r2.a();
            Intrinsics.e(r8);
            FamilyService.f(r7, r8.b());
        }
    }

    public FamilyService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.family.d.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.money.api.family.d) ((com.yy.hiyo.proto.l) r1);
        this.c = new com.yy.hiyo.channel.plugins.family.service.a();
        this.d = new FamilyConfigService();
        this.f = new ConcurrentHashMap();
        z.i().p(e.q, this);
        z.i().p(e.r, this);
        z.i().p(a0.E0, this);
        z.i().p(com.yy.appbase.notify.a.x0, this);
        z.i().p(com.yy.appbase.notify.a.S, this);
        this.j = -1;
        this.k = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ ConcurrentHashMap b(FamilyService r0) {
        return r0.f;
    }

    public static final /* synthetic */ CopyOnWriteArrayList c(FamilyService r0) {
        return r0.k;
    }

    public static final /* synthetic */ q d(FamilyService r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean e(FamilyService r0, boolean r1, String r2) {
        return r0.n(r1, r2);
    }

    public static final /* synthetic */ void f(FamilyService r0, String r1) {
        r0.p(r1);
    }

    public static final /* synthetic */ void h(FamilyService r0, long r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void i(FamilyService r0, q r1) {
        r0.b = r1;
    }

    private final boolean n(boolean r3, String r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
        return false;
    L5:
        this.i = r3;
        if (r3 == false) goto L10;
        r0 = !Intrinsics.c(d1.o("key_family_mail_clicked_ver_" + com.yy.appbase.account.b.n()), r4);
        if (r0 == false) goto L10;
        this.g = r4;
    L10:
        this.h = r0;
        return r0;
    }

    private final void p(String r3) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
        return;
    L5:
        c r1 = new c(r0, r3);
        j r4 = r0.tm(r3);
        if (r4 == null) goto L11;
        y r5 = r4.x();
        if (r5 == null) goto L12;
        r5.zb(r1);
        return;
    L12:
        return;
    }

    private final void q() {
        this.l = true;
        l(new FamilyService$registerRedPointUpdateNotify$1(this));
        ((net.ihago.money.api.familymall.a) p0.a.a(net.ihago.money.api.familymall.a.class)).b(new FamilyService$registerRedPointUpdateNotify$2(this));
    }

    private final void s(final long r4, final com.yy.appbase.callback.b<q> r6) {
        GetFamilyInfoReq r0 = new GetFamilyInfoReq.Builder().uid(Long.valueOf(r4)).build();
        net.ihago.money.api.family.d r1 = this.a;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).a().a(new FamilyService$requestFamilyInfoByUid$1(r4, this, r6)).a(new FamilyService$requestFamilyInfoByUid$2(r6));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void A6(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "bannerIds");
        if (r5.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(r5, this), 0, r2.a());
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    @Nullable
    public q Cc(long r2) {
        return this.f.get(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void Et(@NotNull final com.yy.appbase.callback.b<f> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetEnterRankReq r0 = new GetEnterRankReq.Builder().build();
        net.ihago.money.api.family.d r1 = this.a;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new FamilyService$getRankFamilies$1(r4)).a(new FamilyService$getRankFamilies$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void Gp(@NotNull s r3) {
        Intrinsics.checkNotNullParameter(r3, "openParam");
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.I;
        r0.obj = r3;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void H0(@NotNull String r3, @NotNull final com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetFamilyInfoReq r5 = new GetFamilyInfoReq.Builder().fid(r3).build();
        net.ihago.money.api.family.d r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        r0.b(r5).a().a(new FamilyService$getFamilyInfo$1(this, r4)).a(new FamilyService$getFamilyInfo$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void Jv(@NotNull final Function2<? super Boolean, ? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "cb");
        net.ihago.money.api.appconfigcenter.a r0 = (net.ihago.money.api.appconfigcenter.a) p0.a.a(net.ihago.money.api.appconfigcenter.a.class);
        GetRedPointBannerIdsReq.Builder r1 = new GetRedPointBannerIdsReq.Builder().location(47);
        Boolean r2 = Boolean.TRUE;
        GetRedPointBannerIdsReq r3 = r1.multi_infos(r2).app_filter_time(r2).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder()\n              …                 .build()");
        r0.c(r3).a().a(new FamilyService$getHasExternalBanner$1(this, r4)).a(new FamilyService$getHasExternalBanner$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void Kj(long r4, @NotNull com.yy.appbase.callback.b<q> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (r4 != com.yy.appbase.account.b.n()) goto L5;
        n.a.a(this, false, r6, 1, null);
        return;
    L5:
        s(r4, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void Lq(@NotNull e0 r4, @NotNull com.yy.hiyo.channel.plugins.family.base.c r5, @NotNull DefaultWindow r6) {
        Intrinsics.checkNotNullParameter(r4, "curChannel");
        Intrinsics.checkNotNullParameter(r5, "familyInfo");
        Intrinsics.checkNotNullParameter(r6, "window");
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "window.context");
        new com.yy.hiyo.channel.plugins.family.panel.b(r4, r5, r1).x(r6);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void Px(@NotNull final Function1<? super List<ActivityBannerInfo>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "cb");
        GetActivityBannerInfoReq.Builder r0 = new GetActivityBannerInfoReq.Builder().location(47);
        Boolean r1 = Boolean.TRUE;
        GetActivityBannerInfoReq r2 = r0.multi_infos(r1).app_filter_time(r1).build();
        net.ihago.money.api.appconfigcenter.a r3 = (net.ihago.money.api.appconfigcenter.a) p0.a.a(net.ihago.money.api.appconfigcenter.a.class);
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.a(r2).a().a(new FamilyService$getFamilyBannerInfo$1(r4)).a(FamilyService$getFamilyBannerInfo$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    @NotNull
    public l Q() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void XF() {
        String r0 = this.g;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L23;
        this.h = false;
        Iterator<T> r2 = this.k.iterator();
    L12:
        if (r2.hasNext() == false) goto L16;
        Function1 r3 = (Function1) ((WeakReference) r2.next()).get();
        if (r3 == null) goto L12;
        r3.invoke(Boolean.valueOf(this.h));
        goto L12
    L16:
        d1.y("key_family_mail_clicked_ver_" + com.yy.appbase.account.b.n(), this.g);
        return;
    L23:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void YD(boolean r5, @Nullable com.yy.appbase.callback.b<q> r6) {
        if (r5 == true) goto L11;
        q r7 = this.b;
        if (r7 == null) goto L11;
        Intrinsics.e(r7);
        if (r7.d() != com.yy.appbase.account.b.n()) goto L11;
        q r8 = this.b;
        Intrinsics.e(r8);
        if (r8.e() <= SystemClock.elapsedRealtime()) goto L11;
        if (r6 == null) goto L13;
        q r9 = this.b;
        Intrinsics.e(r9);
        r6.O1(r9, new Object[0]);
        return;
    L13:
        return;
    L11:
        s(com.yy.appbase.account.b.n(), r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.family.base.n
    @NotNull
    public View d8(@NotNull Context r4, long r5, @Nullable Function2<? super Boolean, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        FamilyInfoCardView r0 = new FamilyInfoCardView(r4, null, 2, 0 == true ? 1 : 0);
        r0.setVisibleListener(r7);
        r0.setUid(r5);
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    @NotNull
    public o eq() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void i6(int r3, int r4, @NotNull com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tJ(new a(r3, r4, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    @NotNull
    public com.yy.hiyo.channel.plugins.family.base.component.b iN(@NotNull Context r2, @NotNull s r3, @NotNull com.yy.hiyo.channel.plugins.family.base.component.c r4, @NotNull DefaultWindow r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "window");
        return new FamilyInfoPage(r2, r3, r4, r5);
    }

    public void l(@NotNull final Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "cb");
        if (this.j > 0) goto L5;
    L8:
        net.ihago.money.api.familymall.a r0 = (net.ihago.money.api.familymall.a) p0.a.a(net.ihago.money.api.familymall.a.class);
        GetEntryInfoReq r1 = new GetEntryInfoReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.a(r1).a().a(new FamilyService$getShowFamilyMailRedDot$1(this, r6)).a(new FamilyService$getShowFamilyMailRedDot$2(r6));
        return;
    L5:
        if ((System.currentTimeMillis() - this.j) >= 60000) goto L8;
        r6.invoke(Boolean.valueOf(this.h));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        int r5 = r4.a;
        boolean r1 = false;
        if (r5 != com.yy.appbase.notify.a.x0) goto L6;
    L4:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
    L10:
        boolean r2 = true;
    L15:
        if (r2 == false) goto L18;
    L16:
        r1 = true;
    L20:
        if (r1 == false) goto L23;
        this.b = null;
        return;
    L23:
        if (r5 != e.q) goto L27;
        n(this.i, this.g);
        return;
    L27:
        return;
    L18:
        if (r5 != com.yy.appbase.notify.a.S) goto L20;
    L12:
        if (r5 == a0.E0) goto L10;
        r2 = false;
        goto L15
    L6:
        if (r5 == e.r) goto L4;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    @Nullable
    public q p8() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void pH(@NotNull String r3, @NotNull final com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.h> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetUpgradeRewardReq r5 = new GetUpgradeRewardReq.Builder().fid(r3).build();
        net.ihago.money.api.family.d r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        r0.d(r5).a().a(new FamilyService$requestFamilyUpgradeInfo$1(r4)).a(new FamilyService$requestFamilyUpgradeInfo$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void qd(@NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.k.add(new WeakReference(r3));
        if (this.l == true) goto L5;
        q();
        return;
    L5:
        r3.invoke(Boolean.valueOf(this.h));
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.n
    public void uw() {
        n.a.a(this, false, new d(this), 1, null);
    }
}
