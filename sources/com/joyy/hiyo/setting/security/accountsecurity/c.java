package com.joyy.hiyo.setting.security.accountsecurity;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hiyo.setting.security.internal.BaseSecurityRpcService;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.hiyo.http.HttpRpcService;
import com.yy.hiyo.http.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends BaseSecurityRpcService {
    private final String a;

    public c() {
        this.a = UriProvider.v0();
    }

    @NotNull
    public final com.yy.hiyo.http.d<n, o> f(@NotNull n r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/binds", r11, o.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<j, k> g(@NotNull j r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/mobile/bind", r11, k.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<l, m> h(@NotNull l r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/mobile/bind/sendCode", r11, m.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<q, r> i(@NotNull q r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/mobile/change", r11, r.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<s, t> j(@NotNull s r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/mobile/change/sendCode", r11, t.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<u, v> k(@NotNull u r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/thirdparty/bind", r11, v.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<w, x> l(@NotNull w r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/thirdparty/unbind", r11, x.class, null, null, 48, null);
    }

    @NotNull
    public final com.yy.hiyo.http.d<y, z> m(@NotNull y r11) {
        Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.Direction.REQUEST);
        return HttpRpcService.b(this, Method.POST, this.a + "/account/thirdparty/unbind/sendCode", r11, z.class, null, null, 48, null);
    }
}
