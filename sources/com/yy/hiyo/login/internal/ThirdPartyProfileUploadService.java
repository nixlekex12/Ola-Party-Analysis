package com.yy.hiyo.login.internal;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.login.security.setting.h;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoReq;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoResp;
import net.ihago.base.api.thirdpartyuserprofile.UpdateTPReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ThirdPartyProfileUploadService implements h {
    public ThirdPartyProfileUploadService() {
    }

    @Override // com.yy.hiyo.login.security.setting.h
    public void Y5(long r9, int r11, @NotNull String r12, @NotNull String r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r12, "openId");
        Intrinsics.checkNotNullParameter(r13, "nickName");
        Intrinsics.checkNotNullParameter(r14, "avatarUrl");
        m.l("ThirdPartyProfileUploadService", "updateProfile, uid: " + r9 + ", openSource: " + r11 + ", openId: " + r12, new Object[0]);
        p0.a r0 = p0.a;
        Object r1 = net.ihago.base.api.thirdpartyuserprofile.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        ((net.ihago.base.api.thirdpartyuserprofile.a) ((l) r1)).b(new UpdateTPReq(Long.valueOf(r9), r12, Integer.valueOf(r11), r14, r13)).a().a(ThirdPartyProfileUploadService$updateProfileAsync$1.INSTANCE).a(ThirdPartyProfileUploadService$updateProfileAsync$2.INSTANCE);
    }

    @Override // com.yy.hiyo.login.security.setting.h
    @NotNull
    public j0<BatchGetTPInfoReq, BatchGetTPInfoResp> i5(@NotNull BatchGetTPInfoReq r3) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
        u.O();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.base.api.thirdpartyuserprofile.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        return ((net.ihago.base.api.thirdpartyuserprofile.a) ((l) r1)).a(r3);
    }
}
