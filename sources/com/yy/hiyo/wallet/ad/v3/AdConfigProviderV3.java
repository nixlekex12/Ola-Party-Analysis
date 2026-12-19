package com.yy.hiyo.wallet.ad.v3;

import android.os.Handler;
import android.os.Looper;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.g;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.logger.m;
import com.yy.base.utils.s1;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.r0;
import com.yy.socialplatformbase.data.AdPlatform;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.n;
import kotlin.text.h;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.l1;
import net.matrix.advert.api.admin.CacheTimingType;
import net.matrix.advert.api.mgr.AdLimitation;
import net.matrix.advert.api.mgr.AdLocationInfo;
import net.matrix.advert.api.mgr.AdLocationStatus;
import net.matrix.advert.api.mgr.AdSceneInfo;
import net.matrix.advert.api.mgr.AdSource;
import net.matrix.advert.api.mgr.ListAdConfReq;
import net.matrix.advert.api.mgr.ListAdConfRes;
import net.matrix.advert.api.mgr.ListAllLocationIdsReq;
import net.matrix.advert.api.mgr.ListAllLocationIdsRes;
import net.matrix.advert.api.mgr.LocationConfVer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AdConfigProviderV3 {

    @NotNull
    private a a;

    @NotNull
    private final ArrayList<Integer> b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final j e;

    @NotNull
    private final ConcurrentHashMap<Integer, com.yy.hiyo.wallet.ad.v3.a> f;

    @NotNull
    private final ConcurrentHashMap<Integer, e> g;

    @Nullable
    private List<Long> h;

    @Nullable
    private Set<Long> i;

    @Nullable
    private List<Long> j;

    @Nullable
    private l1 k;

    @NotNull
    private final Handler l;

    @NotNull
    private final ConcurrentHashMap<CacheTimingType, Set<com.yy.hiyo.wallet.ad.v3.a>> m;

    public interface a {
        void a();
    }

    public AdConfigProviderV3(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r3;
        ArrayList<Integer> r4 = r.g(new Integer[]{Integer.valueOf(AdPlatform.facebook.value()), Integer.valueOf(AdPlatform.google.value()), Integer.valueOf(AdPlatform.vungle.value()), Integer.valueOf(AdPlatform.unity.value()), Integer.valueOf(AdPlatform.pangle.value()), Integer.valueOf(AdPlatform.topon.value()), Integer.valueOf(AdPlatform.tradplus.value())});
        List<Integer> r0 = g.c.b();
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r4.remove(Integer.valueOf(((Number) r1.next()).intValue()));
    L8:
        this.b = r4;
        this.c = "FTAdv.AdManagerV3.AdConfigProvider";
        this.d = "AD_CONFIG_V3_SERVER_IDS";
        this.e = k.b(AdConfigProviderV3$rpcService$2.INSTANCE);
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.l = new Handler(Looper.getMainLooper());
        this.m = new ConcurrentHashMap();
    }

    private static final void A(AdConfigProviderV3 r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        m.l(r8.c, "start vip expired countdown end", new Object[0]);
        ArrayList r0 = new ArrayList();
        Iterator<Map.Entry<Integer, com.yy.hiyo.wallet.ad.v3.a>> r1 = r8.f.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.wallet.ad.v3.a r2 = r1.next().getValue();
        if (r2.m() == false) goto L4;
        if (r2.c().isEmpty() == true) goto L9;
        r2.q(AdLocationStatus.AdLocationStatusOK.getValue());
        goto L4
    L9:
        r0.add(new LocationConfVer(Long.valueOf(r2.i()), ""));
        goto L4
    L12:
        if ((!r0.isEmpty()) == false) goto L23;
        kotlinx.coroutines.g.d(com.yy.base.coroutine.c.a.a(), null, null, new AdConfigProviderV3$startVipExpiredCountdown$1$2(r8, r0, null), 3, null);
        return;
    }

    public static /* synthetic */ void a(AdConfigProviderV3 r0) {
        A(r0);
    }

    public static final /* synthetic */ void b(AdConfigProviderV3 r0, int r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ ConcurrentHashMap c(AdConfigProviderV3 r0) {
        return r0.f;
    }

    public static final /* synthetic */ l1 d(AdConfigProviderV3 r0) {
        return r0.k;
    }

    public static final /* synthetic */ String e(AdConfigProviderV3 r0) {
        return r0.c;
    }

    public static final /* synthetic */ Object f(AdConfigProviderV3 r0, kotlin.coroutines.c r1) {
        return r0.s(r1);
    }

    public static final /* synthetic */ void g(AdConfigProviderV3 r0) {
        r0.w();
    }

    public static final /* synthetic */ Object h(AdConfigProviderV3 r0, List r1, int r2, Function0 r3, kotlin.coroutines.c r4) {
        return r0.x(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void i(AdConfigProviderV3 r0, l1 r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void j(AdConfigProviderV3 r0, long r1) {
        r0.z(r1);
    }

    private final Set<Long> n() {
        Set<Long> r0 = this.i;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L12;
        Set<Long> r2 = this.i;
        Intrinsics.e(r2);
        return r2;
    L12:
        Set<Long> r3 = zc.c.e();
        if (r3 == null) goto L16;
        this.i = r3;
        return r3;
    L16:
        return s0.d();
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void o(int r9) {
        l1 r0 = this.k;
        if (r0 == null) goto L5;
        l1.a.a(r0, null, 1, null);
    L5:
        this.k = kotlinx.coroutines.g.d(com.yy.base.coroutine.c.a.a(), null, null, new AdConfigProviderV3$getConfigFromServer$1(this, r9, null), 3, null);
    }

    private final net.matrix.advert.api.mgr.a p() {
        return (net.matrix.advert.api.mgr.a) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.util.List<java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    private final Object s(kotlin.coroutines.c<? super List<Long>> r13) {
        if ((r13 instanceof AdConfigProviderV3$getV3AdIds$1) == false) goto L7;
        AdConfigProviderV3$getV3AdIds$1 r0 = (AdConfigProviderV3$getV3AdIds$1) r13;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r14 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        boolean r4 = true;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        AdConfigProviderV3 r5 = (AdConfigProviderV3) r0.L$0;
        n.b(r14);
    L21:
        i0 r15 = (i0) r14;
        ?? r6 = 0;
        Object r7 = null;
        boolean r8 = false;
        if ((r15 instanceof r0) == false) goto L44;
        r6 = new ArrayList();
        List<Long> r16 = ((ListAllLocationIdsRes) ((r0) r15).f()).location_ids;
        r5.h = r16;
        if (r16 != null) goto L26;
    L29:
        boolean r9 = true;
    L30:
        if (r9 == true) goto L65;
        StringBuilder r10 = new StringBuilder();
        Set<Long> r11 = r5.n();
        Intrinsics.checkNotNullExpressionValue(r16, "ids");
        Iterator r17 = r16.iterator();
    L33:
        if (r17.hasNext() == false) goto L40;
        Long r12 = (Long) r17.next();
        if (r11.isEmpty() == true) goto L38;
        if (r11.contains(r12) == false) goto L33;
    L38:
        r6.add(r12);
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        r10.append(r12.longValue());
        r10.append(";");
        goto L33
    L40:
        if (r10.length() <= 0) goto L42;
        r8 = true;
    L42:
        if (r8 == false) goto L65;
        com.yy.base.utils.filestorage.b.l().D(true, r10.toString(), r5.d);
    L65:
        r5.j = r6;
        return r6;
    L26:
        if (r16.isEmpty() == true) goto L29;
        r9 = false;
        goto L30
    L44:
        String r18 = com.yy.base.utils.filestorage.b.l().t(true, r5.d);
        if (r18 != null) goto L47;
    L50:
        if (r4 == true) goto L65;
        Result.a r19 = Result.Companion;     // Catch: Throwable -> L58
        Intrinsics.checkNotNullExpressionValue(r18, "localCache");     // Catch: Throwable -> L58
        List r110 = h.J0(r18, new String[]{";"}, false, 0, 6, null);     // Catch: Throwable -> L58
        ArrayList r20 = new ArrayList(r.w(r110, 10));     // Catch: Throwable -> L58
        Iterator r111 = r110.iterator();     // Catch: Throwable -> L58
    L54:
        if (r111.hasNext() == false) goto L56;
        r20.add(kotlin.coroutines.jvm.internal.a.c(Long.parseLong((String) r111.next())));     // Catch: Throwable -> L58
        goto L54
    L56:
        Object r112 = Result.m826constructorimpl(r20);     // Catch: Throwable -> L58
    L61:
        if (Result.m832isFailureimpl(r112) == true) goto L64;
        r7 = r112;
    L64:
        r6 = (List) r7;
    L58:
        th = move-exception;
        Result.a r21 = Result.Companion;
        r112 = Result.m826constructorimpl(n.a(th));
        goto L61
    L47:
        if (r18.length() == 0) goto L50;
        r4 = false;
        goto L50
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r14);
        List<Long> r113 = this.j;
        if (r113 == null) goto L17;
        return r113;
    L17:
        net.matrix.advert.api.mgr.a r114 = p();
        ListAllLocationIdsReq r22 = new ListAllLocationIdsReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r22, "Builder().build()");
        j0<ListAllLocationIdsReq, ListAllLocationIdsRes> r115 = r114.b(r22);
        r0.L$0 = this;
        r0.label = 1;
        r14 = r115.c(r0);
        if (r14 != r2) goto L20;
        return r2;
    L20:
        r5 = this;
    L7:
        r0 = new AdConfigProviderV3$getV3AdIds$1(this, r13);
        goto L8
    }

    private final void t(Object r29) {
        AdConfigProviderV3 r0 = this;
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        int r2 = com.yy.base.utils.m.e(r1.birthday);
        ListAdConfRes r3 = (ListAdConfRes) r29;
        List<AdSceneInfo> r4 = r3.scenes;
        Intrinsics.checkNotNullExpressionValue(r4, "result.res.scenes");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        AdSceneInfo r6 = (AdSceneInfo) r5.next();
        ConcurrentHashMap<Integer, e> r7 = r0.g;
        Integer r8 = r6.scene_type;
        Intrinsics.checkNotNullExpressionValue(r8, "it.scene_type");
        e.a r9 = e.c;
        AdLimitation r10 = r6.limitation;
        Intrinsics.checkNotNullExpressionValue(r10, "it.limitation");
        r7.put(r8, r9.a(r10));
        goto L4
    L6:
        List<AdLocationInfo> r11 = r3.ads;
        Intrinsics.checkNotNullExpressionValue(r11, "result.res.ads");
        Iterator r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L48;
        AdLocationInfo r13 = (AdLocationInfo) r12.next();
        com.yy.hiyo.wallet.ad.v3.a r14 = r0.f.get(Integer.valueOf((int) r13.location_id.longValue()));
        com.yy.hiyo.wallet.ad.v3.a.C2450a r15 = com.yy.hiyo.wallet.ad.v3.a.n;
        Intrinsics.checkNotNullExpressionValue(r13, "ad");
        e.a r16 = e.c;
        AdLimitation r17 = r13.limitation;
        Intrinsics.checkNotNullExpressionValue(r17, "limitation");
        e r18 = r16.a(r17);
        int r19 = (int) r13.cache_num.longValue();
        Integer r20 = r13.status;
        String r110 = r13.str_version;
        List<AdSource> r21 = r13.source;
        if (r21 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue(r21, "source");
        ArrayList r22 = new ArrayList();
        Iterator<T> r23 = r21.iterator();
    L13:
        if (r23.hasNext() == false) goto L22;
        Object r24 = r23.next();
        AdSource r111 = (AdSource) r24;
        if (r0.b.contains(r111.ad_platform) == false) goto L19;
        Integer r112 = r111.ad_platform;
        Intrinsics.checkNotNullExpressionValue(r112, "adSource.ad_platform");
        if (r0.v(r112.intValue(), r2) == true) goto L19;
        boolean r113 = true;
    L20:
        if (r113 == false) goto L13;
        r22.add(r24);
    L19:
        r113 = false;
        goto L20
    L22:
        List r25 = new ArrayList(r.w(r22, 10));
        Iterator r26 = r22.iterator();
    L24:
        if (r26.hasNext() == false) goto L27;
        AdSource r27 = (AdSource) r26.next();
        d.a r114 = d.j;
        Intrinsics.checkNotNullExpressionValue(r27, "it");
        r25.add(r114.a(r27, r13));
    L27:
        List r115 = r25;
        String r28 = r13.content_mapping_url;
        Long r30 = r13.group_id;
        Long r31 = r13.strategy_id;
        int r210 = r2;
        ListAdConfRes r211 = r3;
        int r116 = (int) r13.location_id.longValue();
        Integer r32 = r13.show_type;
        Integer r33 = r13.cache_timing;
        Boolean r117 = r13.is_ad_free;
        Iterator r212 = r12;
        Integer r34 = r13.scene_type;
        Intrinsics.checkNotNullExpressionValue(r110, "str_version");
        Intrinsics.checkNotNullExpressionValue(r20, "status");
        int r35 = r20.intValue();
        Intrinsics.checkNotNullExpressionValue(r28, "content_mapping_url");
        Intrinsics.checkNotNullExpressionValue(r30, "group_id");
        long r118 = r30.longValue();
        Intrinsics.checkNotNullExpressionValue(r31, "strategy_id");
        long r119 = r31.longValue();
        Intrinsics.checkNotNullExpressionValue(r32, "show_type");
        int r213 = r32.intValue();
        Intrinsics.checkNotNullExpressionValue(r33, "cache_timing");
        int r214 = r33.intValue();
        Intrinsics.checkNotNullExpressionValue(r117, "is_ad_free");
        boolean r215 = r117.booleanValue();
        Intrinsics.checkNotNullExpressionValue(r34, "scene_type");
        com.yy.hiyo.wallet.ad.v3.a r36 = new com.yy.hiyo.wallet.ad.v3.a(r116, r18, r19, r110, r35, r115, r28, r118, r119, r213, r214, r215, r34.intValue());
        if (r14 != null) goto L30;
        AdLocationInfo r37 = r13;
    L37:
        r0 = this;
        r0.f.put(Integer.valueOf((int) r37.location_id.longValue()), r36);
        if (r36.e() != CacheTimingType.CacheTimingTypeOpenGame.getValue()) goto L40;
    L43:
        CacheTimingType r38 = CacheTimingType.fromValue(r36.e());
        Set<com.yy.hiyo.wallet.ad.v3.a> r39 = r0.m.get(r38);
        if (r39 != null) goto L46;
        r39 = new HashSet();
        ConcurrentHashMap<CacheTimingType, Set<com.yy.hiyo.wallet.ad.v3.a>> r40 = r0.m;
        Intrinsics.checkNotNullExpressionValue(r38, "type");
        r40.put(r38, r39);
    L46:
        Intrinsics.checkNotNullExpressionValue(r39, "sceneCacheMap[type] ?: r…ist\n                    }");
        r39.add(r36);
    L47:
        boolean r41 = com.yy.base.g.a;
        r3 = r211;
        r2 = r210;
        r12 = r212;
        goto L8
    L40:
        if (r36.e() == CacheTimingType.CacheTimingTypeEnterRoom.getValue()) goto L43;
        if (r36.e() != CacheTimingType.CacheTimingTypeOpenApp.getValue()) goto L47;
    L30:
        if (r36.c().isEmpty() == true) goto L34;
        r37 = r13;
        if (Intrinsics.c(r14.f(), r37.str_version) == false) goto L37;
    L35:
        r36.p(r14.c());
        goto L37
    L34:
        r37 = r13;
        goto L35
    L26:
        r25 = r.m();
        goto L27
    L48:
        ListAdConfRes r42 = r3;
        Long r43 = r42.ad_free_expired_time;
        Intrinsics.checkNotNullExpressionValue(r43, "result.res.ad_free_expired_time");
        if (r43.longValue() <= 0) goto L62;
        Long r44 = r42.ad_free_expired_time;
        Intrinsics.checkNotNullExpressionValue(r44, "result.res.ad_free_expired_time");
        r0.z(r44.longValue());
        return;
    }

    private final boolean v(int r3, int r4) {
        if (r3 == AdPlatform.facebook.value()) goto L5;
        return false;
    L5:
        if (r4 >= 18) goto L9;
        return true;
    L9:
        return false;
    }

    private final void w() {
        p().d(new AdConfigProviderV3$registerNotify$1(this));
    }

    private final Object x(List<LocationConfVer> r11, int r12, Function0<Unit> r13, kotlin.coroutines.c<? super Unit> r14) {
        if ((r14 instanceof AdConfigProviderV3$reqConfig$2) == false) goto L7;
        AdConfigProviderV3$reqConfig$2 r0 = (AdConfigProviderV3$reqConfig$2) r14;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r15 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L17;
        if (r3 == 2) goto L16;
        if (r3 != 3) goto L15;
        n.b(r15);
    L41:
        return Unit.a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        int r16 = r0.I$0;
        Function0<Unit> r17 = (Function0) r0.L$2;
        List<LocationConfVer> r18 = (List) r0.L$1;
        AdConfigProviderV3 r4 = (AdConfigProviderV3) r0.L$0;
        n.b(r15);
    L37:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 3;
        if (r4.x(r18, r16, r17, r0) != r2) goto L41;
        return r2;
    L17:
        r12 = r0.I$0;
        r13 = (Function0) r0.L$2;
        r11 = (List) r0.L$1;
        r4 = (AdConfigProviderV3) r0.L$0;
        n.b(r15);
    L26:
        i0 r19 = (i0) r15;
        if ((r19 instanceof r0) == false) goto L33;
        r4.m.clear();
        r4.t(((r0) r19).f());
        r4.a.a();
        if (r13 == null) goto L32;
        r13.invoke();
    L32:
        return Unit.a;
    L33:
        int r110 = r12 + 1;
        m.l(r4.c, "retry get configs " + r110, new Object[0]);
        long r7 = (long) r110;
        r0.L$0 = r4;
        r0.L$1 = r11;
        r0.L$2 = r13;
        r0.I$0 = r110;
        r0.label = 2;
        if (DelayKt.b((2000 * r7) * r7, r0) != r2) goto L36;
        return r2;
    L36:
        Function0<Unit> r9 = r13;
        r18 = r11;
        r16 = r110;
        r17 = r9;
        goto L37
    L18:
        n.b(r15);
        if (r12 > 3) goto L21;
        r0.L$0 = this;
        r0.L$1 = r11;
        r0.L$2 = r13;
        r0.I$0 = r12;
        r0.label = 1;
        r15 = y(r11, r0);
        if (r15 != r2) goto L25;
        return r2;
    L25:
        r4 = this;
        goto L26
    L21:
        return Unit.a;
    L7:
        r0 = new AdConfigProviderV3$reqConfig$2(this, r14);
        goto L8
    }

    private final Object y(List<LocationConfVer> r3, kotlin.coroutines.c<? super i0<ListAdConfRes>> r4) {
        net.matrix.advert.api.mgr.a r0 = p();
        ListAdConfReq r5 = new ListAdConfReq.Builder().id_ver(r3).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder()\n              …\n                .build()");
        return r0.a(r5).c(r4);
    }

    private final void z(long r5) {
        this.l.removeCallbacksAndMessages(null);
        m.l(this.c, "cancel and start delay job", new Object[0]);
        long r6 = (r5 * ((long) 1000)) - s1.l();
        if (r6 >= 86400000) goto L5;
        m.l(this.c, "start vip expired countdown time=" + r6, new Object[0]);
        this.l.postDelayed(new c(this), r6);
        return;
    L5:
        m.l(this.c, "countdown time > 1 day", new Object[0]);
    }

    public final void k() {
        l1 r0 = this.k;
        if (r0 == null) goto L5;
        l1.a.a(r0, null, 1, null);
    L5:
        this.l.removeCallbacksAndMessages(null);
        p().c();
        this.f.clear();
        this.m.clear();
    }

    @Nullable
    public final Object l(int r9, @NotNull kotlin.coroutines.c<? super com.yy.hiyo.wallet.ad.v3.a> r10) {
        if ((r10 instanceof AdConfigProviderV3$forceGetAdConfig$1) == false) goto L7;
        AdConfigProviderV3$forceGetAdConfig$1 r0 = (AdConfigProviderV3$forceGetAdConfig$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r9 = r0.I$0;
        AdConfigProviderV3 r4 = (AdConfigProviderV3) r0.L$0;
        n.b(r11);
    L28:
        i0 r12 = (i0) r11;
        if ((r12 instanceof r0) == false) goto L32;
        r4.t(((r0) r12).f());
        return r4.f.get(kotlin.coroutines.jvm.internal.a.b(r9));
    L32:
        m.d(r4.c, "force get config from server error " + r9, new Object[0]);
    L33:
        return null;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r11);
        com.yy.hiyo.wallet.ad.v3.a r13 = this.f.get(kotlin.coroutines.jvm.internal.a.b(r9));
        if (r13 == null) goto L17;
        return r13;
    L17:
        long r6 = r9;
        List<Long> r14 = this.h;
        if (r14 != null) goto L20;
    L22:
        boolean r15 = false;
    L23:
        if (r15 == false) goto L33;
        ArrayList r16 = r.g(new LocationConfVer[]{new LocationConfVer(kotlin.coroutines.jvm.internal.a.c(r6), "")});
        r0.L$0 = this;
        r0.I$0 = r9;
        r0.label = 1;
        r11 = y(r16, r0);
        if (r11 != r2) goto L27;
        return r2;
    L27:
        r4 = this;
        goto L28
    L20:
        if (r14.contains(kotlin.coroutines.jvm.internal.a.c(r6)) != true) goto L22;
        r15 = true;
    L7:
        r0 = new AdConfigProviderV3$forceGetAdConfig$1(this, r10);
        goto L8
    }

    @Nullable
    public final com.yy.hiyo.wallet.ad.v3.a m(int r2) {
        return this.f.get(Integer.valueOf(r2));
    }

    @Nullable
    public final Set<com.yy.hiyo.wallet.ad.v3.a> q(@NotNull CacheTimingType r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        return this.m.get(r2);
    }

    @Nullable
    public final e r(int r2) {
        return this.g.get(Integer.valueOf(r2));
    }

    public final void u() {
        o(0);
    }
}
