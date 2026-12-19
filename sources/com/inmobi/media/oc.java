package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class oc {

    @NotNull
    public final gd a;
    public final double b;

    @NotNull
    public final List<String> c;

    public oc(@NotNull gd r2, double r3, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r2, "telemetryConfigMetaData");
        Intrinsics.checkNotNullParameter(r5, "samplingEvents");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        Intrinsics.checkNotNullExpressionValue(oc.class.getSimpleName(), "SDKTelemetryValidator::class.java.simpleName");
    }
}
