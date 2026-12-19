package com.yy.hiyo.channel.component.setting.window;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.databinding.c2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelPermissionWindow extends LifecycleWindow implements com.yy.appbase.room.b {

    @NotNull
    private final c2 c;
    private boolean d;

    public ChannelPermissionWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull g0 r7, @NotNull final com.yy.hiyo.channel.component.setting.callback.h r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "uiCallBacks");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r7, "ChannelPermissionWindow");
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        c2 r11 = c2.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.c = r11;
        r11.c.setNavigationOnClickListener(new k(this));
        r11.h.setOnClickListener(new l(this, r8));
        r11.b.setOnClickListener(new m(r8));
        r11.j.setOnClickListener(new n(r8));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = c2.c(r12, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(com.yy.hiyo.channel.component.setting.callback.h r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void Bc(com.yy.hiyo.channel.component.setting.callback.h r0, View r1) {
        Fc(r0, r1);
    }

    private static final void Cc(ChannelPermissionWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    private static final void Ec(ChannelPermissionWindow r0, com.yy.hiyo.channel.component.setting.callback.h r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r0.Kc(!r0.d);
        r1.rz(r0.d);
    }

    private static final void Fc(com.yy.hiyo.channel.component.setting.callback.h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.G1();
    }

    private static final void Ic(com.yy.hiyo.channel.component.setting.callback.h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.sB();
    }

    private final void Kc(boolean r2) {
        this.d = r2;
        YYImageView r0 = this.c.h;
        if (r2 == false) goto L5;
        int r3 = R.drawable.icon_on;
    L6:
        r0.setImageDrawable(x0.e(r3));
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }

    public static /* synthetic */ void wc(ChannelPermissionWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void xc(ChannelPermissionWindow r0, com.yy.hiyo.channel.component.setting.callback.h r1, View r2) {
        Ec(r0, r1, r2);
    }

    public final void Jc(@NotNull ChannelDetailInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        int r6 = r5.baseInfo.channelShowPermit;
        if (r6 != 0) goto L5;
    L19:
        YYRelativeLayout r7 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.partyPermissionLayout");
        if (r7.getVisibility() == 8) goto L25;
        r7.setVisibility(8);
        return;
    L25:
        return;
    L5:
        if (r6 != 1) goto L7;
        YYRelativeLayout r8 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.partyPermissionLayout");
        if (r8.getVisibility() == 0) goto L18;
        r8.setVisibility(0);
    L18:
        Kc(false);
        return;
    L7:
        if (r6 != 5) goto L9;
        YYRelativeLayout r9 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.partyPermissionLayout");
        if (r9.getVisibility() == 0) goto L14;
        r9.setVisibility(0);
    L14:
        Kc(true);
        return;
    L9:
        if (r6 == 100) goto L19;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
