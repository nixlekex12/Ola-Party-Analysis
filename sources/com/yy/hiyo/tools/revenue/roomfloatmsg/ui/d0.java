package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d0 extends d {

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.h y;

    public d0(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.appbase.roomfloat.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.h r10 = com.yy.hiyo.tools.revenue.databinding.h.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…sgLayoutBinding::inflate)");
        this.y = r10;
        setLlContainer(r10.g);
        c4();
        r10.getRoot().setOnClickListener(new y(this));
        r10.h.setOnClickListener(new z(this));
        ViewGroup r11 = getLlContainer();
        if (r11 == null) goto L10;
        r11.setOnClickListener(new a0(this));
    L10:
        YYTextView r12 = r10.f;
        if (r12 == null) goto L14;
        r12.setOnClickListener(new b0(this));
    L14:
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.channel.module.recommend.base.bean.r0) == false) goto L23;
        com.yy.appbase.roomfloat.a r13 = getFloatMsgInfo();
        if ((r13 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r0) == false) goto L18;
        com.yy.hiyo.channel.module.recommend.base.bean.r0 r14 = (com.yy.hiyo.channel.module.recommend.base.bean.r0) r13;
    L19:
        if (r14 == null) goto L21;
        long r15 = r14.f();
    L22:
        setMDuration(r15);
        goto L23
    L21:
        r15 = 0;
        goto L22
    L18:
        r14 = null;
    L23:
        K3();
        L3();
        r10.c.setOnClickListener(new c0(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r16 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.h.b(r16, this);
        goto L7
    }

    public static /* synthetic */ void O3(d0 r0, View r1) {
        T3(r0, r1);
    }

    public static /* synthetic */ void P3(d0 r0, View r1) {
        V3(r0, r1);
    }

    public static /* synthetic */ void Q3(d0 r0, View r1) {
        W3(r0, r1);
    }

    public static /* synthetic */ void R3(d0 r0, View r1) {
        Y3(r0, r1);
    }

    public static /* synthetic */ void S3(d0 r0, View r1) {
        X3(r0, r1);
    }

    private static final void T3(d0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a4();
    }

    private static final void V3(d0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a4();
    }

    private static final void W3(d0 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if ((r3.getFloatMsgInfo() instanceof com.yy.hiyo.wallet.base.giftbox.f) == false) goto L5;
    L15:
        r3.exit();
        return;
    L5:
        if ((r3.getFloatMsgInfo() instanceof com.yy.hiyo.channel.module.recommend.base.bean.r0) == true) goto L15;
        r3.getMUiCallback().z9(r3.getFloatMsgInfo());
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r0 = r3.getFloatMsgInfo().u();
        String r1 = "";
        if (r0 != null) goto L10;
        r0 = "";
    L10:
        String r2 = r3.getFloatMsgInfo().t();
        if (r2 == null) goto L14;
        r1 = r2;
    L14:
        r5.Z(r0, r1);
        goto L15
    }

    private static final void X3(d0 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.getMUiCallback().z9(r3.getFloatMsgInfo());
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r0 = r3.getFloatMsgInfo().u();
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        String r2 = r3.getFloatMsgInfo().t();
        if (r2 == null) goto L9;
        r1 = r2;
    L9:
        r5.Z(r0, r1);
        r3.exit();
    }

    private static final void Y3(d0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
        com.yy.appbase.roomfloat.a.b r2 = r0.getFloatMsgInfo().g();
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private final void a4() {
        getMUiCallback().z9(getFloatMsgInfo());
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r1 = getFloatMsgInfo().u();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = getFloatMsgInfo().t();
        if (r3 == null) goto L9;
        r2 = r3;
    L9:
        r0.Z(r1, r2);
        exit();
        com.yy.appbase.roomfloat.a.b r4 = getFloatMsgInfo().g();
        if (r4 == null) goto L13;
        r4.d();
        return;
    }

    public final void c4() {
        if (TextUtils.isEmpty(getFloatMsgInfo().d()) == true) goto L6;
        this.y.i.setText(getFloatMsgInfo().d());
        this.y.i.setVisibility(0);
    L6:
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.wallet.base.giftbox.f) == false) goto L16;
        this.y.h.setVisibility(8);
        this.y.f.setVisibility(0);
        com.yy.hiyo.wallet.base.k r0 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        com.yy.appbase.roomfloat.a r2 = getFloatMsgInfo();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.giftbox.GiftFloatMsgInfo");
        r0.fG(((com.yy.hiyo.wallet.base.giftbox.f) r2).d0(), getChannelId());
        this.y.f.setText(com.yy.base.utils.x0.k(R.string.btn_gift_panel_send));
        this.y.f.setBackgroundResource(R.drawable.shape_bg_send_gift_guide_btn);
        ViewGroup.LayoutParams r1 = this.y.f.getLayoutParams();
        if (r1 == null) goto L11;
        r1.width = -2;
    L11:
        if (r1 == null) goto L14;
        r1.height = com.yy.appbase.f.D;
    L14:
        this.y.f.setLayoutParams(r1);
    L23:
        com.yy.base.imageloader.g.R(this.y.d, CommonExtensionsKt.C(getFloatMsgInfo().r(), 0, 0, false, 7, null), R.drawable.ico_hago);
        int r3 = com.yy.base.utils.i.e("#F5A623");
        String r4 = getFloatMsgInfo().z();
        String r9 = getFloatMsgInfo().q();
        if (r9 == null) goto L29;
        if (r4 == null) goto L27;
        int r5 = kotlin.text.h.h0(r4, r9, 0, false, 6, null);
    L28:
        int r6 = r9.length();
    L30:
        if (r5 == (-1)) goto L33;
        if (r6 <= 0) goto L33;
        SpannableString r7 = new SpannableString(r4);
        int r8 = r6 + r5;
        r7.setSpan(new ForegroundColorSpan(r3), r5, r8, 33);
        r7.setSpan(new StyleSpan(1), r5, r8, 33);
        this.y.j.setText(r7);
    L34:
        com.yy.appbase.roomfloat.a.b r10 = getFloatMsgInfo().g();
        if (r10 == null) goto L38;
        r10.onShow();
        return;
    L38:
        return;
    L33:
        this.y.j.setText(r4);
        goto L34
    L27:
        r5 = -1;
        goto L28
    L29:
        r5 = -1;
        r6 = 0;
        goto L30
    L16:
        if (((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).py(getFloatMsgInfo().t()) != com.yy.appbase.yyuri.a.L0) goto L20;
        this.y.h.setVisibility(0);
        this.y.f.setVisibility(8);
        YYTextView r11 = this.y.h;
        String r12 = com.yy.base.utils.x0.k(R.string.btn_family_call_panel_call);
    L18:
        r11.setText(r12);
        goto L23
    L20:
        if (TextUtils.isEmpty(getFloatMsgInfo().e()) == false) goto L22;
        this.y.h.setVisibility(8);
        r11 = this.y.h;
        r12 = "";
        goto L18
    L22:
        this.y.h.setVisibility(0);
        this.y.f.setVisibility(8);
        r11 = this.y.h;
        r12 = getFloatMsgInfo().e();
        goto L18
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
