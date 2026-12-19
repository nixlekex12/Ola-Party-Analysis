package com.google.protobuf;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface c0 extends z0 {
    void add(ByteString r1);

    void add(byte[] r1);

    boolean addAllByteArray(Collection<byte[]> r1);

    boolean addAllByteString(Collection<? extends ByteString> r1);

    List<byte[]> asByteArrayList();

    @Override // com.google.protobuf.z0
    /* synthetic */ List<ByteString> asByteStringList();

    byte[] getByteArray(int r1);

    ByteString getByteString(int r1);

    Object getRaw(int r1);

    List<?> getUnderlyingElements();

    c0 getUnmodifiableView();

    void mergeFrom(c0 r1);

    void set(int r1, ByteString r2);

    void set(int r1, byte[] r2);
}
