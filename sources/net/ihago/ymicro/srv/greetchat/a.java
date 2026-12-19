package net.ihago.ymicro.srv.greetchat;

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
    public final j0<GetUserGreetChatCondReq, GetUserGreetChatCondRes> a(@NotNull GetUserGreetChatCondReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.greetchat", "Greetchat", "GetUserGreetChatCond", r9, GetUserGreetChatCondRes.class, 21000);
    }

    @NotNull
    public final j0<ReportSceneEntryStageOneReq, ReportSceneEntryStageOneRes> b(@NotNull ReportSceneEntryStageOneReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.greetchat", "Greetchat", "ReportSceneEntryStageOne", r9, ReportSceneEntryStageOneRes.class, 21000);
    }

    @NotNull
    public final j0<ReportSceneEntryStageTwoReq, ReportSceneEntryStageTwoRes> c(@NotNull ReportSceneEntryStageTwoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.greetchat", "Greetchat", "ReportSceneEntryStageTwo", r9, ReportSceneEntryStageTwoRes.class, 21000);
    }
}
