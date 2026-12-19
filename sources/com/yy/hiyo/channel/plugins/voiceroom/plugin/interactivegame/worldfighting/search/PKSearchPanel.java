package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.search;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PKSearchPanel extends l {
    public PKSearchPanel(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        setContent(new PKSearchView(r4, new AnonymousClass1(this)), r0);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static final /* synthetic */ void U(PKSearchPanel r0, boolean r1) {
        r0.hide(r1);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        t.n(getContext(), this);
    }
}
