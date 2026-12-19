package net.ihago.ymicro.srv.cpadvanced;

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
    public final j0<BatchGetCurrentFriendSignReq, BatchGetCurrentFriendSignRes> a(@NotNull BatchGetCurrentFriendSignReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "BatchGetCurrentFriendSign", r9, BatchGetCurrentFriendSignRes.class, 21000);
    }

    @NotNull
    public final j0<GetCurrentFriendSignReq, GetCurrentFriendSignRes> b(@NotNull GetCurrentFriendSignReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "GetCurrentFriendSign", r9, GetCurrentFriendSignRes.class, 21000);
    }

    @NotNull
    public final j0<SelectAFriendSignReq, SelectAFriendSignRes> c(@NotNull SelectAFriendSignReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "SelectAFriendSign", r9, SelectAFriendSignRes.class, 21000);
    }
}
