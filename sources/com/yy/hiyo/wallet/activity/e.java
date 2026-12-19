package com.yy.hiyo.wallet.activity;

import com.yy.framework.core.m;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDesResponse;
import com.yy.webservice.event.JsEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.BannerLocation;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.gameuser.GetGameInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements com.yy.hiyo.wallet.base.e {

    @NotNull
    private final com.yy.hiyo.wallet.base.e a;

    public e() {
        this(new a());
    }

    private e(com.yy.hiyo.wallet.base.e r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.wallet.base.e
    @Nullable
    public ActivityActionList Ad(@Nullable String r2, @Nullable com.yy.hiyo.wallet.base.action.c r3, int r4) {
        return this.a.Ad(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Dr(@javax.annotation.Nullable @Nullable com.yy.base.callback.a<ActivityActionList> r2) {
        this.a.Dr(r2);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Nj(int r2, @javax.annotation.Nullable @Nullable com.yy.base.callback.a<ActivityActionList> r3, boolean r4) {
        this.a.Nj(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void O1(String r2, com.yy.hiyo.wallet.base.action.c r3, @javax.annotation.Nullable @Nullable com.yy.base.callback.a<GiftPanelAction> r4, boolean r5) {
        this.a.O1(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Ob(@Nullable String r2, @Nullable com.yy.hiyo.wallet.base.action.c r3, int r4, @Nullable com.yy.base.callback.a<ActivityActionList> r5) {
        if (r4 != BannerLocation.RoomRightBottom.getValue()) goto L5;
        return;
    L5:
        if (r4 == 29) goto L9;
        this.a.Ob(r2, r3, r4, r5);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Pb(String r2, List<String> r3, com.yy.base.callback.a<GetGameInfoRes> r4) {
        this.a.Pb(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Qk(com.yy.hiyo.wallet.base.e.b r2) {
        this.a.Qk(r2);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void S7(com.yy.hiyo.wallet.base.e.a r2) {
        this.a.S7(r2);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void SA(com.yy.hiyo.wallet.base.e.c r2) {
        this.a.SA(r2);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public /* synthetic */ com.yy.hiyo.wallet.base.action.b Uk(List r1, String r2, com.yy.hiyo.wallet.base.action.c r3, int r4) {
        return com.yy.hiyo.wallet.base.c.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void VB(int r2, String r3, int r4, com.yy.appbase.callback.b<GiftDesResponse> r5) {
        this.a.VB(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void aI() {
        this.a.aI();
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void au(int r2, boolean r3, boolean r4, @javax.annotation.Nullable @Nullable Function1<? super GetActivityBannerInfoRsp, Unit> r5) {
        this.a.au(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void jF(int r2, com.yy.base.callback.a<ActivityActionList> r3) {
        this.a.jF(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public RoomDynamicBannerGiftAndBubble jm() {
        return this.a.jm();
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void jr(String r2, com.yy.hiyo.wallet.base.action.c r3, boolean r4) {
        this.a.jr(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public /* synthetic */ com.yy.hiyo.wallet.base.action.b nk(List r1, String r2, com.yy.hiyo.wallet.base.action.c r3) {
        return com.yy.hiyo.wallet.base.c.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.e
    @javax.annotation.Nullable
    @Nullable
    public ActivityBannerInfo nz(int r2) {
        return this.a.nz(r2);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void o9(com.yy.hiyo.wallet.base.e.a r2) {
        this.a.o9(r2);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void v4(@Nullable String r8, @Nullable com.yy.hiyo.wallet.base.action.c r9, int r10, @Nullable com.yy.base.callback.a<ActivityActionList> r11, boolean r12) {
        if (r10 != BannerLocation.RoomRightBottom.getValue()) goto L5;
        return;
    L5:
        if (r10 == 29) goto L9;
        this.a.v4(r8, r9, r10, r11, r12);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.e
    public JsEvent[] yc(m r2) {
        return this.a.yc(r2);
    }
}
