package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class q0<T> implements c1<T> {
    private final m0 defaultInstance;
    private final p<?> extensionSchema;
    private final boolean hasExtensions;
    private final i1<?, ?> unknownFieldSchema;

    private q0(i1<?, ?> r1, p<?> r2, m0 r3) {
        this.unknownFieldSchema = r1;
        this.hasExtensions = r2.hasExtensions(r3);
        this.extensionSchema = r2;
        this.defaultInstance = r3;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(i1<UT, UB> r1, T r2) {
        return r1.getSerializedSizeAsMessageSet(r1.getFromMessage(r2));
    }

    private <UT, UB, ET extends t.c<ET>> void mergeFromHelper(i1<UT, UB> r10, p<ET> r11, T r12, b1 r13, o r14) throws IOException {
        UB r7 = r10.getBuilderFromMessage(r12);
        t<ET> r8 = r11.getMutableExtensions(r12);
    L17:
    L14:
        th = move-exception;
        r10.setBuilderToMessage(r12, r7);
        throw th;
    L5:
        if (r13.getFieldNumber() == Integer.MAX_VALUE) goto L6;
        if (parseMessageSetItemOrUnknownField(r13, r14, r11, r8, r10, r7) == true) goto L17;
        r10.setBuilderToMessage(r12, r7);
        return;
    L6:
        r10.setBuilderToMessage(r12, r7);
    }

    static <T> q0<T> newSchema(i1<?, ?> r1, p<?> r2, m0 r3) {
        return new q0(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.c<ET>> boolean parseMessageSetItemOrUnknownField(b1 r7, o r8, p<ET> r9, t<ET> r10, i1<UT, UB> r11, UB r12) throws IOException {
        int r0 = r7.getTag();
        if (r0 != WireFormat.MESSAGE_SET_ITEM_TAG) goto L5;
        int r1 = 0;
        Object r2 = null;
        ByteString r3 = null;
    L16:
        if (r7.getFieldNumber() == Integer.MAX_VALUE) goto L29;
        int r4 = r7.getTag();
        if (r4 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) goto L20;
        if (r4 == WireFormat.MESSAGE_SET_MESSAGE_TAG) goto L23;
        if (r7.skipField() == true) goto L16;
    L23:
        if (r2 != null) goto L24;
        r3 = r7.readBytes();
        goto L16
    L24:
        r9.parseLengthPrefixedMessageSetItem(r7, r2, r8, r10);
        goto L16
    L20:
        r1 = r7.readUInt32();
        r2 = r9.findExtensionByNumber(r8, this.defaultInstance, r1);
    L29:
        if (r7.getTag() != WireFormat.MESSAGE_SET_ITEM_END_TAG) goto L36;
        if (r3 == null) goto L34;
        if (r2 == null) goto L33;
        r9.parseMessageSetItem(r3, r2, r8, r10);
        goto L34
    L33:
        r11.addLengthDelimited(r12, r1, r3);
    L34:
        return true;
    L36:
        throw InvalidProtocolBufferException.invalidEndTag();
    L5:
        if (WireFormat.getTagWireType(r0) != 2) goto L13;
        Object r5 = r9.findExtensionByNumber(r8, this.defaultInstance, WireFormat.getTagFieldNumber(r0));
        if (r5 == null) goto L11;
        r9.parseLengthPrefixedMessageSetItem(r7, r5, r8, r10);
        return true;
    L11:
        return r11.mergeOneFieldFrom(r12, r7);
    L13:
        return r7.skipField();
    }

    private <UT, UB> void writeUnknownFieldsHelper(i1<UT, UB> r1, T r2, Writer r3) throws IOException {
        r1.writeAsMessageSetTo(r1.getFromMessage(r2), r3);
    }

    @Override // com.google.protobuf.c1
    public boolean equals(T r3, T r4) {
        if (this.unknownFieldSchema.getFromMessage(r3).equals(this.unknownFieldSchema.getFromMessage(r4)) == true) goto L7;
        return false;
    L7:
        if (this.hasExtensions == true) goto L9;
        return true;
    L9:
        return this.extensionSchema.getExtensions(r3).equals(this.extensionSchema.getExtensions(r4));
    }

    @Override // com.google.protobuf.c1
    public int getSerializedSize(T r3) {
        int r0 = getUnknownFieldsSerializedSize(this.unknownFieldSchema, r3) + 0;
        if (this.hasExtensions == true) goto L5;
        return r0;
    L5:
        return r0 + this.extensionSchema.getExtensions(r3).getMessageSetSerializedSize();
    }

    @Override // com.google.protobuf.c1
    public int hashCode(T r3) {
        int r0 = this.unknownFieldSchema.getFromMessage(r3).hashCode();
        if (this.hasExtensions == true) goto L5;
        return r0;
    L5:
        return (r0 * 53) + this.extensionSchema.getExtensions(r3).hashCode();
    }

    @Override // com.google.protobuf.c1
    public final boolean isInitialized(T r2) {
        return this.extensionSchema.getExtensions(r2).isInitialized();
    }

    @Override // com.google.protobuf.c1
    public void makeImmutable(T r2) {
        this.unknownFieldSchema.makeImmutable(r2);
        this.extensionSchema.makeImmutable(r2);
    }

    @Override // com.google.protobuf.c1
    public void mergeFrom(T r7, b1 r8, o r9) throws IOException {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, r7, r8, r9);
    }

    @Override // com.google.protobuf.c1
    public void mergeFrom(T r2, T r3) {
        e1.mergeUnknownFields(this.unknownFieldSchema, r2, r3);
        if (this.hasExtensions == false) goto L6;
        e1.mergeExtensions(this.extensionSchema, r2, r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.c1
    public void mergeFrom(T r11, byte[] r12, int r13, int r14, e.b r15) throws IOException {
        GeneratedMessageLite r0 = (GeneratedMessageLite) r11;
        j1 r1 = r0.unknownFields;
        if (r1 != j1.getDefaultInstance()) goto L5;
        r1 = j1.newInstance();
        r0.unknownFields = r1;
    L5:
        t<GeneratedMessageLite.f> r16 = ((GeneratedMessageLite.d) r11).ensureExtensionsAreMutable();
        GeneratedMessageLite.g r2 = null;
    L6:
        if (r13 >= r14) goto L37;
        int r4 = e.decodeVarint32(r12, r13, r15);
        int r17 = r15.int1;
        if (r17 != WireFormat.MESSAGE_SET_ITEM_TAG) goto L10;
        int r18 = 0;
        ByteString r3 = null;
    L18:
        if (r4 >= r14) goto L34;
        r4 = e.decodeVarint32(r12, r4, r15);
        int r6 = r15.int1;
        int r7 = WireFormat.getTagFieldNumber(r6);
        int r8 = WireFormat.getTagWireType(r6);
        if (r7 != 2) goto L22;
        if (r8 != 0) goto L31;
        r4 = e.decodeVarint32(r12, r4, r15);
        r18 = r15.int1;
        r2 = (GeneratedMessageLite.g) this.extensionSchema.findExtensionByNumber(r15.extensionRegistry, this.defaultInstance, r18);
    L31:
        if (r6 == WireFormat.MESSAGE_SET_ITEM_END_TAG) goto L34;
        r4 = e.skipField(r6, r12, r4, r14, r15);
        goto L18
    L22:
        if (r7 != 3) goto L31;
        if (r2 != null) goto L25;
        if (r8 != 2) goto L31;
        r4 = e.decodeBytes(r12, r4, r15);
        r3 = (ByteString) r15.object1;
        goto L18
    L25:
        r4 = e.decodeMessageField(x0.getInstance().schemaFor(r2.getMessageDefaultInstance().getClass()), r12, r4, r14, r15);
        r16.setField(r2.descriptor, r15.object1);
    L34:
        if (r3 == null) goto L36;
        r1.storeField(WireFormat.makeTag(r18, 2), r3);
    L36:
        r13 = r4;
        goto L6
    L10:
        if (WireFormat.getTagWireType(r17) == 2) goto L11;
        r13 = e.skipField(r17, r12, r4, r14, r15);
        goto L6
    L11:
        GeneratedMessageLite.g r9 = (GeneratedMessageLite.g) this.extensionSchema.findExtensionByNumber(r15.extensionRegistry, this.defaultInstance, WireFormat.getTagFieldNumber(r17));
        if (r9 == null) goto L14;
        r13 = e.decodeMessageField(x0.getInstance().schemaFor(r9.getMessageDefaultInstance().getClass()), r12, r4, r14, r15);
        r16.setField(r9.descriptor, r15.object1);
    L15:
        r2 = r9;
        goto L6
    L14:
        r13 = e.decodeUnknownField(r17, r12, r4, r14, r1, r15);
        goto L15
    L37:
        if (r13 != r14) goto L40;
        return;
    L40:
        throw InvalidProtocolBufferException.parseFailure();
    }

    @Override // com.google.protobuf.c1
    public T newInstance() {
        m0 r0 = this.defaultInstance;
        if ((r0 instanceof GeneratedMessageLite) == false) goto L7;
        return (T) ((GeneratedMessageLite) r0).newMutableInstance();
    L7:
        return (T) r0.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.c1
    public void writeTo(T r6, Writer r7) throws IOException {
        Iterator r0 = this.extensionSchema.getExtensions(r6).iterator();
    L4:
        if (r0.hasNext() == false) goto L18;
        Map.Entry r1 = (Map.Entry) r0.next();
        t.c r2 = (t.c) r1.getKey();
        if (r2.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L17;
        if (r2.isRepeated() == true) goto L17;
        if (r2.isPacked() == true) goto L17;
        boolean r3 = r1 instanceof z.b;
        int r4 = r2.getNumber();
        if (r3 == false) goto L14;
        Object r5 = ((z.b) r1).getField().toByteString();
    L15:
        r7.writeMessageSetItem(r4, r5);
        goto L4
    L14:
        r5 = r1.getValue();
    L17:
        throw new IllegalStateException("Found invalid MessageSet item.");
    L18:
        writeUnknownFieldsHelper(this.unknownFieldSchema, r6, r7);
    }
}
