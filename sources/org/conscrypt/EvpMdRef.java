package org.conscrypt;

import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
final class EvpMdRef {

    static final class MD5 {
        static final long EVP_MD = 0;
        static final int SIZE_BYTES = 0;

        static {
            long r0 = NativeCrypto.EVP_get_digestbyname("md5");
            EVP_MD = r0;
            SIZE_BYTES = NativeCrypto.EVP_MD_size(r0);
        }

        private MD5() {
        }
    }

    static final class SHA1 {
        static final long EVP_MD = 0;
        static final int SIZE_BYTES = 0;

        static {
            long r0 = NativeCrypto.EVP_get_digestbyname("sha1");
            EVP_MD = r0;
            SIZE_BYTES = NativeCrypto.EVP_MD_size(r0);
        }

        private SHA1() {
        }
    }

    static final class SHA224 {
        static final long EVP_MD = 0;
        static final int SIZE_BYTES = 0;

        static {
            long r0 = NativeCrypto.EVP_get_digestbyname("sha224");
            EVP_MD = r0;
            SIZE_BYTES = NativeCrypto.EVP_MD_size(r0);
        }

        private SHA224() {
        }
    }

    static final class SHA256 {
        static final long EVP_MD = 0;
        static final int SIZE_BYTES = 0;

        static {
            long r0 = NativeCrypto.EVP_get_digestbyname("sha256");
            EVP_MD = r0;
            SIZE_BYTES = NativeCrypto.EVP_MD_size(r0);
        }

        private SHA256() {
        }
    }

    static final class SHA384 {
        static final long EVP_MD = 0;
        static final int SIZE_BYTES = 0;

        static {
            long r0 = NativeCrypto.EVP_get_digestbyname("sha384");
            EVP_MD = r0;
            SIZE_BYTES = NativeCrypto.EVP_MD_size(r0);
        }

        private SHA384() {
        }
    }

    static final class SHA512 {
        static final long EVP_MD = 0;
        static final int SIZE_BYTES = 0;

        static {
            long r0 = NativeCrypto.EVP_get_digestbyname("sha512");
            EVP_MD = r0;
            SIZE_BYTES = NativeCrypto.EVP_MD_size(r0);
        }

        private SHA512() {
        }
    }

    private EvpMdRef() {
    }

    static int getDigestSizeBytesByJcaDigestAlgorithmStandardName(String r3) throws NoSuchAlgorithmException {
        String r0 = r3.toUpperCase(Locale.US);
        if ("SHA-256".equals(r0) == false) goto L7;
        return SHA256.SIZE_BYTES;
    L7:
        if ("SHA-512".equals(r0) == false) goto L11;
        return SHA512.SIZE_BYTES;
    L11:
        if ("SHA-1".equals(r0) == false) goto L15;
        return SHA1.SIZE_BYTES;
    L15:
        if ("SHA-384".equals(r0) == false) goto L19;
        return SHA384.SIZE_BYTES;
    L19:
        if ("SHA-224".equals(r0) == false) goto L23;
        return SHA224.SIZE_BYTES;
    L23:
        throw new NoSuchAlgorithmException("Unsupported algorithm: " + r3);
    }

    static long getEVP_MDByJcaDigestAlgorithmStandardName(String r3) throws NoSuchAlgorithmException {
        String r0 = r3.toUpperCase(Locale.US);
        if ("SHA-256".equals(r0) == false) goto L7;
        return SHA256.EVP_MD;
    L7:
        if ("SHA-512".equals(r0) == false) goto L11;
        return SHA512.EVP_MD;
    L11:
        if ("SHA-1".equals(r0) == false) goto L15;
        return SHA1.EVP_MD;
    L15:
        if ("SHA-384".equals(r0) == false) goto L19;
        return SHA384.EVP_MD;
    L19:
        if ("SHA-224".equals(r0) == false) goto L23;
        return SHA224.EVP_MD;
    L23:
        throw new NoSuchAlgorithmException("Unsupported algorithm: " + r3);
    }

    static String getJcaDigestAlgorithmStandardName(String r2) {
        String r3 = r2.toUpperCase(Locale.US);
        String r0 = "SHA-256";
        if ("SHA-256".equals(r3) == false) goto L5;
    L29:
        return r0;
    L5:
        if ("2.16.840.1.101.3.4.2.1".equals(r3) == true) goto L29;
        r0 = "SHA-512";
        if ("SHA-512".equals(r3) == true) goto L29;
        if ("2.16.840.1.101.3.4.2.3".equals(r3) == true) goto L29;
        r0 = "SHA-1";
        if ("SHA-1".equals(r3) == true) goto L29;
        if ("1.3.14.3.2.26".equals(r3) == true) goto L29;
        r0 = "SHA-384";
        if ("SHA-384".equals(r3) == true) goto L29;
        if ("2.16.840.1.101.3.4.2.2".equals(r3) == true) goto L29;
        r0 = "SHA-224";
        if ("SHA-224".equals(r3) == true) goto L29;
        if ("2.16.840.1.101.3.4.2.4".equals(r3) == true) goto L29;
        return null;
    }

    static String getJcaDigestAlgorithmStandardNameFromEVP_MD(long r3) {
        if (r3 != MD5.EVP_MD) goto L7;
        return "MD5";
    L7:
        if (r3 != SHA1.EVP_MD) goto L11;
        return "SHA-1";
    L11:
        if (r3 != SHA224.EVP_MD) goto L15;
        return "SHA-224";
    L15:
        if (r3 != SHA256.EVP_MD) goto L19;
        return "SHA-256";
    L19:
        if (r3 != SHA384.EVP_MD) goto L23;
        return "SHA-384";
    L23:
        if (r3 != SHA512.EVP_MD) goto L27;
        return "SHA-512";
    L27:
        throw new IllegalArgumentException("Unknown EVP_MD reference");
    }
}
