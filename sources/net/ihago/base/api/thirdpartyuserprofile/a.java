package net.ihago.base.api.thirdpartyuserprofile;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<BatchGetTPInfoReq, BatchGetTPInfoResp> a(@NotNull BatchGetTPInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.base.api.thirdpartyuserprofile", "Thirdpartyuserprofile", "BatchGetTPInfo", r9, BatchGetTPInfoResp.class, 21000);
    }

    @NotNull
    public final j0<UpdateTPReq, UpdateTPResp> b(@NotNull UpdateTPReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.base.api.thirdpartyuserprofile", "Thirdpartyuserprofile", "UpdateTPInfo", r9, UpdateTPResp.class, 21000);
    }
}
