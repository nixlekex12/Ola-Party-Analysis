package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.wallet.base.bean.GiftAdBean;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftpanel.BlindGiftDesc;
import net.ihago.money.api.giftpanel.GetGiftDescriptionRes;
import net.ihago.money.api.giftpanel.GiftAd3dDesc;
import net.ihago.money.api.giftpanel.GiftBoxDesc;
import net.ihago.money.api.giftpanel.GiftSvgDesc;
import net.ihago.money.api.giftpanel.GiftSvgDescV2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewGiftDecsContainer extends YYFrameLayout implements com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c {

    @NotNull
    public static final a q = null;

    @NotNull
    private final Context a;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.b b;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.x c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetGiftDescriptionRes> {
        final /* synthetic */ NewGiftDecsContainer g;
        final /* synthetic */ GiftItemInfo h;

        b(NewGiftDecsContainer r1, GiftItemInfo r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGiftDescriptionRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
            if (this.h.isNotNullForDesc() == false) goto L5;
            NewGiftDecsContainer.Bc(this.g, this.h);
            return;
        L5:
            NewGiftDecsContainer.xc(this.g);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGiftDescriptionRes) r1, r2, r4);
        }

        public void x(@NotNull GetGiftDescriptionRes r7, long r8, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            super.w(r7, r8, r10);
            Object[] r0 = new Object[3];
            boolean r2 = false;
            r0[0] = Long.valueOf(r8);
            r0[1] = r7.gift_id;
            com.yy.hiyo.wallet.prop.common.pannel.x r1 = this.g.getMGiftDecsCallback();
            if (r1 == null) goto L5;
            Integer r3 = Integer.valueOf(r1.d());
        L6:
            r0[2] = r3;
            com.yy.base.logger.m.l("NewGiftDecsContainer", "showServiceDesc %s, %s, getSelectPropId :  %s", r0);
            if (com.yy.appbase.util.u.j(this.g) == false) goto L9;
            return;
        L9:
            com.yy.hiyo.wallet.prop.common.pannel.x r4 = this.g.getMGiftDecsCallback();
            if (r4 != null) goto L12;
        L14:
            if (r2 == true) goto L18;
            NewGiftDecsContainer.xc(this.g);
            return;
        L18:
            if (q(r8) == false) goto L74;
            Integer r9 = r7.gift_panel_type;
            if (r9 != null) goto L23;
        L24:
            Integer r11 = r7.gift_panel_type;
            if (r11 != null) goto L28;
        L30:
            Integer r12 = r7.gift_panel_type;
            if (r12 != null) goto L34;
        L38:
            Integer r13 = r7.gift_panel_type;
            if (r13 != null) goto L42;
        L46:
            Integer r14 = r7.gift_panel_type;
            if (r14 != null) goto L50;
        L54:
            Integer r15 = r7.gift_panel_type;
            if (r15 != null) goto L58;
        L62:
            Integer r16 = r7.gift_panel_type;
            if (r16 == null) goto L71;
            if (r16.intValue() != 7) goto L71;
            if (r7.svg_desc_v2 == null) goto L71;
            NewGiftDecsContainer r17 = this.g;
            NewGiftDecsContainer.Ac(r17, NewGiftDecsContainer.uc(r17));
            x r18 = NewGiftDecsContainer.uc(this.g);
            GiftItemInfo r19 = this.h;
            GiftSvgDescV2 r5 = r7.svg_desc_v2;
            Intrinsics.checkNotNullExpressionValue(r5, "message.svg_desc_v2");
            String r20 = r7.jump_url;
            Intrinsics.checkNotNullExpressionValue(r20, "message.jump_url");
            r18.u3(r19, r5, r20);
            return;
        L71:
            if (this.h.isNotNullForDesc() == false) goto L74;
            NewGiftDecsContainer.Bc(this.g, this.h);
            return;
        L58:
            if (r15.intValue() != 6) goto L62;
            if (r7.blind_desc == null) goto L62;
            NewGiftDecsContainer r21 = this.g;
            NewGiftDecsContainer.Ac(r21, NewGiftDecsContainer.mc(r21));
            GiftLightUpDecs r22 = NewGiftDecsContainer.mc(this.g);
            GiftItemInfo r110 = this.h;
            BlindGiftDesc r6 = r7.blind_desc;
            Intrinsics.checkNotNullExpressionValue(r6, "message.blind_desc");
            String r23 = r7.jump_url;
            Intrinsics.checkNotNullExpressionValue(r23, "message.jump_url");
            r22.y3(r110, r6, r23);
            return;
        L50:
            if (r14.intValue() != 5) goto L54;
            if (r7.ad3d_desc == null) goto L54;
            NewGiftDecsContainer r24 = this.g;
            NewGiftDecsContainer.Ac(r24, NewGiftDecsContainer.hc(r24));
            Gift3DAdDecs r25 = NewGiftDecsContainer.hc(this.g);
            GiftItemInfo r111 = this.h;
            GiftAd3dDesc r26 = r7.ad3d_desc;
            Intrinsics.checkNotNullExpressionValue(r26, "message.ad3d_desc");
            String r27 = r7.jump_url;
            Intrinsics.checkNotNullExpressionValue(r27, "message.jump_url");
            r25.H3(r111, r26, r27);
            return;
        L42:
            if (r13.intValue() != 4) goto L46;
            if (r7.svg_desc == null) goto L46;
            NewGiftDecsContainer r28 = this.g;
            NewGiftDecsContainer.Ac(r28, NewGiftDecsContainer.pc(r28));
            p r29 = NewGiftDecsContainer.pc(this.g);
            GiftItemInfo r112 = this.h;
            GiftSvgDesc r30 = r7.svg_desc;
            Intrinsics.checkNotNullExpressionValue(r30, "message.svg_desc");
            String r31 = r7.jump_url;
            Intrinsics.checkNotNullExpressionValue(r31, "message.jump_url");
            r29.u3(r112, r30, r31);
            return;
        L34:
            if (r12.intValue() != 3) goto L38;
            if (r7.box_desc == null) goto L38;
            NewGiftDecsContainer r32 = this.g;
            NewGiftDecsContainer.Ac(r32, NewGiftDecsContainer.jc(r32));
            GiftBoxDecs r33 = NewGiftDecsContainer.jc(this.g);
            GiftItemInfo r113 = this.h;
            GiftBoxDesc r34 = r7.box_desc;
            Intrinsics.checkNotNullExpressionValue(r34, "message.box_desc");
            String r35 = r7.jump_url;
            Intrinsics.checkNotNullExpressionValue(r35, "message.jump_url");
            r33.v3(r113, r34, r35);
            return;
        L28:
            if (r11.intValue() != 2) goto L30;
        L73:
            NewGiftDecsContainer r36 = this.g;
            NewGiftDecsContainer.Ac(r36, NewGiftDecsContainer.lc(r36));
            NewGiftDecsContainer.lc(this.g).V3(r7, this.h);
            return;
        L23:
            if (r9.intValue() == 1) goto L73;
        L74:
            NewGiftDecsContainer.xc(this.g);
            return;
        L12:
            if (r4.d() != this.h.getPropsId()) goto L14;
            r2 = true;
            goto L14
        L5:
            r3 = null;
            goto L6
        }
    }

    static {
        q = new a(null);
    }

    public NewGiftDecsContainer(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.a = r2;
        this.d = kotlin.k.b(new NewGiftDecsContainer$binder$2(this));
        this.f = kotlin.k.b(new NewGiftDecsContainer$mGiftDecsView$2(this));
        this.g = kotlin.k.b(new NewGiftDecsContainer$mGiftBoxDecsView$2(this));
        this.h = kotlin.k.b(new NewGiftDecsContainer$mGiftSvgaDecsView$2(this));
        this.i = kotlin.k.b(new NewGiftDecsContainer$mGift3DAdDecsView$2(this));
        this.j = kotlin.k.b(new NewGiftDecsContainer$mGiftAdDecsView$2(this));
        this.k = kotlin.k.b(new NewGiftDecsContainer$mNewGiftSvgaDecsView$2(this));
        this.l = kotlin.k.b(new NewGiftDecsContainer$mCpGiftDecs$2(this));
        this.m = kotlin.k.b(new NewGiftDecsContainer$mGiftUpgradeDecs$2(this));
        this.n = kotlin.k.b(new NewGiftDecsContainer$mGiftDescStyledView$2(this));
        this.o = kotlin.k.b(new NewGiftDecsContainer$mNewGiftDesc$2(this));
        this.p = kotlin.k.b(new NewGiftDecsContainer$mGiftLightUpDecs$2(this));
    }

    public static final /* synthetic */ void Ac(NewGiftDecsContainer r0, View r1) {
        r0.Ec(r1);
    }

    public static final /* synthetic */ void Bc(NewGiftDecsContainer r0, GiftItemInfo r1) {
        r0.Fc(r1);
    }

    private final void Cc() {
        Ec(null);
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = getMGiftDecsCallback();
        if (r1 == null) goto L6;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r1, 8, 0, 2, null);
        return;
    }

    private final void Ec(View r4) {
        Iterator<View> r0 = com.yy.weight.extensions.l.b(this).iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        View r1 = r0.next();
        if (r4 != null) goto L8;
    L11:
        int r2 = 8;
    L12:
        r1.setVisibility(r2);
        goto L4
    L8:
        if (Intrinsics.c(r1, r4) == false) goto L11;
        r2 = 0;
        goto L12
    }

    private final void Fc(GiftItemInfo r3) {
        if (TextUtils.isEmpty(r3.getSelectHint()) == false) goto L5;
        Cc();
        return;
    L5:
        if (r3.getType() == 16) goto L7;
    L9:
        getMNewGiftDesc().s3(r3);
        View r4 = getMNewGiftDesc();
    L10:
        Ec(r4);
        return;
    L7:
        if (r3.getPropsId() == 18021206) goto L9;
        getMGiftDecsView().X3(r3);
        r4 = getMGiftDecsView();
        goto L10
    }

    private final void Ic(GiftItemInfo r4) {
        boolean r0 = false;
        setVisibility(0);
        if (r4 != null) goto L7;
        Cc();
        com.yy.base.logger.m.l("NewGiftDecsContainer", "return!! showGiftDesc giftItemInfo is null", new Object[0]);
        return;
    L7:
        if (r4.getType() != 31) goto L10;
        Jc(r4);
        return;
    L10:
        if (r4.getType() != 36) goto L19;
        Ec(getMGiftAdDecsView());
        g r1 = getMGiftAdDecsView();
        com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.b;
        if (r2 == null) goto L16;
        GiftPanelData r3 = r2.getData();
        if (r3 == null) goto L16;
        GiftAdBean r5 = r3.getGiftAdData();
    L17:
        r1.y3(r4, r5);
        return;
    L16:
        r5 = null;
        goto L17
    L19:
        if (r4.isHasActJumpText() == false) goto L21;
        Kc(r4);
        return;
    L21:
        String r6 = r4.getDescBackground();
        Intrinsics.checkNotNullExpressionValue(r6, "giftItemInfo.descBackground");
        if (r6.length() <= 0) goto L24;
        r0 = true;
    L24:
        if (r0 == false) goto L27;
        getMGiftDescStyledView().u3(r4);
        Ec(getMGiftDescStyledView());
        return;
    L27:
        if (r4.isNotNullForDesc() == false) goto L29;
        Fc(r4);
        return;
    L29:
        Cc();
    }

    private final void Jc(final GiftItemInfo r4) {
        com.yy.base.logger.m.l("NewGiftDecsContainer", "showRevenueServiceDecs " + r4.getPropsId(), new Object[0]);
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = getMGiftDecsCallback();
        if (r0 == null) goto L6;
        r0.c(r4.getPropsId(), new NewGiftDecsContainer$showRevenueServiceDecs$1(r4, this));
        return;
    }

    private final void Kc(GiftItemInfo r4) {
        com.yy.base.logger.m.l("NewGiftDecsContainer", "showServiceDesc %s", new Object[]{Integer.valueOf(r4.getPropsId())});
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = getMGiftDecsCallback();
        if (r0 == null) goto L6;
        r0.a(r4.getPropsId(), new b(this, r4));
        return;
    }

    public static final /* synthetic */ void gc(NewGiftDecsContainer r0, View r1) {
        super.addView(r1);
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final CpGiftDecs getMCpGiftDecs() {
        return (CpGiftDecs) this.l.getValue();
    }

    private final Gift3DAdDecs getMGift3DAdDecsView() {
        return (Gift3DAdDecs) this.i.getValue();
    }

    private final g getMGiftAdDecsView() {
        return (g) this.j.getValue();
    }

    private final GiftBoxDecs getMGiftBoxDecsView() {
        return (GiftBoxDecs) this.g.getValue();
    }

    private final m getMGiftDecsView() {
        return (m) this.f.getValue();
    }

    private final u getMGiftDescStyledView() {
        return (u) this.n.getValue();
    }

    private final GiftLightUpDecs getMGiftLightUpDecs() {
        return (GiftLightUpDecs) this.p.getValue();
    }

    private final p getMGiftSvgaDecsView() {
        return (p) this.h.getValue();
    }

    private final NewGiftUpgradeDescView getMGiftUpgradeDecs() {
        return (NewGiftUpgradeDescView) this.m.getValue();
    }

    private final v getMNewGiftDesc() {
        return (v) this.o.getValue();
    }

    private final x getMNewGiftSvgaDecsView() {
        return (x) this.k.getValue();
    }

    public static final /* synthetic */ Gift3DAdDecs hc(NewGiftDecsContainer r0) {
        return r0.getMGift3DAdDecsView();
    }

    public static final /* synthetic */ GiftBoxDecs jc(NewGiftDecsContainer r0) {
        return r0.getMGiftBoxDecsView();
    }

    public static final /* synthetic */ m lc(NewGiftDecsContainer r0) {
        return r0.getMGiftDecsView();
    }

    public static final /* synthetic */ GiftLightUpDecs mc(NewGiftDecsContainer r0) {
        return r0.getMGiftLightUpDecs();
    }

    public static final /* synthetic */ p pc(NewGiftDecsContainer r0) {
        return r0.getMGiftSvgaDecsView();
    }

    public static final /* synthetic */ NewGiftUpgradeDescView qc(NewGiftDecsContainer r0) {
        return r0.getMGiftUpgradeDecs();
    }

    public static final /* synthetic */ x uc(NewGiftDecsContainer r0) {
        return r0.getMNewGiftSvgaDecsView();
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.b wc(NewGiftDecsContainer r0) {
        return r0.b;
    }

    public static final /* synthetic */ void xc(NewGiftDecsContainer r0) {
        r0.Cc();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c
    public void Rb(@NotNull ShowGiftPanelParam r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        getMCpGiftDecs().Rb(r2);
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Nullable
    public com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c
    public void onHide() {
        getMCpGiftDecs().onHide();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.c
    public void setMGiftDecsCallback(@Nullable com.yy.hiyo.wallet.prop.common.pannel.x r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.a
    public void setPresenter(@NotNull com.yy.hiyo.wallet.prop.common.pannel.b r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.b = r2;
        getBinder().d(r2.getData());
    }

    @KvoMethodAnnotation(name = "kvo_gift_refresh_selected", sourceClass = GiftPanelData.class)
    public final void showGiftDecs(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.wallet.prop.common.pannel.b r3 = this.b;
        boolean r0 = false;
        if (r3 == null) goto L9;
        GiftPanelData r4 = r3.getData();
        if (r4 == null) goto L9;
        if (r4.getRefreshSelectGift() != 0) goto L9;
        r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        if (getMCpGiftDecs().getVisibility() != 0) goto L21;
        CpGiftDecs r5 = getMCpGiftDecs();
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.b;
        if (r1 == null) goto L19;
        GiftPanelData r6 = r1.getData();
        if (r6 == null) goto L19;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r7 = r6.getMSelectedGift();
        if (r7 == null) goto L19;
        GiftItemInfo r8 = r7.f();
    L20:
        r5.setGiftInfo(r8);
        Ec(getMCpGiftDecs());
        return;
    L19:
        r8 = null;
        goto L20
    L21:
        com.yy.hiyo.wallet.prop.common.pannel.b r9 = this.b;
        if (r9 == null) goto L33;
        GiftPanelData r10 = r9.getData();
        if (r10 == null) goto L34;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r11 = r10.getMSelectedGift();
        if (r11 == null) goto L35;
        GiftItemInfo r12 = r11.f();
        if (r12 == null) goto L36;
        Ic(r12);
        return;
    L36:
        return;
    L35:
        return;
    L34:
        return;
    }
}
