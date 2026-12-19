package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
class k1 extends i1<j1, j1> {
    k1() {
    }

    /* JADX INFO: renamed from: addFixed32, reason: avoid collision after fix types in other method */
    void addFixed322(j1 r2, int r3, int r4) {
        r2.storeField(WireFormat.makeTag(r3, 5), Integer.valueOf(r4));
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void addFixed32(j1 r1, int r2, int r3) {
        addFixed322(r1, r2, r3);
    }

    /* JADX INFO: renamed from: addFixed64, reason: avoid collision after fix types in other method */
    void addFixed642(j1 r2, int r3, long r4) {
        r2.storeField(WireFormat.makeTag(r3, 1), Long.valueOf(r4));
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void addFixed64(j1 r1, int r2, long r3) {
        addFixed642(r1, r2, r3);
    }

    /* JADX INFO: renamed from: addGroup, reason: avoid collision after fix types in other method */
    void addGroup2(j1 r2, int r3, j1 r4) {
        r2.storeField(WireFormat.makeTag(r3, 3), r4);
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void addGroup(j1 r1, int r2, j1 r3) {
        addGroup2(r1, r2, r3);
    }

    /* JADX INFO: renamed from: addLengthDelimited, reason: avoid collision after fix types in other method */
    void addLengthDelimited2(j1 r2, int r3, ByteString r4) {
        r2.storeField(WireFormat.makeTag(r3, 2), r4);
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void addLengthDelimited(j1 r1, int r2, ByteString r3) {
        addLengthDelimited2(r1, r2, r3);
    }

    /* JADX INFO: renamed from: addVarint, reason: avoid collision after fix types in other method */
    void addVarint2(j1 r2, int r3, long r4) {
        r2.storeField(WireFormat.makeTag(r3, 0), Long.valueOf(r4));
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void addVarint(j1 r1, int r2, long r3) {
        addVarint2(r1, r2, r3);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.protobuf.i1
    j1 getBuilderFromMessage(Object r3) {
        j1 r0 = getFromMessage(r3);
        if (r0 != j1.getDefaultInstance()) goto L6;
        j1 r1 = j1.newInstance();
        setToMessage2(r3, r1);
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ j1 getBuilderFromMessage(Object r1) {
        return getBuilderFromMessage(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.protobuf.i1
    j1 getFromMessage(Object r1) {
        return ((GeneratedMessageLite) r1).unknownFields;
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ j1 getFromMessage(Object r1) {
        return getFromMessage(r1);
    }

    /* JADX INFO: renamed from: getSerializedSize, reason: avoid collision after fix types in other method */
    int getSerializedSize2(j1 r1) {
        return r1.getSerializedSize();
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ int getSerializedSize(j1 r1) {
        return getSerializedSize2(r1);
    }

    /* JADX INFO: renamed from: getSerializedSizeAsMessageSet, reason: avoid collision after fix types in other method */
    int getSerializedSizeAsMessageSet2(j1 r1) {
        return r1.getSerializedSizeAsMessageSet();
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ int getSerializedSizeAsMessageSet(j1 r1) {
        return getSerializedSizeAsMessageSet2(r1);
    }

    @Override // com.google.protobuf.i1
    void makeImmutable(Object r1) {
        getFromMessage(r1).makeImmutable();
    }

    /* JADX INFO: renamed from: merge, reason: avoid collision after fix types in other method */
    j1 merge2(j1 r2, j1 r3) {
        if (j1.getDefaultInstance().equals(r3) == false) goto L6;
        return r2;
    L6:
        if (j1.getDefaultInstance().equals(r2) == false) goto L10;
        return j1.mutableCopyOf(r2, r3);
    L10:
        return r2.mergeFrom(r3);
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ j1 merge(j1 r1, j1 r2) {
        return merge2(r1, r2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.protobuf.i1
    j1 newBuilder() {
        return j1.newInstance();
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ j1 newBuilder() {
        return newBuilder();
    }

    /* JADX INFO: renamed from: setBuilderToMessage, reason: avoid collision after fix types in other method */
    void setBuilderToMessage2(Object r1, j1 r2) {
        setToMessage2(r1, r2);
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void setBuilderToMessage(Object r1, j1 r2) {
        setBuilderToMessage2(r1, r2);
    }

    /* JADX INFO: renamed from: setToMessage, reason: avoid collision after fix types in other method */
    void setToMessage2(Object r1, j1 r2) {
        ((GeneratedMessageLite) r1).unknownFields = r2;
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void setToMessage(Object r1, j1 r2) {
        setToMessage2(r1, r2);
    }

    @Override // com.google.protobuf.i1
    boolean shouldDiscardUnknownFields(b1 r1) {
        return false;
    }

    /* JADX INFO: renamed from: toImmutable, reason: avoid collision after fix types in other method */
    j1 toImmutable2(j1 r1) {
        r1.makeImmutable();
        return r1;
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ j1 toImmutable(j1 r1) {
        return toImmutable2(r1);
    }

    /* JADX INFO: renamed from: writeAsMessageSetTo, reason: avoid collision after fix types in other method */
    void writeAsMessageSetTo2(j1 r1, Writer r2) throws IOException {
        r1.writeAsMessageSetTo(r2);
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void writeAsMessageSetTo(j1 r1, Writer r2) throws IOException {
        writeAsMessageSetTo2(r1, r2);
    }

    /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
    void writeTo2(j1 r1, Writer r2) throws IOException {
        r1.writeTo(r2);
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ void writeTo(j1 r1, Writer r2) throws IOException {
        writeTo2(r1, r2);
    }
}
