package com.duowan.hiyo.dress.innner.service;

import androidx.annotation.WorkerThread;
import com.duowan.hiyo.dress.base.bean.DressFaceBSInfo;
import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.innner.resource.DressResourceManager;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.DataConfig;
import com.yy.appbase.unifyconfig.config.p3;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r0;
import commodity.CommodityType;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.BagItem;
import net.ihago.money.api.dressup.BatchGetUserDressingReq;
import net.ihago.money.api.dressup.CheckUserReq;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.DressLog;
import net.ihago.money.api.dressup.GetConfigReq;
import net.ihago.money.api.dressup.GetConfigRes;
import net.ihago.money.api.dressup.GetCurProductReq;
import net.ihago.money.api.dressup.GetCurProductRes;
import net.ihago.money.api.dressup.GetMyDressLogReq;
import net.ihago.money.api.dressup.GetTabsReq;
import net.ihago.money.api.dressup.GetTabsRes;
import net.ihago.money.api.dressup.ItemResult;
import net.ihago.money.api.dressup.ListEditPartReq;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.SetUserReq;
import net.ihago.money.api.dressup.Tab;
import net.ihago.money.api.dressup.UpdateUserDressupReq;
import net.ihago.money.api.dressup.UpdateUserDressupRes;
import net.ihago.money.api.dressup.UpdateUserGenderReq;
import net.ihago.money.api.dressup.UserDressing;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityExtend;
import net.ihago.money.api.globalmetadata.CustomFaceExtend;
import net.ihago.money.api.globalmetadata.MakeUpExtend;
import net.ihago.money.api.globalmetadata.Resource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressDataService extends com.duowan.hiyo.dress.innner.service.a implements o {

    @NotNull
    private final DressData b;

    @Nullable
    private DressUpListInfo c;

    @NotNull
    private final ConcurrentHashMap<Long, DressUpListInfo> d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final net.ihago.money.api.dressup.a g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CommodityType.values().length];
            r0[CommodityType.CommodityTypeMakeUp.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ DressDataService b;
        final /* synthetic */ long c;
        final /* synthetic */ boolean d;
        final /* synthetic */ Function1 f;

        public b(int r1, DressDataService r2, long r3, boolean r5, Function1 r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int r0 = this.a;
            if (r0 != 0) goto L5;
            r0 = CommodityType.CommodityTypePersonalDecorate.getValue();
        L5:
            GetTabsRes r3 = DressDataService.i(this.b).a(r0);
            long r1 = this.c;
            if (r1 > 0) goto L9;
            r1 = com.yy.appbase.account.b.n();
        L9:
            long r10 = r1;
            DressMallData r4 = this.b.K().dressMallOf(r10);
            GetTabsReq.Builder r2 = new GetTabsReq.Builder().category(Integer.valueOf(r0));
            Object r5 = null;
            if (this.c <= 0) goto L12;
            r2.mall_ver(0L);
            r2.recv_uid(Long.valueOf(this.c));
        L20:
            com.yy.base.logger.m.l("FTDress.DressDataService", "requestTabs category: " + r0 + ",  " + r2.mall_ver, new Object[0]);
            net.ihago.money.api.dressup.a r6 = DressDataService.h(this.b);
            GetTabsReq r7 = r2.build();
            Intrinsics.checkNotNullExpressionValue(r7, "req.build()");
            i0<RES> r8 = r6.n(r7).e();
            if ((r8 instanceof r0) == false) goto L42;
            r0 r9 = (r0) r8;
            GetTabsRes r13 = (GetTabsRes) r9.f();
            if (r13 == null) goto L25;
            net.ihago.money.api.dressup.MallTab r14 = r13.mall_tab;
        L26:
            if (r14 == null) goto L42;
            GetTabsRes r15 = (GetTabsRes) r9.f();
            if (r15 == null) goto L30;
            net.ihago.money.api.dressup.MallTab r16 = r15.mall_tab;
        L31:
            if (r16 == null) goto L42;
            StringBuilder r11 = new StringBuilder();
            r11.append("requestTabs ");
            r11.append(r0);
            r11.append(", reqVer: ");
            r11.append(r2.mall_ver);
            r11.append(", resVer: ");
            Object r12 = r9.f();
            Intrinsics.e(r12);
            r11.append(((GetTabsRes) r12).mall_tab.ver);
            r11.append(", size: ");
            GetTabsRes r17 = (GetTabsRes) r9.f();
            if (r17 == null) goto L39;
            net.ihago.money.api.dressup.MallTab r18 = r17.mall_tab;
            if (r18 == null) goto L39;
            List<Tab> r19 = r18.tabs;
            if (r19 == null) goto L39;
            r5 = Integer.valueOf(r19.size());
        L39:
            r11.append(r5);
            com.yy.base.logger.m.l("FTDress.DressDataService", r11.toString(), new Object[0]);
            Object r20 = r9.f();
            Intrinsics.e(r20);
            GetTabsRes.Builder r21 = ((GetTabsRes) r20).newBuilder();
            l.a r22 = l.a;
            Object r23 = r9.f();
            Intrinsics.e(r23);
            r22.b(((GetTabsRes) r23).now.longValue() * ((long) 1000));
            Object r24 = r9.f();
            Intrinsics.e(r24);
            r21.mall_tab = ((GetTabsRes) r24).mall_tab;
            Object r25 = r9.f();
            Intrinsics.e(r25);
            r21.wardrobe_tab = ((GetTabsRes) r25).wardrobe_tab;
            Intrinsics.e(r21);
            GetTabsRes r110 = r21.build();
            DressDataService r26 = this.b;
            Intrinsics.checkNotNullExpressionValue(r110, "res");
            DressDataService.s(r26, r0, r110, r4, r10, this.d);
            if (r10 != com.yy.appbase.account.b.n()) goto L50;
            DressDataService.i(this.b).c(r0, r110);
        L50:
            u.X(new c(this.f, this.a), 0);
            return;
        L30:
            r16 = null;
            goto L31
        L25:
            r14 = null;
        L42:
            StringBuilder r27 = new StringBuilder();
            r27.append("requestTabs fail ");
            r27.append(r8);
            r27.append(", wardrobe_tab:");
            GetTabsRes r28 = (GetTabsRes) r8.getRes();
            if (r28 == null) goto L45;
            Object r29 = r28.wardrobe_tab;
        L46:
            r27.append(r29);
            r27.append(", mall_tab:");
            GetTabsRes r30 = (GetTabsRes) r8.getRes();
            if (r30 == null) goto L49;
            r5 = r30.mall_tab;
        L49:
            r27.append(r5);
            com.yy.base.logger.m.d("FTDress.DressDataService", r27.toString(), new Object[0]);
            DressDataService.s(this.b, r0, r3, r4, r10, this.d);
            goto L50
        L45:
            r29 = null;
            goto L46
        L12:
            net.ihago.money.api.dressup.MallTab r31 = r3.mall_tab;
            if (r31 == null) goto L15;
            Long r32 = r31.ver;
        L16:
            if (r32 != null) goto L18;
            long r33 = 0;
        L19:
            r2.mall_ver(Long.valueOf(r33));
            goto L20
        L18:
            Intrinsics.checkNotNullExpressionValue(r32, "cacheRes.mall_tab?.ver ?: 0");
            r33 = r32.longValue();
            goto L19
        L15:
            r32 = null;
            goto L16
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ int b;

        public c(Function1 r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf(this.b));
            return;
        }
    }

    public DressDataService() {
        this.b = new DressData();
        this.d = new ConcurrentHashMap();
        this.f = kotlin.k.b(DressDataService$tabsCache$2.INSTANCE);
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.dressup.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.g = (net.ihago.money.api.dressup.a) ((com.yy.hiyo.proto.l) r1);
    }

    private final DressUpListInfo C(UserDressing r12, Map<com.duowan.hiyo.virtualmall.resource.a, CommodityItem> r13) {
        ArrayList r5 = new ArrayList();
        List<DressItem> r0 = r12.dress_infos;
        Intrinsics.checkNotNullExpressionValue(r0, "it.dress_infos");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L18;
        DressItem r2 = (DressItem) r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "di");
        DressUpItem r3 = d.c(r2);
        Long r4 = r2.id;
        Intrinsics.checkNotNullExpressionValue(r4, "di.id");
        long r9 = r4.longValue();
        Integer r6 = r2.category;
        Intrinsics.checkNotNullExpressionValue(r6, "di.category");
        CommodityItem r7 = r13.get(new com.duowan.hiyo.dress.innner.service.c(r9, r6.intValue()));
        if (r7 == null) goto L11;
        if (r7.valid() == false) goto L11;
        r5.add(new DressUpInfo(r3, r7.getResourceUrl(), r7.getUnityResourceUrl(), r7.getUgcResourceUrl()));
    L11:
        StringBuilder r8 = new StringBuilder();
        r8.append("parseUserDressing can not found CommodityItem ");
        r8.append(r3);
        r8.append(", ");
        if (r7 == null) goto L14;
        String r10 = r7.getName();
    L15:
        r8.append(r10);
        String r11 = r8.toString();
        com.yy.base.logger.m.d("FTDress.DressDataService", r11, new Object[0]);
        if (com.yy.base.env.l.F() == false) goto L4;
        ToastUtils.n(com.yy.base.g.b, r11);
        goto L4
    L14:
        r10 = null;
        goto L15
    L18:
        Long r14 = r12.uid;
        Intrinsics.checkNotNullExpressionValue(r14, "it.uid");
        long r15 = r14.longValue();
        Integer r16 = r12.gender;
        Intrinsics.checkNotNullExpressionValue(r16, "it.gender");
        int r17 = r16.intValue();
        Integer r18 = r12.skin_color;
        Intrinsics.checkNotNullExpressionValue(r18, "it.skin_color");
        DressUpListInfo r19 = new DressUpListInfo(r15, r17, r18.intValue(), r5, DressFaceBSInfo.Companion.b(r12.custom_face_data));
        if (r19.getUid() != com.yy.appbase.account.b.n()) goto L21;
        com.yy.base.logger.m.l("FTDress.DressDataService", "dressUpInfo update myself " + r19, new Object[0]);
        oH(r19);
    L21:
        this.d.put(Long.valueOf(r19.getUid()), r19);
        return r19;
    }

    private final List<DressUpListInfo> D(List<UserDressing> r13) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L8;
        UserDressing r1 = (UserDressing) r14.next();
        Long r2 = r1.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        long r3 = r2.longValue();
        Integer r4 = r1.gender;
        Intrinsics.checkNotNullExpressionValue(r4, "it.gender");
        int r5 = r4.intValue();
        Integer r6 = r1.skin_color;
        Intrinsics.checkNotNullExpressionValue(r6, "it.skin_color");
        DressUpListInfo r11 = new DressUpListInfo(r3, r5, r6.intValue(), null, DressFaceBSInfo.Companion.b(r1.custom_face_data), 8, null);
        r0.add(r11);
        if (r11.getUid() != com.yy.appbase.account.b.n()) goto L4;
        oH(r11);
        goto L4
    L8:
        return r0;
    }

    private final g H(com.duowan.hiyo.dress.innner.service.c r4, DressMallCategoryData r5) {
        Iterator<MallTab> r6 = r5.getMallTabs().iterator();
    L4:
        if (r6.hasNext() == false) goto L14;
        MallTab r0 = r6.next();
        if (Intrinsics.c(r0.getKey(), r4) == true) goto L7;
        Iterator<SubMallTab> r1 = r0.getSubTabs().iterator();
    L10:
        if (r1.hasNext() == false) goto L4;
        SubMallTab r2 = r1.next();
        if (Intrinsics.c(r2.getKey(), r4) == false) goto L10;
        return r2;
    L7:
        return r0;
    L14:
        com.yy.base.logger.m.d("FTDress.DressDataService", "findTab can not found tab: " + r4, new Object[0]);
        return null;
    }

    private final void J(List<CommodityItem> r8, boolean r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L40;
        CommodityItem r1 = (CommodityItem) r10.next();
        Commodity r2 = r1.getCommodity();
        if (r2 == null) goto L8;
        CommodityType r3 = r2.commodity_type;
    L9:
        if (r3 != null) goto L11;
        int r4 = -1;
    L13:
        if (r4 != 1) goto L4;
        Commodity r5 = r1.getCommodity();
        if (r5 == null) goto L27;
        CommodityExtend r6 = r5.commodity_extend;
        if (r6 == null) goto L27;
        MakeUpExtend r7 = r6.makeup_extend;
        if (r7 == null) goto L27;
        Long r11 = r7.all_color_palette_id;
        if (r11 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue(r11, "all_color_palette_id");
        long r12 = r11.longValue();
        if (r12 <= 0) goto L27;
        if (r0.contains(O(r12)) == true) goto L27;
        r0.add(O(r12));
    L27:
        Commodity r13 = r1.getCommodity();
        if (r13 == null) goto L4;
        CommodityExtend r14 = r13.commodity_extend;
        if (r14 == null) goto L4;
        MakeUpExtend r15 = r14.makeup_extend;
        if (r15 == null) goto L4;
        Long r16 = r15.rec_color_palette_id;
        if (r16 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r16, "rec_color_palette_id");
        long r17 = r16.longValue();
        if (r17 <= 0) goto L4;
        if (r0.contains(O(r17)) == true) goto L4;
        r0.add(O(r17));
        goto L4
    L11:
        r4 = a.a[r3.ordinal()];
        goto L13
    L8:
        r3 = null;
        goto L9
    L40:
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r0, r9, DressDataService$getCommodityExtendResource$2.INSTANCE, DressDataService$getCommodityExtendResource$3.INSTANCE);
    }

    private final void N(final int r3, boolean r4, final Function1<? super DressUpListInfo, Unit> r5) {
        DressUpListInfo r0 = this.c;
        if (r0 == null) goto L8;
        if (r4 == true) goto L8;
        if (r5 == null) goto L10;
        Intrinsics.e(r0);
        r5.invoke(r0);
        return;
    L10:
        return;
    L8:
        l0("", r.e(Long.valueOf(com.yy.appbase.account.b.n())), r4, new DressDataService$getMyDressWithRetry$1(this, r5, r3));
    }

    private final com.duowan.hiyo.virtualmall.resource.a O(long r3) {
        return new com.duowan.hiyo.virtualmall.resource.a(r3, CommodityType.CommodityTypePalette);
    }

    private final j R() {
        return (j) this.f.getValue();
    }

    private final void S(List<CommodityItem> r13, GetCurProductRes r14, long r15, int r17, com.yy.base.callback.a<com.duowan.hiyo.dress.base.bean.j> r18) {
        LinkedHashMap r3 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r13, 10)), 16));
        Iterator<T> r1 = r13.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Object r2 = r1.next();
        r3.put(((CommodityItem) r2).getIdKey(), r2);
        goto L4
    L6:
        ArrayList r11 = new ArrayList();
        List<BagItem> r4 = r14.items;
        Intrinsics.checkNotNullExpressionValue(r4, "res.items");
        Iterator<T> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        BagItem r6 = (BagItem) r5.next();
        Long r7 = r6.item.id;
        Intrinsics.checkNotNullExpressionValue(r7, "it.item.id");
        long r8 = r7.longValue();
        Integer r9 = r6.item.category;
        Intrinsics.checkNotNullExpressionValue(r9, "it.item.category");
        com.duowan.hiyo.virtualmall.resource.a r10 = new com.duowan.hiyo.virtualmall.resource.a(r8, r9.intValue());
        CommodityItem r12 = (CommodityItem) r3.get(r10);
        if (r12 != null) goto L11;
        com.yy.base.logger.m.d("FTDress.DressDataService", "getUserDressBag can not found key: " + r10, new Object[0]);
        goto L8
    L11:
        DressItem r16 = r6.item;
        Intrinsics.checkNotNullExpressionValue(r16, "it.item");
        DressUpItem r19 = d.c(r16);
        Long r20 = r6.expire_at;
        Intrinsics.checkNotNullExpressionValue(r20, "it.expire_at");
        r11.add(new com.duowan.hiyo.dress.base.bean.a(r19, r20.longValue(), r12));
        goto L8
    L13:
        Long r0 = r14.expired_day;
        Intrinsics.checkNotNullExpressionValue(r0, "res.expired_day");
        r18.onResponse(new com.duowan.hiyo.dress.base.bean.j(r15, r17, r0.longValue(), r11));
    }

    private final void T(List<CommodityItem> r4, List<? extends MallBaseItem> r5) {
        LinkedHashMap r1 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r4, 10)), 16));
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Object r0 = r6.next();
        r1.put(((CommodityItem) r0).getIdKey(), r0);
        goto L4
    L6:
        Iterator<T> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        MallBaseItem r8 = (MallBaseItem) r7.next();
        r8.setCommodityItem((CommodityItem) r1.get(r8.getKey()));
        goto L8
    }

    private final void W(List<CommodityItem> r5, List<? extends MallBaseItem> r6, boolean r7) {
        LinkedHashMap r1 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r5, 10)), 16));
        Iterator<T> r0 = r5.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Object r2 = r0.next();
        r1.put(((CommodityItem) r2).getIdKey(), r2);
        goto L4
    L6:
        Iterator<T> r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        MallBaseItem r3 = (MallBaseItem) r8.next();
        r3.setCommodityItem((CommodityItem) r1.get(r3.getKey()));
        goto L8
    L10:
        J(r5, r7);
    }

    private final void X(List<CommodityItem> r17, List<DressItem> r18, com.yy.base.callback.a<List<com.duowan.hiyo.dress.innner.business.face.bean.a>> r19) {
        LinkedHashMap r2 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r17, 10)), 16));
        Iterator<T> r0 = r17.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Object r1 = r0.next();
        r2.put(((CommodityItem) r1).getIdKey(), r1);
        goto L4
    L6:
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r18.iterator();
    L8:
        if (r4.hasNext() == false) goto L26;
        DressItem r5 = (DressItem) r4.next();
        Long r6 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.id");
        long r7 = r6.longValue();
        Integer r8 = r5.category;
        Intrinsics.checkNotNullExpressionValue(r8, "it.category");
        com.duowan.hiyo.virtualmall.resource.a r9 = new com.duowan.hiyo.virtualmall.resource.a(r7, r8.intValue());
        CommodityItem r10 = (CommodityItem) r2.get(r9);
        if (r10 != null) goto L11;
        com.yy.base.logger.m.d("FTDress.DressDataService", "getUserDressBag can not found key: " + r9, new Object[0]);
        goto L8
    L11:
        Commodity r11 = r10.getCommodity();
        if (r11 == null) goto L20;
        CommodityExtend r12 = r11.commodity_extend;
        if (r12 == null) goto L20;
        CustomFaceExtend r13 = r12.custom_face_extend;
        if (r13 == null) goto L20;
        Resource r14 = r13.icon_select;
        if (r14 == null) goto L20;
        String r15 = r14.resource_url;
    L21:
        if (r15 != null) goto L23;
        r15 = "";
    L24:
        Long r16 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r16, "it.id");
        long r110 = r16.longValue();
        Integer r20 = r5.category;
        Intrinsics.checkNotNullExpressionValue(r20, "it.category");
        r3.add(new com.duowan.hiyo.dress.innner.business.face.bean.a(r110, r20.intValue(), r10.getIcon(), r15));
        goto L8
    L23:
        Intrinsics.checkNotNullExpressionValue(r15, "commodity.commodity?.com…elect?.resource_url ?: \"\"");
    L20:
        r15 = null;
        goto L21
    L26:
        r19.onResponse(r3);
    }

    private final void Y(DressUpListInfo r18, UpdateUserDressupRes r19, kotlin.jvm.functions.o<? super Integer, ? super String, ? super DressUpListInfo, ? super List<ItemResult>, Unit> r20) {
        List<DressItem> r3 = r19.dress_infos;
        Intrinsics.checkNotNullExpressionValue(r3, "res.dress_infos");
        ArrayList r5 = new ArrayList(r.w(r3, 10));
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        DressItem r7 = (DressItem) r4.next();
        Long r9 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r9, "it.id");
        long r10 = r9.longValue();
        Integer r8 = r7.category;
        Intrinsics.checkNotNullExpressionValue(r8, "it.category");
        r5.add(new com.duowan.hiyo.dress.innner.service.c(r10, r8.intValue()));
        goto L4
    L6:
        List r6 = com.duowan.hiyo.virtualmall.resource.b.a.b((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r5, false, 2, null);
        ArrayList r11 = new ArrayList(r.w(r6, 10));
        Iterator r12 = r6.iterator();
    L8:
        if (r12.hasNext() == false) goto L10;
        CommodityItem r13 = (CommodityItem) r12.next();
        r11.add(kotlin.o.a(Long.valueOf(r13.getIdKey().b()), r13));
        goto L8
    L10:
        Map r14 = j0.t(r11);
        List<DressItem> r15 = r19.dress_infos;
        Intrinsics.checkNotNullExpressionValue(r15, "res.dress_infos");
        ArrayList r16 = new ArrayList(r.w(r15, 10));
        Iterator<T> r17 = r15.iterator();
    L12:
        if (r17.hasNext() == false) goto L30;
        DressItem r21 = (DressItem) r17.next();
        Intrinsics.checkNotNullExpressionValue(r21, "it");
        DressUpItem r22 = d.c(r21);
        CommodityItem r23 = (CommodityItem) r14.get(r21.id);
        String r110 = "";
        if (r23 == null) goto L17;
        String r24 = r23.getResourceUrl();
        if (r24 == null) goto L17;
    L18:
        CommodityItem r111 = (CommodityItem) r14.get(r21.id);
        if (r111 == null) goto L22;
        String r112 = r111.getUnityResourceUrl();
        if (r112 == null) goto L22;
    L23:
        CommodityItem r25 = (CommodityItem) r14.get(r21.id);
        if (r25 == null) goto L29;
        String r26 = r25.getUgcResourceUrl();
        if (r26 == null) goto L29;
        r110 = r26;
    L29:
        r16.add(new DressUpInfo(r22, r24, r112, r110));
    L22:
        r112 = "";
    L17:
        r24 = "";
        goto L18
    L30:
        long r113 = r18.getUid();
        Integer r27 = r19.gender;
        Intrinsics.checkNotNullExpressionValue(r27, "res.gender");
        DressUpListInfo r28 = new DressUpListInfo(r113, r27.intValue(), r18.getSkinColor(), r16, DressFaceBSInfo.Companion.b(r19.custom_face_data));
        this.c = r28;
        k0(null);
        if (r20 == null) goto L40;
        Integer r29 = Integer.valueOf((int) r19.result.errcode.longValue());
        String r1 = r19.result.errmsg;
        Intrinsics.checkNotNullExpressionValue(r1, "res.result.errmsg");
        r20.invoke(r29, r1, r28, null);
        return;
    }

    private final List<String> Z(List<? extends MallBaseItem> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        Object r1 = r7.next();
        CommodityItem r2 = ((MallBaseItem) r1).getCommodityItem();
        boolean r3 = true;
        if (r2 == null) goto L12;
        String r4 = r2.getResourceUrl();
        if (r4 == null) goto L12;
        if (CommonExtensionsKt.k(r4) != true) goto L12;
    L13:
        if (r3 == false) goto L4;
        r0.add(r1);
    L12:
        r3 = false;
        goto L13
    L15:
        ArrayList r8 = new ArrayList(r.w(r0, 10));
        Iterator r5 = r0.iterator();
    L17:
        if (r5.hasNext() == false) goto L24;
        CommodityItem r9 = ((MallBaseItem) r5.next()).getCommodityItem();
        if (r9 == null) goto L22;
        String r10 = r9.getResourceUrl();
        if (r10 == null) goto L22;
    L23:
        r8.add(r10);
    L22:
        r10 = "";
        goto L23
    L24:
        return r8;
    }

    public static final /* synthetic */ DressUpListInfo c(DressDataService r0, UserDressing r1, Map r2) {
        return r0.C(r1, r2);
    }

    public static final /* synthetic */ g d(DressDataService r0, com.duowan.hiyo.dress.innner.service.c r1, DressMallCategoryData r2) {
        return r0.H(r1, r2);
    }

    private final boolean d0(String r3, boolean r4) {
        String r5 = "KEY_DRESS_CHECK_USER_" + r3;
        if (com.yy.appbase.account.a.a().contains(r5) == true) goto L6;
        return true;
    L6:
        if (com.yy.appbase.account.a.a().getBoolean(r5, r4) == r4) goto L10;
        return false;
    L10:
        return true;
    }

    public static final /* synthetic */ DressUpListInfo e(DressDataService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void f(DressDataService r0, int r1, boolean r2, Function1 r3) {
        r0.N(r1, r2, r3);
    }

    @WorkerThread
    private final void g0(final int r8, GetTabsRes r9, DressMallData r10, final long r11, boolean r13) {
        DressMallCategoryData r12 = r10.mallData(r8);
        y(r12.createMallCategoryTabData(r9));
        r12.notifyAllTabsUpdate();
        Map<Long, Long> r0 = r9.stocks;
        Intrinsics.checkNotNullExpressionValue(r0, "res.stocks");
        r12.updateStocks(r0);
        Map<Long, DressItem> r14 = r9.makeup_colors;
        Intrinsics.checkNotNullExpressionValue(r14, "res.makeup_colors");
        r12.updateColors(r14);
        r12.parseTabFinish();
        com.yy.base.logger.m.l("FTDress.DressDataService", "parseTabsRes " + r8 + ",  store.tabs: " + r12.getTabs().size() + ", mallTabs: " + r12.getMallTabs().size(), new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L11;
        Iterator<T> r15 = r12.getTabs().iterator();
    L6:
        if (r15.hasNext() == false) goto L11;
        TopMallTab r2 = (TopMallTab) r15.next();
        com.yy.base.logger.m.l("FTDress.DressDataService", "parseTabsRes " + r8 + ", top: " + r2 + ", sub.size: " + r2.getSubTabs().size(), new Object[0]);
        Iterator<T> r3 = r2.getSubTabs().iterator();
    L9:
        if (r3.hasNext() == false) goto L6;
        SubMallTab r4 = (SubMallTab) r3.next();
        com.yy.base.logger.m.l("FTDress.DressDataService", "parseTabsRes " + r8 + ", sub: " + r4 + ", items: " + r4.getItems().size(), new Object[0]);
    L11:
        List<TopMallTab> r16 = r12.getTabs();
        ArrayList r17 = new ArrayList();
        Iterator<T> r18 = r16.iterator();
    L13:
        if (r18.hasNext() == false) goto L15;
        r.A(r17, ((TopMallTab) r18.next()).getSubTabs());
        goto L13
    L15:
        ArrayList r19 = new ArrayList();
        Iterator r110 = r17.iterator();
    L17:
        if (r110.hasNext() == false) goto L19;
        r.A(r19, ((SubMallTab) r110.next()).getItems());
        goto L17
    L19:
        Ev(r19, r13, new DressDataService$parseTabsRes$2(this, r8, r11));
    }

    public static final /* synthetic */ net.ihago.money.api.dressup.a h(DressDataService r0) {
        return r0.g;
    }

    private final void h0(int r7, long r8) {
        DataConfig r0 = p3.b.a();
        if (r0 == null) goto L8;
        int r2 = r0.getPreloadCount();
        if (r0.getEnableSilence() == false) goto L7;
        int r1 = r0.getSilenceCount();
    L9:
        LinkedHashSet r3 = new LinkedHashSet();
        LinkedHashSet r4 = new LinkedHashSet();
        List<TopMallTab> r9 = K().dressMallOf(r8).mallData(r7).getTabs();
        ArrayList r10 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        r.A(r10, ((TopMallTab) r11.next()).getSubTabs());
        goto L11
    L13:
        Iterator r12 = r10.iterator();
    L15:
        if (r12.hasNext() == false) goto L24;
        SubMallTab r13 = (SubMallTab) r12.next();
        int r14 = r13.getItems().size();
        if (r14 <= r2) goto L18;
        r3.addAll(Z(r13.getItems().subList(0, r2)));
        int r5 = r2 + r1;
        List<MallBaseItem> r15 = r13.getItems();
        if (r14 > r5) goto L22;
        List<MallBaseItem> r16 = r15.subList(r2, r14);
    L23:
        r4.addAll(Z(r16));
        goto L15
    L22:
        r16 = r15.subList(r2, r5);
        goto L23
    L18:
        r3.addAll(Z(r13.getItems()));
        goto L15
    L24:
        DressResourceManager r17 = DressResourceManager.a;
        r17.N(r3);
        r17.Q(r4);
        return;
    L7:
        r1 = 0;
        goto L9
    L8:
        r2 = 8;
        r1 = 10;
        goto L9
    }

    public static final /* synthetic */ j i(DressDataService r0) {
        return r0.R();
    }

    public static final /* synthetic */ void l(DressDataService r0, List r1, GetCurProductRes r2, long r3, int r5, com.yy.base.callback.a r6) {
        r0.S(r1, r2, r3, r5, r6);
    }

    private final void l0(String r17, List<Long> r18, boolean r19, final kotlin.jvm.functions.n<? super Integer, ? super String, ? super List<DressUpListInfo>, Unit> r20) {
        if (r19 == false) goto L5;
    L16:
        if (r19 == true) goto L27;
        ConcurrentHashMap<Long, DressUpListInfo> r10 = this.d;
        LinkedHashMap r11 = new LinkedHashMap();
        Iterator<Map.Entry<Long, DressUpListInfo>> r12 = r10.entrySet().iterator();
    L19:
        if (r12.hasNext() == false) goto L23;
        Map.Entry<Long, DressUpListInfo> r13 = r12.next();
        if (r18.contains(Long.valueOf(r13.getKey().longValue())) == false) goto L19;
        r11.put(r13.getKey(), r13.getValue());
        goto L19
    L23:
        List r14 = r.U0(r11.values());
        if (r14.size() != r18.size()) goto L27;
        com.yy.base.logger.m.l("FTDress.DressDataService", "reqUsrDressing cache, " + r14.size(), new Object[0]);
        r20.invoke(0, "myself cache", r14);
        return;
    L27:
        if (r19 == false) goto L29;
        com.yy.hiyo.proto.d r3 = com.yy.hiyo.proto.d.a.a;
    L30:
        com.yy.hiyo.proto.d r15 = r3;
        com.yy.base.logger.m.l("FTDress.DressDataService", "reqUsrDressing cacheTls: " + r15 + ", uids.size: " + r18.size() + ", " + r18, new Object[0]);
        net.ihago.money.api.dressup.a r4 = this.g;
        BatchGetUserDressingReq r1 = new BatchGetUserDressingReq.Builder().uids(r18).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().uids(uids).build()");
        com.yy.hiyo.proto.j0.a.a(r4.b(r1).d(r17), false, r15, 0, 5, null).a().a(new DressDataService$reqUsrDressing$1(this, r20)).a(new DressDataService$reqUsrDressing$2(r20));
        return;
    L29:
        r3 = com.yy.hiyo.proto.d.c.a(com.yy.hiyo.proto.d.c.c(0, 1, null));
        goto L30
    L5:
        if (r18.size() != 1) goto L16;
        long r16 = r18.get(0).longValue();
        DressUpListInfo r110 = this.c;
        if (r110 == null) goto L9;
        long r111 = r110.getUid();
    L11:
        if (r16 != r111) goto L16;
        DressUpListInfo r112 = this.c;
        if (r112 == null) goto L16;
        com.yy.base.logger.m.l("FTDress.DressDataService", "reqUsrDressing myself cache, " + r112, new Object[0]);
        r20.invoke(0, "myself cache", r.e(r112));
        return;
    L9:
        r111 = 0;
        goto L11
    }

    private final void m0(int r10, boolean r11, long r12, Function1<? super Integer, Unit> r14) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(r10, this, r12, r11, r14), 0, r0.a());
    }

    public static final /* synthetic */ void n(DressDataService r0, List r1, List r2, boolean r3) {
        r0.W(r1, r2, r3);
    }

    static /* synthetic */ void n0(DressDataService r6, int r7, boolean r8, long r9, Function1 r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        boolean r2 = false;
    L7:
        if ((r12 & 4) == 0) goto L9;
        r9 = 0;
    L9:
        r6.m0(r7, r2, r9, r11);
        return;
    L5:
        r2 = r8;
        goto L7
    }

    private final void oH(DressUpListInfo r4) {
        com.yy.base.logger.m.l("FTDress.DressDataService", "updateMyDress old: " + this.c + ", new: " + r4, new Object[0]);
        this.c = r4;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).oH(r4);
    }

    public static final /* synthetic */ void p(DressDataService r0, List r1, List r2, com.yy.base.callback.a r3) {
        r0.X(r1, r2, r3);
    }

    public static final /* synthetic */ void q(DressDataService r0, DressUpListInfo r1, UpdateUserDressupRes r2, kotlin.jvm.functions.o r3) {
        r0.Y(r1, r2, r3);
    }

    public static final /* synthetic */ void s(DressDataService r0, int r1, GetTabsRes r2, DressMallData r3, long r4, boolean r6) {
        r0.g0(r1, r2, r3, r4, r6);
    }

    public static final /* synthetic */ void t(DressDataService r0, int r1, long r2) {
        r0.h0(r1, r2);
    }

    private final void t0(com.duowan.hiyo.dress.base.bean.b r4, com.duowan.hiyo.dress.base.bean.c r5) {
        com.yy.base.logger.m.l("FTDress.DressDataService", "updateCheckUserLocal param: " + r4 + ", res: " + r5, new Object[0]);
        if (r4.c() == false) goto L6;
        com.yy.appbase.account.a.a().putBoolean("KEY_DRESS_CHECK_USER_check_paid", r5.c());
    L6:
        if (r4.b() == false) goto L9;
        com.yy.appbase.account.a.a().putBoolean("KEY_DRESS_CHECK_USER_check_new", r5.b());
    L9:
        if (r4.d() == false) goto L12;
        com.yy.appbase.account.a.a().putBoolean("KEY_DRESS_CHECK_USER_check_wish_guide", r5.d());
    L12:
        if (r4.a() == false) goto L15;
        com.yy.appbase.account.a.a().putBoolean("KEY_DRESS_CHECK_USER_check_exist", r5.a());
        return;
    }

    public static final /* synthetic */ void u(DressDataService r0, DressUpListInfo r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void v(DressDataService r0, com.duowan.hiyo.dress.base.bean.b r1, com.duowan.hiyo.dress.base.bean.c r2) {
        r0.t0(r1, r2);
    }

    public static final /* synthetic */ void x(DressDataService r0, DressUpListInfo r1) {
        r0.oH(r1);
    }

    private final void y(List<? extends TopMallTab> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r.A(r0, ((TopMallTab) r5.next()).getSubTabs());
        goto L4
    L6:
        ArrayList r6 = new ArrayList();
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r.A(r6, ((SubMallTab) r1.next()).getItems());
        goto L8
    L10:
        ArrayList r2 = new ArrayList(r.w(r6, 10));
        Iterator r3 = r6.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        r2.add(((MallBaseItem) r3.next()).getKey());
        goto L12
    L14:
        T(((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).Uv(r2), r6);
    }

    private final boolean z(com.duowan.hiyo.dress.base.bean.b r9, final kotlin.jvm.functions.n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.bean.c, Unit> r10) {
        final com.duowan.hiyo.dress.base.bean.c r7 = new com.duowan.hiyo.dress.base.bean.c(false, false, false, false, 15, null);
        if (r9.c() == false) goto L9;
        if (d0("check_paid", false) == false) goto L7;
        return true;
    L7:
        r7.g(true);
    L9:
        if (r9.b() == false) goto L15;
        if (d0("check_new", true) == false) goto L13;
        return true;
    L13:
        r7.f(false);
    L15:
        if (r9.d() == false) goto L21;
        if (d0("check_wish_guide", true) == false) goto L19;
        return true;
    L19:
        r7.h(false);
    L21:
        if (r9.a() == true) goto L23;
    L26:
        com.yy.base.logger.m.l("FTDress.DressDataService", "checkLocalUser param: " + r9 + ", res: " + r7, new Object[0]);
        com.yy.weight.extensions.k.w(this, new DressDataService$checkUserLocal$1(r10, r7));
        return false;
    L23:
        if (d0("check_exist", false) == false) goto L25;
        return true;
    L25:
        r7.e(true);
        goto L26
    }

    public void A() {
        this.d.clear();
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    @NotNull
    public DressMallData BJ(long r1) {
        return o.a.a(this, r1);
    }

    public void E(@NotNull final List<UserDressing> r9, @NotNull final kotlin.jvm.functions.n<? super Integer, ? super String, ? super List<DressUpListInfo>, Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "dress");
        Intrinsics.checkNotNullParameter(r10, "callback");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r9.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        List<DressItem> r2 = ((UserDressing) r1.next()).dress_infos;
        Intrinsics.checkNotNullExpressionValue(r2, "it.dress_infos");
        Iterator<T> r3 = r2.iterator();
    L7:
        if (r3.hasNext() == false) goto L4;
        DressItem r4 = (DressItem) r3.next();
        Long r5 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r5, "item.id");
        long r6 = r5.longValue();
        Integer r7 = r4.category;
        Intrinsics.checkNotNullExpressionValue(r7, "item.category");
        r0.add(new com.duowan.hiyo.dress.innner.service.c(r6, r7.intValue()));
        goto L7
    L10:
        if (r0.isEmpty() == false) goto L13;
        com.yy.base.logger.m.d("FTDress.DressDataService", "fetchDressUpInfo idKeys is empty, " + r9.size(), new Object[0]);
        r10.invoke(0, "empty", D(r9));
        return;
    L13:
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r0, true, new DressDataService$fetchDressUpInfo$2(r9, r10, this), new DressDataService$fetchDressUpInfo$3(r10));
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void Ev(@NotNull final List<? extends MallBaseItem> r11, final boolean r12, @Nullable final Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r11, "items");
        ArrayList r0 = new ArrayList(r.w(r11, 10));
        Iterator<T> r2 = r11.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r0.add(((MallBaseItem) r2.next()).getKey());
        goto L4
    L6:
        Set r1 = r.Y0(r0);
        com.yy.base.logger.m.l("FTDress.DressDataService", "requestItemInfo forceReqCommodity " + r12 + ", " + r1, new Object[0]);
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r11.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r.A(r3, ((MallBaseItem) r4.next()).getLabels());
        goto L8
    L10:
        ArrayList r5 = new ArrayList(r.w(r3, 10));
        Iterator r6 = r3.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        r5.add(new com.duowan.hiyo.dress.innner.service.c(((Number) r6.next()).longValue(), CommodityType.CommodityTypeLabel));
        goto L12
    L14:
        r1.addAll(r5);
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r11.iterator();
    L16:
        if (r8.hasNext() == false) goto L31;
        Object r9 = r8.next();
        MallBaseItem r10 = (MallBaseItem) r9;
        boolean r14 = true;
        if ((r10 instanceof MallItem) == false) goto L28;
        List<PriceItem> r15 = ((MallItem) r10).getPriceList();
        if (r15 != null) goto L22;
    L25:
        boolean r16 = true;
    L26:
        if (r16 == true) goto L28;
    L29:
        if (r14 == false) goto L16;
        r7.add(r9);
        goto L16
    L22:
        if (r15.isEmpty() == true) goto L25;
        r16 = false;
    L28:
        r14 = false;
        goto L29
    L31:
        ArrayList r17 = new ArrayList();
        Iterator r18 = r7.iterator();
    L33:
        if (r18.hasNext() == false) goto L35;
        MallBaseItem r19 = (MallBaseItem) r18.next();
        Intrinsics.f(r19, "null cannot be cast to non-null type com.duowan.hiyo.dress.innner.service.MallItem");
        r.A(r17, ((MallItem) r19).getPriceList());
        goto L33
    L35:
        ArrayList r20 = new ArrayList();
        Iterator r21 = r17.iterator();
    L37:
        if (r21.hasNext() == false) goto L39;
        List<Long> r22 = ((PriceItem) r21.next()).flags;
        Intrinsics.checkNotNullExpressionValue(r22, "it.flags");
        r.A(r20, r22);
        goto L37
    L39:
        ArrayList r23 = new ArrayList(r.w(r20, 10));
        Iterator r24 = r20.iterator();
    L41:
        if (r24.hasNext() == false) goto L43;
        Long r25 = (Long) r24.next();
        Intrinsics.checkNotNullExpressionValue(r25, "it");
        r23.add(new com.duowan.hiyo.dress.innner.service.c(r25.longValue(), CommodityType.CommodityTypeLabel));
        goto L41
    L43:
        r1.addAll(r23);
        if (r1.isEmpty() == false) goto L49;
        com.yy.base.logger.m.d("FTDress.DressDataService", "requestItemInfo list is empty", new Object[0]);
        if (r13 == null) goto L62;
        r13.invoke();
        return;
    L62:
        return;
    L49:
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r.U0(r1), r12, new DressDataService$requestItemInfo$1(r11, this, r12, r13), new DressDataService$requestItemInfo$2(this, r11, r12, r13));
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    @Nullable
    public DressUpListInfo GB() {
        return this.c;
    }

    @NotNull
    public DressData K() {
        return this.b;
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void LN(boolean r3) {
        net.ihago.money.api.dressup.a r0 = this.g;
        SetUserReq r4 = new SetUserReq.Builder().wish_guided(Boolean.valueOf(r3)).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder().wish_guided(wishGuided).build()");
        r0.s(r4).a().a(DressDataService$setUserReq$1.INSTANCE).a(DressDataService$setUserReq$2.INSTANCE);
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void Lf(@NotNull final Page r4, @NotNull final Function2<? super Page, ? super List<DressLog>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "callback");
        net.ihago.money.api.dressup.a r0 = this.g;
        GetMyDressLogReq r1 = new GetMyDressLogReq.Builder().page(r4).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().page(page).build()");
        r0.l(r1).a().a(new DressDataService$requestMyDressLog$1(r5)).a(new DressDataService$requestMyDressLog$2(r5, r4));
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return K();
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void Mp(int r5, boolean r6, long r7, @Nullable Function1<? super Integer, Unit> r9) {
        if (r5 > 0) goto L7;
        IllegalArgumentException r0 = new IllegalArgumentException("illegal category");
        com.yy.base.logger.m.c("FTDress.DressDataService", "requestData", r0, new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L7;
        throw r0;
    L7:
        m0(r5, r6, r7, r9);
    }

    public void PN(final long r9, final int r11, @NotNull final com.yy.base.callback.a<com.duowan.hiyo.dress.base.bean.j> r12) {
        Intrinsics.checkNotNullParameter(r12, "callback");
        GetCurProductReq.Builder r0 = new GetCurProductReq.Builder().uid(Long.valueOf(r9)).category(Integer.valueOf(r11));
        net.ihago.money.api.dressup.a r1 = this.g;
        GetCurProductReq r2 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r2, "req.build()");
        r1.h(r2).a().a(new DressDataService$getUserDressBag$1(this, r9, r11, r12)).a(new DressDataService$getUserDressBag$2(r12));
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void TL(@NotNull final DressUpListInfo r5, @Nullable final kotlin.jvm.functions.o<? super Integer, ? super String, ? super DressUpListInfo, ? super List<ItemResult>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "current");
        List<DressUpInfo> r0 = r5.getDressList();
        final ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(d.d(((DressUpInfo) r2.next()).getDressItem()));
        goto L4
    L6:
        String r3 = DressFaceBSInfo.Companion.a(r5.getFaceBSList());
        UpdateUserDressupReq r4 = new UpdateUserDressupReq.Builder().gender(Integer.valueOf(r5.getGender())).update_face_data(Boolean.TRUE).custom_face_data(r3).dress_infos(r1).build();
        net.ihago.money.api.dressup.a r7 = this.g;
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        r7.t(r4).a().a(new DressDataService$saveUserDress$1(r1, this, r5, r6)).a(new DressDataService$saveUserDress$2(r1, r6));
    }

    public void Xz(@NotNull String r2, @NotNull List<Long> r3, boolean r4, @NotNull kotlin.jvm.functions.n<? super Integer, ? super String, ? super List<DressUpListInfo>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "uids");
        Intrinsics.checkNotNullParameter(r5, "callback");
        l0(r2, r3, r4, r5);
    }

    @Override // com.duowan.hiyo.dress.innner.service.n
    public void b(long r4, boolean r6) {
        R().b(r4);
        DressUpListInfo r7 = this.c;
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.getUid() == r4) goto L7;
        boolean r5 = true;
    L9:
        if (r5 == true) goto L12;
        r7 = null;
    L12:
        if (r7 == null) goto L16;
        this.c = null;
        this.d.clear();
        return;
    L16:
        return;
    L7:
        r5 = false;
        goto L9
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void c2(@NotNull final com.duowan.hiyo.dress.base.bean.b r5, @NotNull final kotlin.jvm.functions.n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.bean.c, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (z(r5, r6) == true) goto L5;
        return;
    L5:
        net.ihago.money.api.dressup.a r0 = this.g;
        CheckUserReq r1 = new CheckUserReq.Builder().uid(Long.valueOf(r5.e())).check_paid(Boolean.valueOf(r5.c())).check_new(Boolean.valueOf(r5.b())).check_wish_guide(Boolean.valueOf(r5.d())).check_exist(Boolean.valueOf(r5.a())).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().uid(param.uid)…\n                .build()");
        r0.f(r1).a().a(new DressDataService$checkUserReq$1(this, r5, r6)).a(new DressDataService$checkUserReq$2(r6));
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void cm(@Nullable Function1<? super DressUpListInfo, Unit> r2) {
        N(0, false, r2);
    }

    public void i0(@NotNull String r4, @NotNull final Function1<? super GetConfigRes, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        net.ihago.money.api.dressup.a r0 = this.g;
        GetConfigReq r1 = new GetConfigReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.g(r1).d(r4).a().a(new DressDataService$reqDressConfigRes$1(r5)).a(new DressDataService$reqDressConfigRes$2(r5));
    }

    public void k0(@Nullable Function1<? super DressUpListInfo, Unit> r3) {
        N(0, true, r3);
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void mf(int r11, boolean r12, @Nullable Function1<? super Integer, Unit> r13) {
        if (r11 > 0) goto L7;
        IllegalArgumentException r0 = new IllegalArgumentException("illegal category");
        com.yy.base.logger.m.c("FTDress.DressDataService", "requestData", r0, new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L7;
        throw r0;
    L7:
        n0(this, r11, r12, 0, r13, 4, null);
    }

    public void q0(@NotNull String r3, int r4, @Nullable final Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        net.ihago.money.api.dressup.a r0 = this.g;
        UpdateUserGenderReq r6 = new UpdateUserGenderReq.Builder().gender(Integer.valueOf(r4)).build();
        Intrinsics.checkNotNullExpressionValue(r6, "Builder().gender(gender).build()");
        r0.u(r6).d(r3).a().a(new DressDataService$saveUserGender$1(this, r5)).a(new DressDataService$saveUserGender$2(r5));
    }

    @Override // com.duowan.hiyo.dress.innner.service.o
    public void r6(@NotNull final com.yy.base.callback.a<List<com.duowan.hiyo.dress.innner.business.face.bean.a>> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        ListEditPartReq r0 = new ListEditPartReq.Builder().build();
        net.ihago.money.api.dressup.a r1 = this.g;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.o(r0).a().a(new DressDataService$reqDressFaceApparatus$1(this, r4)).a(new DressDataService$reqDressFaceApparatus$2(r4));
    }

    public void rr(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r5, @NotNull final kotlin.jvm.functions.n<? super Integer, ? super String, ? super List<DressUpInfo>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "idKeys");
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (r5.isEmpty() == false) goto L6;
        com.yy.base.logger.m.d("FTDress.DressDataService", "fetchDressUpInfo idKeys is empty, " + r5.size(), new Object[0]);
        r6.invoke(0, "empty", r.m());
        return;
    L6:
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r5, true, new DressDataService$getDressUpInfoById$1(r6), new DressDataService$getDressUpInfoById$2(r6));
    }
}
