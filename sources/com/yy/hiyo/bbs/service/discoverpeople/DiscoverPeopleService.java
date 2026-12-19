package com.yy.hiyo.bbs.service.discoverpeople;

import androidx.annotation.MainThread;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleSource;
import com.yy.hiyo.bbs.g1;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import net.ihago.bbs.srv.mgr.DiscoverPeopleReq;
import net.ihago.bbs.srv.mgr.DiscoverPeopleRes;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.ReadDiscoverReq;
import net.ihago.bbs.srv.mgr.ReadDiscoverRes;
import net.ihago.room.api.relationchainrrec.GetYouMayLikeReq;
import net.ihago.room.api.relationchainrrec.GetYouMayLikeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeopleService implements com.yy.hiyo.bbs.base.service.f {

    @NotNull
    private final String a;

    @NotNull
    private final Map<String, r.d> b;

    @NotNull
    private final Map<String, com.yy.base.datamapper.a<DiscoverPeopleRes, DiscoverUser, Object>> c;

    @NotNull
    private final DiscoverPeopleModuleData d;

    @NotNull
    private Pair<Float, Float> f;

    @NotNull
    private String g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoverPeopleSource.values().length];
            r0[DiscoverPeopleSource.HOME_DISCOVER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[DiscoverPeopleSource.HOME_RECOMMEND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[DiscoverPeopleSource.DISCOVER_TAB.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[DiscoverPeopleSource.NEARBY_TAB.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class b extends k<ReadDiscoverRes> {
        b() {
        }
    }

    public static final class c extends k<GetYouMayLikeRes> {
        final /* synthetic */ DiscoverPeopleService g;
        final /* synthetic */ Function1<List<String>, Unit> h;
        final /* synthetic */ Function0<Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        c(DiscoverPeopleService r1, Function1<? super List<String>, Unit> r2, Function0<Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetYouMayLikeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d(DiscoverPeopleService.d(this.g), "requestHotChannelAvatarList onError code: " + r4, new Object[0]);
            Function0<Unit> r5 = this.i;
            if (r5 == null) goto L6;
            r5.invoke();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetYouMayLikeRes) r1, r2, r4);
        }

        public void x(@NotNull GetYouMayLikeRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            boolean r1 = false;
            m.l(DiscoverPeopleService.d(this.g), "requestHotChannelAvatarList onResponse code: " + r5 + " , msg: " + r7, new Object[0]);
            if (r.u(r5) == false) goto L13;
            List<String> r6 = r4.avatars;
            if (r6 != null) goto L7;
        L8:
            r1 = true;
        L9:
            if (r1 == true) goto L13;
            Function1<List<String>, Unit> r8 = this.h;
            if (r8 == null) goto L17;
            List<String> r9 = r4.avatars;
            Intrinsics.checkNotNullExpressionValue(r9, "res.avatars");
            r8.invoke(r9);
            return;
        L17:
            return;
        L7:
            if (r6.isEmpty() == false) goto L9;
        L13:
            Function0<Unit> r10 = this.i;
            if (r10 == null) goto L19;
            r10.invoke();
            return;
        }
    }

    public DiscoverPeopleService() {
        this.a = "DiscoverPeopleService";
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new DiscoverPeopleModuleData();
        q();
        p();
        Float r1 = Float.valueOf(0.0f);
        this.f = new Pair(r1, r1);
        this.g = "";
    }

    public static final /* synthetic */ void b(DiscoverPeopleService r0, DiscoverPeopleSource r1, long r2, long r4, long r6) {
        r0.f(r1, r2, r4, r6);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.list.a c(DiscoverPeopleService r0, DiscoverPeopleSource r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ String d(DiscoverPeopleService r0) {
        return r0.a;
    }

    public static final /* synthetic */ Map e(DiscoverPeopleService r0) {
        return r0.c;
    }

    private final void f(DiscoverPeopleSource r2, long r3, long r5, long r7) {
        r.d r4 = this.b.get(r2.getDesc());
        if (r4 == null) goto L6;
        r4.a = r3;
        r4.b = r5;
        r4.d = r7;
        return;
    }

    private final com.yy.base.event.kvo.list.a<Object> h(DiscoverPeopleSource r2) {
        int r3 = a.a[r2.ordinal()];
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L19;
        if (r3 == 3) goto L18;
        if (r3 != 4) goto L12;
        return i().getNearbyDiscoverPeopleList();
    L12:
        throw new NoWhenBranchMatchedException();
    L18:
        return i().getDiscoverTabDiscoverPeopleList();
    L19:
        return i().getHomeRecommendPeopleList();
    L16:
        return i().getHomeDiscoverPeopleList();
    }

    private final String l() {
        if (kotlin.text.h.C(this.g) == false) goto L14;
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 == null) goto L9;
        UserInfoKS r1 = r0.u3(com.yy.appbase.account.b.n());
        if (r1 == null) goto L9;
        String r2 = r1.city;
    L10:
        if (r2 != null) goto L12;
        r2 = "";
    L12:
        this.g = r2;
        return r2;
    L9:
        r2 = null;
        goto L10
    L14:
        return this.g;
    }

    private final Pair<Float, Float> n() {
        float r0 = this.f.getFirst().floatValue();
        float r2 = 0.0f;
        Float r3 = Float.valueOf(0.0f);
        if (r0 != 0.0f) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L39;
        if (this.f.getSecond().floatValue() != 0.0f) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L39;
        g0 r5 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r5 == null) goto L17;
        UserInfoKS r6 = r5.u3(com.yy.appbase.account.b.n());
        if (r6 == null) goto L17;
        String r7 = r6.locationTude;
    L18:
        if (r7 != null) goto L20;
    L23:
        boolean r8 = true;
    L24:
        if (r8 == false) goto L33;
        com.yy.location.e r9 = com.yy.location.d.f(false);
        if (r9 == null) goto L28;
        float r10 = (float) r9.f();
    L29:
        Float r11 = Float.valueOf(r10);
        if (r9 == null) goto L32;
        r2 = (float) r9.e();
    L32:
        Pair<Float, Float> r12 = new Pair(r11, Float.valueOf(r2));
    L37:
        this.f = r12;
        return r12;
    L28:
        r10 = 0.0f;
        goto L29
    L33:
        String[] r13 = (String[]) new Regex("_").split(r7, 0).toArray(new String[0]);
        if (r13.length != 2) goto L36;
        r12 = new Pair(Float.valueOf(p1.U(r13[0])), Float.valueOf(p1.U(r13[1])));
        goto L37
    L36:
        r12 = new Pair(r3, r3);
        goto L37
    L20:
        if (kotlin.text.h.C(r7) == true) goto L23;
        r8 = false;
    L17:
        r7 = null;
        goto L18
    L10:
        r4 = false;
    L39:
        return this.f;
    L5:
        r1 = false;
        goto L6
    }

    private final void p() {
        this.c.put(DiscoverPeopleSource.HOME_DISCOVER.getDesc(), new g());
        this.c.put(DiscoverPeopleSource.HOME_RECOMMEND.getDesc(), new h());
        this.c.put(DiscoverPeopleSource.DISCOVER_TAB.getDesc(), new f());
        this.c.put(DiscoverPeopleSource.NEARBY_TAB.getDesc(), new f());
    }

    private final void q() {
        Map<String, r.d> r0 = this.b;
        String r1 = DiscoverPeopleSource.HOME_DISCOVER.getDesc();
        r.d r2 = new r.d();
        r2.a = 0;
        r2.b = 0;
        r2.c = 0;
        r2.d = 0;
        r0.put(r1, r2);
        Map<String, r.d> r3 = this.b;
        String r4 = DiscoverPeopleSource.HOME_RECOMMEND.getDesc();
        r.d r5 = new r.d();
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
        r5.d = 0;
        r3.put(r4, r5);
        Map<String, r.d> r6 = this.b;
        String r7 = DiscoverPeopleSource.DISCOVER_TAB.getDesc();
        r.d r8 = new r.d();
        r8.a = 0;
        r8.b = 0;
        r8.c = 10;
        r8.d = 0;
        r6.put(r7, r8);
        Map<String, r.d> r9 = this.b;
        String r10 = DiscoverPeopleSource.NEARBY_TAB.getDesc();
        r.d r11 = new r.d();
        r11.a = 0;
        r11.b = 0;
        r11.c = 10;
        r11.d = 0;
        r9.put(r10, r11);
    }

    private final void s(final DiscoverPeopleSource r11, @MainThread final n<? super List<Object>, ? super Boolean, ? super String, Unit> r12, @MainThread final Function0<Unit> r13) {
        Pair<Float, Float> r0 = n();
        float r1 = r0.component1().floatValue();
        float r2 = r0.component2().floatValue();
        Page r3 = r.z(this.b.get(r11.getDesc()));
        DiscoverPeopleReq r4 = new DiscoverPeopleReq.Builder().lng(Float.valueOf(r1)).lat(Float.valueOf(r2)).source(Integer.valueOf(r11.getValue())).bbs_social_discover(1).city(l()).page(r3).build();
        final g1 r5 = com.yy.hiyo.bbs.b.a.a("DiscoverPeoplePresenter", "bbs/getDiscoverPeople");
        p0.a r6 = p0.a;
        Object r7 = net.ihago.bbs.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r7, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.bbs.srv.mgr.a) ((l) r7)).b(r4).a().a(new DiscoverPeopleService$requestDiscoverPeopleFromServer$1(this, r11, r13, r5, r12)).a(new DiscoverPeopleService$requestDiscoverPeopleFromServer$2(this, r13, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.f
    public void Jm(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        i().getJoinedActivities().add(r2);
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return i();
    }

    @Override // com.yy.hiyo.bbs.base.service.f
    public void R5(@NotNull final DiscoverPeopleSource r2, @Nullable final n<? super List<Object>, ? super Boolean, ? super String, Unit> r3, @Nullable final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "source");
        s(r2, new DiscoverPeopleService$loadMore$1(r3, this, r2), new DiscoverPeopleService$loadMore$2(r4, this, r2));
    }

    @NotNull
    public DiscoverPeopleModuleData i() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.base.service.f
    public void k9(@Nullable Function1<? super List<String>, Unit> r4, @Nullable Function0<Unit> r5) {
        GetYouMayLikeReq r0 = new GetYouMayLikeReq.Builder().build();
        r.o().H(r0, new c(this, r4, r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.f
    public void x8(long r2) {
        ReadDiscoverReq r3 = new ReadDiscoverReq.Builder().blocked_uids(kotlin.collections.r.e(Long.valueOf(r2))).build();
        r.o().H(r3, new b());
    }

    @Override // com.yy.hiyo.bbs.base.service.f
    public void ya(@NotNull final DiscoverPeopleSource r10, @Nullable final n<? super List<Object>, ? super Boolean, ? super String, Unit> r11, @Nullable final Function0<Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "source");
        f(r10, 0, 0, 0);
        s(r10, new DiscoverPeopleService$refresh$1(r11, this, r10), new DiscoverPeopleService$refresh$2(r12, this, r10));
    }
}
