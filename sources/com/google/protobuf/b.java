package com.google.protobuf;

import com.google.protobuf.m0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<MessageType extends m0> implements v0<MessageType> {
    private static final o EMPTY_REGISTRY = null;

    static {
        EMPTY_REGISTRY = o.getEmptyRegistry();
    }

    public b() {
    }

    private MessageType checkMessageInitialized(MessageType r2) throws InvalidProtocolBufferException {
        if (r2 != null) goto L4;
    L8:
        return r2;
    L4:
        if (r2.isInitialized() == true) goto L8;
        throw newUninitializedMessageException(r2).asInvalidProtocolBufferException().setUnfinishedMessage(r2);
    }

    private UninitializedMessageException newUninitializedMessageException(MessageType r2) {
        if ((r2 instanceof a) == false) goto L7;
        return ((a) r2).newUninitializedMessageException();
    L7:
        return new UninitializedMessageException(r2);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseDelimitedFrom(InputStream r2) throws InvalidProtocolBufferException {
        return (MessageType) parseDelimitedFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseDelimitedFrom(InputStream r1, o r2) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(parsePartialDelimitedFrom(r1, r2));
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseDelimitedFrom(InputStream r1) throws InvalidProtocolBufferException {
        return parseDelimitedFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseDelimitedFrom(InputStream r1, o r2) throws InvalidProtocolBufferException {
        return parseDelimitedFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(ByteString r2) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(parsePartialFrom(r1, r2));
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(i r2) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(i r1, o r2) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized((m0) parsePartialFrom(r1, r2));
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(InputStream r2) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(InputStream r1, o r2) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(parsePartialFrom(r1, r2));
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(ByteBuffer r2) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(ByteBuffer r2, o r3) throws InvalidProtocolBufferException {
        i r4 = i.newInstance(r2);     // Catch: InvalidProtocolBufferException -> L10
        m0 r5 = (m0) parsePartialFrom(r4, r3);     // Catch: InvalidProtocolBufferException -> L10
        r4.checkLastTagWas(0);     // Catch: InvalidProtocolBufferException -> L7
    L6:
        return (MessageType) checkMessageInitialized(r5);
    L7:
        e = move-exception;
        throw e.setUnfinishedMessage(r5);     // Catch: InvalidProtocolBufferException -> L10
    L10:
        e = move-exception;
        throw e;
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(byte[] r2) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(byte[] r2, int r3, int r4) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r2, r3, r4, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(parsePartialFrom(r1, r2, r3, r4));
    }

    @Override // com.google.protobuf.v0
    public MessageType parseFrom(byte[] r3, o r4) throws InvalidProtocolBufferException {
        return (MessageType) parseFrom(r3, 0, r3.length, r4);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return parseFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(i r1) throws InvalidProtocolBufferException {
        return parseFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(i r1, o r2) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(InputStream r1) throws InvalidProtocolBufferException {
        return parseFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(InputStream r1, o r2) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return parseFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return parseFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2, r3);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2, r3, r4);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return parseFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialDelimitedFrom(InputStream r2) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialDelimitedFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialDelimitedFrom(InputStream r3, o r4) throws InvalidProtocolBufferException {
        int r0 = r3.read();     // Catch: IOException -> L9
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        return (MessageType) parsePartialFrom(new a.AbstractC0387a.C0388a(r3, i.readRawVarint32(r0, r3)), r4);
    L9:
        e = move-exception;
        throw new InvalidProtocolBufferException(e);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialDelimitedFrom(InputStream r1) throws InvalidProtocolBufferException {
        return parsePartialDelimitedFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialDelimitedFrom(InputStream r1, o r2) throws InvalidProtocolBufferException {
        return parsePartialDelimitedFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(ByteString r2) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(ByteString r2, o r3) throws InvalidProtocolBufferException {
        i r4 = r2.newCodedInput();     // Catch: InvalidProtocolBufferException -> L9
        MessageType r5 = (MessageType) parsePartialFrom(r4, r3);     // Catch: InvalidProtocolBufferException -> L9
        r4.checkLastTagWas(0);     // Catch: InvalidProtocolBufferException -> L6
        return r5;
    L6:
        e = move-exception;
        throw e.setUnfinishedMessage(r5);     // Catch: InvalidProtocolBufferException -> L9
    L9:
        e = move-exception;
        throw e;
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(i r2) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(InputStream r2) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(r2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(InputStream r2, o r3) throws InvalidProtocolBufferException {
        i r4 = i.newInstance(r2);
        MessageType r5 = (MessageType) parsePartialFrom(r4, r3);
        r4.checkLastTagWas(0);     // Catch: InvalidProtocolBufferException -> L5
        return r5;
    L5:
        e = move-exception;
        throw e.setUnfinishedMessage(r5);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(byte[] r4) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(r4, 0, r4.length, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(byte[] r2, int r3, int r4) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(r2, r3, r4, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
        i r5 = i.newInstance(r1, r2, r3);     // Catch: InvalidProtocolBufferException -> L9
        MessageType r6 = (MessageType) parsePartialFrom(r5, r4);     // Catch: InvalidProtocolBufferException -> L9
        r5.checkLastTagWas(0);     // Catch: InvalidProtocolBufferException -> L6
        return r6;
    L6:
        e = move-exception;
        throw e.setUnfinishedMessage(r6);     // Catch: InvalidProtocolBufferException -> L9
    L9:
        e = move-exception;
        throw e;
    }

    @Override // com.google.protobuf.v0
    public MessageType parsePartialFrom(byte[] r3, o r4) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(r3, 0, r3.length, r4);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(ByteString r1) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(i r1) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public abstract /* synthetic */ MessageType parsePartialFrom(i r1, o r2) throws InvalidProtocolBufferException;

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(InputStream r1) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(InputStream r1, o r2) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1, r2);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(byte[] r1) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1, r2, r3);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1, r2, r3, r4);
    }

    @Override // com.google.protobuf.v0
    public /* bridge */ /* synthetic */ Object parsePartialFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return parsePartialFrom(r1, r2);
    }
}
