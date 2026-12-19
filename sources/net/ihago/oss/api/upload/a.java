package net.ihago.oss.api.upload;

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
    public final j0<UploadTokenReq, UploadTokenRsp> a(@NotNull UploadTokenReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.oss.api.upload", "Upload", "UploadToken", r9, UploadTokenRsp.class, 21000);
    }

    @NotNull
    public final j0<UploadTokenForAppReq, UploadTokenForAppRsp> b(@NotNull UploadTokenForAppReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.oss.api.upload", "Upload", "UploadTokenForApp", r9, UploadTokenForAppRsp.class, 21000);
    }
}
