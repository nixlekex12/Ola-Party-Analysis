package com.google.protobuf.nano;

import com.google.protobuf.nano.b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c<M extends com.google.protobuf.nano.b<M>, T> {
    public static final int TYPE_BOOL = 8;
    public static final int TYPE_BYTES = 12;
    public static final int TYPE_DOUBLE = 1;
    public static final int TYPE_ENUM = 14;
    public static final int TYPE_FIXED32 = 7;
    public static final int TYPE_FIXED64 = 6;
    public static final int TYPE_FLOAT = 2;
    public static final int TYPE_GROUP = 10;
    public static final int TYPE_INT32 = 5;
    public static final int TYPE_INT64 = 3;
    public static final int TYPE_MESSAGE = 11;
    public static final int TYPE_SFIXED32 = 15;
    public static final int TYPE_SFIXED64 = 16;
    public static final int TYPE_SINT32 = 17;
    public static final int TYPE_SINT64 = 18;
    public static final int TYPE_STRING = 9;
    public static final int TYPE_UINT32 = 13;
    public static final int TYPE_UINT64 = 4;
    protected final Class<T> clazz;
    protected final boolean repeated;
    public final int tag;
    protected final int type;

    static /* synthetic */ class a {
    }

    private static class b<M extends com.google.protobuf.nano.b<M>, T> extends c<M, T> {
        private final int nonPackedTag;
        private final int packedTag;

        public b(int r7, Class<T> r8, int r9, boolean r10, int r11, int r12) {
            super(r7, r8, r9, r10, null);
            this.nonPackedTag = r11;
            this.packedTag = r12;
        }

        private int computePackedDataSize(Object r6) {
            int r0 = Array.getLength(r6);
            int r2 = 0;
            switch(this.type) {
                case 1: goto L30;
                case 2: goto L40;
                case 3: goto L24;
                case 4: goto L21;
                case 5: goto L18;
                case 6: goto L30;
                case 7: goto L40;
                case 8: goto L38;
                case 9: goto L5;
                case 10: goto L5;
                case 11: goto L5;
                case 12: goto L5;
                case 13: goto L15;
                case 14: goto L12;
                case 15: goto L40;
                case 16: goto L30;
                case 17: goto L9;
                case 18: goto L6;
                default: goto L5;
            };
        L6:
            int r1 = 0;
        L7:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeSInt64SizeNoTag(Array.getLong(r6, r2));
            r2 = r2 + 1;
        L39:
            return r1;
        L9:
            r1 = 0;
        L10:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeSInt32SizeNoTag(Array.getInt(r6, r2));
            r2 = r2 + 1;
            goto L10
        L12:
            r1 = 0;
        L13:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeEnumSizeNoTag(Array.getInt(r6, r2));
            r2 = r2 + 1;
            goto L13
        L15:
            r1 = 0;
        L16:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeUInt32SizeNoTag(Array.getInt(r6, r2));
            r2 = r2 + 1;
            goto L16
        L18:
            r1 = 0;
        L19:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeInt32SizeNoTag(Array.getInt(r6, r2));
            r2 = r2 + 1;
            goto L19
        L21:
            r1 = 0;
        L22:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeUInt64SizeNoTag(Array.getLong(r6, r2));
            r2 = r2 + 1;
            goto L22
        L24:
            r1 = 0;
        L25:
            if (r2 >= r0) goto L39;
            r1 = r1 + CodedOutputByteBufferNano.computeInt64SizeNoTag(Array.getLong(r6, r2));
            r2 = r2 + 1;
            goto L25
        L38:
            return r0;
        L5:
            throw new IllegalArgumentException("Unexpected non-packable type " + this.type);
        L40:
            return r0 * 4;
        L30:
            return r0 * 8;
        }

        @Override // com.google.protobuf.nano.c
        protected int computeRepeatedSerializedSize(Object r3) {
            int r0 = this.tag;
            if (r0 != this.nonPackedTag) goto L7;
            return super.computeRepeatedSerializedSize(r3);
        L7:
            if (r0 != this.packedTag) goto L11;
            int r4 = computePackedDataSize(r3);
            return (r4 + CodedOutputByteBufferNano.computeRawVarint32Size(r4)) + CodedOutputByteBufferNano.computeRawVarint32Size(this.tag);
        L11:
            throw new IllegalArgumentException("Unexpected repeated extension tag " + this.tag + ", unequal to both non-packed variant " + this.nonPackedTag + " and packed variant " + this.packedTag);
        }

        @Override // com.google.protobuf.nano.c
        protected final int computeSingularSerializedSize(Object r4) {
            int r0 = k.getTagFieldNumber(this.tag);
            switch(this.type) {
                case 1: goto L37;
                case 2: goto L35;
                case 3: goto L33;
                case 4: goto L31;
                case 5: goto L29;
                case 6: goto L27;
                case 7: goto L25;
                case 8: goto L23;
                case 9: goto L21;
                case 10: goto L5;
                case 11: goto L5;
                case 12: goto L19;
                case 13: goto L17;
                case 14: goto L15;
                case 15: goto L13;
                case 16: goto L11;
                case 17: goto L9;
                case 18: goto L7;
                default: goto L5;
            };
        L5:
            throw new IllegalArgumentException("Unknown type " + this.type);
        L7:
            return CodedOutputByteBufferNano.computeSInt64Size(r0, ((Long) r4).longValue());
        L9:
            return CodedOutputByteBufferNano.computeSInt32Size(r0, ((Integer) r4).intValue());
        L11:
            return CodedOutputByteBufferNano.computeSFixed64Size(r0, ((Long) r4).longValue());
        L13:
            return CodedOutputByteBufferNano.computeSFixed32Size(r0, ((Integer) r4).intValue());
        L15:
            return CodedOutputByteBufferNano.computeEnumSize(r0, ((Integer) r4).intValue());
        L17:
            return CodedOutputByteBufferNano.computeUInt32Size(r0, ((Integer) r4).intValue());
        L19:
            return CodedOutputByteBufferNano.computeBytesSize(r0, (byte[]) r4);
        L21:
            return CodedOutputByteBufferNano.computeStringSize(r0, (String) r4);
        L23:
            return CodedOutputByteBufferNano.computeBoolSize(r0, ((Boolean) r4).booleanValue());
        L25:
            return CodedOutputByteBufferNano.computeFixed32Size(r0, ((Integer) r4).intValue());
        L27:
            return CodedOutputByteBufferNano.computeFixed64Size(r0, ((Long) r4).longValue());
        L29:
            return CodedOutputByteBufferNano.computeInt32Size(r0, ((Integer) r4).intValue());
        L31:
            return CodedOutputByteBufferNano.computeUInt64Size(r0, ((Long) r4).longValue());
        L33:
            return CodedOutputByteBufferNano.computeInt64Size(r0, ((Long) r4).longValue());
        L35:
            return CodedOutputByteBufferNano.computeFloatSize(r0, ((Float) r4).floatValue());
        L37:
            return CodedOutputByteBufferNano.computeDoubleSize(r0, ((Double) r4).doubleValue());
        }

        @Override // com.google.protobuf.nano.c
        protected Object readData(com.google.protobuf.nano.a r3) {
            return r3.readPrimitiveField(this.type);
        L4:
            e = move-exception;
            throw new IllegalArgumentException("Error reading extension field", e);
        }

        @Override // com.google.protobuf.nano.c
        protected void readDataInto(j r3, List<Object> r4) {
            int r0 = r3.tag;
            int r1 = this.nonPackedTag;
            byte[] r5 = r3.bytes;
            if (r0 != r1) goto L5;
            r4.add(readData(com.google.protobuf.nano.a.newInstance(r5)));
            return;
        L5:
            com.google.protobuf.nano.a r6 = com.google.protobuf.nano.a.newInstance(r5);
            r6.pushLimit(r6.readRawVarint32());     // Catch: IOException -> L11
        L8:
            if (r6.isAtEnd() == true) goto L17;
            r4.add(readData(r6));
            goto L8
        L17:
            return;
        L11:
            e = move-exception;
            throw new IllegalArgumentException("Error reading extension field", e);
        }

        @Override // com.google.protobuf.nano.c
        protected void writeRepeatedData(Object r6, CodedOutputByteBufferNano r7) {
            int r0 = this.tag;
            if (r0 != this.nonPackedTag) goto L6;
            super.writeRepeatedData(r6, r7);
            return;
        L6:
            if (r0 != this.packedTag) goto L46;
            int r1 = Array.getLength(r6);
            int r2 = computePackedDataSize(r6);
            r7.writeRawVarint32(this.tag);     // Catch: IOException -> L42
            r7.writeRawVarint32(r2);     // Catch: IOException -> L42
            int r3 = 0;
            switch(this.type) {
                case 1: goto L37;
                case 2: goto L35;
                case 3: goto L33;
                case 4: goto L31;
                case 5: goto L29;
                case 6: goto L27;
                case 7: goto L25;
                case 8: goto L23;
                case 9: goto L41;
                case 10: goto L41;
                case 11: goto L41;
                case 12: goto L41;
                case 13: goto L21;
                case 14: goto L19;
                case 15: goto L17;
                case 16: goto L15;
                case 17: goto L13;
                case 18: goto L11;
                default: goto L41;
            };     // Catch: IOException -> L42
        L11:
            if (r3 >= r1) goto L62;
            r7.writeSInt64NoTag(Array.getLong(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L11
        L62:
            return;
        L13:
            if (r3 >= r1) goto L63;
            r7.writeSInt32NoTag(Array.getInt(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L13
        L63:
            return;
        L15:
            if (r3 >= r1) goto L64;
            r7.writeSFixed64NoTag(Array.getLong(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L15
        L64:
            return;
        L17:
            if (r3 >= r1) goto L65;
            r7.writeSFixed32NoTag(Array.getInt(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L17
        L65:
            return;
        L19:
            if (r3 >= r1) goto L66;
            r7.writeEnumNoTag(Array.getInt(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L19
        L66:
            return;
        L21:
            if (r3 >= r1) goto L67;
            r7.writeUInt32NoTag(Array.getInt(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L21
        L67:
            return;
        L23:
            if (r3 >= r1) goto L68;
            r7.writeBoolNoTag(Array.getBoolean(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L23
        L68:
            return;
        L25:
            if (r3 >= r1) goto L69;
            r7.writeFixed32NoTag(Array.getInt(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L25
        L69:
            return;
        L27:
            if (r3 >= r1) goto L70;
            r7.writeFixed64NoTag(Array.getLong(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L27
        L70:
            return;
        L29:
            if (r3 >= r1) goto L71;
            r7.writeInt32NoTag(Array.getInt(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L29
        L71:
            return;
        L31:
            if (r3 >= r1) goto L72;
            r7.writeUInt64NoTag(Array.getLong(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L31
        L72:
            return;
        L33:
            if (r3 >= r1) goto L73;
            r7.writeInt64NoTag(Array.getLong(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L33
        L73:
            return;
        L35:
            if (r3 >= r1) goto L74;
            r7.writeFloatNoTag(Array.getFloat(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L35
        L74:
            return;
        L37:
            if (r3 >= r1) goto L75;
            r7.writeDoubleNoTag(Array.getDouble(r6, r3));     // Catch: IOException -> L42
            r3 = r3 + 1;     // Catch: IOException -> L42
            goto L37
        L75:
            return;
        L41:
            throw new IllegalArgumentException("Unpackable type " + this.type);     // Catch: IOException -> L42
        L42:
            e = move-exception;
            throw new IllegalStateException(e);
        L46:
            throw new IllegalArgumentException("Unexpected repeated extension tag " + this.tag + ", unequal to both non-packed variant " + this.nonPackedTag + " and packed variant " + this.packedTag);
        }

        @Override // com.google.protobuf.nano.c
        protected final void writeSingularData(Object r3, CodedOutputByteBufferNano r4) {
            r4.writeRawVarint32(this.tag);     // Catch: IOException -> L24
            switch(this.type) {
                case 1: goto L20;
                case 2: goto L19;
                case 3: goto L18;
                case 4: goto L17;
                case 5: goto L16;
                case 6: goto L15;
                case 7: goto L14;
                case 8: goto L13;
                case 9: goto L12;
                case 10: goto L23;
                case 11: goto L23;
                case 12: goto L11;
                case 13: goto L10;
                case 14: goto L9;
                case 15: goto L8;
                case 16: goto L7;
                case 17: goto L6;
                case 18: goto L5;
                default: goto L23;
            };     // Catch: IOException -> L24
        L5:
            r4.writeSInt64NoTag(((Long) r3).longValue());     // Catch: IOException -> L24
            return;
        L6:
            r4.writeSInt32NoTag(((Integer) r3).intValue());     // Catch: IOException -> L24
            return;
        L7:
            r4.writeSFixed64NoTag(((Long) r3).longValue());     // Catch: IOException -> L24
            return;
        L8:
            r4.writeSFixed32NoTag(((Integer) r3).intValue());     // Catch: IOException -> L24
            return;
        L9:
            r4.writeEnumNoTag(((Integer) r3).intValue());     // Catch: IOException -> L24
            return;
        L10:
            r4.writeUInt32NoTag(((Integer) r3).intValue());     // Catch: IOException -> L24
            return;
        L11:
            r4.writeBytesNoTag((byte[]) r3);     // Catch: IOException -> L24
            return;
        L12:
            r4.writeStringNoTag((String) r3);     // Catch: IOException -> L24
            return;
        L13:
            r4.writeBoolNoTag(((Boolean) r3).booleanValue());     // Catch: IOException -> L24
            return;
        L14:
            r4.writeFixed32NoTag(((Integer) r3).intValue());     // Catch: IOException -> L24
            return;
        L15:
            r4.writeFixed64NoTag(((Long) r3).longValue());     // Catch: IOException -> L24
            return;
        L16:
            r4.writeInt32NoTag(((Integer) r3).intValue());     // Catch: IOException -> L24
            return;
        L17:
            r4.writeUInt64NoTag(((Long) r3).longValue());     // Catch: IOException -> L24
            return;
        L18:
            r4.writeInt64NoTag(((Long) r3).longValue());     // Catch: IOException -> L24
            return;
        L19:
            r4.writeFloatNoTag(((Float) r3).floatValue());     // Catch: IOException -> L24
            return;
        L20:
            r4.writeDoubleNoTag(((Double) r3).doubleValue());     // Catch: IOException -> L24
            return;
        L23:
            throw new IllegalArgumentException("Unknown type " + this.type);     // Catch: IOException -> L24
        L24:
            e = move-exception;
            throw new IllegalStateException(e);
        }
    }

    private c(int r1, Class<T> r2, int r3, boolean r4) {
        this.type = r1;
        this.clazz = r2;
        this.tag = r3;
        this.repeated = r4;
    }

    /* synthetic */ c(int r1, Class r2, int r3, boolean r4, a r5) {
        this(r1, r2, r3, r4);
    }

    @Deprecated
    public static <M extends com.google.protobuf.nano.b<M>, T extends h> c<M, T> createMessageTyped(int r2, Class<T> r3, int r4) {
        return new c(r2, r3, r4, false);
    }

    public static <M extends com.google.protobuf.nano.b<M>, T extends h> c<M, T> createMessageTyped(int r1, Class<T> r2, long r3) {
        return new c(r1, r2, (int) r3, false);
    }

    public static <M extends com.google.protobuf.nano.b<M>, T> c<M, T> createPrimitiveTyped(int r8, Class<T> r9, long r10) {
        return new b(r8, r9, (int) r10, false, 0, 0);
    }

    public static <M extends com.google.protobuf.nano.b<M>, T extends h> c<M, T[]> createRepeatedMessageTyped(int r1, Class<T[]> r2, long r3) {
        return new c(r1, r2, (int) r3, true);
    }

    public static <M extends com.google.protobuf.nano.b<M>, T> c<M, T> createRepeatedPrimitiveTyped(int r8, Class<T> r9, long r10, long r12, long r14) {
        return new b(r8, r9, (int) r10, true, (int) r12, (int) r14);
    }

    private T getRepeatedValueFrom(List<j> r6) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r6.size()) goto L9;
        j r3 = r6.get(r2);
        if (r3.bytes.length == 0) goto L8;
        readDataInto(r3, r0);
    L8:
        r2 = r2 + 1;
        goto L4
    L9:
        int r7 = r0.size();
        if (r7 != 0) goto L13;
        return null;
    L13:
        Class<T> r4 = this.clazz;
        T r5 = r4.cast(Array.newInstance(r4.getComponentType(), r7));
    L14:
        if (r1 >= r7) goto L16;
        Array.set(r5, r1, r0.get(r1));
        r1 = r1 + 1;
        goto L14
    L16:
        return r5;
    }

    private T getSingularValueFrom(List<j> r2) {
        if (r2.isEmpty() == false) goto L7;
        return null;
    L7:
        return this.clazz.cast(readData(com.google.protobuf.nano.a.newInstance(r2.get(r2.size() - 1).bytes)));
    }

    protected int computeRepeatedSerializedSize(Object r5) {
        int r0 = Array.getLength(r5);
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (Array.get(r5, r1) == null) goto L7;
        r2 = r2 + computeSingularSerializedSize(Array.get(r5, r1));
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return r2;
    }

    int computeSerializedSize(Object r2) {
        if (this.repeated == false) goto L7;
        return computeRepeatedSerializedSize(r2);
    L7:
        return computeSingularSerializedSize(r2);
    }

    protected int computeSingularSerializedSize(Object r4) {
        int r0 = k.getTagFieldNumber(this.tag);
        int r1 = this.type;
        if (r1 == 10) goto L11;
        if (r1 != 11) goto L9;
        return CodedOutputByteBufferNano.computeMessageSize(r0, (h) r4);
    L9:
        throw new IllegalArgumentException("Unknown type " + this.type);
    L11:
        return CodedOutputByteBufferNano.computeGroupSize(r0, (h) r4);
    }

    final T getValueFrom(List<j> r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (this.repeated == false) goto L9;
        return getRepeatedValueFrom(r2);
    L9:
        return getSingularValueFrom(r2);
    }

    protected Object readData(com.google.protobuf.nano.a r5) {
        if (this.repeated == false) goto L5;
        Class r1 = this.clazz.getComponentType();
    L25:
        int r2 = this.type;     // Catch: IOException -> L16 IllegalAccessException -> L19 InstantiationException -> L22
        if (r2 != 10) goto L9;
        h r3 = (h) r1.newInstance();     // Catch: IOException -> L16 IllegalAccessException -> L19 InstantiationException -> L22
        r5.readGroup(r3, k.getTagFieldNumber(this.tag));     // Catch: IOException -> L16 IllegalAccessException -> L19 InstantiationException -> L22
        return r3;
    L9:
        if (r2 != 11) goto L13;
        h r4 = (h) r1.newInstance();     // Catch: IOException -> L16 IllegalAccessException -> L19 InstantiationException -> L22
        r5.readMessage(r4);     // Catch: IOException -> L16 IllegalAccessException -> L19 InstantiationException -> L22
        return r4;
    L13:
        throw new IllegalArgumentException("Unknown type " + this.type);     // Catch: IOException -> L16 IllegalAccessException -> L19 InstantiationException -> L22
    L16:
        e = move-exception;
        throw new IllegalArgumentException("Error reading extension field", e);
    L19:
        e = move-exception;
        throw new IllegalArgumentException("Error creating instance of class " + r1, e);
    L22:
        e = move-exception;
        throw new IllegalArgumentException("Error creating instance of class " + r1, e);
    L5:
        r1 = this.clazz;
        goto L25
    }

    protected void readDataInto(j r1, List<Object> r2) {
        r2.add(readData(com.google.protobuf.nano.a.newInstance(r1.bytes)));
    }

    protected void writeRepeatedData(Object r4, CodedOutputByteBufferNano r5) {
        int r0 = Array.getLength(r4);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        Object r2 = Array.get(r4, r1);
        if (r2 == null) goto L7;
        writeSingularData(r2, r5);
    L7:
        r1 = r1 + 1;
        goto L3
    }

    protected void writeSingularData(Object r3, CodedOutputByteBufferNano r4) {
        r4.writeRawVarint32(this.tag);     // Catch: IOException -> L11
        int r0 = this.type;     // Catch: IOException -> L11
        if (r0 != 10) goto L5;
        int r1 = k.getTagFieldNumber(this.tag);     // Catch: IOException -> L11
        r4.writeGroupNoTag((h) r3);     // Catch: IOException -> L11
        r4.writeTag(r1, 4);     // Catch: IOException -> L11
        return;
    L5:
        if (r0 != 11) goto L8;
        r4.writeMessageNoTag((h) r3);     // Catch: IOException -> L11
        return;
    L8:
        throw new IllegalArgumentException("Unknown type " + this.type);     // Catch: IOException -> L11
    L11:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    void writeTo(Object r2, CodedOutputByteBufferNano r3) throws IOException {
        if (this.repeated == false) goto L5;
        writeRepeatedData(r2, r3);
        return;
    L5:
        writeSingularData(r2, r3);
    }
}
