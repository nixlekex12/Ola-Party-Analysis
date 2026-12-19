package com.hiyo.grace.components.dispatcher;

import com.hago.kmmbase.g;
import com.hiyo.grace.a0;
import com.hiyo.grace.components.DefaultNetworkDispatcher;
import com.hiyo.grace.dispatcher.backup.HostBackupService;
import com.hiyo.grace.dispatcher.host.d;
import com.hiyo.grace.dispatcher.host.e;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class HagoHostDispatcherFactory implements e {

    @NotNull
    private final a0 a;

    @NotNull
    private final DefaultNetworkDispatcher.b b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    public HagoHostDispatcherFactory(@NotNull a0 r2, @NotNull DefaultNetworkDispatcher.b r3) {
        Intrinsics.checkNotNullParameter(r2, "graceContext");
        Intrinsics.checkNotNullParameter(r3, "configProvider");
        this.a = r2;
        this.b = r3;
        this.c = k.b(new HagoHostDispatcherFactory$backupService$2(this));
        this.d = k.b(new HagoHostDispatcherFactory$websocketBackupService$2(this));
        this.e = k.b(new HagoHostDispatcherFactory$websocketContext$2(this));
        g r4 = r2.logger();
        if (r4 == null) goto L6;
        r4.i("HostDispatcherFactory", "new instance");
        return;
    }

    public static final /* synthetic */ DefaultNetworkDispatcher.b b(HagoHostDispatcherFactory r0) {
        return r0.b;
    }

    public static final /* synthetic */ a0 c(HagoHostDispatcherFactory r0) {
        return r0.a;
    }

    private final HostBackupService d() {
        return (HostBackupService) this.c.getValue();
    }

    private final HostBackupService e() {
        return (HostBackupService) this.d.getValue();
    }

    private final HagoHostDispatcherFactory$websocketContext$2.a f() {
        return (HagoHostDispatcherFactory$websocketContext$2.a) this.e.getValue();
    }

    @Override // com.hiyo.grace.dispatcher.host.e
    @NotNull
    public d a(@NotNull Object r8) {
        Intrinsics.checkNotNullParameter(r8, "dispatcherGroupId");
        if ((r8 instanceof DispatchType) == true) goto L5;
    L9:
        d r0 = new c(r8, new b(r8, this.b), this.a, d());
    L7:
        r0.a();
        return r0;
    L5:
        if (r8 != DispatchType.WEBSOCKET) goto L9;
        r0 = new com.hiyo.grace.components.websocket.c(r8, f(), new b(r8, this.b), this.a, e());
        goto L7
    }
}
