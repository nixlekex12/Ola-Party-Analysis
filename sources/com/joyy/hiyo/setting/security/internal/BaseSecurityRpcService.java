package com.joyy.hiyo.setting.security.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.http.BaseRes;
import com.yy.hiyo.http.HttpRpcService;
import com.yy.hiyo.http.Method;
import com.yy.hiyo.http.d;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public class BaseSecurityRpcService extends HttpRpcService {
    public BaseSecurityRpcService() {
    }

    public static final /* synthetic */ String d(BaseSecurityRpcService r0) {
        return r0.e();
    }

    private final String e() {
        return ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).M().getSecurityToken();
    }

    @Override // com.yy.hiyo.http.HttpRpcService
    @NotNull
    public <REQ, RES extends BaseRes> d<REQ, RES> a(@NotNull Method r9, @NotNull String r10, REQ r11, @NotNull Class<RES> r12, @NotNull Map<String, String> r13, @NotNull Function1<? super Map<String, String>, ? extends Map<String, String>> r14) {
        Intrinsics.checkNotNullParameter(r9, "method");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r12, "resClass");
        Intrinsics.checkNotNullParameter(r13, "header");
        Intrinsics.checkNotNullParameter(r14, "interceptRequest");
        return super.a(r9, r10, r11, r12, r13, new BaseSecurityRpcService$createRpc$1(this));
    }
}
