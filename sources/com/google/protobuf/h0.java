package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
interface h0 {
    Map<?, ?> forMapData(Object r1);

    g0.b<?, ?> forMapMetadata(Object r1);

    Map<?, ?> forMutableMapData(Object r1);

    int getSerializedSize(int r1, Object r2, Object r3);

    boolean isImmutable(Object r1);

    @CanIgnoreReturnValue
    Object mergeFrom(Object r1, Object r2);

    Object newMapField(Object r1);

    Object toImmutable(Object r1);
}
