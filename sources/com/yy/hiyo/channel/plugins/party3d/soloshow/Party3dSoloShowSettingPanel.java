package com.yy.hiyo.channel.plugins.party3d.soloshow;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.duowan.hiyo.soloshow.base.SoloSceneType;
import com.duowan.hiyo.soloshow.base.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.party3d.databinding.r;
import com.yy.weight.SwitchButton;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dSoloShowSettingPanel extends l {

    @Nullable
    private DefaultWindow a;

    @Nullable
    private c<com.yy.hiyo.channel.cbase.c> b;

    @NotNull
    private final r c;
    private boolean d;

    public Party3dSoloShowSettingPanel(@Nullable Context r5) {
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        r r7 = r.c(r2, this, false);     // Catch: Exception -> L5
    L7:
        this.c = r7;
        this.d = true;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        setContent(r7.b(), r0);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        X();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = r.c(r8, this, false);
        goto L7
    }

    public static /* synthetic */ void U(Party3dSoloShowSettingPanel r0, SwitchButton r1, boolean r2, boolean r3) {
        Y(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void V(Party3dSoloShowSettingPanel r0, boolean r1) {
        r0.W(r1);
    }

    private final void W(boolean r4) {
        ((e) ServiceManagerProxy.getService(e.class)).vd(SoloSceneType.PARTY_3D, !this.d);
        b0(r4);
    }

    private final void X() {
        b0(false);
        k.k(this.c.f, 0, new Party3dSoloShowSettingPanel$initSwitch$1(this), 1, null);
        this.c.d.setOnCheckedChangeListener(new a(this));
    }

    private static final void Y(Party3dSoloShowSettingPanel r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L6;
        r0.W(r3);
        return;
    }

    private final void b0(boolean r3) {
        boolean r0 = ((e) ServiceManagerProxy.getService(e.class)).QL(SoloSceneType.PARTY_3D);
        this.d = r0;
        if (r3 == true) goto L6;
        this.c.d.setChecked(!r0);
        return;
    }

    public final void Z(@NotNull DefaultWindow r2, @NotNull c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r2;
        this.b = r3;
        r2.getPanelLayer().xc(this, true);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = null;
    }
}
