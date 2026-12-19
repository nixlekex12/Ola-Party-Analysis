package net.ihago.online.srv.online;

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
    public final j0<GetOnlineStatusReq, GetOnlineStatusRes> a(@NotNull GetOnlineStatusReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.online.srv.online", "Online", "GetOnlineStatus", r9, GetOnlineStatusRes.class, 21000);
    }
}
