package com.google.protobuf;

import com.google.protobuf.t.c;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
abstract class p<T extends t.c<T>> {
    p() {
    }

    abstract int extensionNumber(Map.Entry<?, ?> r1);

    abstract Object findExtensionByNumber(o r1, m0 r2, int r3);

    abstract t<T> getExtensions(Object r1);

    abstract t<T> getMutableExtensions(Object r1);

    abstract boolean hasExtensions(m0 r1);

    abstract void makeImmutable(Object r1);

    abstract <UT, UB> UB parseExtension(Object r1, b1 r2, Object r3, o r4, t<T> r5, UB r6, i1<UT, UB> r7) throws IOException;

    abstract void parseLengthPrefixedMessageSetItem(b1 r1, Object r2, o r3, t<T> r4) throws IOException;

    abstract void parseMessageSetItem(ByteString r1, Object r2, o r3, t<T> r4) throws IOException;

    abstract void serializeExtension(Writer r1, Map.Entry<?, ?> r2) throws IOException;

    abstract void setExtensions(Object r1, t<T> r2);
}
