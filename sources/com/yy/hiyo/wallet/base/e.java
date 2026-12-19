package com.yy.hiyo.wallet.base;

import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import com.yy.hiyo.wallet.base.action.WalletBannerAction;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDesResponse;
import com.yy.webservice.event.JsEvent;
import java.util.List;
import javax.annotation.Nullable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGift;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import net.ihago.money.api.gameuser.GetGameInfoRes;

/* JADX INFO: loaded from: classes9.dex */
public interface e extends com.hgrouter.service.b {

    public interface a {
        void E3(List<com.yy.hiyo.wallet.base.action.b<GiftPanelAction>> r1);

        void ce(List<com.yy.hiyo.wallet.base.action.b<RoomActivityActionList>> r1);

        void k3(List<com.yy.hiyo.wallet.base.action.b<ActivityActionList>> r1);

        void x4(List<com.yy.hiyo.wallet.base.action.b<WalletBannerAction>> r1);
    }

    public interface b extends c {
        void b(BubbleNotify r1);

        void c(boolean r1);

        @Nullable
        RoomDynamicBannerGiftAndBubble d();

        void e(RoomDynamicBannerShake r1);

        void f(RoomDynamicBannerGiftAndBubble r1);

        void g(RoomDynamicBannerGift r1);

        void refreshData();
    }

    public interface c {
        String a();

        com.yy.hiyo.wallet.base.action.c h(String r1);
    }

    ActivityActionList Ad(String r1, com.yy.hiyo.wallet.base.action.c r2, int r3);

    void Dr(@Nullable com.yy.base.callback.a<ActivityActionList> r1);

    void Nj(int r1, @Nullable com.yy.base.callback.a<ActivityActionList> r2, boolean r3);

    void O1(String r1, com.yy.hiyo.wallet.base.action.c r2, @Nullable com.yy.base.callback.a<GiftPanelAction> r3, boolean r4);

    void Ob(String r1, com.yy.hiyo.wallet.base.action.c r2, int r3, @Nullable com.yy.base.callback.a<ActivityActionList> r4);

    void Pb(String r1, List<String> r2, com.yy.base.callback.a<GetGameInfoRes> r3);

    void Qk(b r1);

    void S7(a r1);

    void SA(c r1);

    @Nullable
    <T extends ActivityAction> com.yy.hiyo.wallet.base.action.b<T> Uk(List<com.yy.hiyo.wallet.base.action.b<T>> r1, String r2, com.yy.hiyo.wallet.base.action.c r3, int r4);

    void VB(int r1, String r2, int r3, com.yy.appbase.callback.b<GiftDesResponse> r4);

    void aI();

    void au(int r1, boolean r2, boolean r3, @Nullable Function1<? super GetActivityBannerInfoRsp, Unit> r4);

    void jF(int r1, com.yy.base.callback.a<ActivityActionList> r2);

    RoomDynamicBannerGiftAndBubble jm();

    void jr(String r1, com.yy.hiyo.wallet.base.action.c r2, boolean r3);

    @Nullable
    @Deprecated
    <T extends ActivityAction> com.yy.hiyo.wallet.base.action.b<T> nk(List<com.yy.hiyo.wallet.base.action.b<T>> r1, String r2, com.yy.hiyo.wallet.base.action.c r3);

    @Nullable
    ActivityBannerInfo nz(int r1);

    void o9(a r1);

    void v4(String r1, com.yy.hiyo.wallet.base.action.c r2, int r3, @Nullable com.yy.base.callback.a<ActivityActionList> r4, boolean r5);

    JsEvent[] yc(com.yy.framework.core.m r1);
}
