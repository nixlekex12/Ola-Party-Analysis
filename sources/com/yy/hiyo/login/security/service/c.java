package com.yy.hiyo.login.security.service;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.hiyo.http.HttpRpcService;
import com.yy.hiyo.http.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends HttpRpcService {
    public c() {
    }

    private final String d() {
        String r0 = UriProvider.v0();
        Intrinsics.checkNotNullExpressionValue(r0, "getLoginApi()");
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.http.d<d, e> e(@NotNull d r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, d() + "/login/setPassowrd", r11, e.class, null, null, 48, null);
    }
}
