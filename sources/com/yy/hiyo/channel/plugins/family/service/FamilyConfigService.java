package com.yy.hiyo.channel.plugins.family.service;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.callback.b;
import com.yy.hiyo.channel.plugins.family.base.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetFamilyConfigReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyConfigService implements l {

    @Nullable
    private com.yy.hiyo.channel.plugins.family.base.a a;

    public FamilyConfigService() {
    }

    public static final /* synthetic */ void b(FamilyConfigService r0, com.yy.hiyo.channel.plugins.family.base.a r1) {
        r0.a = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.l
    public void a(@NotNull final b<com.yy.hiyo.channel.plugins.family.base.a> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.plugins.family.base.a r0 = this.a;
        if (r0 == null) goto L5;
        r4.O1(r0, new Object[0]);
        return;
    L5:
        GetFamilyConfigReq r1 = new GetFamilyConfigReq.Builder().build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.mgr.a) ((com.yy.hiyo.proto.l) r3)).g(r1).a().a(new FamilyConfigService$getCommonConfig$1(this)).a(new FamilyConfigService$getCommonConfig$2(r4));
    }
}
