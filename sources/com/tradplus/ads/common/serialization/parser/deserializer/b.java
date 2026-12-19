package com.tradplus.ads.common.serialization.parser.deserializer;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ LocalDateTime a(Instant r0, ZoneId r1) {
        return LocalDateTime.ofInstant(r0, r1);
    }
}
