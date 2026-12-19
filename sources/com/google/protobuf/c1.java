package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
interface c1<T> {
    boolean equals(T r1, T r2);

    int getSerializedSize(T r1);

    int hashCode(T r1);

    boolean isInitialized(T r1);

    void makeImmutable(T r1);

    void mergeFrom(T r1, b1 r2, o r3) throws IOException;

    void mergeFrom(T r1, T r2);

    void mergeFrom(T r1, byte[] r2, int r3, int r4, e.b r5) throws IOException;

    T newInstance();

    void writeTo(T r1, Writer r2) throws IOException;
}
