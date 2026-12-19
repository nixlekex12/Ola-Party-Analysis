package net.ihago.ymicro.srv.uaasadmin;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<CheckAccountReq, CheckAccountResp> a(@NotNull CheckAccountReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "CheckAccount", r9, CheckAccountResp.class, 21000);
    }

    @NotNull
    public final j0<CreateAccountClaimReq, CreateAccountClaimResp> b(@NotNull CreateAccountClaimReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "CreateAccountClaim", r9, CreateAccountClaimResp.class, 21000);
    }

    @NotNull
    public final j0<QueryAccountClaimReq, QueryAccountClaimResp> c(@NotNull QueryAccountClaimReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "QueryAccountClaim", r9, QueryAccountClaimResp.class, 21000);
    }

    @NotNull
    public final j0<SendCodeReq, SendCodeResp> d(@NotNull SendCodeReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "SendCode", r9, SendCodeResp.class, 21000);
    }
}
