package com.yy.hiyo.app.web.filter;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.UrlFilter;
import com.yy.appbase.unifyconfig.config.p6;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FilterSet {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    public FilterSet() {
        this.a = k.b(FilterSet$defaultFilter$2.INSTANCE);
        this.b = k.b(FilterSet$filterMap$2.INSTANCE);
    }

    private final IWebIntentFilter a() {
        return (IWebIntentFilter) this.a.getValue();
    }

    private final Map<String, IWebIntentFilter> b() {
        return (Map) this.b.getValue();
    }

    private final UrlFilter d(String r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEB_INTENT_FILTER);
        if ((r0 instanceof p6) == false) goto L5;
        p6 r1 = (p6) r0;
    L6:
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.a(r4);
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final IWebIntentFilter c(@Nullable String r8) {
        if (r8 != null) goto L6;
        return a();
    L6:
        if (h.U(r8, "?", false, 2, null) == false) goto L8;
        String r0 = r8.substring(h.h0(r8, "?", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).substring(startIndex)");
    L10:
        if (b().containsKey(r0) == true) goto L14;
        WebIntentFilter r1 = new WebIntentFilter(d(r8));
        b().put(r0, r1);
        return r1;
    L14:
        return b().get(r0);
    L8:
        r0 = r8;
        goto L10
    }
}
