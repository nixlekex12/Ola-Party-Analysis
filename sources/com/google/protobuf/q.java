package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class q extends p<GeneratedMessageLite.f> {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r0 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0[WireFormat.FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L22
        L62:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L23
        L46:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L24
        L58:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L25
        L64:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L26
        L48:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L27
        L52:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L28
        L74:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L29
        L42:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;     // Catch: NoSuchFieldError -> L30
        L68:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;     // Catch: NoSuchFieldError -> L31
        L70:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;     // Catch: NoSuchFieldError -> L32
        L54:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;     // Catch: NoSuchFieldError -> L33
        L60:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;     // Catch: NoSuchFieldError -> L34
        L44:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;     // Catch: NoSuchFieldError -> L35
        L50:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;     // Catch: NoSuchFieldError -> L36
        L72:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;     // Catch: NoSuchFieldError -> L37
        L40:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;     // Catch: NoSuchFieldError -> L38
        L66:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;     // Catch: NoSuchFieldError -> L39
            return;
        }
    }

    q() {
    }

    @Override // com.google.protobuf.p
    int extensionNumber(Map.Entry<?, ?> r1) {
        return ((GeneratedMessageLite.f) r1.getKey()).getNumber();
    }

    @Override // com.google.protobuf.p
    Object findExtensionByNumber(o r1, m0 r2, int r3) {
        return r1.findLiteExtensionByNumber(r2, r3);
    }

    @Override // com.google.protobuf.p
    t<GeneratedMessageLite.f> getExtensions(Object r1) {
        return ((GeneratedMessageLite.d) r1).extensions;
    }

    @Override // com.google.protobuf.p
    t<GeneratedMessageLite.f> getMutableExtensions(Object r1) {
        return ((GeneratedMessageLite.d) r1).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.p
    boolean hasExtensions(m0 r1) {
        return r1 instanceof GeneratedMessageLite.d;
    }

    @Override // com.google.protobuf.p
    void makeImmutable(Object r1) {
        getExtensions(r1).makeImmutable();
    }

    @Override // com.google.protobuf.p
    <UT, UB> UB parseExtension(Object r7, b1 r8, Object r9, o r10, t<GeneratedMessageLite.f> r11, UB r12, i1<UT, UB> r13) throws IOException {
        GeneratedMessageLite.g r14 = (GeneratedMessageLite.g) r9;
        int r1 = r14.getNumber();
        if (r14.descriptor.isRepeated() == true) goto L5;
    L25:
        Object r0 = null;
        if (r14.getLiteType() != WireFormat.FieldType.ENUM) goto L33;
        int r15 = r8.readInt32();
        if (r14.descriptor.getEnumType().findValueByNumber(r15) == null) goto L30;
        r0 = Integer.valueOf(r15);
    L75:
        if (r14.isRepeated() == false) goto L77;
        r11.addRepeatedField(r14.descriptor, r0);
    L86:
        return r12;
    L77:
        int r16 = a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r14.getLiteType().ordinal()];
        if (r16 != 17) goto L80;
    L82:
        Object r17 = r11.getField(r14.descriptor);
        if (r17 == null) goto L85;
        r0 = x.mergeMessage(r17, r0);
    L85:
        r11.setField(r14.descriptor, r0);
        goto L86
    L80:
        if (r16 == 18) goto L82;
    L30:
        return (UB) e1.storeUnknownEnum(r7, r1, r15, r12, r13);
    L33:
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r14.getLiteType().ordinal()]) {
            case 1: goto L73;
            case 2: goto L72;
            case 3: goto L70;
            case 4: goto L69;
            case 5: goto L67;
            case 6: goto L66;
            case 7: goto L65;
            case 8: goto L64;
            case 9: goto L63;
            case 10: goto L62;
            case 11: goto L61;
            case 12: goto L60;
            case 13: goto L59;
            case 14: goto L58;
            case 15: goto L56;
            case 16: goto L55;
            case 17: goto L46;
            case 18: goto L36;
            default: goto L75;
        };
    L55:
        r0 = r8.readString();
        goto L75
    L56:
        r0 = r8.readBytes();
        goto L75
    L59:
        long r18 = r8.readSInt64();
    L71:
        r0 = Long.valueOf(r18);
        goto L75
    L60:
        int r19 = r8.readSInt32();
    L68:
        r0 = Integer.valueOf(r19);
        goto L75
    L61:
        r18 = r8.readSFixed64();
        goto L71
    L62:
        r19 = r8.readSFixed32();
        goto L68
    L63:
        r19 = r8.readUInt32();
        goto L68
    L64:
        r0 = Boolean.valueOf(r8.readBool());
        goto L75
    L65:
        r19 = r8.readFixed32();
        goto L68
    L66:
        r18 = r8.readFixed64();
        goto L71
    L67:
        r19 = r8.readInt32();
        goto L68
    L69:
        r18 = r8.readUInt64();
        goto L71
    L70:
        r18 = r8.readInt64();
        goto L71
    L72:
        r0 = Float.valueOf(r8.readFloat());
        goto L75
    L73:
        r0 = Double.valueOf(r8.readDouble());
        goto L75
    L36:
        if (r14.isRepeated() == true) goto L44;
        Object r20 = r11.getField(r14.descriptor);
        if ((r20 instanceof GeneratedMessageLite) == false) goto L44;
        c1 r110 = x0.getInstance().schemaFor(r20);
        if (((GeneratedMessageLite) r20).isMutable() == true) goto L42;
        Object r2 = r110.newInstance();
        r110.mergeFrom(r2, r20);
        r11.setField(r14.descriptor, r2);
        r20 = r2;
    L42:
        r8.mergeMessageField(r20, r110, r10);
        return r12;
    L44:
        r0 = r8.readMessage(r14.getMessageDefaultInstance().getClass(), r10);
        goto L75
    L46:
        if (r14.isRepeated() == true) goto L54;
        Object r21 = r11.getField(r14.descriptor);
        if ((r21 instanceof GeneratedMessageLite) == false) goto L54;
        c1 r111 = x0.getInstance().schemaFor(r21);
        if (((GeneratedMessageLite) r21).isMutable() == true) goto L52;
        Object r3 = r111.newInstance();
        r111.mergeFrom(r3, r21);
        r11.setField(r14.descriptor, r3);
        r21 = r3;
    L52:
        r8.mergeGroupField(r21, r111, r10);
        return r12;
    L54:
        r0 = r8.readGroup(r14.getMessageDefaultInstance().getClass(), r10);
        goto L75
    L58:
        throw new IllegalStateException("Shouldn't reach here.");
    L5:
        if (r14.descriptor.isPacked() == false) goto L25;
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r14.getLiteType().ordinal()]) {
            case 1: goto L23;
            case 2: goto L22;
            case 3: goto L21;
            case 4: goto L20;
            case 5: goto L19;
            case 6: goto L18;
            case 7: goto L17;
            case 8: goto L16;
            case 9: goto L15;
            case 10: goto L14;
            case 11: goto L13;
            case 12: goto L12;
            case 13: goto L11;
            case 14: goto L10;
            default: goto L9;
        };
    L10:
        ArrayList r112 = new ArrayList();
        r8.readEnumList(r112);
        r12 = (UB) e1.filterUnknownEnumList(r7, r1, r112, r14.descriptor.getEnumType(), r12, r13);
    L24:
        r11.setField(r14.descriptor, r112);
        goto L86
    L11:
        r112 = new ArrayList();
        r8.readSInt64List(r112);
        goto L24
    L12:
        r112 = new ArrayList();
        r8.readSInt32List(r112);
        goto L24
    L13:
        r112 = new ArrayList();
        r8.readSFixed64List(r112);
        goto L24
    L14:
        r112 = new ArrayList();
        r8.readSFixed32List(r112);
        goto L24
    L15:
        r112 = new ArrayList();
        r8.readUInt32List(r112);
        goto L24
    L16:
        r112 = new ArrayList();
        r8.readBoolList(r112);
        goto L24
    L17:
        r112 = new ArrayList();
        r8.readFixed32List(r112);
        goto L24
    L18:
        r112 = new ArrayList();
        r8.readFixed64List(r112);
        goto L24
    L19:
        r112 = new ArrayList();
        r8.readInt32List(r112);
        goto L24
    L20:
        r112 = new ArrayList();
        r8.readUInt64List(r112);
        goto L24
    L21:
        r112 = new ArrayList();
        r8.readInt64List(r112);
        goto L24
    L22:
        r112 = new ArrayList();
        r8.readFloatList(r112);
        goto L24
    L23:
        r112 = new ArrayList();
        r8.readDoubleList(r112);
        goto L24
    L9:
        throw new IllegalStateException("Type cannot be packed: " + r14.descriptor.getLiteType());
    }

    @Override // com.google.protobuf.p
    void parseLengthPrefixedMessageSetItem(b1 r2, Object r3, o r4, t<GeneratedMessageLite.f> r5) throws IOException {
        GeneratedMessageLite.g r6 = (GeneratedMessageLite.g) r3;
        Object r7 = r2.readMessage(r6.getMessageDefaultInstance().getClass(), r4);
        r5.setField(r6.descriptor, r7);
    }

    @Override // com.google.protobuf.p
    void parseMessageSetItem(ByteString r2, Object r3, o r4, t<GeneratedMessageLite.f> r5) throws IOException {
        GeneratedMessageLite.g r6 = (GeneratedMessageLite.g) r3;
        m0.a r0 = r6.getMessageDefaultInstance().newBuilderForType();
        i r7 = r2.newCodedInput();
        r0.mergeFrom(r7, r4);
        r5.setField(r6.descriptor, r0.buildPartial());
        r7.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.p
    void serializeExtension(Writer r5, Map.Entry<?, ?> r6) throws IOException {
        GeneratedMessageLite.f r0 = (GeneratedMessageLite.f) r6.getKey();
        if (r0.isRepeated() == false) goto L33;
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r0.getLiteType().ordinal()]) {
            case 1: goto L31;
            case 2: goto L30;
            case 3: goto L29;
            case 4: goto L28;
            case 5: goto L27;
            case 6: goto L26;
            case 7: goto L25;
            case 8: goto L24;
            case 9: goto L23;
            case 10: goto L22;
            case 11: goto L21;
            case 12: goto L20;
            case 13: goto L19;
            case 14: goto L27;
            case 15: goto L18;
            case 16: goto L17;
            case 17: goto L12;
            case 18: goto L7;
            default: goto L90;
        };
    L7:
        List r1 = (List) r6.getValue();
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.isEmpty() == true) goto L54;
        e1.writeMessageList(r0.getNumber(), (List) r6.getValue(), r5, x0.getInstance().schemaFor(r1.get(0).getClass()));
        return;
    L54:
        return;
    L12:
        List r2 = (List) r6.getValue();
        if (r2 != null) goto L15;
        return;
    L15:
        if (r2.isEmpty() == true) goto L57;
        e1.writeGroupList(r0.getNumber(), (List) r6.getValue(), r5, x0.getInstance().schemaFor(r2.get(0).getClass()));
        return;
    L57:
        return;
    L17:
        e1.writeStringList(r0.getNumber(), (List) r6.getValue(), r5);
        return;
    L18:
        e1.writeBytesList(r0.getNumber(), (List) r6.getValue(), r5);
        return;
    L19:
        e1.writeSInt64List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L20:
        e1.writeSInt32List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L21:
        e1.writeSFixed64List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L22:
        e1.writeSFixed32List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L23:
        e1.writeUInt32List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L24:
        e1.writeBoolList(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L25:
        e1.writeFixed32List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L26:
        e1.writeFixed64List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L27:
        e1.writeInt32List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L28:
        e1.writeUInt64List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L29:
        e1.writeInt64List(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L30:
        e1.writeFloatList(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L31:
        e1.writeDoubleList(r0.getNumber(), (List) r6.getValue(), r5, r0.isPacked());
        return;
    L90:
        return;
    L33:
        switch(a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r0.getLiteType().ordinal()]) {
            case 1: goto L51;
            case 2: goto L50;
            case 3: goto L49;
            case 4: goto L48;
            case 5: goto L47;
            case 6: goto L46;
            case 7: goto L45;
            case 8: goto L44;
            case 9: goto L43;
            case 10: goto L42;
            case 11: goto L41;
            case 12: goto L40;
            case 13: goto L39;
            case 14: goto L47;
            case 15: goto L38;
            case 16: goto L37;
            case 17: goto L36;
            case 18: goto L35;
            default: goto L91;
        };
    L35:
        r5.writeMessage(r0.getNumber(), r6.getValue(), x0.getInstance().schemaFor(r6.getValue().getClass()));
        return;
    L36:
        r5.writeGroup(r0.getNumber(), r6.getValue(), x0.getInstance().schemaFor(r6.getValue().getClass()));
        return;
    L37:
        r5.writeString(r0.getNumber(), (String) r6.getValue());
        return;
    L38:
        r5.writeBytes(r0.getNumber(), (ByteString) r6.getValue());
        return;
    L39:
        r5.writeSInt64(r0.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L40:
        r5.writeSInt32(r0.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L41:
        r5.writeSFixed64(r0.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L42:
        r5.writeSFixed32(r0.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L43:
        r5.writeUInt32(r0.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L44:
        r5.writeBool(r0.getNumber(), ((Boolean) r6.getValue()).booleanValue());
        return;
    L45:
        r5.writeFixed32(r0.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L46:
        r5.writeFixed64(r0.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L47:
        r5.writeInt32(r0.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L48:
        r5.writeUInt64(r0.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L49:
        r5.writeInt64(r0.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L50:
        r5.writeFloat(r0.getNumber(), ((Float) r6.getValue()).floatValue());
        return;
    L51:
        r5.writeDouble(r0.getNumber(), ((Double) r6.getValue()).doubleValue());
        return;
    }

    @Override // com.google.protobuf.p
    void setExtensions(Object r1, t<GeneratedMessageLite.f> r2) {
        ((GeneratedMessageLite.d) r1).extensions = r2;
    }
}
