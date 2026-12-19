package com.google.common.hash;

import com.google.common.base.o;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MessageDigestHashFunction extends com.google.common.hash.b implements Serializable {
    private final int bytes;
    private final MessageDigest prototype;
    private final boolean supportsClone;
    private final String toString;

    private static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final String algorithmName;
        private final int bytes;
        private final String toString;

        private SerializedForm(String r1, int r2, String r3) {
            this.algorithmName = r1;
            this.bytes = r2;
            this.toString = r3;
        }

        /* synthetic */ SerializedForm(String r1, int r2, String r3, a r4) {
            this(r1, r2, r3);
        }

        private Object readResolve() {
            return new MessageDigestHashFunction(this.algorithmName, this.bytes, this.toString);
        }
    }

    static /* synthetic */ class a {
    }

    private static final class b extends com.google.common.hash.a {
        private final MessageDigest b;
        private final int c;
        private boolean d;

        private b(MessageDigest r1, int r2) {
            this.b = r1;
            this.c = r2;
        }

        /* synthetic */ b(MessageDigest r1, int r2, a r3) {
            this(r1, r2);
        }

        private void q() {
            o.w(!this.d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.f
        public HashCode f() {
            q();
            this.d = true;
            if (this.c != this.b.getDigestLength()) goto L6;
            return HashCode.fromBytesNoCopy(this.b.digest());
        L6:
            return HashCode.fromBytesNoCopy(Arrays.copyOf(this.b.digest(), this.c));
        }

        @Override // com.google.common.hash.a
        protected void m(byte r2) {
            q();
            this.b.update(r2);
        }

        @Override // com.google.common.hash.a
        protected void n(ByteBuffer r2) {
            q();
            this.b.update(r2);
        }

        @Override // com.google.common.hash.a
        protected void p(byte[] r2, int r3, int r4) {
            q();
            this.b.update(r2, r3, r4);
        }
    }

    MessageDigestHashFunction(String r3, int r4, String r5) {
        this.toString = (String) o.p(r5);
        MessageDigest r6 = getMessageDigest(r3);
        this.prototype = r6;
        int r7 = r6.getDigestLength();
        if (r4 < 4) goto L6;
        if (r4 > r7) goto L6;
        boolean r0 = true;
    L7:
        o.g(r0, "bytes (%s) must be >= 4 and < %s", r4, r7);
        this.bytes = r4;
        this.supportsClone = supportsClone(r6);
        return;
    L6:
        r0 = false;
        goto L7
    }

    MessageDigestHashFunction(String r2, String r3) {
        MessageDigest r4 = getMessageDigest(r2);
        this.prototype = r4;
        this.bytes = r4.getDigestLength();
        this.toString = (String) o.p(r3);
        this.supportsClone = supportsClone(r4);
    }

    private static MessageDigest getMessageDigest(String r1) {
        return MessageDigest.getInstance(r1);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    private static boolean supportsClone(MessageDigest r0) {
        r0.clone();     // Catch: CloneNotSupportedException -> L5
        return true;
    L5:
        return false;
    }

    public int bits() {
        return this.bytes * 8;
    }

    @Override // com.google.common.hash.e
    public f newHasher() {
        a r1 = null;
        if (this.supportsClone == false) goto L7;
        return new b((MessageDigest) this.prototype.clone(), this.bytes, r1);
    L7:
        return new b(getMessageDigest(this.prototype.getAlgorithm()), this.bytes, r1);
    }

    public String toString() {
        return this.toString;
    }

    Object writeReplace() {
        return new SerializedForm(this.prototype.getAlgorithm(), this.bytes, this.toString, null);
    }
}
