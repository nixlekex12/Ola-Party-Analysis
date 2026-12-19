package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class p0 extends d {

    @NotNull
    public static final a z = null;

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.k y;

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

    public p0(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.appbase.roomfloat.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.k r10 = com.yy.hiyo.tools.revenue.databinding.k.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…uideViewBinding::inflate)");
        this.y = r10;
        setLlContainer(r10.b);
        r10.d.setOnClickListener(new n0(this));
        setMDuration(5000);
        L3();
        r10.c.setOnClickListener(new o0(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.k.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void O3(p0 r0, View r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void P3(p0 r0, View r1) {
        Q3(r0, r1);
    }

    private static final void Q3(p0 r3, View r4) {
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

    private static final void R3(p0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
