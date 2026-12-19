package net.ihago.money.api.diyshirt;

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
    public final j0<GetMaterialReq, GetMaterialRes> a(@NotNull GetMaterialReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.diyshirt", "Diyshirt", "GetMaterial", r9, GetMaterialRes.class, 21000);
    }

    @NotNull
    public final j0<UploadReq, UploadRes> b(@NotNull UploadReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.diyshirt", "Diyshirt", "Upload", r9, UploadRes.class, 21000);
    }

    @NotNull
    public final j0<UploadConfigReq, UploadConfigRes> c(@NotNull UploadConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.diyshirt", "Diyshirt", "UploadConfig", r9, UploadConfigRes.class, 21000);
    }
}
