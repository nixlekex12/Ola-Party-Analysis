package com.google.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g0<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final b<K, V> metadata;
    private final V value;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r0 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[WireFormat.FieldType.MESSAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static class b<K, V> {
        public final K defaultKey;
        public final V defaultValue;
        public final WireFormat.FieldType keyType;
        public final WireFormat.FieldType valueType;

        public b(WireFormat.FieldType r1, K r2, WireFormat.FieldType r3, V r4) {
            this.keyType = r1;
            this.defaultKey = r2;
            this.valueType = r3;
            this.defaultValue = r4;
        }
    }

    private g0(WireFormat.FieldType r2, K r3, WireFormat.FieldType r4, V r5) {
        this.metadata = new b(r2, r3, r4, r5);
        this.key = r3;
        this.value = r5;
    }

    private g0(b<K, V> r1, K r2, V r3) {
        this.metadata = r1;
        this.key = r2;
        this.value = r3;
    }

    static <K, V> int computeSerializedSize(b<K, V> r2, K r3, V r4) {
        return t.computeElementSize(r2.keyType, 1, r3) + t.computeElementSize(r2.valueType, 2, r4);
    }

    public static <K, V> g0<K, V> newDefaultInstance(WireFormat.FieldType r1, K r2, WireFormat.FieldType r3, V r4) {
        return new g0(r1, r2, r3, r4);
    }

    static <K, V> Map.Entry<K, V> parseEntry(i r5, b<K, V> r6, o r7) throws IOException {
        Object r0 = r6.defaultKey;
        Object r1 = r6.defaultValue;
    L3:
        int r2 = r5.readTag();
        if (r2 == 0) goto L15;
        if (r2 == WireFormat.makeTag(1, r6.keyType.getWireType())) goto L8;
        if (r2 == WireFormat.makeTag(2, r6.valueType.getWireType())) goto L11;
        if (r5.skipField(r2) == true) goto L3;
    L11:
        r1 = parseField(r5, r7, r6.valueType, r1);
        goto L3
    L8:
        r0 = parseField(r5, r7, r6.keyType, r0);
    L15:
        return new AbstractMap.SimpleImmutableEntry(r0, r1);
    }

    static <T> T parseField(i r2, o r3, WireFormat.FieldType r4, T r5) throws IOException {
        int r0 = a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r4.ordinal()];
        if (r0 != 1) goto L5;
        m0.a r6 = ((m0) r5).toBuilder();
        r2.readMessage(r6, r3);
        return (T) r6.buildPartial();
    L5:
        if (r0 == 2) goto L13;
        if (r0 == 3) goto L11;
        return (T) t.readPrimitiveField(r2, r4, true);
    L11:
        throw new RuntimeException("Groups are not allowed in maps.");
    L13:
        return (T) Integer.valueOf(r2.readEnum());
    }

    static <K, V> void writeTo(CodedOutputStream r2, b<K, V> r3, K r4, V r5) throws IOException {
        t.writeElement(r2, r3.keyType, 1, r4);
        t.writeElement(r2, r3.valueType, 2, r5);
    }

    public int computeMessageSize(int r2, K r3, V r4) {
        return CodedOutputStream.computeTagSize(r2) + CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, r3, r4));
    }

    public K getKey() {
        return this.key;
    }

    b<K, V> getMetadata() {
        return this.metadata;
    }

    public V getValue() {
        return this.value;
    }

    public Map.Entry<K, V> parseEntry(ByteString r2, o r3) throws IOException {
        return parseEntry(r2.newCodedInput(), this.metadata, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(MapFieldLite<K, V> r7, i r8, o r9) throws IOException {
        int r0 = r8.pushLimit(r8.readRawVarint32());
        b<K, V> r1 = this.metadata;
        Object r2 = r1.defaultKey;
        Object r3 = r1.defaultValue;
    L3:
        int r4 = r8.readTag();
        if (r4 == 0) goto L14;
        if (r4 == WireFormat.makeTag(1, this.metadata.keyType.getWireType())) goto L8;
        if (r4 == WireFormat.makeTag(2, this.metadata.valueType.getWireType())) goto L11;
        if (r8.skipField(r4) == true) goto L3;
    L11:
        r3 = parseField(r8, r9, this.metadata.valueType, r3);
        goto L3
    L8:
        r2 = parseField(r8, r9, this.metadata.keyType, r2);
    L14:
        r8.checkLastTagWas(0);
        r8.popLimit(r0);
        r7.put(r2, r3);
    }

    public void serializeTo(CodedOutputStream r2, int r3, K r4, V r5) throws IOException {
        r2.writeTag(r3, 2);
        r2.writeUInt32NoTag(computeSerializedSize(this.metadata, r4, r5));
        writeTo(r2, this.metadata, r4, r5);
    }
}
