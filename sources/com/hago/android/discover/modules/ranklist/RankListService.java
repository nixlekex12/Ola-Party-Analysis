package com.hago.android.discover.modules.ranklist;

import com.hago.android.discover.s;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import net.ihago.recommend.api.discovery.GetUserRankReq;
import net.ihago.recommend.api.discovery.RankType;
import net.ihago.recommend.api.discovery.RankUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class RankListService implements s {

    @NotNull
    private final j a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ RankListService b;

        public a(int r1, RankListService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f r0 = new f(this.a, TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis()));
            RankListService.c(this.b).put(Integer.valueOf(this.a), r0);
            m.l("Discover.RankListService", "saveShownAsync: " + r0, new Object[0]);
            com.hago.android.discover.b.a().e().putString("rank_types_shown", com.yy.base.utils.json.a.o(RankListService.c(this.b).values().toArray(new f[0])));
        }
    }

    public RankListService() {
        this.a = k.b(RankListService$records$2.INSTANCE);
    }

    public static final /* synthetic */ Pair a(RankListService r0, Map r1) {
        return r0.f(r1);
    }

    public static final /* synthetic */ Map c(RankListService r0) {
        return r0.g();
    }

    public static final /* synthetic */ boolean d(RankListService r0) {
        return r0.h();
    }

    public static final /* synthetic */ void e(RankListService r0, int r1) {
        r0.k(r1);
    }

    private final Pair<Integer, RankUser> f(Map<Integer, RankUser> r5) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<Map.Entry<Integer, RankUser>> r6 = r5.entrySet().iterator();
    L3:
        boolean r2 = false;
        if (r6.hasNext() == false) goto L12;
        Map.Entry<Integer, RankUser> r1 = r6.next();
        if (e.a(r1.getValue()) == true) goto L8;
    L10:
        if (r2 == false) goto L3;
        r0.put(r1.getKey(), r1.getValue());
        goto L3
    L8:
        if (i(r1.getKey().intValue()) == false) goto L10;
        r2 = true;
        goto L10
    L12:
        Map.Entry r7 = (Map.Entry) r.i0(r0.entrySet());
        if (r7 == null) goto L16;
        return new Pair(r7.getKey(), r7.getValue());
    L16:
        return o.a(0, new RankUser.Builder().build());
    }

    private final Map<Integer, f> g() {
        return (Map) this.a.getValue();
    }

    private final boolean h() {
        if (((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M().getCurrentNaviType() == HomeNaviType.DISCOVER) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.appbase.constant.b.c(((h) ServiceManagerProxy.getService(h.class)).mN().k2().f().getName()) == false) goto L7;
        return true;
    }

    private final boolean i(int r2) {
        f r3 = g().get(Integer.valueOf(r2));
        if (r3 != null) goto L6;
        return true;
    L6:
        return !r3.b();
    }

    private final void j(final Function2<? super Integer, ? super RankUser, Unit> r10) {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.recommend.api.discovery.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        net.ihago.recommend.api.discovery.a r2 = (net.ihago.recommend.api.discovery.a) ((l) r1);
        GetUserRankReq.Builder r3 = new GetUserRankReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n()));
        RankType[] r4 = RankType.values();
        ArrayList r5 = new ArrayList();
        int r6 = r4.length;
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L13;
        RankType r8 = r4[r7];
        if (r8 != RankType.UNRECOGNIZED) goto L7;
    L9:
        boolean r9 = false;
    L10:
        if (r9 == false) goto L12;
        r5.add(r8);
    L12:
        r7 = r7 + 1;
        goto L3
    L7:
        if (r8 == RankType.RankTypeNone) goto L9;
        r9 = true;
        goto L10
    L13:
        ArrayList r11 = new ArrayList(r.w(r5, 10));
        Iterator r12 = r5.iterator();
    L15:
        if (r12.hasNext() == false) goto L17;
        r11.add(Integer.valueOf(((RankType) r12.next()).getValue()));
        goto L15
    L17:
        GetUserRankReq r13 = r3.types(r11).build();
        Intrinsics.checkNotNullExpressionValue(r13, "Builder()\n              …                 .build()");
        r2.g(r13).a().a(new RankListService$requestUserRank$3(this, r10)).a(RankListService$requestUserRank$4.INSTANCE);
    }

    private final void k(int r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r5, this), 0, r0.a());
    }

    @Override // com.hago.android.discover.s
    public void b() {
        j(new RankListService$checkRankDialog$1(this));
    }
}
