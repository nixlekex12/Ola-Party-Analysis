package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
public final class Hashing {
    static final int a = 0;

    @Immutable
    static abstract enum ChecksumType extends Enum<ChecksumType> implements g<Checksum> {
        private static final /* synthetic */ ChecksumType[] $VALUES = null;
        public static final ChecksumType ADLER_32 = null;
        public static final ChecksumType CRC_32 = null;
        public final e hashFunction;

        private static /* synthetic */ ChecksumType[] $values() {
            return new ChecksumType[]{CRC_32, ADLER_32};
        }

        static {
            final String r1 = "CRC_32";
            final int r2 = 0;
            final String r3 = "Hashing.crc32()";
            CRC_32 = new AnonymousClass1(r1, r2, r3);
            final String r4 = "ADLER_32";
            final int r5 = 1;
            final String r6 = "Hashing.adler32()";
            ADLER_32 = new AnonymousClass2(r4, r5, r6);
            $VALUES = $values();
        }

        private ChecksumType(String r1, int r2, String r3) {
            super(r1, r2);
            this.hashFunction = new ChecksumHashFunction(this, 32, r3);
        }

        /* synthetic */ ChecksumType(String r1, int r2, String r3, a r4) {
            this(r1, r2, r3);
        }

        public static ChecksumType valueOf(String r1) {
            return (ChecksumType) Enum.valueOf(ChecksumType.class, r1);
        }

        public static ChecksumType[] values() {
            return (ChecksumType[]) $VALUES.clone();
        }

        @Override // com.google.common.base.s
        @CanIgnoreReturnValue
        @com.google.common.base.ParametricNullness
        public abstract /* synthetic */ Object get();
    }

    static /* synthetic */ class a {
    }

    static {
        a = (int) System.currentTimeMillis();
    }

    public static e a() {
        return Murmur3_128HashFunction.MURMUR3_128;
    }
}
