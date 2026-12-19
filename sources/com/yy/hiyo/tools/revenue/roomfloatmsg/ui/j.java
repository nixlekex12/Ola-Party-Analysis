package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class j extends d {

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.u A;

    @NotNull
    private final com.yy.hiyo.channel.anchorfansclub.floatmsg.b y;

    @NotNull
    private final String z;

    public j(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.hiyo.channel.anchorfansclub.floatmsg.b r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        this.y = r6;
        this.z = "FansChannelFloatView";
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.u r10 = com.yy.hiyo.tools.revenue.databinding.u.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…sChannelBinding::inflate)");
        this.A = r10;
        setLlContainer(r10.i);
        r10.j.setOnClickListener(new h(this));
        r10.h.setOnClickListener(new i(this));
        S3();
        K3();
        L3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.u.c(r11, this, true);
        goto L7
    }

    public static /* synthetic */ void O3(j r0, View r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void P3(j r0, View r1) {
        Q3(r0, r1);
    }

    private static final void Q3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getMUiCallback().z9(r0.y);
    }

    private static final void R3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
    }

    private final void S3() {
        com.yy.base.imageloader.g.R(this.A.b, this.y.c0(), R.drawable.icon_avatar_default_male);
        com.yy.base.imageloader.g.R(this.A.d, this.y.r(), R.drawable.icon_avatar_default_male);
        this.A.g.setText(this.y.d());
        this.A.m.setText(this.y.z());
        this.A.j.setText(this.y.e());
    }

    @NotNull
    public final String getTAG() {
        return this.z;
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
