package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m0 extends d {

    @NotNull
    private final YYTextView A;

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.i B;

    @NotNull
    private final YYTextView y;

    @NotNull
    private final YYTextView z;

    public m0(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.appbase.roomfloat.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.i r10 = com.yy.hiyo.tools.revenue.databinding.i.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…inesViewBinding::inflate)");
        this.B = r10;
        setLlContainer(r10.b);
        YYTextView r11 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvBtn");
        this.y = r11;
        YYTextView r12 = r10.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvTittle");
        this.z = r12;
        YYTextView r13 = r10.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.tvContent");
        this.A = r13;
        YYTextView r14 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvBtn");
        com.yy.weight.extensions.k.D(r14, FontUtils.FontType.ROBOTO_MEDIUM);
        V3();
        ViewGroup r15 = getLlContainer();
        if (r15 == null) goto L10;
        r15.setOnClickListener(new j0());
    L10:
        r10.c.setOnClickListener(new k0(this));
        r11.setOnClickListener(new l0(this));
        setMDuration(getFloatMsgInfo().f());
        K3();
        L3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r16 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.i.b(r16, this);
        goto L7
    }

    public static /* synthetic */ void O3(View r0) {
        R3(r0);
    }

    public static /* synthetic */ void P3(m0 r0, View r1) {
        T3(r0, r1);
    }

    public static /* synthetic */ void Q3(m0 r0, View r1) {
        S3(r0, r1);
    }

    private static final void R3(View r0) {
    }

    private static final void S3(m0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
    }

    private static final void T3(m0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.getMUiCallback().z9(r4.getFloatMsgInfo());
        String r0 = "";
        if ((r4.getFloatMsgInfo() instanceof com.yy.hiyo.tools.revenue.roomnotify.a) == false) goto L5;
        com.yy.appbase.roomfloat.a r6 = r4.getFloatMsgInfo();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.roomnotify.RoomNormalFloatMsgInfo");
        Object r7 = Integer.valueOf(((com.yy.hiyo.tools.revenue.roomnotify.a) r6).c0());
    L6:
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r2 = r4.getFloatMsgInfo().u();
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        String r3 = r4.getFloatMsgInfo().t();
        if (r3 == null) goto L13;
        r0 = r3;
    L13:
        r1.a0(r2, r0, String.valueOf(r7), String.valueOf(r4.getFloatMsgInfo().h()));
        r4.exit();
        return;
    L5:
        r7 = "";
        goto L6
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void J3() {
    }

    public final void V3() {
        com.yy.base.imageloader.g.R(this.B.d, CommonExtensionsKt.C(getFloatMsgInfo().r(), 0, 0, false, 7, null), R.drawable.ico_hago);
        if (TextUtils.isEmpty(getFloatMsgInfo().d()) == true) goto L5;
        w3(this.A, "#333333");
        this.A.setVisibility(0);
    L5:
        String r0 = getFloatMsgInfo().z();
        boolean r2 = true;
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L13:
        if (r1 == false) goto L15;
        this.z.setVisibility(8);
    L16:
        String r3 = getFloatMsgInfo().e();
        if (r3 != null) goto L19;
    L22:
        YYTextView r4 = this.y;
        if (r2 == false) goto L25;
        r4.setVisibility(8);
        return;
    L25:
        r4.setText(getFloatMsgInfo().e());
        this.y.setVisibility(0);
        return;
    L19:
        if (r3.length() == 0) goto L22;
        r2 = false;
        goto L22
    L15:
        this.z.setText(getFloatMsgInfo().z());
        this.z.setVisibility(0);
        goto L16
    L8:
        if (r0.length() == 0) goto L11;
        r1 = false;
        goto L13
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void show() {
        String r1 = "";
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.tools.revenue.roomnotify.a) == false) goto L5;
        com.yy.appbase.roomfloat.a r0 = getFloatMsgInfo();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.roomnotify.RoomNormalFloatMsgInfo");
        Object r2 = Integer.valueOf(((com.yy.hiyo.tools.revenue.roomnotify.a) r0).c0());
    L6:
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r4 = getFloatMsgInfo().u();
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        String r5 = getFloatMsgInfo().t();
        if (r5 == null) goto L13;
        r1 = r5;
    L13:
        r3.d0(r4, r1, String.valueOf(r2), String.valueOf(getFloatMsgInfo().h()));
        return;
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void u3() {
    }
}
