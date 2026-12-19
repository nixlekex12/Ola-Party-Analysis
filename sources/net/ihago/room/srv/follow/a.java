package net.ihago.room.srv.follow;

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
    public final j0<AddBlackReq, AddBlackRes> a(@NotNull AddBlackReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "FRelation", "AddBlack", r9, AddBlackRes.class, 21000);
    }

    @NotNull
    public final j0<BatchGetBlackListReq, BatchGetBlackListRes> b(@NotNull BatchGetBlackListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "FRelation", "BatchGetBlackList", r9, BatchGetBlackListRes.class, 21000);
    }

    @NotNull
    public final j0<InviteReq, InviteRes> c(@NotNull InviteReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "FRelation", "Invite", r9, InviteRes.class, 21000);
    }

    @NotNull
    public final j0<RemoveBlackReq, RemoveBlackRes> d(@NotNull RemoveBlackReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "FRelation", "RemoveBlack", r9, RemoveBlackRes.class, 21000);
    }
}
