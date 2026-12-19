package com.google.firebase.heartbeatinfo;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ OffsetDateTime a(Instant r0, ZoneOffset r1) {
        return r0.atOffset(r1);
    }
}
