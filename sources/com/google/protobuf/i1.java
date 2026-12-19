package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
abstract class i1<T, B> {
    i1() {
    }

    abstract void addFixed32(B r1, int r2, int r3);

    abstract void addFixed64(B r1, int r2, long r3);

    abstract void addGroup(B r1, int r2, T r3);

    abstract void addLengthDelimited(B r1, int r2, ByteString r3);

    abstract void addVarint(B r1, int r2, long r3);

    abstract B getBuilderFromMessage(Object r1);

    abstract T getFromMessage(Object r1);

    abstract int getSerializedSize(T r1);

    abstract int getSerializedSizeAsMessageSet(T r1);

    abstract void makeImmutable(Object r1);

    abstract T merge(T r1, T r2);

    final void mergeFrom(B r3, b1 r4) throws IOException {
    L3:
        if (r4.getFieldNumber() == Integer.MAX_VALUE) goto L6;
        if (mergeOneFieldFrom(r3, r4) == true) goto L3;
        return;
    }

    final boolean mergeOneFieldFrom(B r6, b1 r7) throws IOException {
        int r0 = r7.getTag();
        int r1 = WireFormat.getTagFieldNumber(r0);
        int r2 = WireFormat.getTagWireType(r0);
        if (r2 == 0) goto L28;
        if (r2 != 1) goto L6;
        addFixed64(r6, r1, r7.readFixed64());
        return true;
    L6:
        if (r2 != 2) goto L8;
        addLengthDelimited(r6, r1, r7.readBytes());
        return true;
    L8:
        if (r2 == 3) goto L18;
        if (r2 != 4) goto L11;
        return false;
    L11:
        if (r2 != 5) goto L15;
        addFixed32(r6, r1, r7.readFixed32());
        return true;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    L18:
        B r3 = newBuilder();
        int r4 = WireFormat.makeTag(r1, 4);
        mergeFrom(r3, r7);
        if (r4 != r7.getTag()) goto L23;
        addGroup(r6, r1, toImmutable(r3));
        return true;
    L23:
        throw InvalidProtocolBufferException.invalidEndTag();
    L28:
        addVarint(r6, r1, r7.readInt64());
        return true;
    }

    abstract B newBuilder();

    abstract void setBuilderToMessage(Object r1, B r2);

    abstract void setToMessage(Object r1, T r2);

    abstract boolean shouldDiscardUnknownFields(b1 r1);

    abstract T toImmutable(B r1);

    abstract void writeAsMessageSetTo(T r1, Writer r2) throws IOException;

    abstract void writeTo(T r1, Writer r2) throws IOException;
}
