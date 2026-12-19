package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class p extends d {

    @NotNull
    public static final a z = null;

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.d y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new a(null);
    }

    public p(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.appbase.roomfloat.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.d r10 = com.yy.hiyo.tools.revenue.databinding.d.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…milyViewBinding::inflate)");
        this.y = r10;
        setLlContainer(r10.i);
        DyResLoader r11 = DyResLoader.a;
        RecycleImageView r12 = r10.b;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.tools.revenue.a.l;
        Intrinsics.checkNotNullExpressionValue(r0, "icon_family_float_bg");
        r11.f(r12, r0);
        r10.j.setOnClickListener(new n(this));
        L3();
        r10.h.setOnClickListener(new o(this));
        if ((r6 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.a) == false) goto L15;
        com.yy.hiyo.channel.anchorfansclub.floatmsg.a r13 = (com.yy.hiyo.channel.anchorfansclub.floatmsg.a) r6;
        if ((r13.d0() instanceof com.yy.hiyo.channel.plugins.family.base.c) == false) goto L16;
        Object r14 = r13.d0();
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.family.base.FamilyInfo");
        com.yy.hiyo.channel.plugins.family.base.c r15 = (com.yy.hiyo.channel.plugins.family.base.c) r14;
        RoundImageView r16 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.familyIcon");
        float r1 = 50;
        com.yy.weight.extensions.k.q(r16, r15.c(), com.yy.base.utils.w0.d(r1), com.yy.base.utils.w0.d(r1));
        r10.f.setText(r15.l());
        r10.d.setSource("7");
        FamilyBadgeView r17 = r10.d;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.familyMedal");
        FamilyBadgeView.k(r17, r15, false, 2, null);
        r10.n.setText(S3(r15));
        r10.g.setText(r13.c0());
        return;
    L16:
        return;
    L15:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r18 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.d.b(r18, this);
        goto L7
    }

    public static /* synthetic */ void O3(p r0, View r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void P3(p r0, View r1) {
        R3(r0, r1);
    }

    private static final void Q3(p r3, View r4) {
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

    private static final void R3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setStartDelaying(true);
        r0.exit();
    }

    private final String S3(com.yy.hiyo.channel.plugins.family.base.c r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r4.k());
        r0.append('/');
        r0.append(r4.g());
        return r0.toString();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
