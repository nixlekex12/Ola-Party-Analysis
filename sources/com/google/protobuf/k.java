package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class k implements Writer {
    private final CodedOutputStream output;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r0 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[WireFormat.FieldType.BOOL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L30:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L36:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
        L50:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 4;     // Catch: NoSuchFieldError -> L19
        L32:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L20
        L38:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;     // Catch: NoSuchFieldError -> L21
        L42:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;     // Catch: NoSuchFieldError -> L22
        L46:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 8;     // Catch: NoSuchFieldError -> L23
        L28:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 9;     // Catch: NoSuchFieldError -> L24
        L34:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 10;     // Catch: NoSuchFieldError -> L25
        L40:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 11;     // Catch: NoSuchFieldError -> L26
        L44:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 12;     // Catch: NoSuchFieldError -> L27
            return;
        }
    }

    private k(CodedOutputStream r2) {
        CodedOutputStream r3 = (CodedOutputStream) x.checkNotNull(r2, "output");
        this.output = r3;
        r3.wrapper = this;
    }

    public static k forCodedOutput(CodedOutputStream r1) {
        k r0 = r1.wrapper;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new k(r1);
    }

    private <V> void writeDeterministicBooleanMapEntry(int r3, boolean r4, V r5, g0.b<Boolean, V> r6) throws IOException {
        this.output.writeTag(r3, 2);
        this.output.writeUInt32NoTag(g0.computeSerializedSize(r6, Boolean.valueOf(r4), r5));
        g0.writeTo(this.output, r6, Boolean.valueOf(r4), r5);
    }

    private <V> void writeDeterministicIntegerMap(int r8, g0.b<Integer, V> r9, Map<Integer, V> r10) throws IOException {
        int r0 = r10.size();
        int[] r1 = new int[r0];
        Iterator<Integer> r2 = r10.keySet().iterator();
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r2.hasNext() == false) goto L6;
        r1[r4] = r2.next().intValue();
        r4 = r4 + 1;
        goto L4
    L6:
        Arrays.sort(r1);
    L7:
        if (r3 >= r0) goto L9;
        int r5 = r1[r3];
        V r6 = r10.get(Integer.valueOf(r5));
        this.output.writeTag(r8, 2);
        this.output.writeUInt32NoTag(g0.computeSerializedSize(r9, Integer.valueOf(r5), r6));
        g0.writeTo(this.output, r9, Integer.valueOf(r5), r6);
        r3 = r3 + 1;
        goto L7
    }

    private <V> void writeDeterministicLongMap(int r9, g0.b<Long, V> r10, Map<Long, V> r11) throws IOException {
        int r0 = r11.size();
        long[] r1 = new long[r0];
        Iterator<Long> r2 = r11.keySet().iterator();
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r2.hasNext() == false) goto L6;
        r1[r4] = r2.next().longValue();
        r4 = r4 + 1;
        goto L4
    L6:
        Arrays.sort(r1);
    L7:
        if (r3 >= r0) goto L9;
        long r5 = r1[r3];
        V r6 = r11.get(Long.valueOf(r5));
        this.output.writeTag(r9, 2);
        this.output.writeUInt32NoTag(g0.computeSerializedSize(r10, Long.valueOf(r5), r6));
        g0.writeTo(this.output, r10, Long.valueOf(r5), r6);
        r3 = r3 + 1;
        goto L7
    }

    private <K, V> void writeDeterministicMap(int r3, g0.b<K, V> r4, Map<K, V> r5) throws IOException {
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r4.keyType.ordinal()]) {
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L8;
            case 4: goto L8;
            case 5: goto L8;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L7;
            case 9: goto L7;
            case 10: goto L7;
            case 11: goto L7;
            case 12: goto L6;
            default: goto L5;
        };
    L6:
        writeDeterministicStringMap(r3, r4, r5);
        return;
    L7:
        writeDeterministicLongMap(r3, r4, r5);
        return;
    L8:
        writeDeterministicIntegerMap(r3, r4, r5);
        return;
    L9:
        V r0 = r5.get(Boolean.FALSE);
        if (r0 == null) goto L12;
        writeDeterministicBooleanMapEntry(r3, false, r0, r4);
    L12:
        V r6 = r5.get(Boolean.TRUE);
        if (r6 == null) goto L19;
        writeDeterministicBooleanMapEntry(r3, true, r6, r4);
        return;
    L19:
        return;
    L5:
        throw new IllegalArgumentException("does not support key type: " + r4.keyType);
    }

    private <V> void writeDeterministicStringMap(int r8, g0.b<String, V> r9, Map<String, V> r10) throws IOException {
        int r0 = r10.size();
        String[] r1 = new String[r0];
        Iterator<String> r2 = r10.keySet().iterator();
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r2.hasNext() == false) goto L6;
        r1[r4] = r2.next();
        r4 = r4 + 1;
        goto L4
    L6:
        Arrays.sort(r1);
    L7:
        if (r3 >= r0) goto L9;
        String r5 = r1[r3];
        V r6 = r10.get(r5);
        this.output.writeTag(r8, 2);
        this.output.writeUInt32NoTag(g0.computeSerializedSize(r9, r5, r6));
        g0.writeTo(this.output, r9, r5, r6);
        r3 = r3 + 1;
        goto L7
    }

    private void writeLazyString(int r2, Object r3) throws IOException {
        if ((r3 instanceof String) == false) goto L5;
        this.output.writeString(r2, (String) r3);
        return;
    L5:
        this.output.writeBytes(r2, (ByteString) r3);
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.output.getTotalBytesWritten();
    }

    @Override // com.google.protobuf.Writer
    public void writeBool(int r2, boolean r3) throws IOException {
        this.output.writeBool(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeBoolList(int r3, List<Boolean> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeBoolSizeNoTag(r4.get(r6).booleanValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeBoolNoTag(r4.get(r0).booleanValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeBool(r3, r4.get(r0).booleanValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeBytes(int r2, ByteString r3) throws IOException {
        this.output.writeBytes(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeBytesList(int r4, List<ByteString> r5) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r5.size()) goto L6;
        this.output.writeBytes(r4, r5.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.protobuf.Writer
    public void writeDouble(int r2, double r3) throws IOException {
        this.output.writeDouble(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeDoubleList(int r4, List<Double> r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.output.writeTag(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + CodedOutputStream.computeDoubleSizeNoTag(r5.get(r7).doubleValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.output.writeDoubleNoTag(r5.get(r0).doubleValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.output.writeDouble(r4, r5.get(r0).doubleValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeEndGroup(int r3) throws IOException {
        this.output.writeTag(r3, 4);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnum(int r2, int r3) throws IOException {
        this.output.writeEnum(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnumList(int r3, List<Integer> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeEnumSizeNoTag(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeEnumNoTag(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeEnum(r3, r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32(int r2, int r3) throws IOException {
        this.output.writeFixed32(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32List(int r3, List<Integer> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeFixed32SizeNoTag(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeFixed32NoTag(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeFixed32(r3, r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64(int r2, long r3) throws IOException {
        this.output.writeFixed64(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64List(int r4, List<Long> r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.output.writeTag(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + CodedOutputStream.computeFixed64SizeNoTag(r5.get(r7).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.output.writeFixed64NoTag(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.output.writeFixed64(r4, r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeFloat(int r2, float r3) throws IOException {
        this.output.writeFloat(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeFloatList(int r3, List<Float> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeFloatSizeNoTag(r4.get(r6).floatValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeFloatNoTag(r4.get(r0).floatValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeFloat(r3, r4.get(r0).floatValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeGroup(int r2, Object r3) throws IOException {
        this.output.writeGroup(r2, (m0) r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeGroup(int r2, Object r3, c1 r4) throws IOException {
        this.output.writeGroup(r2, (m0) r3, r4);
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeGroupList(int r3, List<?> r4) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        writeGroup(r3, r4.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.protobuf.Writer
    public void writeGroupList(int r3, List<?> r4, c1 r5) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        writeGroup(r3, r4.get(r0), r5);
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32(int r2, int r3) throws IOException {
        this.output.writeInt32(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32List(int r3, List<Integer> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeInt32SizeNoTag(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeInt32NoTag(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeInt32(r3, r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64(int r2, long r3) throws IOException {
        this.output.writeInt64(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64List(int r4, List<Long> r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.output.writeTag(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + CodedOutputStream.computeInt64SizeNoTag(r5.get(r7).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.output.writeInt64NoTag(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.output.writeInt64(r4, r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public <K, V> void writeMap(int r5, g0.b<K, V> r6, Map<K, V> r7) throws IOException {
        if (this.output.isSerializationDeterministic() == false) goto L6;
        writeDeterministicMap(r5, r6, r7);
        return;
    L6:
        Iterator<Map.Entry<K, V>> r8 = r7.entrySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        Map.Entry<K, V> r0 = r8.next();
        this.output.writeTag(r5, 2);
        this.output.writeUInt32NoTag(g0.computeSerializedSize(r6, r0.getKey(), r0.getValue()));
        g0.writeTo(this.output, r6, r0.getKey(), r0.getValue());
        goto L8
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int r2, Object r3) throws IOException {
        this.output.writeMessage(r2, (m0) r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int r2, Object r3, c1 r4) throws IOException {
        this.output.writeMessage(r2, (m0) r3, r4);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int r3, List<?> r4) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        writeMessage(r3, r4.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int r3, List<?> r4, c1 r5) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        writeMessage(r3, r4.get(r0), r5);
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.protobuf.Writer
    public final void writeMessageSetItem(int r2, Object r3) throws IOException {
        if ((r3 instanceof ByteString) == false) goto L5;
        this.output.writeRawMessageSetExtension(r2, (ByteString) r3);
        return;
    L5:
        this.output.writeMessageSetExtension(r2, (m0) r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32(int r2, int r3) throws IOException {
        this.output.writeSFixed32(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32List(int r3, List<Integer> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeSFixed32SizeNoTag(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeSFixed32NoTag(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeSFixed32(r3, r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64(int r2, long r3) throws IOException {
        this.output.writeSFixed64(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64List(int r4, List<Long> r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.output.writeTag(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + CodedOutputStream.computeSFixed64SizeNoTag(r5.get(r7).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.output.writeSFixed64NoTag(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.output.writeSFixed64(r4, r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32(int r2, int r3) throws IOException {
        this.output.writeSInt32(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32List(int r3, List<Integer> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeSInt32SizeNoTag(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeSInt32NoTag(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeSInt32(r3, r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64(int r2, long r3) throws IOException {
        this.output.writeSInt64(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64List(int r4, List<Long> r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.output.writeTag(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + CodedOutputStream.computeSInt64SizeNoTag(r5.get(r7).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.output.writeSInt64NoTag(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.output.writeSInt64(r4, r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeStartGroup(int r3) throws IOException {
        this.output.writeTag(r3, 3);
    }

    @Override // com.google.protobuf.Writer
    public void writeString(int r2, String r3) throws IOException {
        this.output.writeString(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeStringList(int r4, List<String> r5) throws IOException {
        int r1 = 0;
        if ((r5 instanceof c0) == false) goto L9;
        c0 r0 = (c0) r5;
    L6:
        if (r1 >= r5.size()) goto L11;
        writeLazyString(r4, r0.getRaw(r1));
        r1 = r1 + 1;
        goto L6
    L11:
        return;
    L9:
        if (r1 >= r5.size()) goto L14;
        this.output.writeString(r4, r5.get(r1));
        r1 = r1 + 1;
        goto L9
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32(int r2, int r3) throws IOException {
        this.output.writeUInt32(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32List(int r3, List<Integer> r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.output.writeTag(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + CodedOutputStream.computeUInt32SizeNoTag(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.output.writeUInt32NoTag(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.output.writeUInt32(r3, r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64(int r2, long r3) throws IOException {
        this.output.writeUInt64(r2, r3);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64List(int r4, List<Long> r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.output.writeTag(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + CodedOutputStream.computeUInt64SizeNoTag(r5.get(r7).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.output.writeUInt32NoTag(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.output.writeUInt64NoTag(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.output.writeUInt64(r4, r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L13
    }
}
