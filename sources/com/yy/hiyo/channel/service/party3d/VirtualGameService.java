package com.yy.hiyo.channel.service.party3d;

import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ActionItemData;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.h;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.BagItem;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.ListUserBagReq;
import net.ihago.money.api.dressup.ListUserBagRes;
import net.ihago.money.api.dressup.UseItemReq;
import net.ihago.money.api.dressup.UseItemRes;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityExtend;
import net.ihago.money.api.globalmetadata.MotionExtend;
import net.ihago.money.api.globalmetadata.MotionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VirtualGameService extends com.yy.hiyo.channel.service.a implements s1 {

    @NotNull
    public static final a j = null;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @Nullable
    private Map<String, Object> g;

    @NotNull
    private final j h;
    private boolean i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<UseItemRes> {
        final /* synthetic */ com.yy.base.callback.a<Boolean> g;

        b(com.yy.base.callback.a<Boolean> r1) {
            this.g = r1;
            super("VirtualGameService doAction");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UseItemRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.l("VirtualGameService", "doAction onError reason: " + r3 + " code:" + r4, new Object[0]);
            com.yy.base.callback.a<Boolean> r5 = this.g;
            if (r5 == null) goto L6;
            r5.onResponse(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UseItemRes) r1, r2, r4);
        }

        public void x(@NotNull UseItemRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            m.l("VirtualGameService", "doAction message: " + r2 + " code:" + r3, new Object[0]);
            boolean r4 = r.u(r3);
            com.yy.base.callback.a<Boolean> r6 = this.g;
            if (r6 == null) goto L6;
            r6.onResponse(Boolean.valueOf(r4));
            return;
        }
    }

    @SourceDebugExtension
    public static final class c extends k<ListUserBagRes> {
        final /* synthetic */ VirtualGameService g;

        c(VirtualGameService r1) {
            this.g = r1;
            super("VirtualGameService getActionListData");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListUserBagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.l("VirtualGameService", "getActionListData onError reason: " + r3 + " code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListUserBagRes) r1, r2, r4);
        }

        public void x(@NotNull ListUserBagRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            m.l("VirtualGameService", "getActionListData message: " + r5 + " code:" + r6, new Object[0]);
            if (r.u(r6) == false) goto L11;
            ArrayList r7 = new ArrayList();
            List<BagItem> r9 = r5.list;
            Intrinsics.checkNotNullExpressionValue(r9, "message.list");
            Iterator<T> r10 = r9.iterator();
        L6:
            if (r10.hasNext() == false) goto L8;
            BagItem r11 = (BagItem) r10.next();
            Long r0 = r11.item.id;
            Intrinsics.checkNotNullExpressionValue(r0, "it.item.id");
            long r1 = r0.longValue();
            Integer r2 = r11.item.category;
            Intrinsics.checkNotNullExpressionValue(r2, "it.item.category");
            ActionItemData r12 = new ActionItemData(r1, r2.intValue());
            Long r13 = r11.expire_at;
            Intrinsics.checkNotNullExpressionValue(r13, "it.expire_at");
            r12.setExpireAt(r13.longValue());
            r7.add(r12);
            goto L6
        L8:
            VirtualGameService.Th(this.g, r7);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public VirtualGameService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = kotlin.k.b(VirtualGameService$mData$2.INSTANCE);
        this.f = kotlin.k.b(VirtualGameService$virtualService$2.INSTANCE);
        this.h = kotlin.k.b(VirtualGameService$mCampService$2.INSTANCE);
    }

    public static /* synthetic */ void Nh(Function0 r0) {
        bi(r0);
    }

    public static final /* synthetic */ void Th(VirtualGameService r0, List r1) {
        r0.fi(r1);
    }

    public static final /* synthetic */ void Wh(VirtualGameService r0, List r1) {
        r0.oi(r1);
    }

    public static final /* synthetic */ void Zh(VirtualGameService r0, List r1) {
        r0.si(r1);
    }

    private static final void bi(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$f");
        r1.invoke();
    }

    private final List<com.duowan.hiyo.virtualmall.resource.a> ci(List<ActionItemData> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        ActionItemData r1 = (ActionItemData) r7.next();
        r0.add(new com.duowan.hiyo.virtualmall.resource.a(r1.getId(), r1.getCategory()));
        goto L4
    L6:
        return r0;
    }

    private final void fi(List<ActionItemData> r8) {
        com.duowan.hiyo.virtualmall.resource.b.a.c(ki(), ci(r8), false, new VirtualGameService$getCommodityList$1(this), new VirtualGameService$getCommodityList$2(this), 2, null);
    }

    private final h gi() {
        return (h) this.h.getValue();
    }

    private final Party3dData hi() {
        return (Party3dData) this.d.getValue();
    }

    private final com.duowan.hiyo.virtualmall.resource.b ki() {
        return (com.duowan.hiyo.virtualmall.resource.b) this.f.getValue();
    }

    private final void oi(List<CommodityItem> r8) {
        if (r8 == null) goto L13;
        ArrayList r2 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L14;
        Object r3 = r9.next();
        if (((CommodityItem) r3).getCommodity() == null) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L6;
        r2.add(r3);
        goto L6
    L10:
        r4 = false;
    L14:
        if (r2 == null) goto L28;
        Iterator r10 = r2.iterator();
    L17:
        if (r10.hasNext() == false) goto L41;
        CommodityItem r5 = (CommodityItem) r10.next();
        if (CommonExtensionsKt.k(r5.getResourceUrl()) == false) goto L24;
        DressResourceInfo r6 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).X7(r5.getResourceUrl());
        if (r6.isFileValid() == false) goto L24;
        m.l("VirtualGameService", "path:" + r6.getFilePath(), new Object[0]);
    L24:
        if (CommonExtensionsKt.k(r5.getUnityResourceUrl()) == false) goto L17;
        DressResourceInfo r7 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).X7(r5.getUnityResourceUrl());
        if (r7.isFileValid() == false) goto L17;
        m.l("VirtualGameService", "path:" + r7.getFilePath(), new Object[0]);
        goto L17
    L41:
        return;
    L28:
        return;
    L13:
        r2 = null;
        goto L14
    }

    private final void si(List<CommodityItem> r8) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        if (r8 == null) goto L20;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L20;
        CommodityItem r2 = (CommodityItem) r9.next();
        ActionItemData r3 = new ActionItemData(r2.getIdKey().b(), r2.getIdKey().a());
        r3.setName(r2.getName());
        r3.setIcon(r2.getIcon());
        Commodity r4 = r2.getCommodity();
        if (r4 == null) goto L14;
        CommodityExtend r5 = r4.commodity_extend;
        if (r5 == null) goto L14;
        MotionExtend r6 = r5.motion_extend;
        if (r6 == null) goto L14;
        MotionType r7 = r6.motion_type;
    L16:
        if (r7 == MotionType.MotionTypeFreestyle) goto L17;
        r0.add(r3);
        goto L6
    L17:
        r1.add(r3);
    L14:
        r7 = null;
    L20:
        if ((!r1.isEmpty()) == false) goto L22;
        ActionItemData r10 = new ActionItemData(-1, -1);
        String r11 = x0.k(R.string.title_virtual_game_random_action);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.title…rtual_game_random_action)");
        r10.setName(r11);
        r10.setDrawableId(R.drawable.icon_random_dance);
        r0.add(0, r10);
    L22:
        hi().getActionList().d(r0);
        hi().getRandomActionList().d(r1);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void A3(boolean r2) {
        hi().setShowSceneUpGrade(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void D1(boolean r2) {
        hi().setMIsPlayGame(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    @NotNull
    public List<ActionItemData> Hc() {
        return hi().getActionList();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void I1(@Nullable Map<String, Object> r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public boolean If() {
        return hi().isInGame();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    @NotNull
    public h J1() {
        return gi();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public boolean K2() {
        return hi().getShowSceneUpGrade();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    @Nullable
    public Map<String, Object> L9() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    @NotNull
    public Party3dData.SwitchType R1() {
        return hi().getSwitchType();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public int Ue() {
        return hi().getLeaveGameCode();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void V1() {
        ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).oa("", false);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void Z2(@NotNull Party3dData.SwitchType r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        hi().setSwitchType(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    @NotNull
    public Party3dData a() {
        return hi();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void b6(boolean r3) {
        a().setHadShowRecommendDialog(r3);
        if (r3 == false) goto L6;
        d1.x("key_last_show_party_3d_recommend_dialog", System.currentTimeMillis());
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    @NotNull
    public List<ActionItemData> j8() {
        return hi().getRandomActionList();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public boolean m1(@Nullable ActionItemData r5) {
        if (r5 == null) goto L6;
        Motion3dExpandData r0 = r5.getMotionAdExpand();
        if (r0 == null) goto L6;
        com.yy.hiyo.wallet.base.revenue.ad.a r1 = r0.getAd();
    L7:
        if (r1 == null) goto L15;
        Motion3dExpandData r6 = r5.getMotionAdExpand();
        if (r6 == null) goto L11;
        long r2 = r6.getCountTimeSecond();
    L13:
        if (r2 > 0) goto L15;
        return true;
    L11:
        r2 = 0;
    L15:
        return false;
    L6:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void n5() {
        m.l("VirtualGameService", "getActionListData", new Object[0]);
        if ((!hi().getActionList().isEmpty()) == true) goto L5;
    L8:
        r.o().M(new ListUserBagReq.Builder().category(505).build(), new c(this));
        return;
    L5:
        if ((!hi().getRandomActionList().isEmpty()) == false) goto L8;
        m.l("VirtualGameService", "getActionListData not empty", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        hi().getFList().clear();
        this.i = false;
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void q2(int r2) {
        hi().setLeaveGameCode(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void resetData() {
        hi().getFList().clear();
        this.i = false;
        a().setHadShowRecommendDialog(false);
        Iterator<ActionItemData> r1 = a().getActionList().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().setSelect(0);
        goto L4
    L6:
        gi().reset();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void sc() {
        if (this.i == true) goto L9;
        ArrayList r0 = new ArrayList();
        r0.addAll(hi().getFList());
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        ((Function0) r1.next()).invoke();
        goto L6
    L8:
        this.i = true;
    L9:
        hi().getFList().clear();
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void v1(@NotNull ActionItemData r4, boolean r5, @Nullable com.yy.base.callback.a<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r4, "action");
        m.l("VirtualGameService", "doAction interceptUse = " + r5, new Object[0]);
        if (r5 == false) goto L7;
        if (r6 == null) goto L9;
        r6.onResponse(Boolean.FALSE);
        return;
    L9:
        return;
    L7:
        r.o().M(new UseItemReq.Builder().item(new DressItem(Long.valueOf(r4.getId()), Integer.valueOf(r4.getCategory()), "")).build(), new b(r6));
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void v9(boolean r2) {
        hi().setInGame(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public void wc(@NotNull final Function0<Unit> r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "f");
        Object r0 = this.a.v().extra.get("openDress");
        Boolean r1 = Boolean.TRUE;
        if (Intrinsics.c(r0, r1) == true) goto L9;
        if (Intrinsics.c(this.a.v().extra.get("sceneUpgrade"), r1) == true) goto L9;
        if (Intrinsics.c(this.a.v().extra.get("openPhoto"), r1) == true) goto L9;
    L13:
        if (r5 != 0) goto L15;
        r4.invoke();
        return;
    L15:
        u.X(new d(r4), 500);
        return;
    L9:
        if (this.i == true) goto L13;
        if (hi().getFList().contains(r4) == true) goto L17;
        hi().getFList().add(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public boolean yb(@Nullable String r7) {
        GameInfo r8 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(r7);
        if (r8 != null) goto L6;
        return true;
    L6:
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r8) == true) goto L8;
        return true;
    L8:
        boolean r3 = false;
        List<String> r9 = r8.getComDependGids();
        if (r9 == null) goto L18;
        Iterator<T> r10 = r9.iterator();
    L12:
        if (r10.hasNext() == false) goto L18;
        String r4 = (String) r10.next();
        GameInfo r5 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r4);
        if (r5 == null) goto L12;
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r5) == true) goto L12;
        r3 = true;
    L18:
        return r3;
    }

    @Override // com.yy.hiyo.channel.base.service.s1
    public int z7() {
        if (a().getHadShowRecommendDialog() == true) goto L10;
        long r0 = d1.n("key_last_show_party_3d_recommend_dialog", 0);
        if ((System.currentTimeMillis() - r0) <= 1800000) goto L8;
        return 1;
    L8:
        return 4;
    L10:
        return 3;
    }
}
