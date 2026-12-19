package com.joyy.hagorpc.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final class RPCCore$mReconnectTask$2 extends Lambda implements Function0<p0> {
    public static final RPCCore$mReconnectTask$2 INSTANCE = null;

    static {
        INSTANCE = new RPCCore$mReconnectTask$2();
    }

    RPCCore$mReconnectTask$2() {
        super(0);
    }

    public static /* synthetic */ void a() {
        invoke$lambda$0();
    }

    private static final void invoke$lambda$0() {
        RPCCore r0 = RPCCore.a;
        String r1 = (String) RPCCore.q().b();
        if (r1 != null) goto L5;
        r1 = "unknown";
    L5:
        RPCCore.z(r0, r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final p0 invoke() {
        return new p0("reconnect", new x());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ p0 invoke() {
        return invoke();
    }
}
