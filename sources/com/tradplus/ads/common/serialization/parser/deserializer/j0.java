package com.tradplus.ads.common.serialization.parser.deserializer;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 {
    /* JADX WARN: Type inference failed for: r0v1, types: [java.time.ZonedDateTime] */
    public static /* bridge */ /* synthetic */ ZonedDateTime a(LocalDateTime r0, ZoneId r1) {
        return r0.atZone(r1);
    }
}
