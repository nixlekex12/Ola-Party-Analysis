package org.conscrypt;

/* JADX INFO: loaded from: classes12.dex */
abstract class PeerInfoProvider {
    private static final PeerInfoProvider NULL_PEER_INFO_PROVIDER = null;

    static {
        NULL_PEER_INFO_PROVIDER = new AnonymousClass1();
    }

    PeerInfoProvider() {
    }

    static PeerInfoProvider forHostAndPort(final String r1, final int r2) {
        return new AnonymousClass2(r1, r2);
    }

    static PeerInfoProvider nullProvider() {
        return NULL_PEER_INFO_PROVIDER;
    }

    abstract String getHostname();

    abstract String getHostnameOrIP();

    abstract int getPort();
}
