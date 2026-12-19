package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public interface v0<MessageType> {
    MessageType parseDelimitedFrom(InputStream r1) throws InvalidProtocolBufferException;

    MessageType parseDelimitedFrom(InputStream r1, o r2) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteString r1) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException;

    MessageType parseFrom(i r1) throws InvalidProtocolBufferException;

    MessageType parseFrom(i r1, o r2) throws InvalidProtocolBufferException;

    MessageType parseFrom(InputStream r1) throws InvalidProtocolBufferException;

    MessageType parseFrom(InputStream r1, o r2) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r1) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException;

    MessageType parsePartialDelimitedFrom(InputStream r1) throws InvalidProtocolBufferException;

    MessageType parsePartialDelimitedFrom(InputStream r1, o r2) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(ByteString r1) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(ByteString r1, o r2) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(i r1) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(i r1, o r2) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(InputStream r1) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(InputStream r1, o r2) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r1) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r1, o r2) throws InvalidProtocolBufferException;
}
