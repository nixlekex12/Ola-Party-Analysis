package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public x0() {
    }

    public static /* synthetic */ void s() {
        u();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        r6.C("视图调试");
        r6.s(R.drawable.ic_radio_image_debug_btn);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    private static final void u() {
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.VIDEO_VIEW_DEBUG;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (com.yy.base.utils.g.e() == false) goto L6;
        r3.onSuccess(t());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        Object r5 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.cbase.d.K);
        if ((r5 instanceof View) == false) goto L5;
        View r6 = (View) r5;
    L6:
        if (r6 == null) goto L9;
        com.yy.appbase.ui.dialog.k0 r0 = new com.yy.appbase.ui.dialog.k0(com.yy.hiyo.channel.utils.f.a.a(r6, "--"), true, new w0());
        j().getDialogLinkManager().x(r0);
        return;
    L9:
        return;
    L5:
        r6 = null;
        goto L6
    }
}
