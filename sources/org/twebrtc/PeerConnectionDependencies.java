package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class PeerConnectionDependencies {
    public final PeerConnection.Observer observer;
    public final SSLCertificateVerifier sslCertificateVerifier;

    /* JADX INFO: renamed from: org.twebrtc.PeerConnectionDependencies$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        public PeerConnection.Observer observer;
        public SSLCertificateVerifier sslCertificateVerifier;

        public Builder(PeerConnection.Observer r1) {
            this.observer = r1;
        }

        public /* synthetic */ Builder(PeerConnection.Observer r1, AnonymousClass1 r2) {
            this(r1);
        }

        public PeerConnectionDependencies createPeerConnectionDependencies() {
            return new PeerConnectionDependencies(this.observer, this.sslCertificateVerifier, null);
        }

        public Builder setSSLCertificateVerifier(SSLCertificateVerifier r1) {
            this.sslCertificateVerifier = r1;
            return this;
        }
    }

    public PeerConnectionDependencies(PeerConnection.Observer r1, SSLCertificateVerifier r2) {
        this.observer = r1;
        this.sslCertificateVerifier = r2;
    }

    public /* synthetic */ PeerConnectionDependencies(PeerConnection.Observer r1, SSLCertificateVerifier r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    public static Builder builder(PeerConnection.Observer r2) {
        return new Builder(r2, null);
    }

    public PeerConnection.Observer getObserver() {
        return this.observer;
    }

    @Nullable
    public SSLCertificateVerifier getSSLCertificateVerifier() {
        return this.sslCertificateVerifier;
    }
}
