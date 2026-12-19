package com.yy.hiyo.channel.component.setting.theme;

import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.callback.m;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.GetBackgroundInfoReq;
import net.ihago.channel.srv.mgr.GetBackgroundListReq;
import net.ihago.channel.srv.mgr.GetBackgroundListRes;
import net.ihago.money.api.privilegemall.BuyGoodsReq;
import net.ihago.money.api.privilegemall.BuyGoodsRes;
import net.ihago.money.api.privilegemall.EGoodsListScene;
import net.ihago.money.api.privilegemall.GetGoodsListReq;
import net.ihago.money.api.privilegemall.GetGoodsListRes;
import net.ihago.money.api.privilegemall.RoomBackgroundGoods;
import net.ihago.money.api.privilegemall.RoomBackgroundGoodsTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelThemeService implements com.yy.hiyo.channel.theme.a {

    @NotNull
    public static final a d = null;

    @NotNull
    private final net.ihago.money.api.privilegemall.a a;

    @NotNull
    private final net.ihago.channel.srv.mgr.a b;

    @NotNull
    private final ThemeModuleData c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public ChannelThemeService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.privilegemall.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.money.api.privilegemall.a) ((l) r1);
        Object r2 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        this.b = (net.ihago.channel.srv.mgr.a) ((l) r2);
        this.c = new ThemeModuleData();
    }

    public static final /* synthetic */ ThemeModuleData b(ChannelThemeService r0) {
        return r0.c;
    }

    public static final /* synthetic */ BackgroundGoodsInfo c(ChannelThemeService r0, Background r1) {
        return r0.f(r1);
    }

    public static final /* synthetic */ List d(ChannelThemeService r0, List r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ List e(ChannelThemeService r0, List r1) {
        return r0.i(r1);
    }

    private final BackgroundGoodsInfo f(Background r6) {
        Integer r1 = r6.id;
        Intrinsics.checkNotNullExpressionValue(r1, "id");
        int r2 = r1.intValue();
        String r3 = r6.name;
        Intrinsics.checkNotNullExpressionValue(r3, "name");
        String r4 = r6.bg_url;
        Intrinsics.checkNotNullExpressionValue(r4, "bg_url");
        BackgroundGoodsInfo r0 = new BackgroundGoodsInfo(r2, r3, r4);
        r0.setAvailable(true);
        Long r5 = r6.expire;
        Intrinsics.checkNotNullExpressionValue(r5, "expire");
        r0.setAvailableExpire(r5.longValue());
        r0.setDetailsInfo(ThemeItemBean.toThemeItemBean(r6));
        return r0;
    }

    private final List<com.yy.hiyo.channel.theme.bean.a> h(List<RoomBackgroundGoodsTab> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        RoomBackgroundGoodsTab r1 = (RoomBackgroundGoodsTab) r7.next();
        String r3 = r1.tab_name;
        Intrinsics.checkNotNullExpressionValue(r3, "it.tab_name");
        List<RoomBackgroundGoods> r2 = r1.goods;
        Intrinsics.checkNotNullExpressionValue(r2, "it.goods");
        r0.add(new com.yy.hiyo.channel.theme.bean.a(r3, l(r2)));
        goto L4
    L6:
        return r0;
    }

    private final List<BackgroundGoodsInfo> i(List<Background> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(f((Background) r4.next()));
        goto L4
    L6:
        return r0;
    }

    private final List<BackgroundGoodsInfo> l(List<RoomBackgroundGoods> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        RoomBackgroundGoods r1 = (RoomBackgroundGoods) r9.next();
        Integer r3 = r1.background_id;
        Intrinsics.checkNotNullExpressionValue(r3, "it.background_id");
        int r4 = r3.intValue();
        String r5 = r1.goods.name;
        Intrinsics.checkNotNullExpressionValue(r5, "it.goods.name");
        String r6 = r1.goods.photo;
        Intrinsics.checkNotNullExpressionValue(r6, "it.goods.photo");
        BackgroundGoodsInfo r2 = new BackgroundGoodsInfo(r4, r5, r6);
        String r7 = r1.goods.goods_id;
        Intrinsics.checkNotNullExpressionValue(r7, "it.goods.goods_id");
        r2.setGoodsId(r7);
        r2.setPrice(r1.goods.prices);
        Integer r10 = r1.dynamic_type;
        Intrinsics.checkNotNullExpressionValue(r10, "it.dynamic_type");
        r2.setGoodsDynamicType(r10.intValue());
        r2.setRewards(r1.goods.goods_rewards);
        Boolean r11 = r1.is_available;
        Intrinsics.checkNotNullExpressionValue(r11, "it.is_available");
        r2.setAvailable(r11.booleanValue());
        Long r12 = r1.available_expire;
        Intrinsics.checkNotNullExpressionValue(r12, "it.available_expire");
        r2.setAvailableExpire(r12.longValue());
        String r13 = r1.goods.version;
        Intrinsics.checkNotNullExpressionValue(r13, "it.goods.version");
        r2.setVersion(r13);
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.theme.a
    public void HC(@Nullable final m<GetGoodsListRes> r5) {
        this.a.b(new GetGoodsListReq(0L, Integer.valueOf(EGoodsListScene.EGoodsListROOMBACKGROUND.getValue()))).a().a(new ChannelThemeService$getThemeList$1(this)).a(new ChannelThemeService$getThemeList$2(r5));
    }

    @Override // com.yy.hiyo.channel.theme.a
    @NotNull
    public ThemeModuleData getData() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.theme.a
    public void hl(int r3, @Nullable final m<BackgroundGoodsInfo> r4) {
        this.b.c(new GetBackgroundInfoReq(Integer.valueOf(r3))).a().a(new ChannelThemeService$getBackgroundInfo$1(this, r4)).a(new ChannelThemeService$getBackgroundInfo$2(r4));
    }

    @Override // com.yy.hiyo.channel.theme.a
    public void l8(int r10, int r11, @NotNull String r12, @NotNull String r13, @NotNull String r14, @Nullable final m<BuyGoodsRes> r15) {
        Intrinsics.checkNotNullParameter(r12, "goodsId");
        Intrinsics.checkNotNullParameter(r13, "version");
        Intrinsics.checkNotNullParameter(r14, "cid");
        com.yy.base.logger.m.l("ChannelThemeService", "buyGoodsReq gearId=" + r10 + " , currencyType=" + r11 + " , goodsId=" + r12 + " , version=" + r13 + ", cid=" + r14, new Object[0]);
        this.a.a(new BuyGoodsReq(0L, r12, Integer.valueOf(r11), r14, Integer.valueOf(r10), r13)).a().a(new ChannelThemeService$buyGoodsReq$1(r15)).a(new ChannelThemeService$buyGoodsReq$2(r15));
    }

    @Override // com.yy.hiyo.channel.theme.a
    public void rG(@NotNull String r3, @Nullable final m<GetBackgroundListRes> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.b.d(new GetBackgroundListReq(r3)).d(r3).a().a(new ChannelThemeService$getBackgroundList$1(this, r4)).a(new ChannelThemeService$getBackgroundList$2(r4));
    }
}
