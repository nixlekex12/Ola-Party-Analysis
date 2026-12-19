package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.u;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshWebView extends PullToRefreshBase<WebView> {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final PullToRefreshBase.k<WebView> f843J = null;
    private final WebChromeClient I;

    class a implements PullToRefreshBase.k<WebView> {
        a() {
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.k
        public void onRefresh(PullToRefreshBase<WebView> r1) {
            ((WebView) r1.getRefreshableView()).reload();
        }
    }

    class b extends WebChromeClient {
        final /* synthetic */ PullToRefreshWebView a;

        b(PullToRefreshWebView r1) {
            this.a = r1;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView r1, int r2) {
            if (r2 != 100) goto L6;
            this.a.b0();
            return;
        }
    }

    @TargetApi(9)
    final class c extends WebView {
        final /* synthetic */ PullToRefreshWebView a;

        c(PullToRefreshWebView r1, Context r2, AttributeSet r3) {
            this.a = r1;
            super(r2, r3);
        }

        private int a() {
            return (int) Math.max(0.0d, Math.floor(((WebView) this.a.c).getContentHeight() * ((WebView) this.a.c).getScale()) - ((double) ((getHeight() - getPaddingBottom()) - getPaddingTop())));
        }

        @Override // android.webkit.WebView
        public void loadUrl(String r2) {
            if (g.f == false) goto L12;
            if (r2 == null) goto L12;
            if (r2.startsWith("https://payouts.payoneer.com/") == true) goto L11;
            if (r2.startsWith("http://payouts.payoneer.com/") == false) goto L12;
        L11:
            throw new RuntimeException("提现的网站与PullRefreshWebView冲突，不能使用下拉刷新；");
        L12:
            super.loadUrl(r2);
        }

        @Override // android.view.View
        protected boolean overScrollBy(int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, boolean r20) {
            boolean r0 = super.overScrollBy(r12, r13, r14, r15, r16, r17, r18, r19, r20);
            com.handmark.pulltorefresh.library.c.b(this.a, r12, r14, r13, r15, a(), 2, 1.5f, r20);
            return r0;
        }
    }

    static {
        f843J = new a();
    }

    public PullToRefreshWebView(Context r1, AttributeSet r2) {
        super(r1, r2);
        b r3 = new b(this);
        this.I = r3;
        setOnRefreshListener(f843J);
        ((WebView) this.c).setWebChromeClient(r3);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return y0(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean O() {
        if (((WebView) this.c).getScrollY() < (((float) Math.floor(((WebView) this.c).getContentHeight() * ((WebView) this.c).getScale())) - ((WebView) this.c).getHeight())) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean P() {
        if (((WebView) this.c).getScrollY() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void V(Bundle r2) {
        super.V(r2);
        ((WebView) this.c).restoreState(r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void X(Bundle r2) {
        super.X(r2);
        ((WebView) this.c).saveState(r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    protected WebView y0(Context r2, AttributeSet r3) {
        c r0 = new c(this, r2.getApplicationContext(), r3);
        r0.setId(R.id.webview);
        if (u.s() == false) goto L5;
        r0.setLayerType(1, null);
    L5:
        return r0;
    }
}
