package com.yy.webservice.webwindow;

import android.os.Handler;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class WebPage$mRefreshListener$1 implements OnRefreshListener {
    final /* synthetic */ WebPage this$0;

    WebPage$mRefreshListener$1(WebPage r1) {
        this.this$0 = r1;
    }

    public static /* synthetic */ void a(WebPage r0) {
        onPullDownToRefresh$lambda$0(r0);
    }

    private static final void onPullDownToRefresh$lambda$0(WebPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        WebPage.access$getMWebViewWindow(r1).onRefreshComplete();
    }

    @Override // com.yy.webservice.webwindow.OnRefreshListener
    public void onPullDownToRefresh() {
        if (g.N(com.yy.base.g.b) == true) goto L5;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 1);
        Handler r0 = new Handler();
        final WebPage r1 = this.this$0;
        r0.postDelayed(new d(r1), 500);
        return;
    L5:
        IWebWindowCallBack r2 = WebPage.access$getMWebWindowCallBack$p(this.this$0);
        if (r2 == null) goto L10;
        r2.onPullDownToRefresh();
        return;
    }
}
