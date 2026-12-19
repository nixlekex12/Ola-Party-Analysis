package com.hiyo.netquality.keep;

import kotlin.Metadata;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class GraceKeepConnectService {

    @NotNull
    public static final GraceKeepConnectService a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new GraceKeepConnectService();
        b = k.b(GraceKeepConnectService$mService$2.INSTANCE);
    }

    private GraceKeepConnectService() {
    }

    private final KeepConnectAliveServiceInner a() {
        return (KeepConnectAliveServiceInner) b.getValue();
    }

    @NotNull
    public final a b() {
        return a();
    }
}
