package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.giftpanel.GiftAd3dDesc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class Gift3DAdDecs extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.b f;

    @NotNull
    private String g;

    @Nullable
    private GiftItemInfo h;

    @Nullable
    private GiftAd3dDesc i;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.u j;

    @NotNull
    private final kotlin.j k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<Boolean> {
        final /* synthetic */ Gift3DAdDecs a;

        b(Gift3DAdDecs r1) {
            this.a = r1;
        }

        public void a(boolean r4) {
            com.yy.base.logger.m.l("Gift3DAdDecs", "loadAd onSuccess " + r4, new Object[0]);
            if (r4 == false) goto L10;
            com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.a.getPresenter();
            if (r5 == null) goto L11;
            GiftPanelData r6 = r5.getData();
            if (r6 == null) goto L12;
            r6.refreshSelectGift();
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
            a(r1.booleanValue());
        }
    }

    static {
        l = new a(null);
    }

    public Gift3DAdDecs(@NotNull Context r3, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.f = r5;
        this.g = "";
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.wallet.databinding.u r7 = com.yy.hiyo.wallet.databinding.u.c(r6, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …ftAdDecsBinding::inflate)");
        this.j = r7;
        this.k = kotlin.k.b(new Gift3DAdDecs$timer$2(this));
        FontUtils.d(r7.j, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        FontUtils.d(r7.h, FontUtils.b(FontUtils.FontType.HagoNumber));
        FontUtils.d(r7.b, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        setOnClickListener(new com.yy.hiyo.wallet.prop.common.pannel.ui.decs.b(this));
        r7.b.setOnClickListener(new c(this));
        r7.h.setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.wallet.databinding.u.c(r8, this, true);
        goto L7
    }

    private final String B3(long r12) {
        if (r12 <= 3600) goto L5;
        long r6 = r12 / ((long) BuildConfig.VERSION_CODE);
        StringBuilder r8 = new StringBuilder();
        d0 r9 = d0.a;
        String r7 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r8.append(r7);
        r8.append(':');
        String r10 = r8.toString();
    L6:
        long r11 = 60;
        long r13 = (r12 % ((long) BuildConfig.VERSION_CODE)) / r11;
        StringBuilder r1 = new StringBuilder();
        r1.append(r10);
        d0 r14 = d0.a;
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r13)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r1.append(r15);
        r1.append(':');
        String r16 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r12 % r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        r1.append(r16);
        return r1.toString();
    L5:
        r10 = "00:";
        goto L6
    }

    private final void C3() {
        if (this.i != null) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("loadAd id = ");
        GiftAd3dDesc r1 = this.i;
        String r2 = null;
        if (r1 == null) goto L8;
        Long r3 = r1.ad_loc_id;
    L9:
        r0.append(r3);
        r0.append(", actId = ");
        GiftAd3dDesc r4 = this.i;
        if (r4 == null) goto L12;
        Long r5 = r4.ad_act_id;
    L13:
        r0.append(r5);
        r0.append(", custom = ");
        GiftAd3dDesc r6 = this.i;
        if (r6 == null) goto L16;
        String r7 = r6.ad_cus_param;
    L17:
        r0.append(r7);
        com.yy.base.logger.m.l("Gift3DAdDecs", r0.toString(), new Object[0]);
        com.yy.hiyo.wallet.base.revenue.ad.c r8 = (com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class);
        GiftAd3dDesc r9 = this.i;
        if (r9 == null) goto L20;
        Long r10 = r9.ad_loc_id;
    L22:
        if (r10 != null) goto L24;
        long r11 = -1;
    L25:
        GiftAd3dDesc r12 = this.i;
        if (r12 == null) goto L28;
        Long r13 = r12.ad_act_id;
    L29:
        if (r13 != null) goto L31;
        long r14 = -1;
    L32:
        GiftAd3dDesc r15 = this.i;
        if (r15 == null) goto L35;
        r2 = r15.ad_cus_param;
    L35:
        if (r2 != null) goto L37;
        r2 = "";
    L37:
        r8.ze(new com.yy.hiyo.wallet.base.revenue.ad.a(r11, r14, r2), new b(this));
        return;
    L31:
        r14 = r13.longValue();
        goto L32
    L28:
        r13 = null;
        goto L29
    L24:
        r11 = r10.longValue();
        goto L25
    L20:
        r10 = null;
        goto L22
    L16:
        r7 = null;
        goto L17
    L12:
        r5 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    private final void D3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    private final com.yy.hiyo.channel.pk.b getTimer() {
        return (com.yy.hiyo.channel.pk.b) this.k.getValue();
    }

    public static /* synthetic */ void r3(Gift3DAdDecs r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(Gift3DAdDecs r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void t3(Gift3DAdDecs r0, View r1) {
        u3(r0, r1);
    }

    private static final void u3(Gift3DAdDecs r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L7;
        i0 r10 = (i0) r9.U(i0.class);
        if (r10 == null) goto L7;
        r10.nO(r7.g);
    L7:
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r7.d;
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7.h, r7.g, 0, 4, null);
        return;
    }

    private static final void v3(Gift3DAdDecs r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C3();
    }

    private static final void w3(Gift3DAdDecs r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (com.yy.base.env.l.F() == false) goto L6;
        r0.C3();
        return;
    }

    public static final /* synthetic */ String y3(Gift3DAdDecs r0, long r1) {
        return r0.B3(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.databinding.u z3(Gift3DAdDecs r0) {
        return r0.j;
    }

    public final void H3(@NotNull GiftItemInfo r11, @NotNull GiftAd3dDesc r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r11, "giftItemInfo");
        Intrinsics.checkNotNullParameter(r12, "desc");
        Intrinsics.checkNotNullParameter(r13, "jumpUrl");
        StringBuilder r0 = new StringBuilder();
        r0.append("showDecs  id = ");
        GiftAd3dDesc r1 = this.i;
        if (r1 == null) goto L5;
        Long r2 = r1.ad_loc_id;
    L6:
        r0.append(r2);
        r0.append(", count_down = ");
        r0.append(r12.count_down);
        com.yy.base.logger.m.l("Gift3DAdDecs", r0.toString(), new Object[0]);
        this.g = r13;
        this.h = r11;
        this.i = r12;
        this.j.j.setText(r12.middle_text);
        this.j.j.setSelected(true);
        float r3 = 40;
        com.yy.base.imageloader.g.C(this.j.g, r12.left_pic, w0.d(r3), w0.d(r3));
        getTimer().i();
        Long r14 = r12.count_down;
        Intrinsics.checkNotNullExpressionValue(r14, "desc.count_down");
        if (r14.longValue() <= 0) goto L9;
        getTimer().h(SystemClock.elapsedRealtime() + (r12.count_down.longValue() * ((long) 1000)));
        YYTextView r4 = this.j.h;
        Long r15 = r12.count_down;
        Intrinsics.checkNotNullExpressionValue(r15, "desc.count_down");
        r4.setText(B3(r15.longValue()));
        YYTextView r16 = this.j.h;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.progressTv");
        com.yy.weight.extensions.k.Y(r16);
        YYTextView r17 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.adVideoBtn");
        com.yy.weight.extensions.k.E(r17);
    L10:
        D3(r11.getPropsId());
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L14;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r5, r11, "", 0, 4, null);
        return;
    L14:
        return;
    L9:
        YYTextView r18 = this.j.h;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.progressTv");
        com.yy.weight.extensions.k.E(r18);
        YYTextView r19 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.adVideoBtn");
        com.yy.weight.extensions.k.Y(r19);
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.b getPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (r3 == 0) goto L14;
        com.yy.hiyo.wallet.base.h r4 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r4 == null) goto L15;
        GiftAd3dDesc r0 = this.i;
        if (r0 == null) goto L11;
        Long r1 = r0.ad_loc_id;
        if (r1 == null) goto L11;
        long r2 = r1.longValue();
    L12:
        r4.oq((int) r2);
        return;
    L11:
        r2 = 0;
        goto L12
    L15:
        return;
    }
}
