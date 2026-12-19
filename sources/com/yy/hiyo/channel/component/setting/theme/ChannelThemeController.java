package com.yy.hiyo.channel.component.setting.theme;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.f;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.component.setting.theme.ui.mine.ChannelThemeMineWindow;
import com.yy.hiyo.channel.component.setting.theme.ui.tabs.ChannelThemeWindow;
import com.yy.hiyo.channel.component.theme.ThemeManager;
import com.yy.hiyo.channel.component.theme.ThemeResManager;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import common.Result;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.privilegemall.BuyGoodsRes;
import net.ihago.money.api.privilegemall.ECode;
import net.ihago.money.api.privilegemall.ECurrencyType;
import net.ihago.money.api.privilegemall.Price;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelThemeController extends k implements com.yy.hiyo.channel.component.setting.theme.callback.a {

    @NotNull
    public static final a i = null;

    @Nullable
    private ChannelThemeWindow a;

    @Nullable
    private ChannelThemeMineWindow b;

    @NotNull
    private String c;

    @NotNull
    private final j d;

    @Nullable
    private com.yy.appbase.callback.b<ThemeItemBean> f;

    @Nullable
    private m0 g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ThemeManager.g {
        final /* synthetic */ ChannelThemeController a;

        b(ChannelThemeController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.g
        public void a(@Nullable Result r3, long r4, @Nullable String r6) {
            m.l("ChannelThemeController", "setThemeReq failed, code: " + r4 + ", reason: " + r6, new Object[0]);
            ChannelThemeController.tO(this.a);
            if (com.yy.hiyo.proto.callback.d.k(r3) == true) goto L6;
            ToastUtils.l(ChannelThemeController.uO(this.a), R.string.tips_channel_join_net_error);
            return;
        }

        @Override // com.yy.hiyo.channel.component.theme.ThemeManager.g
        public void b(@Nullable String r2, @Nullable ThemeItemBean r3) {
            ToastUtils.l(ChannelThemeController.uO(this.a), R.string.tips_channel_bg_set_success);
            ThemeModuleData r4 = ChannelThemeController.vO(this.a).getData();
            if (r3 == null) goto L5;
            int r0 = r3.getThemeId();
        L6:
            r4.setCurThemeId(r0);
            com.yy.appbase.callback.b r5 = ChannelThemeController.wO(this.a);
            if (r5 == null) goto L9;
            r5.O1(r3, new Object[0]);
        L9:
            ChannelThemeController.tO(this.a);
            return;
        L5:
            r0 = -1;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.callback.m<BuyGoodsRes> {
        final /* synthetic */ BackgroundGoodsInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ ChannelThemeController c;

        c(BackgroundGoodsInfo r1, String r2, ChannelThemeController r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void b() {
            d();
        }

        private static final void d() {
            com.yy.hiyo.channel.theme.a.C1776a.b((com.yy.hiyo.channel.theme.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.theme.a.class), null, 1, null);
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.N2(String.valueOf(this.a.getId()), this.a.getName(), this.b, "2");
            ChannelThemeController.tO(this.c);
            if (r6 != ECode.ECodeBalanceNotEnough.getValue()) goto L6;
            ChannelThemeController.xO(this.c);
            return;
        L6:
            if (TextUtils.isEmpty(r8) == true) goto L10;
            ToastUtils.n(ChannelThemeController.uO(this.c), r8);
            return;
        }

        public void c(@Nullable BuyGoodsRes r5) {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.N2(String.valueOf(this.a.getId()), this.a.getName(), this.b, "1");
            ChannelThemeController.tO(this.c);
            this.a.setAvailable(true);
            u.X(new com.yy.hiyo.channel.component.setting.theme.a(), 1000);
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(BuyGoodsRes r1) {
            c(r1);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.callback.m<BackgroundGoodsInfo> {
        final /* synthetic */ BackgroundGoodsInfo a;
        final /* synthetic */ ChannelThemeController b;

        d(BackgroundGoodsInfo r1, ChannelThemeController r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable BackgroundGoodsInfo r4) {
            if (r4 == null) goto L5;
            r4.copyGoodsInfo(this.a);
            this.b.getDialogLinkManager().x(new com.yy.hiyo.channel.component.setting.theme.ui.b(r4, this.b));
            return;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(BackgroundGoodsInfo r1) {
            b(r1);
        }
    }

    static {
        i = new a(null);
    }

    public ChannelThemeController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = "";
        this.d = kotlin.k.b(ChannelThemeController$service$2.INSTANCE);
        this.h = kotlin.k.b(new ChannelThemeController$loadingManager$2(this));
    }

    private final com.yy.hiyo.channel.theme.a AO() {
        return (com.yy.hiyo.channel.theme.a) this.d.getValue();
    }

    private final void BO() {
        ChannelThemeWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        return;
    }

    private final void CO() {
        ChannelThemeMineWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.b = null;
        return;
    }

    private final void DO() {
        if (this.g != null) goto L5;
        this.g = new m0();
    L5:
        zO().x(this.g);
    }

    private final void EO() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        if (TextUtils.isEmpty(this.c) == true) goto L7;
        com.yy.hiyo.channel.base.service.j r2 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.c);
        if (r2 == null) goto L7;
        r1.putInt("plugin_type", r2.R2().yf().mode);
        r1.putBoolean("is_on_seat", r2.T2().W8());
    L7:
        r1.putString("roomId", this.c);
        r1.putInt("fromType", 15);
        r1.putInt("recharge_dialog_act_type", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
    }

    public static final /* synthetic */ void tO(ChannelThemeController r0) {
        r0.yO();
    }

    public static final /* synthetic */ Context uO(ChannelThemeController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.theme.a vO(ChannelThemeController r0) {
        return r0.AO();
    }

    public static final /* synthetic */ com.yy.appbase.callback.b wO(ChannelThemeController r0) {
        return r0.f;
    }

    public static final /* synthetic */ void xO(ChannelThemeController r0) {
        r0.EO();
    }

    private final void yO() {
        zO().a();
    }

    private final h zO() {
        return (h) this.h.getValue();
    }

    @Override // com.yy.hiyo.channel.component.setting.theme.callback.b
    public void Qn(@NotNull BackgroundGoodsInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.O2(String.valueOf(r4.getId()), r4.getName());
        if (r4.getDetailsInfo() != null) goto L5;
        AO().hl(r4.getId(), new d(r4, this));
        return;
    L5:
        getDialogLinkManager().x(new com.yy.hiyo.channel.component.setting.theme.ui.b(r4, this));
    }

    @Override // com.yy.hiyo.channel.component.setting.theme.callback.a
    public void bD(@NotNull BackgroundGoodsInfo r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r11, "source");
        DO();
        if (r10.isAvailable() == false) goto L5;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.P2(String.valueOf(r10.getId()), r10.getName(), r11);
        ThemeManager.INSTANCE.setThemeReq(this.c, r10.getId(), new b(this));
        return;
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.M2(String.valueOf(r10.getId()), r10.getName(), r11);
        List<Price> r0 = r10.getPrice();
        Integer r1 = null;
        if (r0 == null) goto L8;
        Price r2 = (Price) r.j0(r0);
    L9:
        com.yy.hiyo.channel.theme.a r3 = AO();
        if (r2 == null) goto L12;
        r1 = r2.type;
    L12:
        if (r1 != null) goto L14;
        int r4 = ECurrencyType.ECurrencyTypeDiamond.getValue();
    L15:
        r3.l8(-1, r4, r10.getGoodsId(), r10.getVersion(), this.c, new c(r10, r11, this));
        return;
    L14:
        r4 = r1.intValue();
        goto L15
    L8:
        r2 = null;
        goto L9
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        com.yy.appbase.callback.b<ThemeItemBean> r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.what);
    L6:
        int r2 = com.yy.appbase.a.d.e1;
        if (r1 != null) goto L10;
    L30:
        int r8 = com.yy.appbase.a.d.h1;
        if (r1 != null) goto L34;
    L40:
        int r9 = com.yy.appbase.a.d.f1;
        if (r1 != null) goto L44;
    L46:
        int r10 = com.yy.appbase.a.d.g1;
        if (r1 != null) goto L50;
        return;
    L50:
        if (r1.intValue() != r10) goto L55;
        CO();
        return;
    L55:
        return;
    L44:
        if (r1.intValue() != r9) goto L46;
        BO();
        return;
    L34:
        if (r1.intValue() != r8) goto L40;
        if (this.b != null) goto L38;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        this.b = new ChannelThemeMineWindow(r3, this);
    L38:
        f r11 = this.mWindowMgr;
        AbstractWindow r4 = this.b;
    L39:
        r11.r(r4, true);
        return;
    L10:
        if (r1.intValue() != r2) goto L30;
        if (this.a != null) goto L14;
        Context r5 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r5, "mContext");
        this.a = new ChannelThemeWindow(r5, this);
    L14:
        String r6 = r7.getData().getString("currentGroupId");
        if (r6 != null) goto L17;
        r6 = "";
    L17:
        this.c = r6;
        Bundle r12 = r7.getData();
        if (r12 == null) goto L20;
        int r13 = r12.getInt("backgroundId");
    L21:
        Object r14 = r7.obj;
        if ((r14 instanceof com.yy.appbase.callback.b) == false) goto L24;
        r0 = (com.yy.appbase.callback.b) r14;
    L24:
        this.f = r0;
        if (r13 > 0) goto L29;
        ThemeItemBean r15 = ThemeResManager.INSTANCE.getCurrentPartyTheme(this.c);
        if (r15 == null) goto L29;
        r13 = r15.getThemeId();
    L29:
        AO().getData().setCurThemeId(r13);
        r11 = this.mWindowMgr;
        r4 = this.a;
        goto L39
    L20:
        r13 = -1;
        goto L21
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        yO();
        if (Intrinsics.c(r3, this.b) == false) goto L6;
        this.b = null;
        return;
    L6:
        if (Intrinsics.c(r3, this.a) == false) goto L10;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.theme.callback.b
    public void sh(@NotNull BackgroundGoodsInfo r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        getDialogLinkManager().a();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Q2(String.valueOf(r3.getId()), r3.getName());
    }

    @Override // com.yy.hiyo.channel.component.setting.theme.callback.a
    public void sl(boolean r4) {
        if (r4 == false) goto L5;
        com.yy.hiyo.channel.theme.a.C1776a.a(AO(), x(), null, 2, null);
        return;
    L5:
        com.yy.hiyo.channel.theme.a.C1776a.b(AO(), null, 1, null);
    }

    @Override // com.yy.hiyo.channel.component.setting.theme.callback.a
    @NotNull
    public String x() {
        return this.c;
    }
}
