package com.hiyo.grace.components.dispatcher;

import com.hiyo.grace.components.DefaultNetworkDispatcher;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class b implements com.hiyo.grace.dispatcher.host.c {

    @NotNull
    private final Object a;

    @NotNull
    private final DefaultNetworkDispatcher.b b;

    public b(@NotNull Object r2, @NotNull DefaultNetworkDispatcher.b r3) {
        Intrinsics.checkNotNullParameter(r2, "dispatcherGroupId");
        Intrinsics.checkNotNullParameter(r3, "configProvider");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.hiyo.grace.dispatcher.host.c
    @Nullable
    public List<List<com.hiyo.grace.dispatcher.bean.a>> a() {
        com.hiyo.grace.components.dispatcher.config.a r0 = this.b.getConfig();
        if (r0 == null) goto L5;
        com.hiyo.grace.components.config.c r1 = r0.b();
    L6:
        Object r2 = this.a;
        if (r2 != DispatchType.WEBSOCKET) goto L12;
        if (r1 == null) goto L10;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r3 = r1.f();
    L27:
        if (r3 != null) goto L31;
        if (r1 != null) goto L33;
        return null;
    L33:
        return r1.a();
    L31:
        return r3;
    L10:
        r3 = null;
        goto L27
    L12:
        if (r2 != DispatchType.VIDEODOWNLOADER) goto L16;
        if (r1 == null) goto L10;
        r3 = r1.e();
        goto L27
    L16:
        if (r2 != DispatchType.IMAGELOADER) goto L20;
        if (r1 == null) goto L10;
        r3 = r1.d();
        goto L27
    L20:
        if (r2 != DispatchType.DOWNLOADER) goto L24;
        if (r1 == null) goto L10;
        r3 = r1.b();
        goto L27
    L24:
        if (r2 != DispatchType.GENERAL) goto L10;
        if (r1 == null) goto L10;
        r3 = r1.c();
        goto L27
    L5:
        r1 = null;
        goto L6
    }
}
