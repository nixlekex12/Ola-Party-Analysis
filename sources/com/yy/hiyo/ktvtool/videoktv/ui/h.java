package com.yy.hiyo.ktvtool.videoktv.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.ktvtool.panel.d0;
import com.yy.hiyo.ktvtool.panel.view.KTVSettingPanelView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public final class h extends l {

    @NotNull
    private final com.yy.hiyo.ktvtool.videoktv.base.a a;

    @NotNull
    private final KTVSettingPanelView b;

    public h(@NotNull Context r3, @NotNull com.yy.hiyo.ktvtool.videoktv.base.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "panelPresenterProvider");
        super(r3);
        this.a = r4;
        KTVSettingPanelView r5 = new KTVSettingPanelView(r3, null);
        r5.setBackgroundResource(R.drawable.shape_black_no_radius);
        this.b = r5;
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, w0.d(175.0f));
        r6.addRule(12);
        setContent(r5, r6);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        this.b.t7();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        d0 r0 = this.a.get();
        if (r0 == null) goto L5;
        boolean r1 = r0.d0();
    L6:
        this.b.Ac(true, true, r1);
        return;
    L5:
        r1 = true;
        goto L6
    }

    public final void setSettingPanelListener(@NotNull KTVSettingPanelView.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.b.setOnSettingPanelListener(r2);
    }
}
