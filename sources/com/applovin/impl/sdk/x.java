package com.applovin.impl.sdk;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.x3;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class x extends WebViewClient {
    public x() {
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r5, RenderProcessGoneDetail r6) {
        HashMap<String, String> r7 = CollectionUtils.hashMap("top_main_method", "onRenderProcessGone");
        if (x3.i() == true) goto L5;
    L9:
        k.A0.B().a(o.b.s, r7, ((Long) k.A0.a(oj.z3)).longValue());
        t.g("RenderProcessGoneHandlingWebViewClient", "onRenderProcessGone() handled");
        return true;
    L5:
        if (com.applovin.impl.adview.f0.a(r6) == false) goto L7;
        String r0 = CrashHianalyticsData.EVENT_ID_CRASH;
    L8:
        r7.put("source", r0);
        r7.put("details", "renderer_priority_at_exit=" + d2.a(r6));
        goto L9
    L7:
        r0 = "non_crash";
        goto L8
    }
}
