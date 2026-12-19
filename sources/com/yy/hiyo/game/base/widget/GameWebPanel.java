package com.yy.hiyo.game.base.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationSet;
import com.live.party.R;
import com.yy.appbase.service.web.d;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;

/* JADX INFO: loaded from: classes8.dex */
public class GameWebPanel extends l {
    WebViewPage mWebViewPage;

    public GameWebPanel(Context r2) {
        super(r2);
        setCanHideOutside(true);
        setCanKeyback(true);
        createView(r2);
        setHideAnim(new AnimationSet(false));
    }

    private void createView(Context r3) {
        View r4 = LayoutInflater.from(r3).inflate(R.layout.layout_game_web, this, false);
        this.mWebViewPage = (WebViewPage) r4.findViewById(R.id.view_page);
        setContent(r4);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    public void destroy() {
        WebViewPage r0 = this.mWebViewPage;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mWebViewPage = null;
        return;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void loadUrl(String r2, d r3) {
        WebViewPage r0 = this.mWebViewPage;
        if (r0 == null) goto L6;
        r0.setWebPageCallback(r3);
        this.mWebViewPage.lc(null, r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        destroy();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void setWebViewBackgroundColor(int r2) {
        WebViewPage r0 = this.mWebViewPage;
        if (r0 == null) goto L6;
        r0.setBackground(r2);
        return;
    }
}
