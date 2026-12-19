package net.ihago.rec.srv.usertag;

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
    public final j0<GetAllTagListReq, GetAllTagListRes> a(@NotNull GetAllTagListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.usertag", "UserTag", "GetAllTagList", r9, GetAllTagListRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserTagsReq, GetUserTagsRes> b(@NotNull GetUserTagsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.usertag", "UserTag", "GetUserTags", r9, GetUserTagsRes.class, 21000);
    }
}
