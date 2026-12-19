package org.conscrypt;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.net.ssl.SSLException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
public final class NativeCrypto {
    static final String[] DEFAULT_PROTOCOLS = null;
    static final String[] DEFAULT_PSK_CIPHER_SUITES = null;
    static final String[] DEFAULT_X509_CIPHER_SUITES = null;
    private static final boolean HAS_AES_HARDWARE = false;
    private static final Set<String> SUPPORTED_LEGACY_CIPHER_SUITES_SET = null;
    private static final String[] SUPPORTED_PROTOCOLS = null;
    private static final String[] SUPPORTED_TLS_1_2_CIPHER_SUITES = null;
    static final Set<String> SUPPORTED_TLS_1_2_CIPHER_SUITES_SET = null;
    static final String[] SUPPORTED_TLS_1_3_CIPHER_SUITES = null;
    static final Set<String> SUPPORTED_TLS_1_3_CIPHER_SUITES_SET = null;
    static final String[] TLSV11_PROTOCOLS = null;
    static final String[] TLSV12_PROTOCOLS = null;
    static final String[] TLSV13_PROTOCOLS = null;
    static final String[] TLSV1_PROTOCOLS = null;
    private static final UnsatisfiedLinkError loadError = null;

    private static class Range {
        public final String max;
        public final String min;

        public Range(String r1, String r2) {
            this.min = r1;
            this.max = r2;
        }
    }

    interface SSLHandshakeCallbacks {
        void clientCertificateRequested(byte[] r1, int[] r2, byte[][] r3) throws CertificateEncodingException, SSLException;

        int clientPSKKeyRequested(String r1, byte[] r2, byte[] r3);

        void onNewSessionEstablished(long r1);

        void onSSLStateChange(int r1, int r2);

        int selectApplicationProtocol(byte[] r1);

        void serverCertificateRequested() throws IOException;

        int serverPSKKeyRequested(String r1, String r2, byte[] r3);

        long serverSessionRequested(byte[] r1);

        void verifyCertificateChain(byte[][] r1, String r2) throws CertificateException;
    }

    static {
        NativeCryptoJni.init();     // Catch: UnsatisfiedLinkError -> L4
        clinit();     // Catch: UnsatisfiedLinkError -> L4
        e = null;
    L5:
        loadError = e;
        String[] r1 = {"TLS_AES_128_GCM_SHA256", "TLS_AES_256_GCM_SHA384", "TLS_CHACHA20_POLY1305_SHA256"};
        SUPPORTED_TLS_1_3_CIPHER_SUITES = r1;
        SUPPORTED_TLS_1_2_CIPHER_SUITES_SET = new HashSet();
        SUPPORTED_LEGACY_CIPHER_SUITES_SET = new HashSet();
        SUPPORTED_TLS_1_3_CIPHER_SUITES_SET = new HashSet(Arrays.asList(r1));
        boolean r2 = false;
        if (e != null) goto L18;
        String[] r0 = get_cipher_names("ALL:!DHE");
        int r3 = r0.length;
        if ((r3 % 2) != 0) goto L17;
        int r4 = r3 / 2;
        SUPPORTED_TLS_1_2_CIPHER_SUITES = new String[r4 + 2];
        int r5 = 0;
    L10:
        if (r5 >= r3) goto L12;
        String r6 = cipherSuiteToJava(r0[r5]);
        SUPPORTED_TLS_1_2_CIPHER_SUITES[r5 / 2] = r6;
        SUPPORTED_TLS_1_2_CIPHER_SUITES_SET.add(r6);
        SUPPORTED_LEGACY_CIPHER_SUITES_SET.add(r0[r5 + 1]);
        r5 = r5 + 2;
        goto L10
    L12:
        String[] r7 = SUPPORTED_TLS_1_2_CIPHER_SUITES;
        r7[r4] = "TLS_EMPTY_RENEGOTIATION_INFO_SCSV";
        r7[r4 + 1] = "TLS_FALLBACK_SCSV";
        if (EVP_has_aes_hardware() != 1) goto L15;
        r2 = true;
    L15:
        HAS_AES_HARDWARE = r2;
    L20:
        if (HAS_AES_HARDWARE == false) goto L22;
        String r8 = "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256";
        String r9 = "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384";
        String r10 = "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256";
        String r11 = "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256";
        String r12 = "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384";
        String r13 = "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256";
    L23:
        DEFAULT_X509_CIPHER_SUITES = new String[]{r8, r9, r10, r11, r12, r13, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_256_GCM_SHA384", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA"};
        DEFAULT_PSK_CIPHER_SUITES = new String[]{"TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", "TLS_PSK_WITH_AES_128_CBC_SHA", "TLS_PSK_WITH_AES_256_CBC_SHA"};
        String[] r14 = {"TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"};
        TLSV13_PROTOCOLS = r14;
        String[] r15 = {"TLSv1", "TLSv1.1", "TLSv1.2"};
        TLSV12_PROTOCOLS = r15;
        TLSV11_PROTOCOLS = r15;
        TLSV1_PROTOCOLS = r15;
        DEFAULT_PROTOCOLS = r14;
        SUPPORTED_PROTOCOLS = new String[]{"TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"};
        return;
    L22:
        r8 = "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256";
        r9 = "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256";
        r10 = "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384";
        r11 = "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256";
        r12 = "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256";
        r13 = "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384";
        goto L23
    L17:
        throw new IllegalArgumentException("Invalid cipher list returned by get_cipher_names");
    L18:
        HAS_AES_HARDWARE = false;
        SUPPORTED_TLS_1_2_CIPHER_SUITES = new String[0];
    L4:
        e = e;
        goto L5
    }

    public NativeCrypto() {
    }

    static native void ASN1_TIME_to_Calendar(long r0, Calendar r2) throws OpenSSLX509CertificateFactory.ParsingException;

    static native byte[] ASN1_seq_pack_X509(long[] r0);

    static native long[] ASN1_seq_unpack_X509_bio(long r0) throws OpenSSLX509CertificateFactory.ParsingException;

    static native void BIO_free_all(long r0);

    static native int BIO_read(long r0, byte[] r2) throws IOException;

    static native void BIO_write(long r0, byte[] r2, int r3, int r4) throws IOException, IndexOutOfBoundsException;

    static native int ECDH_compute_key(byte[] r0, int r1, NativeRef.EVP_PKEY r2, NativeRef.EVP_PKEY r3) throws InvalidKeyException, IndexOutOfBoundsException;

    static native int ECDSA_sign(byte[] r0, byte[] r1, NativeRef.EVP_PKEY r2);

    static native int ECDSA_size(NativeRef.EVP_PKEY r0);

    static native int ECDSA_verify(byte[] r0, byte[] r1, NativeRef.EVP_PKEY r2);

    static native void EC_GROUP_clear_free(long r0);

    static native byte[] EC_GROUP_get_cofactor(NativeRef.EC_GROUP r0);

    static native byte[][] EC_GROUP_get_curve(NativeRef.EC_GROUP r0);

    static native String EC_GROUP_get_curve_name(NativeRef.EC_GROUP r0);

    static native int EC_GROUP_get_degree(NativeRef.EC_GROUP r0);

    static native long EC_GROUP_get_generator(NativeRef.EC_GROUP r0);

    static native byte[] EC_GROUP_get_order(NativeRef.EC_GROUP r0);

    static native long EC_GROUP_new_arbitrary(byte[] r0, byte[] r1, byte[] r2, byte[] r3, byte[] r4, byte[] r5, int r6);

    static native long EC_GROUP_new_by_curve_name(String r0);

    static native long EC_KEY_generate_key(NativeRef.EC_GROUP r0);

    static native long EC_KEY_get1_group(NativeRef.EVP_PKEY r0);

    static native byte[] EC_KEY_get_private_key(NativeRef.EVP_PKEY r0);

    static native long EC_KEY_get_public_key(NativeRef.EVP_PKEY r0);

    static native byte[] EC_KEY_marshal_curve_name(NativeRef.EC_GROUP r0) throws IOException;

    static native long EC_KEY_parse_curve_name(byte[] r0) throws IOException;

    static native void EC_POINT_clear_free(long r0);

    static native byte[][] EC_POINT_get_affine_coordinates(NativeRef.EC_GROUP r0, NativeRef.EC_POINT r1);

    static native long EC_POINT_new(NativeRef.EC_GROUP r0);

    static native void EC_POINT_set_affine_coordinates(NativeRef.EC_GROUP r0, NativeRef.EC_POINT r1, byte[] r2, byte[] r3);

    static native int ENGINE_SSL_do_handshake(long r0, NativeSsl r2, SSLHandshakeCallbacks r3) throws IOException;

    static native void ENGINE_SSL_force_read(long r0, NativeSsl r2, SSLHandshakeCallbacks r3) throws IOException;

    static native int ENGINE_SSL_read_BIO_direct(long r0, NativeSsl r2, long r3, long r5, int r7, SSLHandshakeCallbacks r8) throws IOException;

    static native int ENGINE_SSL_read_BIO_heap(long r0, NativeSsl r2, long r3, byte[] r5, int r6, int r7, SSLHandshakeCallbacks r8) throws IOException, IndexOutOfBoundsException;

    static native int ENGINE_SSL_read_direct(long r0, NativeSsl r2, long r3, int r5, SSLHandshakeCallbacks r6) throws IOException, CertificateException;

    static native void ENGINE_SSL_shutdown(long r0, NativeSsl r2, SSLHandshakeCallbacks r3) throws IOException;

    static native int ENGINE_SSL_write_BIO_direct(long r0, NativeSsl r2, long r3, long r5, int r7, SSLHandshakeCallbacks r8) throws IOException;

    static native int ENGINE_SSL_write_BIO_heap(long r0, NativeSsl r2, long r3, byte[] r5, int r6, int r7, SSLHandshakeCallbacks r8) throws IOException, IndexOutOfBoundsException;

    static native int ENGINE_SSL_write_direct(long r0, NativeSsl r2, long r3, int r5, SSLHandshakeCallbacks r6) throws IOException;

    static native int EVP_AEAD_CTX_open(long r0, byte[] r2, int r3, byte[] r4, int r5, byte[] r6, byte[] r7, int r8, int r9, byte[] r10) throws ShortBufferException, BadPaddingException;

    static native int EVP_AEAD_CTX_open_buf(long r0, byte[] r2, int r3, ByteBuffer r4, byte[] r5, ByteBuffer r6, byte[] r7) throws ShortBufferException, BadPaddingException;

    static native int EVP_AEAD_CTX_seal(long r0, byte[] r2, int r3, byte[] r4, int r5, byte[] r6, byte[] r7, int r8, int r9, byte[] r10) throws ShortBufferException, BadPaddingException;

    static native int EVP_AEAD_CTX_seal_buf(long r0, byte[] r2, int r3, ByteBuffer r4, byte[] r5, ByteBuffer r6, byte[] r7) throws ShortBufferException, BadPaddingException;

    static native int EVP_AEAD_max_overhead(long r0);

    static native int EVP_AEAD_nonce_length(long r0);

    static native int EVP_CIPHER_CTX_block_size(NativeRef.EVP_CIPHER_CTX r0);

    static native void EVP_CIPHER_CTX_free(long r0);

    static native long EVP_CIPHER_CTX_new();

    static native void EVP_CIPHER_CTX_set_key_length(NativeRef.EVP_CIPHER_CTX r0, int r1);

    static native void EVP_CIPHER_CTX_set_padding(NativeRef.EVP_CIPHER_CTX r0, boolean r1);

    static native int EVP_CIPHER_iv_length(long r0);

    static native int EVP_CipherFinal_ex(NativeRef.EVP_CIPHER_CTX r0, byte[] r1, int r2) throws BadPaddingException, IllegalBlockSizeException;

    static native void EVP_CipherInit_ex(NativeRef.EVP_CIPHER_CTX r0, long r1, byte[] r3, byte[] r4, boolean r5);

    static native int EVP_CipherUpdate(NativeRef.EVP_CIPHER_CTX r0, byte[] r1, int r2, byte[] r3, int r4, int r5) throws IndexOutOfBoundsException;

    static native int EVP_DigestFinal_ex(NativeRef.EVP_MD_CTX r0, byte[] r1, int r2);

    static native int EVP_DigestInit_ex(NativeRef.EVP_MD_CTX r0, long r1);

    static native byte[] EVP_DigestSignFinal(NativeRef.EVP_MD_CTX r0);

    static native long EVP_DigestSignInit(NativeRef.EVP_MD_CTX r0, long r1, NativeRef.EVP_PKEY r3);

    static native void EVP_DigestSignUpdate(NativeRef.EVP_MD_CTX r0, byte[] r1, int r2, int r3);

    static native void EVP_DigestSignUpdateDirect(NativeRef.EVP_MD_CTX r0, long r1, int r3);

    static native void EVP_DigestUpdate(NativeRef.EVP_MD_CTX r0, byte[] r1, int r2, int r3);

    static native void EVP_DigestUpdateDirect(NativeRef.EVP_MD_CTX r0, long r1, int r3);

    static native boolean EVP_DigestVerifyFinal(NativeRef.EVP_MD_CTX r0, byte[] r1, int r2, int r3) throws IndexOutOfBoundsException;

    static native long EVP_DigestVerifyInit(NativeRef.EVP_MD_CTX r0, long r1, NativeRef.EVP_PKEY r3);

    static native void EVP_DigestVerifyUpdate(NativeRef.EVP_MD_CTX r0, byte[] r1, int r2, int r3);

    static native void EVP_DigestVerifyUpdateDirect(NativeRef.EVP_MD_CTX r0, long r1, int r3);

    static native void EVP_MD_CTX_cleanup(NativeRef.EVP_MD_CTX r0);

    static native int EVP_MD_CTX_copy_ex(NativeRef.EVP_MD_CTX r0, NativeRef.EVP_MD_CTX r1);

    static native long EVP_MD_CTX_create();

    static native void EVP_MD_CTX_destroy(long r0);

    static native int EVP_MD_size(long r0);

    static native void EVP_PKEY_CTX_free(long r0);

    static native void EVP_PKEY_CTX_set_rsa_mgf1_md(long r0, long r2) throws InvalidAlgorithmParameterException;

    static native void EVP_PKEY_CTX_set_rsa_oaep_label(long r0, byte[] r2) throws InvalidAlgorithmParameterException;

    static native void EVP_PKEY_CTX_set_rsa_oaep_md(long r0, long r2) throws InvalidAlgorithmParameterException;

    static native void EVP_PKEY_CTX_set_rsa_padding(long r0, int r2) throws InvalidAlgorithmParameterException;

    static native void EVP_PKEY_CTX_set_rsa_pss_saltlen(long r0, int r2) throws InvalidAlgorithmParameterException;

    static native int EVP_PKEY_cmp(NativeRef.EVP_PKEY r0, NativeRef.EVP_PKEY r1);

    static native int EVP_PKEY_decrypt(NativeRef.EVP_PKEY_CTX r0, byte[] r1, int r2, byte[] r3, int r4, int r5) throws IndexOutOfBoundsException, BadPaddingException;

    static native long EVP_PKEY_decrypt_init(NativeRef.EVP_PKEY r0) throws InvalidKeyException;

    static native int EVP_PKEY_encrypt(NativeRef.EVP_PKEY_CTX r0, byte[] r1, int r2, byte[] r3, int r4, int r5) throws IndexOutOfBoundsException, BadPaddingException;

    static native long EVP_PKEY_encrypt_init(NativeRef.EVP_PKEY r0) throws InvalidKeyException;

    static native void EVP_PKEY_free(long r0);

    static native long EVP_PKEY_new_EC_KEY(NativeRef.EC_GROUP r0, NativeRef.EC_POINT r1, byte[] r2);

    static native long EVP_PKEY_new_RSA(byte[] r0, byte[] r1, byte[] r2, byte[] r3, byte[] r4, byte[] r5, byte[] r6, byte[] r7);

    static native String EVP_PKEY_print_params(NativeRef.EVP_PKEY r0);

    static native String EVP_PKEY_print_public(NativeRef.EVP_PKEY r0);

    static native int EVP_PKEY_type(NativeRef.EVP_PKEY r0);

    static native long EVP_aead_aes_128_gcm();

    static native long EVP_aead_aes_128_gcm_siv();

    static native long EVP_aead_aes_256_gcm();

    static native long EVP_aead_aes_256_gcm_siv();

    static native long EVP_aead_chacha20_poly1305();

    static native long EVP_get_cipherbyname(String r0);

    static native long EVP_get_digestbyname(String r0);

    static native int EVP_has_aes_hardware();

    static native byte[] EVP_marshal_private_key(NativeRef.EVP_PKEY r0);

    static native byte[] EVP_marshal_public_key(NativeRef.EVP_PKEY r0);

    static native long EVP_parse_private_key(byte[] r0) throws OpenSSLX509CertificateFactory.ParsingException;

    static native long EVP_parse_public_key(byte[] r0) throws OpenSSLX509CertificateFactory.ParsingException;

    static native void HMAC_CTX_free(long r0);

    static native long HMAC_CTX_new();

    static native byte[] HMAC_Final(NativeRef.HMAC_CTX r0);

    static native void HMAC_Init_ex(NativeRef.HMAC_CTX r0, byte[] r1, long r2);

    static native void HMAC_Update(NativeRef.HMAC_CTX r0, byte[] r1, int r2, int r3);

    static native void HMAC_UpdateDirect(NativeRef.HMAC_CTX r0, long r1, int r3);

    static native long[] PEM_read_bio_PKCS7(long r0, int r2);

    static native long PEM_read_bio_PUBKEY(long r0);

    static native long PEM_read_bio_PrivateKey(long r0);

    static native long PEM_read_bio_X509(long r0);

    static native long PEM_read_bio_X509_CRL(long r0);

    static native void RAND_bytes(byte[] r0);

    static native long RSA_generate_key_ex(int r0, byte[] r1);

    static native int RSA_private_decrypt(int r0, byte[] r1, byte[] r2, NativeRef.EVP_PKEY r3, int r4) throws BadPaddingException, SignatureException;

    static native int RSA_private_encrypt(int r0, byte[] r1, byte[] r2, NativeRef.EVP_PKEY r3, int r4);

    static native int RSA_public_decrypt(int r0, byte[] r1, byte[] r2, NativeRef.EVP_PKEY r3, int r4) throws BadPaddingException, SignatureException;

    static native int RSA_public_encrypt(int r0, byte[] r1, byte[] r2, NativeRef.EVP_PKEY r3, int r4);

    static native int RSA_size(NativeRef.EVP_PKEY r0);

    static native long SSL_BIO_new(long r0, NativeSsl r2) throws SSLException;

    static native String SSL_CIPHER_get_kx_name(long r0);

    static native void SSL_CTX_free(long r0, AbstractSessionContext r2);

    static native long SSL_CTX_new();

    static native void SSL_CTX_set_session_id_context(long r0, AbstractSessionContext r2, byte[] r3);

    static native long SSL_CTX_set_timeout(long r0, AbstractSessionContext r2, long r3);

    static native String SSL_SESSION_cipher(long r0);

    static native void SSL_SESSION_free(long r0);

    static native long SSL_SESSION_get_time(long r0);

    static native long SSL_SESSION_get_timeout(long r0);

    static native String SSL_SESSION_get_version(long r0);

    static native byte[] SSL_SESSION_session_id(long r0);

    static native boolean SSL_SESSION_should_be_single_use(long r0);

    static native void SSL_SESSION_up_ref(long r0);

    static native void SSL_accept_renegotiations(long r0, NativeSsl r2) throws SSLException;

    static native void SSL_clear_error();

    static native long SSL_clear_mode(long r0, NativeSsl r2, long r3);

    static native long SSL_clear_options(long r0, NativeSsl r2, long r3);

    static native void SSL_do_handshake(long r0, NativeSsl r2, FileDescriptor r3, SSLHandshakeCallbacks r4, int r5) throws SSLException, SocketTimeoutException, CertificateException;

    static native void SSL_enable_ocsp_stapling(long r0, NativeSsl r2);

    static native void SSL_enable_signed_cert_timestamps(long r0, NativeSsl r2);

    static native void SSL_enable_tls_channel_id(long r0, NativeSsl r2) throws SSLException;

    static native byte[] SSL_export_keying_material(long r0, NativeSsl r2, byte[] r3, byte[] r4, int r5) throws SSLException;

    static native void SSL_free(long r0, NativeSsl r2);

    static native byte[][] SSL_get0_peer_certificates(long r0, NativeSsl r2);

    static native long SSL_get1_session(long r0, NativeSsl r2);

    static native long[] SSL_get_ciphers(long r0, NativeSsl r2);

    public static native String SSL_get_current_cipher(long r0, NativeSsl r2);

    static native int SSL_get_error(long r0, NativeSsl r2, int r3);

    static native long SSL_get_mode(long r0, NativeSsl r2);

    static native byte[] SSL_get_ocsp_response(long r0, NativeSsl r2);

    static native long SSL_get_options(long r0, NativeSsl r2);

    static native String SSL_get_servername(long r0, NativeSsl r2);

    static native int SSL_get_shutdown(long r0, NativeSsl r2);

    static native int SSL_get_signature_algorithm_key_type(int r0);

    static native byte[] SSL_get_signed_cert_timestamp_list(long r0, NativeSsl r2);

    static native long SSL_get_time(long r0, NativeSsl r2);

    static native long SSL_get_timeout(long r0, NativeSsl r2);

    static native byte[] SSL_get_tls_channel_id(long r0, NativeSsl r2) throws SSLException;

    static native byte[] SSL_get_tls_unique(long r0, NativeSsl r2);

    public static native String SSL_get_version(long r0, NativeSsl r2);

    static native void SSL_interrupt(long r0, NativeSsl r2);

    static native int SSL_max_seal_overhead(long r0, NativeSsl r2);

    static native long SSL_new(long r0, AbstractSessionContext r2) throws SSLException;

    static native int SSL_pending_readable_bytes(long r0, NativeSsl r2);

    static native int SSL_pending_written_bytes_in_BIO(long r0);

    static native int SSL_read(long r0, NativeSsl r2, FileDescriptor r3, SSLHandshakeCallbacks r4, byte[] r5, int r6, int r7, int r8) throws IOException;

    static native byte[] SSL_session_id(long r0, NativeSsl r2);

    static native boolean SSL_session_reused(long r0, NativeSsl r2);

    static native void SSL_set1_tls_channel_id(long r0, NativeSsl r2, NativeRef.EVP_PKEY r3);

    static native void SSL_set_accept_state(long r0, NativeSsl r2);

    static native void SSL_set_cipher_lists(long r0, NativeSsl r2, String[] r3);

    static native void SSL_set_client_CA_list(long r0, NativeSsl r2, byte[][] r3) throws SSLException;

    static native void SSL_set_connect_state(long r0, NativeSsl r2);

    static native long SSL_set_mode(long r0, NativeSsl r2, long r3);

    static native void SSL_set_ocsp_response(long r0, NativeSsl r2, byte[] r3);

    static native long SSL_set_options(long r0, NativeSsl r2, long r3);

    static native int SSL_set_protocol_versions(long r0, NativeSsl r2, int r3, int r4);

    static native void SSL_set_session(long r0, NativeSsl r2, long r3) throws SSLException;

    static native void SSL_set_session_creation_enabled(long r0, NativeSsl r2, boolean r3) throws SSLException;

    static native void SSL_set_signed_cert_timestamp_list(long r0, NativeSsl r2, byte[] r3);

    static native long SSL_set_timeout(long r0, NativeSsl r2, long r3);

    static native void SSL_set_tlsext_host_name(long r0, NativeSsl r2, String r3) throws SSLException;

    static native void SSL_set_verify(long r0, NativeSsl r2, int r3);

    static native void SSL_shutdown(long r0, NativeSsl r2, FileDescriptor r3, SSLHandshakeCallbacks r4) throws IOException;

    static native void SSL_use_psk_identity_hint(long r0, NativeSsl r2, String r3) throws SSLException;

    static native void SSL_write(long r0, NativeSsl r2, FileDescriptor r3, SSLHandshakeCallbacks r4, byte[] r5, int r6, int r7, int r8) throws IOException;

    static native void X509_CRL_free(long r0, OpenSSLX509CRL r2);

    static native long X509_CRL_get0_by_cert(long r0, OpenSSLX509CRL r2, long r3, OpenSSLX509Certificate r5);

    static native long X509_CRL_get0_by_serial(long r0, OpenSSLX509CRL r2, byte[] r3);

    static native long[] X509_CRL_get_REVOKED(long r0, OpenSSLX509CRL r2);

    static native long X509_CRL_get_ext(long r0, OpenSSLX509CRL r2, String r3);

    static native byte[] X509_CRL_get_ext_oid(long r0, OpenSSLX509CRL r2, String r3);

    static native byte[] X509_CRL_get_issuer_name(long r0, OpenSSLX509CRL r2);

    static native long X509_CRL_get_lastUpdate(long r0, OpenSSLX509CRL r2);

    static native long X509_CRL_get_nextUpdate(long r0, OpenSSLX509CRL r2);

    static native long X509_CRL_get_version(long r0, OpenSSLX509CRL r2);

    static native void X509_CRL_print(long r0, long r2, OpenSSLX509CRL r4);

    static native void X509_CRL_verify(long r0, OpenSSLX509CRL r2, NativeRef.EVP_PKEY r3) throws BadPaddingException, SignatureException, NoSuchAlgorithmException, InvalidKeyException, IllegalBlockSizeException;

    static int X509_NAME_hash(X500Principal r1) {
        return X509_NAME_hash(r1, "SHA1");
    }

    private static int X509_NAME_hash(X500Principal r2, String r3) {
        byte[] r4 = MessageDigest.getInstance(r3).digest(r2.getEncoded());     // Catch: NoSuchAlgorithmException -> L5
        int r0 = (r4[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 0;     // Catch: NoSuchAlgorithmException -> L5
        int r5 = (((r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r0) | ((r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);     // Catch: NoSuchAlgorithmException -> L5
        return ((r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
    L5:
        e = move-exception;
        throw new AssertionError(e);
    }

    public static int X509_NAME_hash_old(X500Principal r1) {
        return X509_NAME_hash(r1, "MD5");
    }

    static native long X509_REVOKED_dup(long r0);

    static native long X509_REVOKED_get_ext(long r0, String r2);

    static native byte[] X509_REVOKED_get_ext_oid(long r0, String r2);

    static native byte[] X509_REVOKED_get_serialNumber(long r0);

    static native void X509_REVOKED_print(long r0, long r2);

    static native int X509_check_issued(long r0, OpenSSLX509Certificate r2, long r3, OpenSSLX509Certificate r5);

    static native int X509_cmp(long r0, OpenSSLX509Certificate r2, long r3, OpenSSLX509Certificate r5);

    static native void X509_delete_ext(long r0, OpenSSLX509Certificate r2, String r3);

    static native long X509_dup(long r0, OpenSSLX509Certificate r2);

    static native void X509_free(long r0, OpenSSLX509Certificate r2);

    static native byte[] X509_get_ext_oid(long r0, OpenSSLX509Certificate r2, String r3);

    static native byte[] X509_get_issuer_name(long r0, OpenSSLX509Certificate r2);

    static native long X509_get_notAfter(long r0, OpenSSLX509Certificate r2);

    static native long X509_get_notBefore(long r0, OpenSSLX509Certificate r2);

    static native long X509_get_pubkey(long r0, OpenSSLX509Certificate r2) throws NoSuchAlgorithmException, InvalidKeyException;

    static native byte[] X509_get_serialNumber(long r0, OpenSSLX509Certificate r2);

    static native byte[] X509_get_subject_name(long r0, OpenSSLX509Certificate r2);

    static native long X509_get_version(long r0, OpenSSLX509Certificate r2);

    static native void X509_print_ex(long r0, long r2, OpenSSLX509Certificate r4, long r5, long r7);

    static native int X509_supported_extension(long r0);

    static native void X509_verify(long r0, OpenSSLX509Certificate r2, NativeRef.EVP_PKEY r3) throws BadPaddingException;

    static native void asn1_read_free(long r0);

    static native long asn1_read_init(byte[] r0) throws IOException;

    static native boolean asn1_read_is_empty(long r0);

    static native boolean asn1_read_next_tag_is(long r0, int r2) throws IOException;

    static native void asn1_read_null(long r0) throws IOException;

    static native byte[] asn1_read_octetstring(long r0) throws IOException;

    static native String asn1_read_oid(long r0) throws IOException;

    static native long asn1_read_sequence(long r0) throws IOException;

    static native long asn1_read_tagged(long r0) throws IOException;

    static native long asn1_read_uint64(long r0) throws IOException;

    static native void asn1_write_cleanup(long r0);

    static native byte[] asn1_write_finish(long r0) throws IOException;

    static native void asn1_write_flush(long r0) throws IOException;

    static native void asn1_write_free(long r0);

    static native long asn1_write_init() throws IOException;

    static native void asn1_write_null(long r0) throws IOException;

    static native void asn1_write_octetstring(long r0, byte[] r2) throws IOException;

    static native void asn1_write_oid(long r0, String r2) throws IOException;

    static native long asn1_write_sequence(long r0) throws IOException;

    static native long asn1_write_tag(long r0, int r2) throws IOException;

    static native void asn1_write_uint64(long r0, long r2) throws IOException;

    static native void chacha20_encrypt_decrypt(byte[] r0, int r1, byte[] r2, int r3, int r4, byte[] r5, byte[] r6, int r7);

    static void checkAvailability() {
        UnsatisfiedLinkError r0 = loadError;
        if (r0 != null) goto L5;
        return;
    L5:
        throw r0;
    }

    static String[] checkEnabledCipherSuites(String[] r4) {
        if (r4 == null) goto L26;
        int r0 = 0;
    L5:
        if (r0 >= r4.length) goto L24;
        String r1 = r4[r0];
        if (r1 == null) goto L23;
        if (r1.equals("TLS_EMPTY_RENEGOTIATION_INFO_SCSV") == true) goto L21;
        if (r4[r0].equals("TLS_FALLBACK_SCSV") == true) goto L21;
        if (SUPPORTED_TLS_1_2_CIPHER_SUITES_SET.contains(r4[r0]) == true) goto L21;
        if (SUPPORTED_LEGACY_CIPHER_SUITES_SET.contains(r4[r0]) == true) goto L21;
        throw new IllegalArgumentException("cipherSuite " + r4[r0] + " is not supported.");
    L21:
        r0 = r0 + 1;
        goto L5
    L23:
        throw new IllegalArgumentException("cipherSuites[" + r0 + "] == null");
    L24:
        return r4;
    L26:
        throw new IllegalArgumentException("cipherSuites == null");
    }

    static String[] checkEnabledProtocols(String[] r4) {
        if (r4 == null) goto L25;
        int r0 = r4.length;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L23;
        String r2 = r4[r1];
        if (r2 == null) goto L22;
        if (r2.equals("TLSv1") == true) goto L20;
        if (r2.equals("TLSv1.1") == true) goto L20;
        if (r2.equals("TLSv1.2") == true) goto L20;
        if (r2.equals("TLSv1.3") == true) goto L20;
        if (r2.equals("SSLv3") == true) goto L20;
        throw new IllegalArgumentException("protocol " + r2 + " is not supported");
    L20:
        r1 = r1 + 1;
        goto L4
    L22:
        throw new IllegalArgumentException("protocols contains null");
    L23:
        return r4;
    L25:
        throw new IllegalArgumentException("protocols == null");
    }

    static String cipherSuiteFromJava(String r1) {
        if ("SSL_RSA_WITH_3DES_EDE_CBC_SHA".equals(r1) == false) goto L6;
        return "TLS_RSA_WITH_3DES_EDE_CBC_SHA";
    L6:
        return r1;
    }

    static String cipherSuiteToJava(String r1) {
        if ("TLS_RSA_WITH_3DES_EDE_CBC_SHA".equals(r1) == false) goto L6;
        return "SSL_RSA_WITH_3DES_EDE_CBC_SHA";
    L6:
        return r1;
    }

    private static native void clinit();

    static native long create_BIO_InputStream(OpenSSLBIOInputStream r0, boolean r1);

    static native long create_BIO_OutputStream(OutputStream r0);

    static native long[] d2i_PKCS7_bio(long r0, int r2) throws OpenSSLX509CertificateFactory.ParsingException;

    static native long d2i_SSL_SESSION(byte[] r0) throws IOException;

    static native long d2i_X509(byte[] r0) throws OpenSSLX509CertificateFactory.ParsingException;

    static native long d2i_X509_CRL_bio(long r0);

    static native long d2i_X509_bio(long r0);

    static native byte[] getApplicationProtocol(long r0, NativeSsl r2);

    static native long getDirectBufferAddress(Buffer r0);

    static native long getECPrivateKeyWrapper(PrivateKey r0, NativeRef.EC_GROUP r1);

    private static int getProtocolConstant(String r3) {
        if (r3.equals("TLSv1") == false) goto L7;
        return 769;
    L7:
        if (r3.equals("TLSv1.1") == false) goto L11;
        return 770;
    L11:
        if (r3.equals("TLSv1.2") == false) goto L15;
        return 771;
    L15:
        if (r3.equals("TLSv1.3") == false) goto L19;
        return 772;
    L19:
        throw new AssertionError("Unknown protocol encountered: " + r3);
    }

    private static Range getProtocolRange(String[] r5) {
        List r6 = Arrays.asList(r5);
        String r0 = null;
        String r1 = null;
        int r2 = 0;
    L3:
        String[] r3 = SUPPORTED_PROTOCOLS;
        if (r2 >= r3.length) goto L13;
        String r4 = r3[r2];
        if (r6.contains(r4) == false) goto L10;
        if (r0 != null) goto L9;
        r0 = r4;
    L9:
        r1 = r4;
    L12:
        r2 = r2 + 1;
        goto L3
    L10:
        if (r0 == null) goto L12;
    L13:
        if (r0 == null) goto L18;
        if (r1 == null) goto L18;
        return new Range(r0, r1);
    L18:
        throw new IllegalArgumentException("No protocols enabled.");
    }

    static native long getRSAPrivateKeyWrapper(PrivateKey r0, byte[] r1);

    static String[] getSupportedCipherSuites() {
        return SSLUtils.concat(new String[][]{SUPPORTED_TLS_1_3_CIPHER_SUITES, (String[]) SUPPORTED_TLS_1_2_CIPHER_SUITES.clone()});
    }

    static String[] getSupportedProtocols() {
        return (String[]) SUPPORTED_PROTOCOLS.clone();
    }

    static native int get_EVP_CIPHER_CTX_buf_len(NativeRef.EVP_CIPHER_CTX r0);

    static native boolean get_EVP_CIPHER_CTX_final_used(NativeRef.EVP_CIPHER_CTX r0);

    static native byte[][] get_RSA_private_params(NativeRef.EVP_PKEY r0);

    static native byte[][] get_RSA_public_params(NativeRef.EVP_PKEY r0);

    static native byte[] get_X509_CRL_crl_enc(long r0, OpenSSLX509CRL r2);

    static native String[] get_X509_CRL_ext_oids(long r0, OpenSSLX509CRL r2, int r3);

    static native String get_X509_CRL_sig_alg_oid(long r0, OpenSSLX509CRL r2);

    static native byte[] get_X509_CRL_sig_alg_parameter(long r0, OpenSSLX509CRL r2);

    static native byte[] get_X509_CRL_signature(long r0, OpenSSLX509CRL r2);

    static native Object[][] get_X509_GENERAL_NAME_stack(long r0, OpenSSLX509Certificate r2, int r3) throws CertificateParsingException;

    static native String[] get_X509_REVOKED_ext_oids(long r0, int r2);

    static native long get_X509_REVOKED_revocationDate(long r0);

    static native byte[] get_X509_cert_info_enc(long r0, OpenSSLX509Certificate r2);

    static native int get_X509_ex_flags(long r0, OpenSSLX509Certificate r2);

    static native boolean[] get_X509_ex_kusage(long r0, OpenSSLX509Certificate r2);

    static native int get_X509_ex_pathlen(long r0, OpenSSLX509Certificate r2);

    static native String[] get_X509_ex_xkusage(long r0, OpenSSLX509Certificate r2);

    static native String[] get_X509_ext_oids(long r0, OpenSSLX509Certificate r2, int r3);

    static native boolean[] get_X509_issuerUID(long r0, OpenSSLX509Certificate r2);

    static native String get_X509_pubkey_oid(long r0, OpenSSLX509Certificate r2);

    static native String get_X509_sig_alg_oid(long r0, OpenSSLX509Certificate r2);

    static native byte[] get_X509_sig_alg_parameter(long r0, OpenSSLX509Certificate r2);

    static native byte[] get_X509_signature(long r0, OpenSSLX509Certificate r2);

    static native boolean[] get_X509_subjectUID(long r0, OpenSSLX509Certificate r2);

    static native String[] get_cipher_names(String r0);

    public static native byte[] get_ocsp_single_extension(byte[] r0, String r1, long r2, OpenSSLX509Certificate r4, long r5, OpenSSLX509Certificate r7);

    static native byte[] i2d_PKCS7(long[] r0);

    static native byte[] i2d_SSL_SESSION(long r0);

    static native byte[] i2d_X509(long r0, OpenSSLX509Certificate r2);

    static native byte[] i2d_X509_CRL(long r0, OpenSSLX509CRL r2);

    static native byte[] i2d_X509_PUBKEY(long r0, OpenSSLX509Certificate r2);

    static native byte[] i2d_X509_REVOKED(long r0);

    static native void setApplicationProtocols(long r0, NativeSsl r2, boolean r3, byte[] r4) throws IOException;

    static void setEnabledCipherSuites(long r4, NativeSsl r6, String[] r7, String[] r8) {
        checkEnabledCipherSuites(r7);
        String r9 = getProtocolRange(r8).max;
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r7.length) goto L17;
        String r2 = r7[r1];
        if (r2.equals("TLS_EMPTY_RENEGOTIATION_INFO_SCSV") == true) goto L16;
        if (r2.equals("TLS_FALLBACK_SCSV") == true) goto L11;
    L15:
        r0.add(cipherSuiteFromJava(r2));
        goto L16
    L11:
        if (r9.equals("TLSv1") == false) goto L13;
    L14:
        SSL_set_mode(r4, r6, 1024);
        goto L16
    L13:
        if (r9.equals("TLSv1.1") == false) goto L15;
    L16:
        r1 = r1 + 1;
        goto L4
    L17:
        SSL_set_cipher_lists(r4, r6, (String[]) r0.toArray(new String[r0.size()]));
    }

    static void setEnabledProtocols(long r1, NativeSsl r3, String[] r4) {
        checkEnabledProtocols(r4);
        Range r5 = getProtocolRange(r4);
        SSL_set_protocol_versions(r1, r3, getProtocolConstant(r5.min), getProtocolConstant(r5.max));
    }

    static native void setHasApplicationProtocolSelector(long r0, NativeSsl r2, boolean r3) throws IOException;

    static native void setLocalCertsAndPrivateKey(long r0, NativeSsl r2, byte[][] r3, NativeRef.EVP_PKEY r4) throws SSLException;

    static native void set_SSL_psk_client_callback_enabled(long r0, NativeSsl r2, boolean r3);

    static native void set_SSL_psk_server_callback_enabled(long r0, NativeSsl r2, boolean r3);
}
