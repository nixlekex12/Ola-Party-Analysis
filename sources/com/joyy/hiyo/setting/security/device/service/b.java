package com.joyy.hiyo.setting.security.device.service;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hiyo.setting.security.internal.BaseSecurityRpcService;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.hiyo.http.HttpRpcService;
import com.yy.hiyo.http.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends BaseSecurityRpcService {
    private final String a;

    public b() {
        this.a = UriProvider.v0();
    }

    @NotNull
    public final com.yy.hiyo.http.d<f, g> f(@NotNull f r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/settings/trust", r11, g.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<d, e> g() {
        return HttpRpcService.b(this, Method.POST, this.a + "/account/devices", new d(0, 0, 3, null), e.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<h, i> h() {
        return HttpRpcService.b(this, Method.POST, this.a + "/account/devices", new h(0, 0, 3, null), i.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<j, k> i(@NotNull j r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/trustDevice", r11, k.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<o, p> j() {
        return HttpRpcService.b(this, Method.POST, this.a + "/account/security/devices", new o(), p.class, null, null, 48, null);
    }
}
