package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public interface m0 extends n0 {

    public interface a extends n0, Cloneable {
        m0 build();

        m0 buildPartial();

        a clear();

        a clone();

        @Override // com.google.protobuf.n0
        /* synthetic */ m0 getDefaultInstanceForType();

        @Override // com.google.protobuf.n0
        /* synthetic */ boolean isInitialized();

        boolean mergeDelimitedFrom(InputStream r1) throws IOException;

        boolean mergeDelimitedFrom(InputStream r1, o r2) throws IOException;

        a mergeFrom(ByteString r1) throws InvalidProtocolBufferException;

        a mergeFrom(ByteString r1, o r2) throws InvalidProtocolBufferException;

        a mergeFrom(i r1) throws IOException;

        a mergeFrom(i r1, o r2) throws IOException;

        a mergeFrom(m0 r1);

        a mergeFrom(InputStream r1) throws IOException;

        a mergeFrom(InputStream r1, o r2) throws IOException;

        a mergeFrom(byte[] r1) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] r1, o r2) throws InvalidProtocolBufferException;
    }

    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    v0<? extends m0> getParserForType();

    int getSerializedSize();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeDelimitedTo(OutputStream r1) throws IOException;

    void writeTo(CodedOutputStream r1) throws IOException;

    void writeTo(OutputStream r1) throws IOException;
}
