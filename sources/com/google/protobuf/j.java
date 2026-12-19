package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class j implements b1 {
    private static final int FIXED32_MULTIPLE_MASK = 3;
    private static final int FIXED64_MULTIPLE_MASK = 7;
    private static final int NEXT_TAG_UNSET = 0;
    private int endGroupTag;
    private final i input;
    private int nextTag;
    private int tag;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r0 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[WireFormat.FieldType.BOOL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L60:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L44:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
        L56:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L24
        L62:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L25
        L46:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L26
        L50:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L27
        L70:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 8;     // Catch: NoSuchFieldError -> L28
        L40:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 9;     // Catch: NoSuchFieldError -> L29
        L64:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;     // Catch: NoSuchFieldError -> L30
        L66:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 11;     // Catch: NoSuchFieldError -> L31
        L52:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 12;     // Catch: NoSuchFieldError -> L32
        L58:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L33
        L42:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 14;     // Catch: NoSuchFieldError -> L34
        L48:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 15;     // Catch: NoSuchFieldError -> L35
        L68:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 16;     // Catch: NoSuchFieldError -> L36
        L38:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 17;     // Catch: NoSuchFieldError -> L37
            return;
        }
    }

    private j(i r2) {
        i r3 = (i) x.checkNotNull(r2, "input");
        this.input = r3;
        r3.wrapper = this;
    }

    public static j forCodedInput(i r1) {
        j r0 = r1.wrapper;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new j(r1);
    }

    private <T> void mergeGroupFieldInternal(T r4, c1<T> r5, o r6) throws IOException {
        int r0 = this.endGroupTag;
        this.endGroupTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.tag), 4);
        r5.mergeFrom(r4, this, r6);     // Catch: Throwable -> L9
        if (this.tag != this.endGroupTag) goto L8;
        this.endGroupTag = r0;
        return;
    L8:
        throw InvalidProtocolBufferException.parseFailure();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.endGroupTag = r0;
        throw th;
    }

    private <T> void mergeMessageFieldInternal(T r5, c1<T> r6, o r7) throws IOException {
        int r0 = this.input.readUInt32();
        i r1 = this.input;
        if (r1.recursionDepth >= r1.recursionLimit) goto L7;
        int r2 = r1.pushLimit(r0);
        this.input.recursionDepth++;
        r6.mergeFrom(r5, this, r7);
        this.input.checkLastTagWas(0);
        i r8 = this.input;
        r8.recursionDepth--;
        r8.popLimit(r2);
        return;
    L7:
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    private Object readField(WireFormat.FieldType r2, Class<?> r3, o r4) throws IOException {
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r2.ordinal()]) {
            case 1: goto L39;
            case 2: goto L37;
            case 3: goto L35;
            case 4: goto L33;
            case 5: goto L31;
            case 6: goto L29;
            case 7: goto L27;
            case 8: goto L25;
            case 9: goto L23;
            case 10: goto L21;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalArgumentException("unsupported field type.");
    L7:
        return Long.valueOf(readUInt64());
    L9:
        return Integer.valueOf(readUInt32());
    L11:
        return readStringRequireUtf8();
    L13:
        return Long.valueOf(readSInt64());
    L15:
        return Integer.valueOf(readSInt32());
    L17:
        return Long.valueOf(readSFixed64());
    L19:
        return Integer.valueOf(readSFixed32());
    L21:
        return readMessage(r3, r4);
    L23:
        return Long.valueOf(readInt64());
    L25:
        return Integer.valueOf(readInt32());
    L27:
        return Float.valueOf(readFloat());
    L29:
        return Long.valueOf(readFixed64());
    L31:
        return Integer.valueOf(readFixed32());
    L33:
        return Integer.valueOf(readEnum());
    L35:
        return Double.valueOf(readDouble());
    L37:
        return readBytes();
    L39:
        return Boolean.valueOf(readBool());
    }

    private <T> T readGroup(c1<T> r2, o r3) throws IOException {
        T r0 = r2.newInstance();
        mergeGroupFieldInternal(r0, r2, r3);
        r2.makeImmutable(r0);
        return r0;
    }

    private <T> T readMessage(c1<T> r2, o r3) throws IOException {
        T r0 = r2.newInstance();
        mergeMessageFieldInternal(r0, r2, r3);
        r2.makeImmutable(r0);
        return r0;
    }

    private void requirePosition(int r2) throws IOException {
        if (this.input.getTotalBytesRead() != r2) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    private void requireWireType(int r2) throws IOException {
        if (WireFormat.getTagWireType(this.tag) != r2) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.invalidWireType();
    }

    private void verifyPackedFixed32Length(int r1) throws IOException {
        if ((r1 & 3) != 0) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.parseFailure();
    }

    private void verifyPackedFixed64Length(int r1) throws IOException {
        if ((r1 & 7) != 0) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.parseFailure();
    }

    @Override // com.google.protobuf.b1
    public int getFieldNumber() throws IOException {
        int r0 = this.nextTag;
        if (r0 == 0) goto L5;
        this.tag = r0;
        this.nextTag = 0;
    L6:
        int r1 = this.tag;
        if (r1 != 0) goto L9;
        return Integer.MAX_VALUE;
    L9:
        if (r1 != this.endGroupTag) goto L12;
        return Integer.MAX_VALUE;
    L12:
        return WireFormat.getTagFieldNumber(r1);
    L5:
        this.tag = this.input.readTag();
        goto L6
    }

    @Override // com.google.protobuf.b1
    public int getTag() {
        return this.tag;
    }

    @Override // com.google.protobuf.b1
    public <T> void mergeGroupField(T r2, c1<T> r3, o r4) throws IOException {
        requireWireType(3);
        mergeGroupFieldInternal(r2, r3, r4);
    }

    @Override // com.google.protobuf.b1
    public <T> void mergeMessageField(T r2, c1<T> r3, o r4) throws IOException {
        requireWireType(2);
        mergeMessageFieldInternal(r2, r3, r4);
    }

    @Override // com.google.protobuf.b1
    public boolean readBool() throws IOException {
        requireWireType(0);
        return this.input.readBool();
    }

    @Override // com.google.protobuf.b1
    public void readBoolList(List<Boolean> r3) throws IOException {
        if ((r3 instanceof f) == false) goto L20;
        f r0 = (f) r3;
        int r4 = WireFormat.getTagWireType(this.tag);
        if (r4 == 0) goto L13;
        if (r4 != 2) goto L12;
        int r5 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r5;
    L8:
        r0.addBoolean(this.input.readBool());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addBoolean(this.input.readBool());
        if (this.input.isAtEnd() == true) goto L15;
        int r6 = this.input.readTag();
        if (r6 == this.tag) goto L13;
        this.nextTag = r6;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r7 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r7;
    L24:
        r3.add(Boolean.valueOf(this.input.readBool()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r3.add(Boolean.valueOf(this.input.readBool()));
        if (this.input.isAtEnd() == true) goto L32;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L30;
        this.nextTag = r8;
        return;
    }

    @Override // com.google.protobuf.b1
    public ByteString readBytes() throws IOException {
        requireWireType(2);
        return this.input.readBytes();
    }

    @Override // com.google.protobuf.b1
    public void readBytesList(List<ByteString> r3) throws IOException {
        if (WireFormat.getTagWireType(this.tag) != 2) goto L12;
    L4:
        r3.add(readBytes());
        if (this.input.isAtEnd() == true) goto L6;
        int r0 = this.input.readTag();
        if (r0 == this.tag) goto L4;
        this.nextTag = r0;
        return;
    L6:
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    }

    @Override // com.google.protobuf.b1
    public double readDouble() throws IOException {
        requireWireType(1);
        return this.input.readDouble();
    }

    @Override // com.google.protobuf.b1
    public void readDoubleList(List<Double> r5) throws IOException {
        if ((r5 instanceof l) == false) goto L20;
        l r0 = (l) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.input.readUInt32();
        verifyPackedFixed64Length(r7);
        int r1 = this.input.getTotalBytesRead() + r7;
    L8:
        r0.addDouble(this.input.readDouble());
        if (this.input.getTotalBytesRead() < r1) goto L8;
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addDouble(this.input.readDouble());
        if (this.input.isAtEnd() == true) goto L15;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L13;
        this.nextTag = r8;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 1) goto L29;
        if (r2 != 2) goto L28;
        int r3 = this.input.readUInt32();
        verifyPackedFixed64Length(r3);
        int r4 = this.input.getTotalBytesRead() + r3;
    L24:
        r5.add(Double.valueOf(this.input.readDouble()));
        if (this.input.getTotalBytesRead() < r4) goto L24;
        return;
    L28:
        throw InvalidProtocolBufferException.invalidWireType();
    L29:
        r5.add(Double.valueOf(this.input.readDouble()));
        if (this.input.isAtEnd() == true) goto L31;
        int r9 = this.input.readTag();
        if (r9 == this.tag) goto L29;
        this.nextTag = r9;
        return;
    }

    @Override // com.google.protobuf.b1
    public int readEnum() throws IOException {
        requireWireType(0);
        return this.input.readEnum();
    }

    @Override // com.google.protobuf.b1
    public void readEnumList(List<Integer> r3) throws IOException {
        if ((r3 instanceof w) == false) goto L20;
        w r0 = (w) r3;
        int r4 = WireFormat.getTagWireType(this.tag);
        if (r4 == 0) goto L13;
        if (r4 != 2) goto L12;
        int r5 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r5;
    L8:
        r0.addInt(this.input.readEnum());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addInt(this.input.readEnum());
        if (this.input.isAtEnd() == true) goto L15;
        int r6 = this.input.readTag();
        if (r6 == this.tag) goto L13;
        this.nextTag = r6;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r7 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r7;
    L24:
        r3.add(Integer.valueOf(this.input.readEnum()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r3.add(Integer.valueOf(this.input.readEnum()));
        if (this.input.isAtEnd() == true) goto L32;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L30;
        this.nextTag = r8;
        return;
    }

    @Override // com.google.protobuf.b1
    public int readFixed32() throws IOException {
        requireWireType(5);
        return this.input.readFixed32();
    }

    @Override // com.google.protobuf.b1
    public void readFixed32List(List<Integer> r5) throws IOException {
        if ((r5 instanceof w) == false) goto L20;
        w r0 = (w) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 2) goto L16;
        if (r6 != 5) goto L15;
    L7:
        r0.addInt(this.input.readFixed32());
        if (this.input.isAtEnd() == true) goto L9;
        int r7 = this.input.readTag();
        if (r7 == this.tag) goto L7;
        this.nextTag = r7;
        return;
    L9:
        return;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    L16:
        int r8 = this.input.readUInt32();
        verifyPackedFixed32Length(r8);
        int r3 = this.input.getTotalBytesRead() + r8;
    L17:
        r0.addInt(this.input.readFixed32());
        if (this.input.getTotalBytesRead() < r3) goto L17;
        return;
    L20:
        int r1 = WireFormat.getTagWireType(this.tag);
        if (r1 == 2) goto L32;
        if (r1 != 5) goto L31;
    L23:
        r5.add(Integer.valueOf(this.input.readFixed32()));
        if (this.input.isAtEnd() == true) goto L25;
        int r2 = this.input.readTag();
        if (r2 == this.tag) goto L23;
        this.nextTag = r2;
        return;
    L25:
        return;
    L31:
        throw InvalidProtocolBufferException.invalidWireType();
    L32:
        int r4 = this.input.readUInt32();
        verifyPackedFixed32Length(r4);
        int r9 = this.input.getTotalBytesRead() + r4;
    L33:
        r5.add(Integer.valueOf(this.input.readFixed32()));
        if (this.input.getTotalBytesRead() < r9) goto L33;
    }

    @Override // com.google.protobuf.b1
    public long readFixed64() throws IOException {
        requireWireType(1);
        return this.input.readFixed64();
    }

    @Override // com.google.protobuf.b1
    public void readFixed64List(List<Long> r5) throws IOException {
        if ((r5 instanceof e0) == false) goto L20;
        e0 r0 = (e0) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.input.readUInt32();
        verifyPackedFixed64Length(r7);
        int r1 = this.input.getTotalBytesRead() + r7;
    L8:
        r0.addLong(this.input.readFixed64());
        if (this.input.getTotalBytesRead() < r1) goto L8;
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addLong(this.input.readFixed64());
        if (this.input.isAtEnd() == true) goto L15;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L13;
        this.nextTag = r8;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 1) goto L29;
        if (r2 != 2) goto L28;
        int r3 = this.input.readUInt32();
        verifyPackedFixed64Length(r3);
        int r4 = this.input.getTotalBytesRead() + r3;
    L24:
        r5.add(Long.valueOf(this.input.readFixed64()));
        if (this.input.getTotalBytesRead() < r4) goto L24;
        return;
    L28:
        throw InvalidProtocolBufferException.invalidWireType();
    L29:
        r5.add(Long.valueOf(this.input.readFixed64()));
        if (this.input.isAtEnd() == true) goto L31;
        int r9 = this.input.readTag();
        if (r9 == this.tag) goto L29;
        this.nextTag = r9;
        return;
    }

    @Override // com.google.protobuf.b1
    public float readFloat() throws IOException {
        requireWireType(5);
        return this.input.readFloat();
    }

    @Override // com.google.protobuf.b1
    public void readFloatList(List<Float> r5) throws IOException {
        if ((r5 instanceof u) == false) goto L20;
        u r0 = (u) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 2) goto L16;
        if (r6 != 5) goto L15;
    L7:
        r0.addFloat(this.input.readFloat());
        if (this.input.isAtEnd() == true) goto L9;
        int r7 = this.input.readTag();
        if (r7 == this.tag) goto L7;
        this.nextTag = r7;
        return;
    L9:
        return;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    L16:
        int r8 = this.input.readUInt32();
        verifyPackedFixed32Length(r8);
        int r3 = this.input.getTotalBytesRead() + r8;
    L17:
        r0.addFloat(this.input.readFloat());
        if (this.input.getTotalBytesRead() < r3) goto L17;
        return;
    L20:
        int r1 = WireFormat.getTagWireType(this.tag);
        if (r1 == 2) goto L32;
        if (r1 != 5) goto L31;
    L23:
        r5.add(Float.valueOf(this.input.readFloat()));
        if (this.input.isAtEnd() == true) goto L25;
        int r2 = this.input.readTag();
        if (r2 == this.tag) goto L23;
        this.nextTag = r2;
        return;
    L25:
        return;
    L31:
        throw InvalidProtocolBufferException.invalidWireType();
    L32:
        int r4 = this.input.readUInt32();
        verifyPackedFixed32Length(r4);
        int r9 = this.input.getTotalBytesRead() + r4;
    L33:
        r5.add(Float.valueOf(this.input.readFloat()));
        if (this.input.getTotalBytesRead() < r9) goto L33;
    }

    @Override // com.google.protobuf.b1
    @Deprecated
    public <T> T readGroup(Class<T> r2, o r3) throws IOException {
        requireWireType(3);
        return (T) readGroup(x0.getInstance().schemaFor(r2), r3);
    }

    @Override // com.google.protobuf.b1
    @Deprecated
    public <T> T readGroupBySchemaWithCheck(c1<T> r2, o r3) throws IOException {
        requireWireType(3);
        return (T) readGroup(r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.b1
    @Deprecated
    public <T> void readGroupList(List<T> r3, c1<T> r4, o r5) throws IOException {
        if (WireFormat.getTagWireType(this.tag) != 3) goto L15;
        int r0 = this.tag;
    L5:
        r3.add(readGroup(r4, r5));
        if (this.input.isAtEnd() == true) goto L20;
        if (this.nextTag != 0) goto L21;
        int r1 = this.input.readTag();
        if (r1 == r0) goto L5;
        this.nextTag = r1;
        return;
    L21:
        return;
    L20:
        return;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    }

    @Override // com.google.protobuf.b1
    @Deprecated
    public <T> void readGroupList(List<T> r2, Class<T> r3, o r4) throws IOException {
        readGroupList(r2, x0.getInstance().schemaFor(r3), r4);
    }

    @Override // com.google.protobuf.b1
    public int readInt32() throws IOException {
        requireWireType(0);
        return this.input.readInt32();
    }

    @Override // com.google.protobuf.b1
    public void readInt32List(List<Integer> r3) throws IOException {
        if ((r3 instanceof w) == false) goto L20;
        w r0 = (w) r3;
        int r4 = WireFormat.getTagWireType(this.tag);
        if (r4 == 0) goto L13;
        if (r4 != 2) goto L12;
        int r5 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r5;
    L8:
        r0.addInt(this.input.readInt32());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addInt(this.input.readInt32());
        if (this.input.isAtEnd() == true) goto L15;
        int r6 = this.input.readTag();
        if (r6 == this.tag) goto L13;
        this.nextTag = r6;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r7 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r7;
    L24:
        r3.add(Integer.valueOf(this.input.readInt32()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r3.add(Integer.valueOf(this.input.readInt32()));
        if (this.input.isAtEnd() == true) goto L32;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L30;
        this.nextTag = r8;
        return;
    }

    @Override // com.google.protobuf.b1
    public long readInt64() throws IOException {
        requireWireType(0);
        return this.input.readInt64();
    }

    @Override // com.google.protobuf.b1
    public void readInt64List(List<Long> r5) throws IOException {
        if ((r5 instanceof e0) == false) goto L20;
        e0 r0 = (e0) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 0) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r7;
    L8:
        r0.addLong(this.input.readInt64());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addLong(this.input.readInt64());
        if (this.input.isAtEnd() == true) goto L15;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L13;
        this.nextTag = r8;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r3 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r3;
    L24:
        r5.add(Long.valueOf(this.input.readInt64()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r5.add(Long.valueOf(this.input.readInt64()));
        if (this.input.isAtEnd() == true) goto L32;
        int r4 = this.input.readTag();
        if (r4 == this.tag) goto L30;
        this.nextTag = r4;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.b1
    public <K, V> void readMap(Map<K, V> r8, g0.b<K, V> r9, o r10) throws IOException {
        requireWireType(2);
        int r1 = this.input.readUInt32();
        int r2 = this.input.pushLimit(r1);
        Object r3 = r9.defaultKey;
        Object r4 = r9.defaultValue;
    L30:
        int r5 = getFieldNumber();     // Catch: Throwable -> L27
        if (r5 == Integer.MAX_VALUE) goto L24;
        if (this.input.isAtEnd() == true) goto L24;
        if (r5 != 1) goto L10;
        r3 = readField(r9.keyType, null, null);     // Catch: InvalidProtocolBufferException.InvalidWireTypeException -> L19 Throwable -> L27
        goto L30
    L10:
        if (r5 == 2) goto L16;
        if (skipField() == true) goto L30;
        throw new InvalidProtocolBufferException("Unable to parse map entry.");     // Catch: InvalidProtocolBufferException.InvalidWireTypeException -> L19 Throwable -> L27
    L20:
        if (skipField() == true) goto L30;
        throw new InvalidProtocolBufferException("Unable to parse map entry.");     // Catch: Throwable -> L27
    L16:
        r4 = readField(r9.valueType, r9.defaultValue.getClass(), r10);     // Catch: InvalidProtocolBufferException.InvalidWireTypeException -> L19 Throwable -> L27
    L24:
        r8.put(r3, r4);     // Catch: Throwable -> L27
        this.input.popLimit(r2);
        return;
    L27:
        th = move-exception;
        this.input.popLimit(r2);
        throw th;
    }

    @Override // com.google.protobuf.b1
    public <T> T readMessage(Class<T> r2, o r3) throws IOException {
        requireWireType(2);
        return (T) readMessage(x0.getInstance().schemaFor(r2), r3);
    }

    @Override // com.google.protobuf.b1
    public <T> T readMessageBySchemaWithCheck(c1<T> r2, o r3) throws IOException {
        requireWireType(2);
        return (T) readMessage(r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.b1
    public <T> void readMessageList(List<T> r3, c1<T> r4, o r5) throws IOException {
        if (WireFormat.getTagWireType(this.tag) != 2) goto L15;
        int r0 = this.tag;
    L5:
        r3.add(readMessage(r4, r5));
        if (this.input.isAtEnd() == true) goto L20;
        if (this.nextTag != 0) goto L21;
        int r1 = this.input.readTag();
        if (r1 == r0) goto L5;
        this.nextTag = r1;
        return;
    L21:
        return;
    L20:
        return;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    }

    @Override // com.google.protobuf.b1
    public <T> void readMessageList(List<T> r2, Class<T> r3, o r4) throws IOException {
        readMessageList(r2, x0.getInstance().schemaFor(r3), r4);
    }

    @Override // com.google.protobuf.b1
    public int readSFixed32() throws IOException {
        requireWireType(5);
        return this.input.readSFixed32();
    }

    @Override // com.google.protobuf.b1
    public void readSFixed32List(List<Integer> r5) throws IOException {
        if ((r5 instanceof w) == false) goto L20;
        w r0 = (w) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 2) goto L16;
        if (r6 != 5) goto L15;
    L7:
        r0.addInt(this.input.readSFixed32());
        if (this.input.isAtEnd() == true) goto L9;
        int r7 = this.input.readTag();
        if (r7 == this.tag) goto L7;
        this.nextTag = r7;
        return;
    L9:
        return;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    L16:
        int r8 = this.input.readUInt32();
        verifyPackedFixed32Length(r8);
        int r3 = this.input.getTotalBytesRead() + r8;
    L17:
        r0.addInt(this.input.readSFixed32());
        if (this.input.getTotalBytesRead() < r3) goto L17;
        return;
    L20:
        int r1 = WireFormat.getTagWireType(this.tag);
        if (r1 == 2) goto L32;
        if (r1 != 5) goto L31;
    L23:
        r5.add(Integer.valueOf(this.input.readSFixed32()));
        if (this.input.isAtEnd() == true) goto L25;
        int r2 = this.input.readTag();
        if (r2 == this.tag) goto L23;
        this.nextTag = r2;
        return;
    L25:
        return;
    L31:
        throw InvalidProtocolBufferException.invalidWireType();
    L32:
        int r4 = this.input.readUInt32();
        verifyPackedFixed32Length(r4);
        int r9 = this.input.getTotalBytesRead() + r4;
    L33:
        r5.add(Integer.valueOf(this.input.readSFixed32()));
        if (this.input.getTotalBytesRead() < r9) goto L33;
    }

    @Override // com.google.protobuf.b1
    public long readSFixed64() throws IOException {
        requireWireType(1);
        return this.input.readSFixed64();
    }

    @Override // com.google.protobuf.b1
    public void readSFixed64List(List<Long> r5) throws IOException {
        if ((r5 instanceof e0) == false) goto L20;
        e0 r0 = (e0) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.input.readUInt32();
        verifyPackedFixed64Length(r7);
        int r1 = this.input.getTotalBytesRead() + r7;
    L8:
        r0.addLong(this.input.readSFixed64());
        if (this.input.getTotalBytesRead() < r1) goto L8;
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addLong(this.input.readSFixed64());
        if (this.input.isAtEnd() == true) goto L15;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L13;
        this.nextTag = r8;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 1) goto L29;
        if (r2 != 2) goto L28;
        int r3 = this.input.readUInt32();
        verifyPackedFixed64Length(r3);
        int r4 = this.input.getTotalBytesRead() + r3;
    L24:
        r5.add(Long.valueOf(this.input.readSFixed64()));
        if (this.input.getTotalBytesRead() < r4) goto L24;
        return;
    L28:
        throw InvalidProtocolBufferException.invalidWireType();
    L29:
        r5.add(Long.valueOf(this.input.readSFixed64()));
        if (this.input.isAtEnd() == true) goto L31;
        int r9 = this.input.readTag();
        if (r9 == this.tag) goto L29;
        this.nextTag = r9;
        return;
    }

    @Override // com.google.protobuf.b1
    public int readSInt32() throws IOException {
        requireWireType(0);
        return this.input.readSInt32();
    }

    @Override // com.google.protobuf.b1
    public void readSInt32List(List<Integer> r3) throws IOException {
        if ((r3 instanceof w) == false) goto L20;
        w r0 = (w) r3;
        int r4 = WireFormat.getTagWireType(this.tag);
        if (r4 == 0) goto L13;
        if (r4 != 2) goto L12;
        int r5 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r5;
    L8:
        r0.addInt(this.input.readSInt32());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addInt(this.input.readSInt32());
        if (this.input.isAtEnd() == true) goto L15;
        int r6 = this.input.readTag();
        if (r6 == this.tag) goto L13;
        this.nextTag = r6;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r7 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r7;
    L24:
        r3.add(Integer.valueOf(this.input.readSInt32()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r3.add(Integer.valueOf(this.input.readSInt32()));
        if (this.input.isAtEnd() == true) goto L32;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L30;
        this.nextTag = r8;
        return;
    }

    @Override // com.google.protobuf.b1
    public long readSInt64() throws IOException {
        requireWireType(0);
        return this.input.readSInt64();
    }

    @Override // com.google.protobuf.b1
    public void readSInt64List(List<Long> r5) throws IOException {
        if ((r5 instanceof e0) == false) goto L20;
        e0 r0 = (e0) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 0) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r7;
    L8:
        r0.addLong(this.input.readSInt64());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addLong(this.input.readSInt64());
        if (this.input.isAtEnd() == true) goto L15;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L13;
        this.nextTag = r8;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r3 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r3;
    L24:
        r5.add(Long.valueOf(this.input.readSInt64()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r5.add(Long.valueOf(this.input.readSInt64()));
        if (this.input.isAtEnd() == true) goto L32;
        int r4 = this.input.readTag();
        if (r4 == this.tag) goto L30;
        this.nextTag = r4;
        return;
    }

    @Override // com.google.protobuf.b1
    public String readString() throws IOException {
        requireWireType(2);
        return this.input.readString();
    }

    @Override // com.google.protobuf.b1
    public void readStringList(List<String> r2) throws IOException {
        readStringListInternal(r2, false);
    }

    public void readStringListInternal(List<String> r3, boolean r4) throws IOException {
        if (WireFormat.getTagWireType(this.tag) != 2) goto L26;
        if ((r3 instanceof c0) == false) goto L15;
        if (r4 == true) goto L15;
        c0 r0 = (c0) r3;
    L8:
        r0.add(readBytes());
        if (this.input.isAtEnd() == true) goto L10;
        int r5 = this.input.readTag();
        if (r5 == this.tag) goto L8;
        this.nextTag = r5;
        return;
    L10:
        return;
    L15:
        if (r4 == false) goto L17;
        String r1 = readStringRequireUtf8();
    L18:
        r3.add(r1);
        if (this.input.isAtEnd() == true) goto L20;
        int r2 = this.input.readTag();
        if (r2 == this.tag) goto L15;
        this.nextTag = r2;
        return;
    L20:
        return;
    L17:
        r1 = readString();
        goto L18
    L26:
        throw InvalidProtocolBufferException.invalidWireType();
    }

    @Override // com.google.protobuf.b1
    public void readStringListRequireUtf8(List<String> r2) throws IOException {
        readStringListInternal(r2, true);
    }

    @Override // com.google.protobuf.b1
    public String readStringRequireUtf8() throws IOException {
        requireWireType(2);
        return this.input.readStringRequireUtf8();
    }

    @Override // com.google.protobuf.b1
    public int readUInt32() throws IOException {
        requireWireType(0);
        return this.input.readUInt32();
    }

    @Override // com.google.protobuf.b1
    public void readUInt32List(List<Integer> r3) throws IOException {
        if ((r3 instanceof w) == false) goto L20;
        w r0 = (w) r3;
        int r4 = WireFormat.getTagWireType(this.tag);
        if (r4 == 0) goto L13;
        if (r4 != 2) goto L12;
        int r5 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r5;
    L8:
        r0.addInt(this.input.readUInt32());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addInt(this.input.readUInt32());
        if (this.input.isAtEnd() == true) goto L15;
        int r6 = this.input.readTag();
        if (r6 == this.tag) goto L13;
        this.nextTag = r6;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r7 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r7;
    L24:
        r3.add(Integer.valueOf(this.input.readUInt32()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r3.add(Integer.valueOf(this.input.readUInt32()));
        if (this.input.isAtEnd() == true) goto L32;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L30;
        this.nextTag = r8;
        return;
    }

    @Override // com.google.protobuf.b1
    public long readUInt64() throws IOException {
        requireWireType(0);
        return this.input.readUInt64();
    }

    @Override // com.google.protobuf.b1
    public void readUInt64List(List<Long> r5) throws IOException {
        if ((r5 instanceof e0) == false) goto L20;
        e0 r0 = (e0) r5;
        int r6 = WireFormat.getTagWireType(this.tag);
        if (r6 == 0) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.input.readUInt32();
        int r1 = this.input.getTotalBytesRead() + r7;
    L8:
        r0.addLong(this.input.readUInt64());
        if (this.input.getTotalBytesRead() < r1) goto L8;
    L26:
        requirePosition(r1);
        return;
    L12:
        throw InvalidProtocolBufferException.invalidWireType();
    L13:
        r0.addLong(this.input.readUInt64());
        if (this.input.isAtEnd() == true) goto L15;
        int r8 = this.input.readTag();
        if (r8 == this.tag) goto L13;
        this.nextTag = r8;
        return;
    L15:
        return;
    L20:
        int r2 = WireFormat.getTagWireType(this.tag);
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        int r3 = this.input.readUInt32();
        r1 = this.input.getTotalBytesRead() + r3;
    L24:
        r5.add(Long.valueOf(this.input.readUInt64()));
        if (this.input.getTotalBytesRead() < r1) goto L24;
    L29:
        throw InvalidProtocolBufferException.invalidWireType();
    L30:
        r5.add(Long.valueOf(this.input.readUInt64()));
        if (this.input.isAtEnd() == true) goto L32;
        int r4 = this.input.readTag();
        if (r4 == this.tag) goto L30;
        this.nextTag = r4;
        return;
    }

    @Override // com.google.protobuf.b1
    public boolean shouldDiscardUnknownFields() {
        return this.input.shouldDiscardUnknownFields();
    }

    @Override // com.google.protobuf.b1
    public boolean skipField() throws IOException {
        if (this.input.isAtEnd() == true) goto L9;
        int r0 = this.tag;
        if (r0 != this.endGroupTag) goto L8;
        return false;
    L8:
        return this.input.skipField(r0);
    L9:
        return false;
    }
}
