package com.yy.hiyo.wallet.floatplay.web;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.framework.core.ui.l;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends l {

    @Nullable
    private WebViewPage a;

    public a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        setCanHideOutside(true);
        setCanKeyback(true);
        showBlackMask(false);
        WebViewPage r0 = new WebViewPage(r3);
        this.a = r0;
        setContent(r0, new RelativeLayout.LayoutParams(-1, -1));
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public final void U(@NotNull WebEnvSettings r3, @Nullable com.yy.appbase.service.web.d r4) {
        Intrinsics.checkNotNullParameter(r3, "webSettings");
        WebViewPage r0 = this.a;
        if (r0 == null) goto L5;
        r0.setWebPageCallback(r4);
    L5:
        WebViewPage r5 = this.a;
        if (r5 == null) goto L8;
        r5.lc(null, r3.url);
    L8:
        WebViewPage r6 = this.a;
        if (r6 == null) goto L11;
        r6.setBackground(r3.webViewBackgroundColor);
    L11:
        k.Y(this);
    }

    public final void destroy() {
        WebViewPage r0 = this.a;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.a = null;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        destroy();
    }
}
