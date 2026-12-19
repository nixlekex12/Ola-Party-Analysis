package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public interface NetworkChangeDetector {

    public static final enum ConnectionType extends Enum<ConnectionType> {
        public static final /* synthetic */ ConnectionType[] $VALUES = null;
        public static final ConnectionType CONNECTION_2G = null;
        public static final ConnectionType CONNECTION_3G = null;
        public static final ConnectionType CONNECTION_4G = null;
        public static final ConnectionType CONNECTION_5G = null;
        public static final ConnectionType CONNECTION_BLUETOOTH = null;
        public static final ConnectionType CONNECTION_ETHERNET = null;
        public static final ConnectionType CONNECTION_NONE = null;
        public static final ConnectionType CONNECTION_UNKNOWN = null;
        public static final ConnectionType CONNECTION_UNKNOWN_CELLULAR = null;
        public static final ConnectionType CONNECTION_VPN = null;
        public static final ConnectionType CONNECTION_WIFI = null;

        static {
            ConnectionType r0 = new ConnectionType("CONNECTION_UNKNOWN", 0);
            CONNECTION_UNKNOWN = r0;
            ConnectionType r1 = new ConnectionType("CONNECTION_ETHERNET", 1);
            CONNECTION_ETHERNET = r1;
            ConnectionType r3 = new ConnectionType("CONNECTION_WIFI", 2);
            CONNECTION_WIFI = r3;
            ConnectionType r5 = new ConnectionType("CONNECTION_5G", 3);
            CONNECTION_5G = r5;
            ConnectionType r7 = new ConnectionType("CONNECTION_4G", 4);
            CONNECTION_4G = r7;
            ConnectionType r9 = new ConnectionType("CONNECTION_3G", 5);
            CONNECTION_3G = r9;
            ConnectionType r11 = new ConnectionType("CONNECTION_2G", 6);
            CONNECTION_2G = r11;
            ConnectionType r13 = new ConnectionType("CONNECTION_UNKNOWN_CELLULAR", 7);
            CONNECTION_UNKNOWN_CELLULAR = r13;
            ConnectionType r15 = new ConnectionType("CONNECTION_BLUETOOTH", 8);
            CONNECTION_BLUETOOTH = r15;
            ConnectionType r14 = new ConnectionType("CONNECTION_VPN", 9);
            CONNECTION_VPN = r14;
            ConnectionType r12 = new ConnectionType("CONNECTION_NONE", 10);
            CONNECTION_NONE = r12;
            $VALUES = new ConnectionType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        }

        public ConnectionType(String r1, int r2) {
            super(r1, r2);
        }

        public static ConnectionType valueOf(String r1) {
            return (ConnectionType) Enum.valueOf(ConnectionType.class, r1);
        }

        public static ConnectionType[] values() {
            return (ConnectionType[]) $VALUES.clone();
        }
    }

    public static class IPAddress {
        public final byte[] address;

        public IPAddress(byte[] r1) {
            this.address = r1;
        }

        @CalledByNative("IPAddress")
        private byte[] getAddress() {
            return this.address;
        }
    }

    public static class NetworkInformation {
        public final long handle;
        public final IPAddress[] ipAddresses;
        public final String name;
        public final ConnectionType type;
        public final ConnectionType underlyingTypeForVpn;

        public NetworkInformation(String r1, ConnectionType r2, ConnectionType r3, long r4, IPAddress[] r6) {
            this.name = r1;
            this.type = r2;
            this.underlyingTypeForVpn = r3;
            this.handle = r4;
            this.ipAddresses = r6;
        }

        @CalledByNative("NetworkInformation")
        private ConnectionType getConnectionType() {
            return this.type;
        }

        @CalledByNative("NetworkInformation")
        private long getHandle() {
            return this.handle;
        }

        @CalledByNative("NetworkInformation")
        private IPAddress[] getIpAddresses() {
            return this.ipAddresses;
        }

        @CalledByNative("NetworkInformation")
        private String getName() {
            return this.name;
        }

        @CalledByNative("NetworkInformation")
        private ConnectionType getUnderlyingConnectionTypeForVpn() {
            return this.underlyingTypeForVpn;
        }
    }

    public static abstract class Observer {
        public Observer() {
        }

        public String getFieldTrialsString() {
            return "";
        }

        public abstract void onConnectionTypeChanged(ConnectionType r1);

        public abstract void onNetworkConnect(NetworkInformation r1);

        public abstract void onNetworkDisconnect(long r1);

        public abstract void onNetworkPreference(List<ConnectionType> r1, int r2);
    }

    void destroy();

    @Nullable
    List<NetworkInformation> getActiveNetworkList();

    ConnectionType getCurrentConnectionType();

    boolean supportNetworkCallback();
}
