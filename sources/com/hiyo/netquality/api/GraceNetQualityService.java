package com.hiyo.netquality.api;

import com.hiyo.netquality.monitor.NetQualityServiceInner;
import kotlin.Metadata;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GraceNetQualityService {

    @NotNull
    public static final GraceNetQualityService a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new GraceNetQualityService();
        b = k.b(GraceNetQualityService$innerService$2.INSTANCE);
    }

    private GraceNetQualityService() {
    }

    private final NetQualityServiceInner a() {
        return (NetQualityServiceInner) b.getValue();
    }

    @NotNull
    public final a b() {
        return a();
    }
}
