package com.yy.hiyo.driftbottle;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.base.logger.m;
import com.yy.hiyo.driftbottlebase.DriftData;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.ymicro.api.hmmatch.ThrowMessageBottleRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DriftBottleService implements com.yy.hiyo.driftbottlebase.a {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    public DriftBottleService() {
        this.a = k.b(DriftBottleService$rpcService$2.INSTANCE);
        this.b = k.b(DriftBottleService$mData$2.INSTANCE);
    }

    private final DriftData b() {
        return (DriftData) this.b.getValue();
    }

    private final net.ihago.ymicro.api.hmmatch.a c() {
        return (net.ihago.ymicro.api.hmmatch.a) this.a.getValue();
    }

    @Override // com.yy.hiyo.driftbottlebase.a
    public void CJ(@NotNull String r4, int r5, @Nullable final Function2<? super Long, ? super String, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        m.l("DriftBottleService", "sendThrowMessageBottle，gender: " + r5, new Object[0]);
        ThrowMessageBottleRequest r7 = new ThrowMessageBottleRequest.Builder().msg(r4).target_gender(Integer.valueOf(r5)).build();
        net.ihago.ymicro.api.hmmatch.a r8 = c();
        Intrinsics.checkNotNullExpressionValue(r7, HiAnalyticsConstant.Direction.REQUEST);
        r8.c(r7).a().a(new DriftBottleService$sendThrowMessageBottle$1(r6)).a(new DriftBottleService$sendThrowMessageBottle$2(r6));
    }

    @Override // com.yy.hiyo.driftbottlebase.a
    public void KG() {
        List<Long> r0 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).e0(110);
        b().getUnreadUidList().d(r0);
    }

    @Override // com.yy.hiyo.driftbottlebase.a
    @NotNull
    public DriftData getData() {
        return b();
    }
}
