package com.squareup.wire;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class MapProtoAdapter<K, V> extends ProtoAdapter<Map<K, ? extends V>> {
    private final MapEntryProtoAdapter<K, V> entryAdapter;

    public MapProtoAdapter(@NotNull ProtoAdapter<K> r3, @NotNull ProtoAdapter<V> r4) {
        Intrinsics.g(r3, "keyAdapter");
        Intrinsics.g(r4, "valueAdapter");
        super(FieldEncoding.LENGTH_DELIMITED, z.b(Map.class));
        this.entryAdapter = new MapEntryProtoAdapter(r3, r4);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object decode(ProtoReader r1) {
        return decode(r1);
    }

    @Override // com.squareup.wire.ProtoAdapter
    @NotNull
    public Map<K, V> decode(@NotNull ProtoReader r8) throws IOException {
        Intrinsics.g(r8, "reader");
        long r0 = r8.beginMessage();
        K r2 = null;
        V r3 = null;
    L3:
        int r4 = r8.nextTag();
        boolean r6 = true;
        if (r4 == (-1)) goto L5;
        if (r4 != 1) goto L22;
        r2 = this.entryAdapter.getKeyAdapter$wire_runtime().decode(r8);
        goto L3
    L22:
        if (r4 != 2) goto L3;
        r3 = this.entryAdapter.getValueAdapter$wire_runtime().decode(r8);
        goto L3
    L5:
        r8.endMessageAndGetUnknownFields(r0);
        if (r2 == null) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L19;
        if (r3 != null) goto L13;
        r6 = false;
    L13:
        if (r6 == false) goto L17;
        return j0.e(o.a(r2, r3));
    L17:
        throw new IllegalStateException("Map entry with null value".toString());
    L19:
        throw new IllegalStateException("Map entry with null key".toString());
    L8:
        r1 = false;
        goto L9
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Object r2) {
        encode(r1, (Map) r2);
    }

    public void encode(@NotNull ProtoWriter r2, @NotNull Map<K, ? extends V> r3) {
        Intrinsics.g(r2, "writer");
        Intrinsics.g(r3, "value");
        throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encodeWithTag(ProtoWriter r1, int r2, Object r3) {
        encodeWithTag(r1, r2, (Map) r3);
    }

    public void encodeWithTag(@NotNull ProtoWriter r3, int r4, @Nullable Map<K, ? extends V> r5) throws IOException {
        Intrinsics.g(r3, "writer");
        if (r5 != null) goto L5;
        return;
    L5:
        Iterator<Map.Entry<K, ? extends V>> r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Map.Entry<K, ? extends V> r0 = r6.next();
        this.entryAdapter.encodeWithTag(r3, r4, r0);
        goto L7
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object r1) {
        return encodedSize((Map) r1);
    }

    public int encodedSize(@NotNull Map<K, ? extends V> r2) {
        Intrinsics.g(r2, "value");
        throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSizeWithTag(int r1, Object r2) {
        return encodedSizeWithTag(r1, (Map) r2);
    }

    public int encodedSizeWithTag(int r4, @Nullable Map<K, ? extends V> r5) {
        int r0 = 0;
        if (r5 != null) goto L5;
        return 0;
    L5:
        Iterator<Map.Entry<K, ? extends V>> r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Map.Entry<K, ? extends V> r1 = r6.next();
        r0 = r0 + this.entryAdapter.encodedSizeWithTag(r4, r1);
        goto L7
    L9:
        return r0;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object redact(Object r1) {
        return redact((Map) r1);
    }

    @NotNull
    public Map<K, V> redact(@NotNull Map<K, ? extends V> r2) {
        Intrinsics.g(r2, "value");
        return j0.h();
    }
}
