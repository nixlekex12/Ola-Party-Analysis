package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public final class CryptoOptions {
    public final SFrame sframe;
    public final Srtp srtp;

    /* JADX INFO: renamed from: org.twebrtc.CryptoOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        public boolean enableAes128Sha1_32CryptoCipher;
        public boolean enableEncryptedRtpHeaderExtensions;
        public boolean enableGcmCryptoSuites;
        public boolean requireFrameEncryption;

        public Builder() {
        }

        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public CryptoOptions createCryptoOptions() {
            return new CryptoOptions(this.enableGcmCryptoSuites, this.enableAes128Sha1_32CryptoCipher, this.enableEncryptedRtpHeaderExtensions, this.requireFrameEncryption, null);
        }

        public Builder setEnableAes128Sha1_32CryptoCipher(boolean r1) {
            this.enableAes128Sha1_32CryptoCipher = r1;
            return this;
        }

        public Builder setEnableEncryptedRtpHeaderExtensions(boolean r1) {
            this.enableEncryptedRtpHeaderExtensions = r1;
            return this;
        }

        public Builder setEnableGcmCryptoSuites(boolean r1) {
            this.enableGcmCryptoSuites = r1;
            return this;
        }

        public Builder setRequireFrameEncryption(boolean r1) {
            this.requireFrameEncryption = r1;
            return this;
        }
    }

    public final class SFrame {
        public final boolean requireFrameEncryption;
        public final /* synthetic */ CryptoOptions this$0;

        public SFrame(CryptoOptions r1, boolean r2) {
            this.this$0 = r1;
            this.requireFrameEncryption = r2;
        }

        public /* synthetic */ SFrame(CryptoOptions r1, boolean r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        @CalledByNative("SFrame")
        public boolean getRequireFrameEncryption() {
            return this.requireFrameEncryption;
        }
    }

    public final class Srtp {
        public final boolean enableAes128Sha1_32CryptoCipher;
        public final boolean enableEncryptedRtpHeaderExtensions;
        public final boolean enableGcmCryptoSuites;
        public final /* synthetic */ CryptoOptions this$0;

        public Srtp(CryptoOptions r1, boolean r2, boolean r3, boolean r4) {
            this.this$0 = r1;
            this.enableGcmCryptoSuites = r2;
            this.enableAes128Sha1_32CryptoCipher = r3;
            this.enableEncryptedRtpHeaderExtensions = r4;
        }

        public /* synthetic */ Srtp(CryptoOptions r1, boolean r2, boolean r3, boolean r4, AnonymousClass1 r5) {
            this(r1, r2, r3, r4);
        }

        @CalledByNative("Srtp")
        public boolean getEnableAes128Sha1_32CryptoCipher() {
            return this.enableAes128Sha1_32CryptoCipher;
        }

        @CalledByNative("Srtp")
        public boolean getEnableEncryptedRtpHeaderExtensions() {
            return this.enableEncryptedRtpHeaderExtensions;
        }

        @CalledByNative("Srtp")
        public boolean getEnableGcmCryptoSuites() {
            return this.enableGcmCryptoSuites;
        }
    }

    public CryptoOptions(boolean r8, boolean r9, boolean r10, boolean r11) {
        this.srtp = new Srtp(this, r8, r9, r10, null);
        this.sframe = new SFrame(this, r11, null);
    }

    public /* synthetic */ CryptoOptions(boolean r1, boolean r2, boolean r3, boolean r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    @CalledByNative
    public SFrame getSFrame() {
        return this.sframe;
    }

    @CalledByNative
    public Srtp getSrtp() {
        return this.srtp;
    }
}
