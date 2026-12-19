package com.tradplus.ads.common.serialization.parser.deserializer;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w {
    public static /* bridge */ /* synthetic */ ZonedDateTime a(Instant r0, ZoneId r1) {
        return ZonedDateTime.ofInstant(r0, r1);
    }
}
