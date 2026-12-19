package com.yy.appbase.widget;

import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.WsConnectUtils;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class NetStatusLayoutHelper {

    @NotNull
    private final YYPlaceHolderView a;

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public NetStatusLayoutHelper(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        this.a = r2;
        this.b = k.b(new NetStatusLayoutHelper$layout$2(this));
        com.yy.base.event.kvo.helper.a r3 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r3;
        r3.d(WsConnectUtils.b);
    }

    public static final /* synthetic */ YYPlaceHolderView a(NetStatusLayoutHelper r0) {
        return r0.a;
    }

    private final NetworkUnavailableLayout b() {
        return (NetworkUnavailableLayout) this.b.getValue();
    }

    public final void c() {
        this.c.a();
    }

    @KvoMethodAnnotation(name = "sIsWsConnect", sourceClass = WsConnectUtils.NetStateKvo.class, thread = 1)
    public final void onNetConnectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (((Boolean) r2.n(Boolean.TRUE)).booleanValue() == true) goto L6;
        this.a.c(b());
        return;
    }
}
