package net.ihago.room.srv.celebration;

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
    public final j0<BuyCustomizedBackgroundPackageReq, BuyCustomizedBackgroundPackageRes> a(@NotNull BuyCustomizedBackgroundPackageReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "BuyCustomizedBackgroundPackage", r9, BuyCustomizedBackgroundPackageRes.class, 21000);
    }

    @NotNull
    public final j0<DeleteRoomBackgroundListReq, DeleteRoomBackgroundListRes> b(@NotNull DeleteRoomBackgroundListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "DeleteRoomBackgroundList", r9, DeleteRoomBackgroundListRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomBackgroundListReq, GetRoomBackgroundListRes> c(@NotNull GetRoomBackgroundListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "GetRoomBackgroundList", r9, GetRoomBackgroundListRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomEasyAtmosphereGiftReq, GetRoomEasyAtmosphereGiftRes> d(@NotNull GetRoomEasyAtmosphereGiftReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "GetRoomEasyAtmosphereGift", r9, GetRoomEasyAtmosphereGiftRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomPrivilegeConfReq, GetRoomPrivilegeConfRes> e(@NotNull GetRoomPrivilegeConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "GetRoomPrivilegeConf", r9, GetRoomPrivilegeConfRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserEasySwitchFaceGiftAndStatusReq, GetUserEasySwitchFaceGiftAndStatusRes> f(@NotNull GetUserEasySwitchFaceGiftAndStatusReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "GetUserEasySwitchFaceGiftAndStatus", r9, GetUserEasySwitchFaceGiftAndStatusRes.class, 21000);
    }

    @NotNull
    public final j0<SetRoomConfReq, SetRoomConfRes> g(@NotNull SetRoomConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "SetRoomConf", r9, SetRoomConfRes.class, 21000);
    }

    @NotNull
    public final j0<UploadCustomizedBackgroundReq, UploadCustomizedBackgroundRes> h(@NotNull UploadCustomizedBackgroundReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.celebration", "Celebration", "UploadCustomizedBackground", r9, UploadCustomizedBackgroundRes.class, 21000);
    }
}
