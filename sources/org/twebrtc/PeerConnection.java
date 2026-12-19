package org.twebrtc;

import androidx.annotation.Nullable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public class PeerConnection {
    public final List<MediaStream> localStreams;
    public final long nativePeerConnection;
    public List<RtpReceiver> receivers;
    public List<RtpSender> senders;
    public List<RtpTransceiver> transceivers;

    /* JADX INFO: renamed from: org.twebrtc.PeerConnection$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final enum AdapterType extends Enum<AdapterType> {
        public static final /* synthetic */ AdapterType[] $VALUES = null;
        public static final AdapterType ADAPTER_TYPE_ANY = null;
        public static final Map<Integer, AdapterType> BY_BITMASK = null;
        public static final AdapterType CELLULAR = null;
        public static final AdapterType CELLULAR_2G = null;
        public static final AdapterType CELLULAR_3G = null;
        public static final AdapterType CELLULAR_4G = null;
        public static final AdapterType CELLULAR_5G = null;
        public static final AdapterType ETHERNET = null;
        public static final AdapterType LOOPBACK = null;
        public static final AdapterType UNKNOWN = null;
        public static final AdapterType VPN = null;
        public static final AdapterType WIFI = null;
        public final Integer bitMask;

        static {
            int r1 = 0;
            AdapterType r0 = new AdapterType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            UNKNOWN = r0;
            AdapterType r2 = new AdapterType("ETHERNET", 1, 1);
            ETHERNET = r2;
            AdapterType r4 = new AdapterType("WIFI", 2, 2);
            WIFI = r4;
            AdapterType r6 = new AdapterType("CELLULAR", 3, 4);
            CELLULAR = r6;
            AdapterType r8 = new AdapterType("VPN", 4, 8);
            VPN = r8;
            AdapterType r11 = new AdapterType("LOOPBACK", 5, 16);
            LOOPBACK = r11;
            AdapterType r12 = new AdapterType("ADAPTER_TYPE_ANY", 6, 32);
            ADAPTER_TYPE_ANY = r12;
            AdapterType r13 = new AdapterType("CELLULAR_2G", 7, 64);
            CELLULAR_2G = r13;
            AdapterType r14 = new AdapterType("CELLULAR_3G", 8, Integer.valueOf(TJ.FLAG_FORCESSE3));
            CELLULAR_3G = r14;
            AdapterType r7 = new AdapterType("CELLULAR_4G", 9, 256);
            CELLULAR_4G = r7;
            AdapterType r9 = new AdapterType("CELLULAR_5G", 10, 512);
            CELLULAR_5G = r9;
            $VALUES = new AdapterType[]{r0, r2, r4, r6, r8, r11, r12, r13, r14, r7, r9};
            BY_BITMASK = new HashMap();
            AdapterType[] r3 = values();
            int r5 = r3.length;
        L3:
            if (r1 >= r5) goto L5;
            AdapterType r10 = r3[r1];
            BY_BITMASK.put(r10.bitMask, r10);
            r1 = r1 + 1;
            goto L3
        }

        public AdapterType(String r1, int r2, Integer r3) {
            super(r1, r2);
            this.bitMask = r3;
        }

        @Nullable
        @CalledByNative("AdapterType")
        public static AdapterType fromNativeIndex(int r1) {
            return BY_BITMASK.get(Integer.valueOf(r1));
        }

        public static AdapterType valueOf(String r1) {
            return (AdapterType) Enum.valueOf(AdapterType.class, r1);
        }

        public static AdapterType[] values() {
            return (AdapterType[]) $VALUES.clone();
        }
    }

    public static final enum BundlePolicy extends Enum<BundlePolicy> {
        public static final /* synthetic */ BundlePolicy[] $VALUES = null;
        public static final BundlePolicy BALANCED = null;
        public static final BundlePolicy MAXBUNDLE = null;
        public static final BundlePolicy MAXCOMPAT = null;

        static {
            BundlePolicy r0 = new BundlePolicy("BALANCED", 0);
            BALANCED = r0;
            BundlePolicy r1 = new BundlePolicy("MAXBUNDLE", 1);
            MAXBUNDLE = r1;
            BundlePolicy r3 = new BundlePolicy("MAXCOMPAT", 2);
            MAXCOMPAT = r3;
            $VALUES = new BundlePolicy[]{r0, r1, r3};
        }

        public BundlePolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static BundlePolicy valueOf(String r1) {
            return (BundlePolicy) Enum.valueOf(BundlePolicy.class, r1);
        }

        public static BundlePolicy[] values() {
            return (BundlePolicy[]) $VALUES.clone();
        }
    }

    public static final enum CandidateNetworkPolicy extends Enum<CandidateNetworkPolicy> {
        public static final /* synthetic */ CandidateNetworkPolicy[] $VALUES = null;
        public static final CandidateNetworkPolicy ALL = null;
        public static final CandidateNetworkPolicy LOW_COST = null;

        static {
            CandidateNetworkPolicy r0 = new CandidateNetworkPolicy("ALL", 0);
            ALL = r0;
            CandidateNetworkPolicy r1 = new CandidateNetworkPolicy("LOW_COST", 1);
            LOW_COST = r1;
            $VALUES = new CandidateNetworkPolicy[]{r0, r1};
        }

        public CandidateNetworkPolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static CandidateNetworkPolicy valueOf(String r1) {
            return (CandidateNetworkPolicy) Enum.valueOf(CandidateNetworkPolicy.class, r1);
        }

        public static CandidateNetworkPolicy[] values() {
            return (CandidateNetworkPolicy[]) $VALUES.clone();
        }
    }

    public static final enum ContinualGatheringPolicy extends Enum<ContinualGatheringPolicy> {
        public static final /* synthetic */ ContinualGatheringPolicy[] $VALUES = null;
        public static final ContinualGatheringPolicy GATHER_CONTINUALLY = null;
        public static final ContinualGatheringPolicy GATHER_ONCE = null;

        static {
            ContinualGatheringPolicy r0 = new ContinualGatheringPolicy("GATHER_ONCE", 0);
            GATHER_ONCE = r0;
            ContinualGatheringPolicy r1 = new ContinualGatheringPolicy("GATHER_CONTINUALLY", 1);
            GATHER_CONTINUALLY = r1;
            $VALUES = new ContinualGatheringPolicy[]{r0, r1};
        }

        public ContinualGatheringPolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static ContinualGatheringPolicy valueOf(String r1) {
            return (ContinualGatheringPolicy) Enum.valueOf(ContinualGatheringPolicy.class, r1);
        }

        public static ContinualGatheringPolicy[] values() {
            return (ContinualGatheringPolicy[]) $VALUES.clone();
        }
    }

    public static final enum IceConnectionState extends Enum<IceConnectionState> {
        public static final /* synthetic */ IceConnectionState[] $VALUES = null;
        public static final IceConnectionState CHECKING = null;
        public static final IceConnectionState CLOSED = null;
        public static final IceConnectionState COMPLETED = null;
        public static final IceConnectionState CONNECTED = null;
        public static final IceConnectionState DISCONNECTED = null;
        public static final IceConnectionState FAILED = null;
        public static final IceConnectionState NEW = null;

        static {
            IceConnectionState r0 = new IceConnectionState("NEW", 0);
            NEW = r0;
            IceConnectionState r1 = new IceConnectionState("CHECKING", 1);
            CHECKING = r1;
            IceConnectionState r3 = new IceConnectionState("CONNECTED", 2);
            CONNECTED = r3;
            IceConnectionState r5 = new IceConnectionState("COMPLETED", 3);
            COMPLETED = r5;
            IceConnectionState r7 = new IceConnectionState("FAILED", 4);
            FAILED = r7;
            IceConnectionState r9 = new IceConnectionState("DISCONNECTED", 5);
            DISCONNECTED = r9;
            IceConnectionState r11 = new IceConnectionState("CLOSED", 6);
            CLOSED = r11;
            $VALUES = new IceConnectionState[]{r0, r1, r3, r5, r7, r9, r11};
        }

        public IceConnectionState(String r1, int r2) {
            super(r1, r2);
        }

        @CalledByNative("IceConnectionState")
        public static IceConnectionState fromNativeIndex(int r1) {
            return values()[r1];
        }

        public static IceConnectionState valueOf(String r1) {
            return (IceConnectionState) Enum.valueOf(IceConnectionState.class, r1);
        }

        public static IceConnectionState[] values() {
            return (IceConnectionState[]) $VALUES.clone();
        }
    }

    public static final enum IceGatheringState extends Enum<IceGatheringState> {
        public static final /* synthetic */ IceGatheringState[] $VALUES = null;
        public static final IceGatheringState COMPLETE = null;
        public static final IceGatheringState GATHERING = null;
        public static final IceGatheringState NEW = null;

        static {
            IceGatheringState r0 = new IceGatheringState("NEW", 0);
            NEW = r0;
            IceGatheringState r1 = new IceGatheringState("GATHERING", 1);
            GATHERING = r1;
            IceGatheringState r3 = new IceGatheringState("COMPLETE", 2);
            COMPLETE = r3;
            $VALUES = new IceGatheringState[]{r0, r1, r3};
        }

        public IceGatheringState(String r1, int r2) {
            super(r1, r2);
        }

        @CalledByNative("IceGatheringState")
        public static IceGatheringState fromNativeIndex(int r1) {
            return values()[r1];
        }

        public static IceGatheringState valueOf(String r1) {
            return (IceGatheringState) Enum.valueOf(IceGatheringState.class, r1);
        }

        public static IceGatheringState[] values() {
            return (IceGatheringState[]) $VALUES.clone();
        }
    }

    public static class IceServer {
        public final String hostname;
        public final String password;
        public final List<String> tlsAlpnProtocols;
        public final TlsCertPolicy tlsCertPolicy;
        public final List<String> tlsEllipticCurves;

        @Deprecated
        public final String uri;
        public final List<String> urls;
        public final String username;

        public static class Builder {
            public String hostname;
            public String password;
            public List<String> tlsAlpnProtocols;
            public TlsCertPolicy tlsCertPolicy;
            public List<String> tlsEllipticCurves;

            @Nullable
            public final List<String> urls;
            public String username;

            public Builder(List<String> r4) {
                this.username = "";
                this.password = "";
                this.tlsCertPolicy = TlsCertPolicy.TLS_CERT_POLICY_SECURE;
                this.hostname = "";
                if (r4 == null) goto L9;
                if (r4.isEmpty() == true) goto L9;
                this.urls = r4;
                return;
            L9:
                throw new IllegalArgumentException("urls == null || urls.isEmpty(): " + r4);
            }

            public /* synthetic */ Builder(List r1, AnonymousClass1 r2) {
                this(r1);
            }

            public IceServer createIceServer() {
                return new IceServer(this.urls.get(0), this.urls, this.username, this.password, this.tlsCertPolicy, this.hostname, this.tlsAlpnProtocols, this.tlsEllipticCurves, null);
            }

            public Builder setHostname(String r1) {
                this.hostname = r1;
                return this;
            }

            public Builder setPassword(String r1) {
                this.password = r1;
                return this;
            }

            public Builder setTlsAlpnProtocols(List<String> r1) {
                this.tlsAlpnProtocols = r1;
                return this;
            }

            public Builder setTlsCertPolicy(TlsCertPolicy r1) {
                this.tlsCertPolicy = r1;
                return this;
            }

            public Builder setTlsEllipticCurves(List<String> r1) {
                this.tlsEllipticCurves = r1;
                return this;
            }

            public Builder setUsername(String r1) {
                this.username = r1;
                return this;
            }
        }

        @Deprecated
        public IceServer(String r2) {
            this(r2, "", "");
        }

        @Deprecated
        public IceServer(String r2, String r3, String r4) {
            this(r2, r3, r4, TlsCertPolicy.TLS_CERT_POLICY_SECURE);
        }

        @Deprecated
        public IceServer(String r7, String r8, String r9, TlsCertPolicy r10) {
            this(r7, r8, r9, r10, "");
        }

        @Deprecated
        public IceServer(String r10, String r11, String r12, TlsCertPolicy r13, String r14) {
            this(r10, Collections.singletonList(r10), r11, r12, r13, r14, null, null);
        }

        public IceServer(String r3, List<String> r4, String r5, String r6, TlsCertPolicy r7, String r8, List<String> r9, List<String> r10) {
            if (r3 == null) goto L27;
            if (r4 == null) goto L27;
            if (r4.isEmpty() == true) goto L27;
            Iterator<String> r0 = r4.iterator();
        L9:
            if (r0.hasNext() == false) goto L15;
            if (r0.next() != null) goto L9;
            throw new IllegalArgumentException("urls element is null: " + r4);
        L15:
            if (r5 == null) goto L25;
            if (r6 == null) goto L23;
            if (r8 == null) goto L21;
            this.uri = r3;
            this.urls = r4;
            this.username = r5;
            this.password = r6;
            this.tlsCertPolicy = r7;
            this.hostname = r8;
            this.tlsAlpnProtocols = r9;
            this.tlsEllipticCurves = r10;
            return;
        L21:
            throw new IllegalArgumentException("hostname == null");
        L23:
            throw new IllegalArgumentException("password == null");
        L25:
            throw new IllegalArgumentException("username == null");
        L27:
            throw new IllegalArgumentException("uri == null || urls == null || urls.isEmpty()");
        }

        public /* synthetic */ IceServer(String r1, List r2, String r3, String r4, TlsCertPolicy r5, String r6, List r7, List r8, AnonymousClass1 r9) {
            this(r1, r2, r3, r4, r5, r6, r7, r8);
        }

        public static Builder builder(String r2) {
            return new Builder(Collections.singletonList(r2), null);
        }

        public static Builder builder(List<String> r2) {
            return new Builder(r2, null);
        }

        public boolean equals(@Nullable Object r5) {
            if (r5 != null) goto L6;
            return false;
        L6:
            if (r5 != this) goto L9;
            return true;
        L9:
            if ((r5 instanceof IceServer) == true) goto L11;
            return false;
        L11:
            IceServer r6 = (IceServer) r5;
            if (this.uri.equals(r6.uri) == true) goto L14;
            return false;
        L14:
            if (this.urls.equals(r6.urls) == true) goto L16;
            return false;
        L16:
            if (this.username.equals(r6.username) == true) goto L18;
            return false;
        L18:
            if (this.password.equals(r6.password) == true) goto L20;
            return false;
        L20:
            if (this.tlsCertPolicy.equals(r6.tlsCertPolicy) == true) goto L22;
            return false;
        L22:
            if (this.hostname.equals(r6.hostname) == true) goto L24;
            return false;
        L24:
            if (this.tlsAlpnProtocols.equals(r6.tlsAlpnProtocols) == true) goto L26;
            return false;
        L26:
            if (this.tlsEllipticCurves.equals(r6.tlsEllipticCurves) == false) goto L36;
            return true;
        L36:
            return false;
        }

        @Nullable
        @CalledByNative("IceServer")
        public String getHostname() {
            return this.hostname;
        }

        @Nullable
        @CalledByNative("IceServer")
        public String getPassword() {
            return this.password;
        }

        @CalledByNative("IceServer")
        public List<String> getTlsAlpnProtocols() {
            return this.tlsAlpnProtocols;
        }

        @CalledByNative("IceServer")
        public TlsCertPolicy getTlsCertPolicy() {
            return this.tlsCertPolicy;
        }

        @CalledByNative("IceServer")
        public List<String> getTlsEllipticCurves() {
            return this.tlsEllipticCurves;
        }

        @Nullable
        @CalledByNative("IceServer")
        public List<String> getUrls() {
            return this.urls;
        }

        @Nullable
        @CalledByNative("IceServer")
        public String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.uri, this.urls, this.username, this.password, this.tlsCertPolicy, this.hostname, this.tlsAlpnProtocols, this.tlsEllipticCurves});
        }

        public String toString() {
            return this.urls + " [" + this.username + ":" + this.password + "] [" + this.tlsCertPolicy + "] [" + this.hostname + "] [" + this.tlsAlpnProtocols + "] [" + this.tlsEllipticCurves + "]";
        }
    }

    public static final enum IceTransportsType extends Enum<IceTransportsType> {
        public static final /* synthetic */ IceTransportsType[] $VALUES = null;
        public static final IceTransportsType ALL = null;
        public static final IceTransportsType NOHOST = null;
        public static final IceTransportsType NONE = null;
        public static final IceTransportsType RELAY = null;

        static {
            IceTransportsType r0 = new IceTransportsType("NONE", 0);
            NONE = r0;
            IceTransportsType r1 = new IceTransportsType("RELAY", 1);
            RELAY = r1;
            IceTransportsType r3 = new IceTransportsType("NOHOST", 2);
            NOHOST = r3;
            IceTransportsType r5 = new IceTransportsType("ALL", 3);
            ALL = r5;
            $VALUES = new IceTransportsType[]{r0, r1, r3, r5};
        }

        public IceTransportsType(String r1, int r2) {
            super(r1, r2);
        }

        public static IceTransportsType valueOf(String r1) {
            return (IceTransportsType) Enum.valueOf(IceTransportsType.class, r1);
        }

        public static IceTransportsType[] values() {
            return (IceTransportsType[]) $VALUES.clone();
        }
    }

    public static final enum KeyType extends Enum<KeyType> {
        public static final /* synthetic */ KeyType[] $VALUES = null;
        public static final KeyType ECDSA = null;
        public static final KeyType RSA = null;

        static {
            KeyType r0 = new KeyType("RSA", 0);
            RSA = r0;
            KeyType r1 = new KeyType("ECDSA", 1);
            ECDSA = r1;
            $VALUES = new KeyType[]{r0, r1};
        }

        public KeyType(String r1, int r2) {
            super(r1, r2);
        }

        public static KeyType valueOf(String r1) {
            return (KeyType) Enum.valueOf(KeyType.class, r1);
        }

        public static KeyType[] values() {
            return (KeyType[]) $VALUES.clone();
        }
    }

    public interface Observer {
        @CalledByNative("Observer")
        void onAddStream(MediaStream r1);

        @CalledByNative("Observer")
        void onAddTrack(RtpReceiver r1, MediaStream[] r2);

        @CalledByNative("Observer")
        void onConnectionChange(PeerConnectionState r1);

        @CalledByNative("Observer")
        void onDataChannel(DataChannel r1);

        @CalledByNative("Observer")
        void onIceCandidate(IceCandidate r1);

        @CalledByNative("Observer")
        void onIceCandidateError(IceCandidateErrorEvent r1);

        @CalledByNative("Observer")
        void onIceCandidatesRemoved(IceCandidate[] r1);

        @CalledByNative("Observer")
        void onIceConnectionChange(IceConnectionState r1);

        @CalledByNative("Observer")
        void onIceConnectionReceivingChange(boolean r1);

        @CalledByNative("Observer")
        void onIceGatheringChange(IceGatheringState r1);

        @CalledByNative("Observer")
        void onRemoveStream(MediaStream r1);

        @CalledByNative("Observer")
        void onRemoveTrack(RtpReceiver r1);

        @CalledByNative("Observer")
        void onRenegotiationNeeded();

        @CalledByNative("Observer")
        void onSelectedCandidatePairChanged(CandidatePairChangeEvent r1);

        @CalledByNative("Observer")
        void onSignalingChange(SignalingState r1);

        @CalledByNative("Observer")
        void onStandardizedIceConnectionChange(IceConnectionState r1);

        @CalledByNative("Observer")
        void onTrack(RtpTransceiver r1);
    }

    public static final enum PeerConnectionState extends Enum<PeerConnectionState> {
        public static final /* synthetic */ PeerConnectionState[] $VALUES = null;
        public static final PeerConnectionState CLOSED = null;
        public static final PeerConnectionState CONNECTED = null;
        public static final PeerConnectionState CONNECTING = null;
        public static final PeerConnectionState DISCONNECTED = null;
        public static final PeerConnectionState FAILED = null;
        public static final PeerConnectionState NEW = null;

        static {
            PeerConnectionState r0 = new PeerConnectionState("NEW", 0);
            NEW = r0;
            PeerConnectionState r1 = new PeerConnectionState("CONNECTING", 1);
            CONNECTING = r1;
            PeerConnectionState r3 = new PeerConnectionState("CONNECTED", 2);
            CONNECTED = r3;
            PeerConnectionState r5 = new PeerConnectionState("DISCONNECTED", 3);
            DISCONNECTED = r5;
            PeerConnectionState r7 = new PeerConnectionState("FAILED", 4);
            FAILED = r7;
            PeerConnectionState r9 = new PeerConnectionState("CLOSED", 5);
            CLOSED = r9;
            $VALUES = new PeerConnectionState[]{r0, r1, r3, r5, r7, r9};
        }

        public PeerConnectionState(String r1, int r2) {
            super(r1, r2);
        }

        @CalledByNative("PeerConnectionState")
        public static PeerConnectionState fromNativeIndex(int r1) {
            return values()[r1];
        }

        public static PeerConnectionState valueOf(String r1) {
            return (PeerConnectionState) Enum.valueOf(PeerConnectionState.class, r1);
        }

        public static PeerConnectionState[] values() {
            return (PeerConnectionState[]) $VALUES.clone();
        }
    }

    public static final enum PortPrunePolicy extends Enum<PortPrunePolicy> {
        public static final /* synthetic */ PortPrunePolicy[] $VALUES = null;
        public static final PortPrunePolicy KEEP_FIRST_READY = null;
        public static final PortPrunePolicy NO_PRUNE = null;
        public static final PortPrunePolicy PRUNE_BASED_ON_PRIORITY = null;

        static {
            PortPrunePolicy r0 = new PortPrunePolicy("NO_PRUNE", 0);
            NO_PRUNE = r0;
            PortPrunePolicy r1 = new PortPrunePolicy("PRUNE_BASED_ON_PRIORITY", 1);
            PRUNE_BASED_ON_PRIORITY = r1;
            PortPrunePolicy r3 = new PortPrunePolicy("KEEP_FIRST_READY", 2);
            KEEP_FIRST_READY = r3;
            $VALUES = new PortPrunePolicy[]{r0, r1, r3};
        }

        public PortPrunePolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static PortPrunePolicy valueOf(String r1) {
            return (PortPrunePolicy) Enum.valueOf(PortPrunePolicy.class, r1);
        }

        public static PortPrunePolicy[] values() {
            return (PortPrunePolicy[]) $VALUES.clone();
        }
    }

    public static class RTCConfiguration {
        public boolean activeResetSrtpParams;

        @Nullable
        public Boolean allowCodecSwitching;
        public boolean audioJitterBufferFastAccelerate;
        public int audioJitterBufferMaxPackets;
        public BundlePolicy bundlePolicy;
        public CandidateNetworkPolicy candidateNetworkPolicy;

        @Nullable
        public RtcCertificatePem certificate;

        @Nullable
        public Boolean combinedAudioVideoBwe;
        public ContinualGatheringPolicy continualGatheringPolicy;

        @Nullable
        public CryptoOptions cryptoOptions;
        public boolean disableIPv6OnWifi;
        public boolean enableCpuOveruseDetection;
        public boolean enableDscp;
        public boolean enableImplicitRollback;
        public int iceBackupCandidatePairPingInterval;
        public int iceCandidatePoolSize;

        @Nullable
        public Integer iceCheckIntervalStrongConnectivityMs;

        @Nullable
        public Integer iceCheckIntervalWeakConnectivityMs;

        @Nullable
        public Integer iceCheckMinInterval;
        public int iceConnectionReceivingTimeout;
        public List<IceServer> iceServers;
        public IceTransportsType iceTransportsType;

        @Nullable
        public Integer iceUnwritableMinChecks;

        @Nullable
        public Integer iceUnwritableTimeMs;
        public KeyType keyType;
        public int maxIPv6Networks;
        public AdapterType networkPreference;
        public boolean offerExtmapAllowMixed;
        public boolean presumeWritableWhenFullyRelayed;

        @Deprecated
        public boolean pruneTurnPorts;
        public RtcpMuxPolicy rtcpMuxPolicy;

        @Nullable
        public Integer screencastMinBitrate;
        public SdpSemantics sdpSemantics;

        @Nullable
        public Integer stableWritableConnectionPingIntervalMs;

        @Nullable
        public Integer stunCandidateKeepaliveIntervalMs;
        public boolean surfaceIceCandidatesOnIceTransportTypeChanged;
        public boolean suspendBelowMinBitrate;
        public TcpCandidatePolicy tcpCandidatePolicy;

        @Nullable
        public TurnCustomizer turnCustomizer;

        @Nullable
        public String turnLoggingId;
        public PortPrunePolicy turnPortPrunePolicy;

        public RTCConfiguration(List<IceServer> r4) {
            this.iceTransportsType = IceTransportsType.ALL;
            this.bundlePolicy = BundlePolicy.BALANCED;
            this.rtcpMuxPolicy = RtcpMuxPolicy.REQUIRE;
            this.tcpCandidatePolicy = TcpCandidatePolicy.ENABLED;
            this.candidateNetworkPolicy = CandidateNetworkPolicy.ALL;
            this.iceServers = r4;
            this.audioJitterBufferMaxPackets = 50;
            this.audioJitterBufferFastAccelerate = false;
            this.iceConnectionReceivingTimeout = -1;
            this.iceBackupCandidatePairPingInterval = -1;
            this.keyType = KeyType.ECDSA;
            this.continualGatheringPolicy = ContinualGatheringPolicy.GATHER_ONCE;
            this.iceCandidatePoolSize = 0;
            this.pruneTurnPorts = false;
            this.turnPortPrunePolicy = PortPrunePolicy.NO_PRUNE;
            this.presumeWritableWhenFullyRelayed = false;
            this.surfaceIceCandidatesOnIceTransportTypeChanged = false;
            this.iceCheckIntervalStrongConnectivityMs = null;
            this.iceCheckIntervalWeakConnectivityMs = null;
            this.iceCheckMinInterval = null;
            this.iceUnwritableTimeMs = null;
            this.iceUnwritableMinChecks = null;
            this.stunCandidateKeepaliveIntervalMs = null;
            this.stableWritableConnectionPingIntervalMs = null;
            this.disableIPv6OnWifi = false;
            this.maxIPv6Networks = 5;
            this.enableDscp = false;
            this.enableCpuOveruseDetection = true;
            this.suspendBelowMinBitrate = false;
            this.screencastMinBitrate = null;
            this.combinedAudioVideoBwe = null;
            this.networkPreference = AdapterType.UNKNOWN;
            this.sdpSemantics = SdpSemantics.UNIFIED_PLAN;
            this.activeResetSrtpParams = false;
            this.cryptoOptions = null;
            this.turnLoggingId = null;
            this.allowCodecSwitching = null;
            this.enableImplicitRollback = false;
            this.offerExtmapAllowMixed = true;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getActiveResetSrtpParams() {
            return this.activeResetSrtpParams;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Boolean getAllowCodecSwitching() {
            return this.allowCodecSwitching;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getAudioJitterBufferFastAccelerate() {
            return this.audioJitterBufferFastAccelerate;
        }

        @CalledByNative("RTCConfiguration")
        public int getAudioJitterBufferMaxPackets() {
            return this.audioJitterBufferMaxPackets;
        }

        @CalledByNative("RTCConfiguration")
        public BundlePolicy getBundlePolicy() {
            return this.bundlePolicy;
        }

        @CalledByNative("RTCConfiguration")
        public CandidateNetworkPolicy getCandidateNetworkPolicy() {
            return this.candidateNetworkPolicy;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public RtcCertificatePem getCertificate() {
            return this.certificate;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Boolean getCombinedAudioVideoBwe() {
            return this.combinedAudioVideoBwe;
        }

        @CalledByNative("RTCConfiguration")
        public ContinualGatheringPolicy getContinualGatheringPolicy() {
            return this.continualGatheringPolicy;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public CryptoOptions getCryptoOptions() {
            return this.cryptoOptions;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getDisableIPv6OnWifi() {
            return this.disableIPv6OnWifi;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getEnableCpuOveruseDetection() {
            return this.enableCpuOveruseDetection;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getEnableDscp() {
            return this.enableDscp;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getEnableImplicitRollback() {
            return this.enableImplicitRollback;
        }

        @CalledByNative("RTCConfiguration")
        public int getIceBackupCandidatePairPingInterval() {
            return this.iceBackupCandidatePairPingInterval;
        }

        @CalledByNative("RTCConfiguration")
        public int getIceCandidatePoolSize() {
            return this.iceCandidatePoolSize;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getIceCheckIntervalStrongConnectivity() {
            return this.iceCheckIntervalStrongConnectivityMs;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getIceCheckIntervalWeakConnectivity() {
            return this.iceCheckIntervalWeakConnectivityMs;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getIceCheckMinInterval() {
            return this.iceCheckMinInterval;
        }

        @CalledByNative("RTCConfiguration")
        public int getIceConnectionReceivingTimeout() {
            return this.iceConnectionReceivingTimeout;
        }

        @CalledByNative("RTCConfiguration")
        public List<IceServer> getIceServers() {
            return this.iceServers;
        }

        @CalledByNative("RTCConfiguration")
        public IceTransportsType getIceTransportsType() {
            return this.iceTransportsType;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getIceUnwritableMinChecks() {
            return this.iceUnwritableMinChecks;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getIceUnwritableTimeout() {
            return this.iceUnwritableTimeMs;
        }

        @CalledByNative("RTCConfiguration")
        public KeyType getKeyType() {
            return this.keyType;
        }

        @CalledByNative("RTCConfiguration")
        public int getMaxIPv6Networks() {
            return this.maxIPv6Networks;
        }

        @CalledByNative("RTCConfiguration")
        public AdapterType getNetworkPreference() {
            return this.networkPreference;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getOfferExtmapAllowMixed() {
            return this.offerExtmapAllowMixed;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getPresumeWritableWhenFullyRelayed() {
            return this.presumeWritableWhenFullyRelayed;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getPruneTurnPorts() {
            return this.pruneTurnPorts;
        }

        @CalledByNative("RTCConfiguration")
        public RtcpMuxPolicy getRtcpMuxPolicy() {
            return this.rtcpMuxPolicy;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getScreencastMinBitrate() {
            return this.screencastMinBitrate;
        }

        @CalledByNative("RTCConfiguration")
        public SdpSemantics getSdpSemantics() {
            return this.sdpSemantics;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getStableWritableConnectionPingIntervalMs() {
            return this.stableWritableConnectionPingIntervalMs;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public Integer getStunCandidateKeepaliveInterval() {
            return this.stunCandidateKeepaliveIntervalMs;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getSurfaceIceCandidatesOnIceTransportTypeChanged() {
            return this.surfaceIceCandidatesOnIceTransportTypeChanged;
        }

        @CalledByNative("RTCConfiguration")
        public boolean getSuspendBelowMinBitrate() {
            return this.suspendBelowMinBitrate;
        }

        @CalledByNative("RTCConfiguration")
        public TcpCandidatePolicy getTcpCandidatePolicy() {
            return this.tcpCandidatePolicy;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public TurnCustomizer getTurnCustomizer() {
            return this.turnCustomizer;
        }

        @Nullable
        @CalledByNative("RTCConfiguration")
        public String getTurnLoggingId() {
            return this.turnLoggingId;
        }

        @CalledByNative("RTCConfiguration")
        public PortPrunePolicy getTurnPortPrunePolicy() {
            return this.turnPortPrunePolicy;
        }
    }

    public static final enum RtcpMuxPolicy extends Enum<RtcpMuxPolicy> {
        public static final /* synthetic */ RtcpMuxPolicy[] $VALUES = null;
        public static final RtcpMuxPolicy NEGOTIATE = null;
        public static final RtcpMuxPolicy REQUIRE = null;

        static {
            RtcpMuxPolicy r0 = new RtcpMuxPolicy("NEGOTIATE", 0);
            NEGOTIATE = r0;
            RtcpMuxPolicy r1 = new RtcpMuxPolicy("REQUIRE", 1);
            REQUIRE = r1;
            $VALUES = new RtcpMuxPolicy[]{r0, r1};
        }

        public RtcpMuxPolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static RtcpMuxPolicy valueOf(String r1) {
            return (RtcpMuxPolicy) Enum.valueOf(RtcpMuxPolicy.class, r1);
        }

        public static RtcpMuxPolicy[] values() {
            return (RtcpMuxPolicy[]) $VALUES.clone();
        }
    }

    public static final enum SdpSemantics extends Enum<SdpSemantics> {
        public static final /* synthetic */ SdpSemantics[] $VALUES = null;

        @Deprecated
        public static final SdpSemantics PLAN_B = null;
        public static final SdpSemantics UNIFIED_PLAN = null;

        static {
            SdpSemantics r0 = new SdpSemantics("PLAN_B", 0);
            PLAN_B = r0;
            SdpSemantics r1 = new SdpSemantics("UNIFIED_PLAN", 1);
            UNIFIED_PLAN = r1;
            $VALUES = new SdpSemantics[]{r0, r1};
        }

        public SdpSemantics(String r1, int r2) {
            super(r1, r2);
        }

        public static SdpSemantics valueOf(String r1) {
            return (SdpSemantics) Enum.valueOf(SdpSemantics.class, r1);
        }

        public static SdpSemantics[] values() {
            return (SdpSemantics[]) $VALUES.clone();
        }
    }

    public static final enum SignalingState extends Enum<SignalingState> {
        public static final /* synthetic */ SignalingState[] $VALUES = null;
        public static final SignalingState CLOSED = null;
        public static final SignalingState HAVE_LOCAL_OFFER = null;
        public static final SignalingState HAVE_LOCAL_PRANSWER = null;
        public static final SignalingState HAVE_REMOTE_OFFER = null;
        public static final SignalingState HAVE_REMOTE_PRANSWER = null;
        public static final SignalingState STABLE = null;

        static {
            SignalingState r0 = new SignalingState("STABLE", 0);
            STABLE = r0;
            SignalingState r1 = new SignalingState("HAVE_LOCAL_OFFER", 1);
            HAVE_LOCAL_OFFER = r1;
            SignalingState r3 = new SignalingState("HAVE_LOCAL_PRANSWER", 2);
            HAVE_LOCAL_PRANSWER = r3;
            SignalingState r5 = new SignalingState("HAVE_REMOTE_OFFER", 3);
            HAVE_REMOTE_OFFER = r5;
            SignalingState r7 = new SignalingState("HAVE_REMOTE_PRANSWER", 4);
            HAVE_REMOTE_PRANSWER = r7;
            SignalingState r9 = new SignalingState("CLOSED", 5);
            CLOSED = r9;
            $VALUES = new SignalingState[]{r0, r1, r3, r5, r7, r9};
        }

        public SignalingState(String r1, int r2) {
            super(r1, r2);
        }

        @CalledByNative("SignalingState")
        public static SignalingState fromNativeIndex(int r1) {
            return values()[r1];
        }

        public static SignalingState valueOf(String r1) {
            return (SignalingState) Enum.valueOf(SignalingState.class, r1);
        }

        public static SignalingState[] values() {
            return (SignalingState[]) $VALUES.clone();
        }
    }

    public static final enum TcpCandidatePolicy extends Enum<TcpCandidatePolicy> {
        public static final /* synthetic */ TcpCandidatePolicy[] $VALUES = null;
        public static final TcpCandidatePolicy DISABLED = null;
        public static final TcpCandidatePolicy ENABLED = null;

        static {
            TcpCandidatePolicy r0 = new TcpCandidatePolicy("ENABLED", 0);
            ENABLED = r0;
            TcpCandidatePolicy r1 = new TcpCandidatePolicy("DISABLED", 1);
            DISABLED = r1;
            $VALUES = new TcpCandidatePolicy[]{r0, r1};
        }

        public TcpCandidatePolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static TcpCandidatePolicy valueOf(String r1) {
            return (TcpCandidatePolicy) Enum.valueOf(TcpCandidatePolicy.class, r1);
        }

        public static TcpCandidatePolicy[] values() {
            return (TcpCandidatePolicy[]) $VALUES.clone();
        }
    }

    public static final enum TlsCertPolicy extends Enum<TlsCertPolicy> {
        public static final /* synthetic */ TlsCertPolicy[] $VALUES = null;
        public static final TlsCertPolicy TLS_CERT_POLICY_INSECURE_NO_CHECK = null;
        public static final TlsCertPolicy TLS_CERT_POLICY_SECURE = null;

        static {
            TlsCertPolicy r0 = new TlsCertPolicy("TLS_CERT_POLICY_SECURE", 0);
            TLS_CERT_POLICY_SECURE = r0;
            TlsCertPolicy r1 = new TlsCertPolicy("TLS_CERT_POLICY_INSECURE_NO_CHECK", 1);
            TLS_CERT_POLICY_INSECURE_NO_CHECK = r1;
            $VALUES = new TlsCertPolicy[]{r0, r1};
        }

        public TlsCertPolicy(String r1, int r2) {
            super(r1, r2);
        }

        public static TlsCertPolicy valueOf(String r1) {
            return (TlsCertPolicy) Enum.valueOf(TlsCertPolicy.class, r1);
        }

        public static TlsCertPolicy[] values() {
            return (TlsCertPolicy[]) $VALUES.clone();
        }
    }

    public PeerConnection(long r2) {
        this.localStreams = new ArrayList();
        this.senders = new ArrayList();
        this.receivers = new ArrayList();
        this.transceivers = new ArrayList();
        this.nativePeerConnection = r2;
    }

    public PeerConnection(NativePeerConnectionFactory r3) {
        this(r3.createNativePeerConnection());
    }

    public static long createNativePeerConnectionObserver(Observer r2) {
        return nativeCreatePeerConnectionObserver(r2);
    }

    private native boolean nativeAddIceCandidate(String r1, int r2, String r3);

    private native void nativeAddIceCandidateWithObserver(String r1, int r2, String r3, AddIceObserver r4);

    private native boolean nativeAddLocalStream(long r1);

    private native RtpSender nativeAddTrack(long r1, List<String> r3);

    private native RtpTransceiver nativeAddTransceiverOfType(MediaStreamTrack.MediaType r1, RtpTransceiver.RtpTransceiverInit r2);

    private native RtpTransceiver nativeAddTransceiverWithTrack(long r1, RtpTransceiver.RtpTransceiverInit r3);

    private native void nativeClose();

    private native PeerConnectionState nativeConnectionState();

    private native void nativeCreateAnswer(SdpObserver r1, MediaConstraints r2);

    private native DataChannel nativeCreateDataChannel(String r1, DataChannel.Init r2);

    private native void nativeCreateOffer(SdpObserver r1, MediaConstraints r2);

    public static native long nativeCreatePeerConnectionObserver(Observer r0);

    private native RtpSender nativeCreateSender(String r1, String r2);

    public static native void nativeFreeOwnedPeerConnection(long r0);

    private native RtcCertificatePem nativeGetCertificate();

    private native SessionDescription nativeGetLocalDescription();

    private native long nativeGetNativePeerConnection();

    private native List<RtpReceiver> nativeGetReceivers();

    private native SessionDescription nativeGetRemoteDescription();

    private native List<RtpSender> nativeGetSenders();

    private native List<RtpTransceiver> nativeGetTransceivers();

    private native IceConnectionState nativeIceConnectionState();

    private native IceGatheringState nativeIceGatheringState();

    private native void nativeNewGetStats(RTCStatsCollectorCallback r1);

    private native void nativeNewGetStatsReceiver(long r1, RTCStatsCollectorCallback r3);

    private native void nativeNewGetStatsSender(long r1, RTCStatsCollectorCallback r3);

    private native boolean nativeOldGetStats(StatsObserver r1, long r2);

    private native boolean nativeRemoveIceCandidates(IceCandidate[] r1);

    private native void nativeRemoveLocalStream(long r1);

    private native boolean nativeRemoveTrack(long r1);

    private native void nativeRestartIce();

    private native void nativeSetAudioPlayout(boolean r1);

    private native void nativeSetAudioRecording(boolean r1);

    private native boolean nativeSetBitrate(Integer r1, Integer r2, Integer r3);

    private native boolean nativeSetConfiguration(RTCConfiguration r1);

    private native void nativeSetLocalDescription(SdpObserver r1, SessionDescription r2);

    private native void nativeSetLocalDescriptionAutomatically(SdpObserver r1);

    private native void nativeSetRemoteDescription(SdpObserver r1, SessionDescription r2);

    private native SignalingState nativeSignalingState();

    private native boolean nativeStartRtcEventLog(int r1, int r2);

    private native void nativeStopRtcEventLog();

    public void addIceCandidate(IceCandidate r3, AddIceObserver r4) {
        nativeAddIceCandidateWithObserver(r3.sdpMid, r3.sdpMLineIndex, r3.sdp, r4);
    }

    public boolean addIceCandidate(IceCandidate r3) {
        return nativeAddIceCandidate(r3.sdpMid, r3.sdpMLineIndex, r3.sdp);
    }

    public boolean addStream(MediaStream r3) {
        if (nativeAddLocalStream(r3.getNativeMediaStream()) == true) goto L6;
        return false;
    L6:
        this.localStreams.add(r3);
        return true;
    }

    public RtpSender addTrack(MediaStreamTrack r2) {
        return addTrack(r2, Collections.emptyList());
    }

    public RtpSender addTrack(MediaStreamTrack r3, List<String> r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L11;
        RtpSender r5 = nativeAddTrack(r3.getNativeMediaStreamTrack(), r4);
        if (r5 == null) goto L9;
        this.senders.add(r5);
        return r5;
    L9:
        throw new IllegalStateException("C++ addTrack failed.");
    L11:
        throw new NullPointerException("No MediaStreamTrack specified in addTrack.");
    }

    public RtpTransceiver addTransceiver(MediaStreamTrack.MediaType r2) {
        return addTransceiver(r2, new RtpTransceiver.RtpTransceiverInit());
    }

    public RtpTransceiver addTransceiver(MediaStreamTrack.MediaType r1, @Nullable RtpTransceiver.RtpTransceiverInit r2) {
        if (r1 == null) goto L12;
        if (r2 != null) goto L5;
        r2 = new RtpTransceiver.RtpTransceiverInit();
    L5:
        RtpTransceiver r3 = nativeAddTransceiverOfType(r1, r2);
        if (r3 == null) goto L10;
        this.transceivers.add(r3);
        return r3;
    L10:
        throw new IllegalStateException("C++ addTransceiver failed.");
    L12:
        throw new NullPointerException("No MediaType specified for addTransceiver.");
    }

    public RtpTransceiver addTransceiver(MediaStreamTrack r2) {
        return addTransceiver(r2, new RtpTransceiver.RtpTransceiverInit());
    }

    public RtpTransceiver addTransceiver(MediaStreamTrack r3, @Nullable RtpTransceiver.RtpTransceiverInit r4) {
        if (r3 == null) goto L12;
        if (r4 != null) goto L5;
        r4 = new RtpTransceiver.RtpTransceiverInit();
    L5:
        RtpTransceiver r5 = nativeAddTransceiverWithTrack(r3.getNativeMediaStreamTrack(), r4);
        if (r5 == null) goto L10;
        this.transceivers.add(r5);
        return r5;
    L10:
        throw new IllegalStateException("C++ addTransceiver failed.");
    L12:
        throw new NullPointerException("No MediaStreamTrack specified for addTransceiver.");
    }

    public void close() {
        nativeClose();
    }

    public PeerConnectionState connectionState() {
        return nativeConnectionState();
    }

    public void createAnswer(SdpObserver r1, MediaConstraints r2) {
        nativeCreateAnswer(r1, r2);
    }

    public DataChannel createDataChannel(String r1, DataChannel.Init r2) {
        return nativeCreateDataChannel(r1, r2);
    }

    public void createOffer(SdpObserver r1, MediaConstraints r2) {
        nativeCreateOffer(r1, r2);
    }

    public RtpSender createSender(String r1, String r2) {
        RtpSender r3 = nativeCreateSender(r1, r2);
        if (r3 == null) goto L5;
        this.senders.add(r3);
    L5:
        return r3;
    }

    public void dispose() {
        close();
        Iterator<MediaStream> r0 = this.localStreams.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        MediaStream r1 = r0.next();
        nativeRemoveLocalStream(r1.getNativeMediaStream());
        r1.dispose();
        goto L4
    L6:
        this.localStreams.clear();
        Iterator<RtpSender> r2 = this.senders.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r2.next().dispose();
        goto L8
    L10:
        this.senders.clear();
        Iterator<RtpReceiver> r3 = this.receivers.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        r3.next().dispose();
        goto L12
    L14:
        Iterator<RtpTransceiver> r4 = this.transceivers.iterator();
    L16:
        if (r4.hasNext() == false) goto L18;
        r4.next().dispose();
        goto L16
    L18:
        this.transceivers.clear();
        this.receivers.clear();
        nativeFreeOwnedPeerConnection(this.nativePeerConnection);
    }

    public RtcCertificatePem getCertificate() {
        return nativeGetCertificate();
    }

    public SessionDescription getLocalDescription() {
        return nativeGetLocalDescription();
    }

    @CalledByNative
    public long getNativeOwnedPeerConnection() {
        return this.nativePeerConnection;
    }

    public long getNativePeerConnection() {
        return nativeGetNativePeerConnection();
    }

    public List<RtpReceiver> getReceivers() {
        Iterator<RtpReceiver> r0 = this.receivers.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().dispose();
        goto L4
    L6:
        List<RtpReceiver> r1 = nativeGetReceivers();
        this.receivers = r1;
        return Collections.unmodifiableList(r1);
    }

    public SessionDescription getRemoteDescription() {
        return nativeGetRemoteDescription();
    }

    public List<RtpSender> getSenders() {
        Iterator<RtpSender> r0 = this.senders.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().dispose();
        goto L4
    L6:
        List<RtpSender> r1 = nativeGetSenders();
        this.senders = r1;
        return Collections.unmodifiableList(r1);
    }

    public void getStats(RTCStatsCollectorCallback r1) {
        nativeNewGetStats(r1);
    }

    public void getStats(RtpReceiver r3, RTCStatsCollectorCallback r4) {
        nativeNewGetStatsReceiver(r3.getNativeRtpReceiver(), r4);
    }

    public void getStats(RtpSender r3, RTCStatsCollectorCallback r4) {
        nativeNewGetStatsSender(r3.getNativeRtpSender(), r4);
    }

    @Deprecated
    public boolean getStats(StatsObserver r3, @Nullable MediaStreamTrack r4) {
        if (r4 != null) goto L4;
        long r0 = 0;
    L6:
        return nativeOldGetStats(r3, r0);
    L4:
        r0 = r4.getNativeMediaStreamTrack();
        goto L6
    }

    public List<RtpTransceiver> getTransceivers() {
        Iterator<RtpTransceiver> r0 = this.transceivers.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().dispose();
        goto L4
    L6:
        List<RtpTransceiver> r1 = nativeGetTransceivers();
        this.transceivers = r1;
        return Collections.unmodifiableList(r1);
    }

    public IceConnectionState iceConnectionState() {
        return nativeIceConnectionState();
    }

    public IceGatheringState iceGatheringState() {
        return nativeIceGatheringState();
    }

    public boolean removeIceCandidates(IceCandidate[] r1) {
        return nativeRemoveIceCandidates(r1);
    }

    public void removeStream(MediaStream r3) {
        nativeRemoveLocalStream(r3.getNativeMediaStream());
        this.localStreams.remove(r3);
    }

    public boolean removeTrack(RtpSender r3) {
        if (r3 == null) goto L6;
        return nativeRemoveTrack(r3.getNativeRtpSender());
    L6:
        throw new NullPointerException("No RtpSender specified for removeTrack.");
    }

    public void restartIce() {
        nativeRestartIce();
    }

    public void setAudioPlayout(boolean r1) {
        nativeSetAudioPlayout(r1);
    }

    public void setAudioRecording(boolean r1) {
        nativeSetAudioRecording(r1);
    }

    public boolean setBitrate(Integer r1, Integer r2, Integer r3) {
        return nativeSetBitrate(r1, r2, r3);
    }

    public boolean setConfiguration(RTCConfiguration r1) {
        return nativeSetConfiguration(r1);
    }

    public void setLocalDescription(SdpObserver r1) {
        nativeSetLocalDescriptionAutomatically(r1);
    }

    public void setLocalDescription(SdpObserver r1, SessionDescription r2) {
        nativeSetLocalDescription(r1, r2);
    }

    public void setRemoteDescription(SdpObserver r1, SessionDescription r2) {
        nativeSetRemoteDescription(r1, r2);
    }

    public SignalingState signalingState() {
        return nativeSignalingState();
    }

    public boolean startRtcEventLog(int r1, int r2) {
        return nativeStartRtcEventLog(r1, r2);
    }

    public void stopRtcEventLog() {
        nativeStopRtcEventLog();
    }
}
