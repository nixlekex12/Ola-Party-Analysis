package net.ihago.room.api.rrec;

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
    public final j0<QuickMatchOne4ClientReq, QuickMatchOne4ClientRes> a(@NotNull QuickMatchOne4ClientReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "Match", "QuickMatchOne4Client", r9, QuickMatchOne4ClientRes.class, 21000);
    }
}
