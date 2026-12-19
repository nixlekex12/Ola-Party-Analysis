package com.squareup.wire;

import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final class MapEntryProtoAdapter<K, V> extends ProtoAdapter<Map.Entry<? extends K, ? extends V>> {

    @NotNull
    private final ProtoAdapter<K> keyAdapter;

    @NotNull
    private final ProtoAdapter<V> valueAdapter;

    public MapEntryProtoAdapter(@NotNull ProtoAdapter<K> r3, @NotNull ProtoAdapter<V> r4) {
        Intrinsics.g(r3, "keyAdapter");
        Intrinsics.g(r4, "valueAdapter");
        super(FieldEncoding.LENGTH_DELIMITED, z.b(Map.Entry.class));
        this.keyAdapter = r3;
        this.valueAdapter = r4;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object decode(ProtoReader r1) {
        return decode(r1);
    }

    @Override // com.squareup.wire.ProtoAdapter
    @NotNull
    public Map.Entry<K, V> decode(@NotNull ProtoReader r2) {
        Intrinsics.g(r2, "reader");
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Object r2) {
        encode(r1, (Map.Entry) r2);
    }

    public void encode(@NotNull ProtoWriter r4, @NotNull Map.Entry<? extends K, ? extends V> r5) throws IOException {
        Intrinsics.g(r4, "writer");
        Intrinsics.g(r5, "value");
        this.keyAdapter.encodeWithTag(r4, 1, r5.getKey());
        this.valueAdapter.encodeWithTag(r4, 2, r5.getValue());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object r1) {
        return encodedSize((Map.Entry) r1);
    }

    public int encodedSize(@NotNull Map.Entry<? extends K, ? extends V> r4) {
        Intrinsics.g(r4, "value");
        return this.keyAdapter.encodedSizeWithTag(1, r4.getKey()) + this.valueAdapter.encodedSizeWithTag(2, r4.getValue());
    }

    @NotNull
    public final ProtoAdapter<K> getKeyAdapter$wire_runtime() {
        return this.keyAdapter;
    }

    @NotNull
    public final ProtoAdapter<V> getValueAdapter$wire_runtime() {
        return this.valueAdapter;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object redact(Object r1) {
        return redact((Map.Entry) r1);
    }

    @NotNull
    public Map.Entry<K, V> redact(@NotNull Map.Entry<? extends K, ? extends V> r2) {
        Intrinsics.g(r2, "value");
        throw new UnsupportedOperationException();
    }
}
