package com.yy.socialplatform.platform.google.ad;

import android.os.Bundle;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.ResponseInfo;
import com.yy.hiyo.proto.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.adstrategy.GetUserEventInfoReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class GoogleAdHelperKt {
    public static final void a(@Nullable AdValue r4, @NotNull com.yy.socialplatformbase.data.a r5, @Nullable ResponseInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "adEntity");
        com.yy.base.featurelog.d.b("FTAdvGoogle", "fillUpAdInfoFromPayEvent", new Object[0]);
        if (r6 == null) goto L8;
        AdapterResponseInfo r1 = r6.getLoadedAdapterResponseInfo();
        if (r1 == null) goto L7;
        r5.i = r1.getAdSourceName();
    L7:
        r5.j = r6.getResponseExtras().getString("mediation_group_name");
    L8:
        if (r4 == null) goto L10;
        r5.k = r4.getPrecisionType();
        r5.l = r4.getValueMicros();
    L10:
        r5.n(true);
        r5.l(false);
    }

    public static final void b(@NotNull final Function1<? super Bundle, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (com.yy.appbase.unifyconfig.config.g.c.e() == true) goto L6;
        r3.invoke(null);
        return;
    L6:
        p0.a r0 = p0.a;
        Object r1 = net.ihago.ymicro.srv.adstrategy.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        GetUserEventInfoReq r2 = new GetUserEventInfoReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().build()");
        ((net.ihago.ymicro.srv.adstrategy.a) ((com.yy.hiyo.proto.l) r1)).b(r2).a().a(new GoogleAdHelperKt$getGoogleAdCustomBundle$1(r3)).a(new GoogleAdHelperKt$getGoogleAdCustomBundle$2(r3));
    }
}
