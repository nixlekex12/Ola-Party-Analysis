package com.handmark.pulltorefresh.library.extras;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import com.handmark.pulltorefresh.library.PullToRefreshWebView;
import com.yy.base.memoryrecycle.views.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshWebView2 extends PullToRefreshWebView {
    private final AtomicBoolean K;
    private final AtomicBoolean L;
    private a M;

    final class a {
        final /* synthetic */ PullToRefreshWebView2 a;

        a(PullToRefreshWebView2 r1) {
            this.a = r1;
        }
    }

    public PullToRefreshWebView2(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.K = new AtomicBoolean(false);
        this.L = new AtomicBoolean(false);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return y0(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean O() {
        getRefreshableView().loadUrl("javascript:isReadyForPullUp();");
        return this.L.get();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean P() {
        getRefreshableView().loadUrl("javascript:isReadyForPullDown();");
        return this.K.get();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView, com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshWebView
    protected WebView y0(Context r2, AttributeSet r3) {
        WebView r4 = super.y0(r2, r3);
        a r5 = new a(this);
        this.M = r5;
        r4.addJavascriptInterface(r5, "ptr");
        return r4;
    }
}
