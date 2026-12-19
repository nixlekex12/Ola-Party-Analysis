package com.yy.appbase.http.netquality;

import com.hiyo.netquality.detect.NetworkType;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultNetworkTypeHandler implements com.yy.base.okhttp.quality.a {

    @NotNull
    private final AtomicBoolean isInOffline;

    public DefaultNetworkTypeHandler() {
        this.isInOffline = new AtomicBoolean(false);
    }

    @Override // com.yy.base.okhttp.quality.a
    public void onNetTypeChange(@NotNull NetworkType r2, @Nullable Map<String, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "netType");
        if (r2 == NetworkType.NET_TYPE_OFFLINE) goto L5;
        this.isInOffline.set(false);
    L8:
        z.i().l(y.a(com.yy.appbase.notify.a.x));
        return;
    L5:
        if (this.isInOffline.compareAndSet(false, true) == true) goto L8;
    }
}
