package net.ihago.money.api.family;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class d implements l {
    public d() {
    }

    @NotNull
    public final j0<GetEnterRankReq, GetEnterRankRes> a(@NotNull GetEnterRankReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.family", "Family", "GetEnterRank", r9, GetEnterRankRes.class, 21000);
    }

    @NotNull
    public final j0<GetFamilyInfoReq, GetFamilyInfoRes> b(@NotNull GetFamilyInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.family", "Family", "GetFamilyInfo", r9, GetFamilyInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetMembersReq, GetMembersRes> c(@NotNull GetMembersReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.family", "Family", "GetMembers", r9, GetMembersRes.class, 21000);
    }

    @NotNull
    public final j0<GetUpgradeRewardReq, GetUpgradeRewardRes> d(@NotNull GetUpgradeRewardReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.family", "Family", "GetUpgradeReward", r9, GetUpgradeRewardRes.class, 21000);
    }
}
