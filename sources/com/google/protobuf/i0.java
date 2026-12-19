package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
class i0 implements h0 {
    i0() {
    }

    private static <K, V> int getSerializedSizeLite(int r3, Object r4, Object r5) {
        MapFieldLite r6 = (MapFieldLite) r4;
        g0 r7 = (g0) r5;
        int r1 = 0;
        if (r6.isEmpty() == false) goto L5;
        return 0;
    L5:
        Iterator<Map.Entry<K, V>> r8 = r6.entrySet().iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        Map.Entry<K, V> r0 = r8.next();
        r1 = r1 + r7.computeMessageSize(r3, r0.getKey(), r0.getValue());
        goto L7
    L9:
        return r1;
    }

    private static <K, V> MapFieldLite<K, V> mergeFromLite(Object r1, Object r2) {
        MapFieldLite<K, V> r3 = (MapFieldLite) r1;
        MapFieldLite<K, V> r4 = (MapFieldLite) r2;
        if (r4.isEmpty() == false) goto L5;
    L8:
        return r3;
    L5:
        if (r3.isMutable() == true) goto L7;
        r3 = r3.mutableCopy();
    L7:
        r3.mergeFrom(r4);
        goto L8
    }

    @Override // com.google.protobuf.h0
    public Map<?, ?> forMapData(Object r1) {
        return (MapFieldLite) r1;
    }

    @Override // com.google.protobuf.h0
    public g0.b<?, ?> forMapMetadata(Object r1) {
        return ((g0) r1).getMetadata();
    }

    @Override // com.google.protobuf.h0
    public Map<?, ?> forMutableMapData(Object r1) {
        return (MapFieldLite) r1;
    }

    @Override // com.google.protobuf.h0
    public int getSerializedSize(int r1, Object r2, Object r3) {
        return getSerializedSizeLite(r1, r2, r3);
    }

    @Override // com.google.protobuf.h0
    public boolean isImmutable(Object r1) {
        return !((MapFieldLite) r1).isMutable();
    }

    @Override // com.google.protobuf.h0
    public Object mergeFrom(Object r1, Object r2) {
        return mergeFromLite(r1, r2);
    }

    @Override // com.google.protobuf.h0
    public Object newMapField(Object r1) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // com.google.protobuf.h0
    public Object toImmutable(Object r2) {
        ((MapFieldLite) r2).makeImmutable();
        return r2;
    }
}
