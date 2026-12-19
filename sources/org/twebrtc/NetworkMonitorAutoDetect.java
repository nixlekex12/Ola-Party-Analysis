package org.twebrtc;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public class NetworkMonitorAutoDetect extends BroadcastReceiver implements NetworkChangeDetector {
    public static boolean includeWifiDirect;

    @Nullable
    public final ConnectivityManager.NetworkCallback allNetworkCallback;

    @GuardedBy
    public final Set<Network> availableNetworks;
    public NetworkChangeDetector.ConnectionType connectionType;
    public ConnectivityManagerDelegate connectivityManagerDelegate;
    public final Context context;
    public final IntentFilter intentFilter;
    public boolean isRegistered;

    @Nullable
    public final ConnectivityManager.NetworkCallback mobileNetworkCallback;
    public final NetworkChangeDetector.Observer observer;
    public WifiDirectManagerDelegate wifiDirectManagerDelegate;
    public WifiManagerDelegate wifiManagerDelegate;
    public String wifiSSID;

    public static class ConnectivityManagerDelegate {

        @NonNull
        @GuardedBy
        public final Set<Network> availableNetworks;

        @Nullable
        public final ConnectivityManager connectivityManager;
        public final boolean getAllNetworksFromCache;
        public final boolean includeOtherUidNetworks;
        public final boolean requestVPN;

        public ConnectivityManagerDelegate(Context r2, Set<Network> r3, String r4) {
            this((ConnectivityManager) r2.getSystemService("connectivity"), r3, r4);
        }

        @VisibleForTesting
        public ConnectivityManagerDelegate(ConnectivityManager r1, Set<Network> r2, String r3) {
            this.connectivityManager = r1;
            this.availableNetworks = r2;
            this.getAllNetworksFromCache = checkFieldTrial(r3, "getAllNetworksFromCache", false);
            this.requestVPN = checkFieldTrial(r3, "requestVPN", false);
            this.includeOtherUidNetworks = checkFieldTrial(r3, "includeOtherUidNetworks", false);
        }

        public static /* synthetic */ NetworkChangeDetector.NetworkInformation access$300(ConnectivityManagerDelegate r0, Network r1) {
            return r0.networkToInfo(r1);
        }

        public static /* synthetic */ NetworkChangeDetector.NetworkInformation access$700(ConnectivityManagerDelegate r0, NetworkInfo r1) {
            return r0.networkToInfoBelowLollipop(r1);
        }

        public static boolean checkFieldTrial(String r2, String r3, boolean r4) {
            if (r2.contains(r3 + ":true") == false) goto L7;
            return true;
        L7:
            if (r2.contains(r3 + ":false") == false) goto L10;
            return false;
        L10:
            return r4;
        }

        private IpAddressInfo getIpAddressInfo() {
            ArrayList r0 = new ArrayList();
            String r1 = "";
            Enumeration<NetworkInterface> r2 = NetworkInterface.getNetworkInterfaces();     // Catch: SocketException -> L15
        L5:
            if (r2.hasMoreElements() == false) goto L18;
            NetworkInterface r3 = r2.nextElement();     // Catch: SocketException -> L15
            Enumeration<InetAddress> r4 = r3.getInetAddresses();     // Catch: SocketException -> L15
        L8:
            if (r4.hasMoreElements() == false) goto L5;
            InetAddress r5 = r4.nextElement();     // Catch: SocketException -> L15
            if (r5.isLoopbackAddress() == true) goto L8;
            if ((r5 instanceof Inet4Address) == false) goto L8;
            r0.add(r5);     // Catch: SocketException -> L15
            r1 = r3.getDisplayName();     // Catch: SocketException -> L15
        L18:
            return new IpAddressInfo((InetAddress[]) r0.toArray(new InetAddress[r0.size()]), r1);
        L15:
            e = move-exception;
            StringBuilder r6 = com.android.tools.r8.a.a("SocketException: ");
            r6.append(e.toString());
            Logging.e("NetworkMonitorAutoDetect", r6.toString());
            goto L18
        }

        private NetworkState getNetworkState(@Nullable NetworkInfo r14) {
            if (r14 == null) goto L9;
            if (r14.isConnected() == false) goto L9;
            return new NetworkState(true, r14.getType(), r14.getSubtype(), -1, -1);
        L9:
            return new NetworkState(false, -1, -1, -1, -1);
        }

        @Nullable
        @RequiresApi
        private NetworkChangeDetector.NetworkInformation networkToInfo(@Nullable Network r12) {
            if (r12 == null) goto L26;
            ConnectivityManager r1 = this.connectivityManager;
            if (r1 == null) goto L27;
            LinkProperties r2 = r1.getLinkProperties(r12);
            if (r2 != null) goto L12;
            StringBuilder r3 = com.android.tools.r8.a.a("Detected unknown network: ");
            r3.append(r12.toString());
            Logging.w("NetworkMonitorAutoDetect", r3.toString());
            return null;
        L12:
            if (r2.getInterfaceName() != null) goto L15;
            StringBuilder r4 = com.android.tools.r8.a.a("Null interface name for network ");
            r4.append(r12.toString());
            Logging.w("NetworkMonitorAutoDetect", r4.toString());
            return null;
        L15:
            NetworkState r5 = getNetworkState(r12);
            NetworkChangeDetector.ConnectionType r6 = NetworkMonitorAutoDetect.getConnectionType(r5);
            if (r6 != NetworkChangeDetector.ConnectionType.CONNECTION_NONE) goto L20;
            StringBuilder r7 = com.android.tools.r8.a.a("Network ");
            r7.append(r12.toString());
            r7.append(" is disconnected");
            Logging.d("NetworkMonitorAutoDetect", r7.toString());
            return null;
        L20:
            if (r6 != NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN) goto L22;
        L23:
            StringBuilder r0 = com.android.tools.r8.a.a("Network ");
            r0.append(r12.toString());
            r0.append(" connection type is ");
            r0.append(r6);
            r0.append(" because it has type ");
            r0.append(r5.getNetworkType());
            r0.append(" and subtype ");
            r0.append(r5.getNetworkSubType());
            Logging.d("NetworkMonitorAutoDetect", r0.toString());
        L24:
            NetworkChangeDetector.ConnectionType r8 = NetworkMonitorAutoDetect.access$400(r5);
            return new NetworkChangeDetector.NetworkInformation(r2.getInterfaceName(), r6, r8, NetworkMonitorAutoDetect.access$000(r12), getIPAddresses(r2));
        L22:
            if (r6 != NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR) goto L24;
        L27:
            return null;
        L26:
            return null;
        }

        @Nullable
        private NetworkChangeDetector.NetworkInformation networkToInfoBelowLollipop(NetworkInfo r12) {
            if (this.connectivityManager != null) goto L5;
            return null;
        L5:
            IpAddressInfo r0 = getIpAddressInfo();
            if (IpAddressInfo.access$500(r0) == null) goto L8;
            StringBuilder r2 = com.android.tools.r8.a.a("IP address name: ");
            r2.append(IpAddressInfo.access$600(r0));
            Logging.d("NetworkMonitorAutoDetect", r2.toString());
        L9:
            NetworkState r3 = getNetworkState(r12);
            NetworkChangeDetector.ConnectionType r6 = NetworkMonitorAutoDetect.getConnectionType(r3);
            if (r6 != NetworkChangeDetector.ConnectionType.CONNECTION_NONE) goto L14;
            StringBuilder r1 = com.android.tools.r8.a.a("Network ");
            r1.append(r12.toString());
            r1.append(" is disconnected");
            Logging.d("NetworkMonitorAutoDetect", r1.toString());
            return null;
        L14:
            if (r6 != NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN) goto L16;
        L17:
            StringBuilder r4 = com.android.tools.r8.a.a("Network ");
            r4.append(r12.toString());
            r4.append(" connection type is ");
            r4.append(r6);
            r4.append(" because it has type ");
            r4.append(r3.getNetworkType());
            r4.append(" and subtype ");
            r4.append(r3.getNetworkSubType());
            Logging.d("NetworkMonitorAutoDetect", r4.toString());
        L19:
            return new NetworkChangeDetector.NetworkInformation(IpAddressInfo.access$600(r0), r6, NetworkMonitorAutoDetect.access$400(r3), r12.hashCode(), getIPAddressesBelowLollipop(IpAddressInfo.access$500(r0)));
        L16:
            if (r6 != NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR) goto L19;
        L8:
            Logging.e("NetworkMonitorAutoDetect", "Failed to get IP address");
            goto L9
        }

        @RequiresApi
        @VisibleForTesting
        public NetworkRequest createNetworkRequest() {
            NetworkRequest.Builder r0 = new NetworkRequest.Builder().addCapability(12);
            if (this.requestVPN == false) goto L6;
            r0.removeCapability(15);
        L6:
            return r0.build();
        }

        @Nullable
        public List<NetworkChangeDetector.NetworkInformation> getActiveNetworkList() {
            if (supportNetworkCallback() == true) goto L6;
            return null;
        L6:
            ArrayList r0 = new ArrayList();
            Network[] r1 = getAllNetworks();
            int r2 = r1.length;
            int r3 = 0;
        L7:
            if (r3 >= r2) goto L12;
            NetworkChangeDetector.NetworkInformation r4 = networkToInfo(r1[r3]);
            if (r4 == null) goto L11;
            r0.add(r4);
        L11:
            r3 = r3 + 1;
            goto L7
        L12:
            return r0;
        }

        public Network[] getAllNetworks() {
            if (this.connectivityManager != null) goto L7;
            return new Network[0];
        L7:
            if (supportNetworkCallback() == false) goto L19;
            if (this.getAllNetworksFromCache == false) goto L19;
            Set<Network> r0 = this.availableNetworks;
            monitor-enter(r0);
            Network[] r1 = (Network[]) this.availableNetworks.toArray(new Network[0]);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            return r1;
        L15:
            th = move-exception;
            throw th;
        L19:
            return this.connectivityManager.getAllNetworks();
        }

        @RequiresApi
        public long getDefaultNetId() {
            if (supportNetworkCallback() == true) goto L5;
            return -1;
        L5:
            NetworkInfo r0 = this.connectivityManager.getActiveNetworkInfo();
            if (r0 != null) goto L8;
            return -1;
        L8:
            Network[] r3 = getAllNetworks();
            int r4 = r3.length;
            int r5 = 0;
            long r6 = -1;
        L9:
            if (r5 >= r4) goto L23;
            Network r8 = r3[r5];
            if (hasInternetCapability(r8) == false) goto L22;
            NetworkInfo r9 = this.connectivityManager.getNetworkInfo(r8);
            if (r9 == null) goto L22;
            if (r9.getType() != r0.getType()) goto L22;
            if (r6 != (-1)) goto L21;
            r6 = NetworkMonitorAutoDetect.access$000(r8);
            goto L22
        L21:
            throw new RuntimeException("Multiple connected networks of same type are not supported.");
        L22:
            r5 = r5 + 1;
            goto L9
        L23:
            return r6;
        }

        @RequiresApi
        public NetworkChangeDetector.IPAddress[] getIPAddresses(LinkProperties r5) {
            NetworkChangeDetector.IPAddress[] r0 = new NetworkChangeDetector.IPAddress[r5.getLinkAddresses().size()];
            Iterator<LinkAddress> r6 = r5.getLinkAddresses().iterator();
            int r1 = 0;
        L4:
            if (r6.hasNext() == false) goto L6;
            r0[r1] = new NetworkChangeDetector.IPAddress(r6.next().getAddress().getAddress());
            r1 = r1 + 1;
            goto L4
        L6:
            return r0;
        }

        public NetworkChangeDetector.IPAddress[] getIPAddressesBelowLollipop(InetAddress[] r5) {
            NetworkChangeDetector.IPAddress[] r0 = new NetworkChangeDetector.IPAddress[r5.length];
            int r1 = 0;
        L4:
            if (r1 >= r5.length) goto L6;
            r0[r1] = new NetworkChangeDetector.IPAddress(r5[r1].getAddress());
            r1 = r1 + 1;
            goto L4
        L6:
            return r0;
        }

        public NetworkState getNetworkState() {
            ConnectivityManager r0 = this.connectivityManager;
            if (r0 != null) goto L7;
            return new NetworkState(false, -1, -1, -1, -1);
        L7:
            return getNetworkState(r0.getActiveNetworkInfo());
        }

        @RequiresApi
        public NetworkState getNetworkState(@Nullable Network r18) {
            if (r18 == null) goto L39;
            ConnectivityManager r2 = this.connectivityManager;
            if (r2 == null) goto L39;
            NetworkInfo r3 = r2.getNetworkInfo(r18);
            if (r3 != null) goto L12;
            StringBuilder r4 = com.android.tools.r8.a.a("Couldn't retrieve information from network ");
            r4.append(r18.toString());
            Logging.w("NetworkMonitorAutoDetect", r4.toString());
            return new NetworkState(false, -1, -1, -1, -1);
        L12:
            if (r3.getType() == 17) goto L23;
            NetworkCapabilities r1 = this.connectivityManager.getNetworkCapabilities(r18);
            if (r1 == null) goto L21;
            if (r1.hasTransport(4) == false) goto L21;
            return new NetworkState(r3.isConnected(), 17, -1, r3.getType(), r3.getSubtype());
        L21:
            return getNetworkState(r3);
        L23:
            if (r3.getType() != 17) goto L37;
            if (Build.VERSION.SDK_INT < 23) goto L35;
            if (r18.equals(androidx.work.impl.constraints.trackers.e.a(this.connectivityManager)) == false) goto L35;
            NetworkInfo r5 = this.connectivityManager.getActiveNetworkInfo();
            if (r5 == null) goto L35;
            if (r5.getType() == 17) goto L35;
            return new NetworkState(r3.isConnected(), 17, -1, r5.getType(), r5.getSubtype());
        L35:
            return new NetworkState(r3.isConnected(), 17, -1, -1, -1);
        L37:
            return getNetworkState(r3);
        L39:
            return new NetworkState(false, -1, -1, -1, -1);
        }

        @RequiresApi
        public boolean hasInternetCapability(Network r3) {
            ConnectivityManager r0 = this.connectivityManager;
            if (r0 != null) goto L5;
            return false;
        L5:
            NetworkCapabilities r4 = r0.getNetworkCapabilities(r3);
            if (r4 != null) goto L8;
            return false;
        L8:
            if (r4.hasCapability(12) == false) goto L12;
            return true;
        L12:
            return false;
        }

        @RequiresApi
        public void registerNetworkCallback(ConnectivityManager.NetworkCallback r3) {
            this.connectivityManager.registerNetworkCallback(createNetworkRequest(), r3);
        }

        @RequiresApi
        public void releaseCallback(ConnectivityManager.NetworkCallback r3) {
            if (supportNetworkCallback() == false) goto L6;
            Logging.d("NetworkMonitorAutoDetect", "Unregister network callback");
            this.connectivityManager.unregisterNetworkCallback(r3);
            return;
        }

        @RequiresApi
        public void requestMobileNetwork(ConnectivityManager.NetworkCallback r4) {
            NetworkRequest.Builder r0 = new NetworkRequest.Builder();
            r0.addCapability(12).addTransportType(0);
            this.connectivityManager.requestNetwork(r0.build(), r4);
        }

        public boolean supportNetworkCallback() {
            if (this.connectivityManager == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class IpAddressInfo {
        public InetAddress[] addresses;
        public String name;

        public IpAddressInfo(InetAddress[] r1, String r2) {
            this.addresses = r1;
            this.name = r2;
        }

        public static /* synthetic */ InetAddress[] access$500(IpAddressInfo r0) {
            return r0.addresses;
        }

        public static /* synthetic */ String access$600(IpAddressInfo r0) {
            return r0.name;
        }

        public InetAddress[] getAddresses() {
            return this.addresses;
        }

        public String getName() {
            return this.name;
        }
    }

    public static class NetworkState {
        public final boolean connected;
        public final int subtype;
        public final int type;
        public final int underlyingNetworkSubtypeForVpn;
        public final int underlyingNetworkTypeForVpn;

        public NetworkState(boolean r1, int r2, int r3, int r4, int r5) {
            this.connected = r1;
            this.type = r2;
            this.subtype = r3;
            this.underlyingNetworkTypeForVpn = r4;
            this.underlyingNetworkSubtypeForVpn = r5;
        }

        public int getNetworkSubType() {
            return this.subtype;
        }

        public int getNetworkType() {
            return this.type;
        }

        public int getUnderlyingNetworkSubtypeForVpn() {
            return this.underlyingNetworkSubtypeForVpn;
        }

        public int getUnderlyingNetworkTypeForVpn() {
            return this.underlyingNetworkTypeForVpn;
        }

        public boolean isConnected() {
            return this.connected;
        }
    }

    @RequiresApi
    @VisibleForTesting
    public class SimpleNetworkCallback extends ConnectivityManager.NetworkCallback {

        @GuardedBy
        public final Set<Network> availableNetworks;
        public final /* synthetic */ NetworkMonitorAutoDetect this$0;

        public SimpleNetworkCallback(NetworkMonitorAutoDetect r1, Set<Network> r2) {
            this.this$0 = r1;
            this.availableNetworks = r2;
        }

        private void onNetworkChanged(Network r2) {
            NetworkChangeDetector.NetworkInformation r3 = ConnectivityManagerDelegate.access$300(NetworkMonitorAutoDetect.access$200(this.this$0), r2);
            if (r3 == null) goto L6;
            NetworkMonitorAutoDetect.access$100(this.this$0).onNetworkConnect(r3);
            return;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network r4) {
            StringBuilder r0 = com.android.tools.r8.a.a("Network handle: ");
            r0.append(NetworkMonitorAutoDetect.access$000(r4));
            r0.append(" becomes available: ");
            r0.append(r4.toString());
            Logging.d("NetworkMonitorAutoDetect", r0.toString());
            Set<Network> r1 = this.availableNetworks;
            monitor-enter(r1);
            this.availableNetworks.add(r4);     // Catch: Throwable -> L8
            monitor-exit(r1);     // Catch: Throwable -> L8
            onNetworkChanged(r4);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network r4, NetworkCapabilities r5) {
            StringBuilder r0 = com.android.tools.r8.a.a("handle: ");
            r0.append(NetworkMonitorAutoDetect.access$000(r4));
            r0.append(" capabilities changed: ");
            r0.append(r5.toString());
            Logging.d("NetworkMonitorAutoDetect", r0.toString());
            onNetworkChanged(r4);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network r3, LinkProperties r4) {
            StringBuilder r5 = com.android.tools.r8.a.a("handle: ");
            r5.append(NetworkMonitorAutoDetect.access$000(r3));
            r5.append(" link properties changed");
            Logging.d("NetworkMonitorAutoDetect", r5.toString());
            onNetworkChanged(r3);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network r4, int r5) {
            StringBuilder r0 = com.android.tools.r8.a.a("Network handle: ");
            r0.append(NetworkMonitorAutoDetect.access$000(r4));
            r0.append(", ");
            r0.append(r4.toString());
            r0.append(" is about to lose in ");
            r0.append(r5);
            r0.append("ms");
            Logging.d("NetworkMonitorAutoDetect", r0.toString());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network r4) {
            StringBuilder r0 = com.android.tools.r8.a.a("Network handle: ");
            r0.append(NetworkMonitorAutoDetect.access$000(r4));
            r0.append(", ");
            r0.append(r4.toString());
            r0.append(" is disconnected");
            Logging.d("NetworkMonitorAutoDetect", r0.toString());
            Set<Network> r1 = this.availableNetworks;
            monitor-enter(r1);
            this.availableNetworks.remove(r4);     // Catch: Throwable -> L8
            monitor-exit(r1);     // Catch: Throwable -> L8
            NetworkMonitorAutoDetect.access$100(this.this$0).onNetworkDisconnect(NetworkMonitorAutoDetect.access$000(r4));
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    public static class WifiDirectManagerDelegate extends BroadcastReceiver {
        public final Context context;
        public final NetworkChangeDetector.Observer observer;

        @Nullable
        public NetworkChangeDetector.NetworkInformation wifiP2pNetworkInfo;

        public WifiDirectManagerDelegate(NetworkChangeDetector.Observer r3, Context r4) {
            this.context = r4;
            this.observer = r3;
            IntentFilter r5 = new IntentFilter();
            r5.addAction("android.net.wifi.p2p.STATE_CHANGED");
            r5.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            r4.registerReceiver(this, r5);
            if (Build.VERSION.SDK_INT <= 28) goto L6;
            WifiP2pManager r6 = (WifiP2pManager) r4.getSystemService("wifip2p");
            r6.requestGroupInfo(r6.initialize(r4, r4.getMainLooper(), null), new j(this));
            return;
        }

        private /* synthetic */ void a(WifiP2pGroup r1) {
            onWifiP2pGroupChange(r1);
        }

        public static /* synthetic */ void a(WifiDirectManagerDelegate r0, WifiP2pGroup r1) {
            r0.a(r1);
        }

        private void onWifiP2pGroupChange(@Nullable WifiP2pGroup r10) {
            if (r10 != null) goto L4;
            return;
        L4:
            if (r10.getInterface() == null) goto L20;
            ArrayList r0 = Collections.list(NetworkInterface.getByName(r10.getInterface()).getInetAddresses());
            NetworkChangeDetector.IPAddress[] r8 = new NetworkChangeDetector.IPAddress[r0.size()];
            int r1 = 0;
        L9:
            if (r1 >= r0.size()) goto L11;
            r8[r1] = new NetworkChangeDetector.IPAddress(((InetAddress) r0.get(r1)).getAddress());
            r1 = r1 + 1;
            goto L9
        L11:
            NetworkChangeDetector.NetworkInformation r2 = new NetworkChangeDetector.NetworkInformation(r10.getInterface(), NetworkChangeDetector.ConnectionType.CONNECTION_WIFI, NetworkChangeDetector.ConnectionType.CONNECTION_NONE, 0, r8);
            this.wifiP2pNetworkInfo = r2;
            this.observer.onNetworkConnect(r2);
            return;
        L13:
            e = move-exception;
            Logging.e("NetworkMonitorAutoDetect", "Unable to get WifiP2p network interface", e);
            return;
        }

        private void onWifiP2pStateChange(int r3) {
            if (r3 != 1) goto L6;
            this.wifiP2pNetworkInfo = null;
            this.observer.onNetworkDisconnect(0);
            return;
        }

        public List<NetworkChangeDetector.NetworkInformation> getActiveNetworkList() {
            NetworkChangeDetector.NetworkInformation r0 = this.wifiP2pNetworkInfo;
            if (r0 == null) goto L7;
            return Collections.singletonList(r0);
        L7:
            return Collections.emptyList();
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"InlinedApi"})
        public void onReceive(Context r2, Intent r3) {
            if ("android.net.wifi.p2p.CONNECTION_STATE_CHANGE".equals(r3.getAction()) == false) goto L6;
            onWifiP2pGroupChange((WifiP2pGroup) r3.getParcelableExtra("p2pGroupInfo"));
            return;
        L6:
            if ("android.net.wifi.p2p.STATE_CHANGED".equals(r3.getAction()) == false) goto L10;
            onWifiP2pStateChange(r3.getIntExtra("wifi_p2p_state", 0));
            return;
        }

        public void release() {
            this.context.unregisterReceiver(this);
        }
    }

    public static class WifiManagerDelegate {

        @Nullable
        public final Context context;

        public WifiManagerDelegate() {
            this.context = null;
        }

        public WifiManagerDelegate(Context r1) {
            this.context = r1;
        }

        public String getWifiSSID() {
            Intent r0 = this.context.registerReceiver(null, new IntentFilter("android.net.wifi.STATE_CHANGE"));
            if (r0 == null) goto L9;
            WifiInfo r1 = (WifiInfo) r0.getParcelableExtra("wifiInfo");
            if (r1 == null) goto L11;
            String r2 = r1.getSSID();
            if (r2 == null) goto L12;
            return r2;
        L12:
            return "";
        L11:
            return "";
        L9:
            return "";
        }
    }

    public NetworkMonitorAutoDetect(NetworkChangeDetector.Observer r7, Context r8) {
        HashSet r3 = new HashSet();
        this.availableNetworks = r3;
        this.observer = r7;
        this.context = r8;
        this.connectivityManagerDelegate = new ConnectivityManagerDelegate(r8, r3, r7.getFieldTrialsString());
        this.wifiManagerDelegate = new WifiManagerDelegate(r8);
        NetworkState r4 = this.connectivityManagerDelegate.getNetworkState();
        this.connectionType = getConnectionType(r4);
        this.wifiSSID = getWifiSSID(r4);
        this.intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (includeWifiDirect == false) goto L5;
        this.wifiDirectManagerDelegate = new WifiDirectManagerDelegate(r7, r8);
    L5:
        registerReceiver();
        SimpleNetworkCallback r9 = null;
        if (this.connectivityManagerDelegate.supportNetworkCallback() == false) goto L19;
        ConnectivityManager.NetworkCallback r10 = new ConnectivityManager.NetworkCallback();
        this.connectivityManagerDelegate.requestMobileNetwork(r10);     // Catch: Exception -> L10 SecurityException -> L12
    L14:
        this.mobileNetworkCallback = r10;
        SimpleNetworkCallback r11 = new SimpleNetworkCallback(this, this.availableNetworks);
        this.connectivityManagerDelegate.registerNetworkCallback(r11);     // Catch: Exception -> L17
        r9 = r11;
    L20:
        this.allNetworkCallback = r9;
        return;
    L17:
        e = move-exception;
        Logging.w("NetworkMonitorAutoDetect", "An exception(" + e + " cause:" + e.getCause() + ") occurred while calling registerNetworkCallback().");
        goto L20
    L12:
        String r12 = "Unable to obtain permission to request a cellular network.";
    L13:
        Logging.w("NetworkMonitorAutoDetect", r12);
        r10 = null;
    L10:
        e = move-exception;
        r12 = "An exception(" + e + " cause:" + e.getCause() + ") occurred while requesting a cellular network.";
        goto L13
    L19:
        this.mobileNetworkCallback = null;
        goto L20
    }

    public static /* synthetic */ long access$000(Network r2) {
        return networkToNetId(r2);
    }

    public static /* synthetic */ NetworkChangeDetector.Observer access$100(NetworkMonitorAutoDetect r0) {
        return r0.observer;
    }

    public static /* synthetic */ ConnectivityManagerDelegate access$200(NetworkMonitorAutoDetect r0) {
        return r0.connectivityManagerDelegate;
    }

    public static /* synthetic */ NetworkChangeDetector.ConnectionType access$400(NetworkState r0) {
        return getUnderlyingConnectionTypeForVpn(r0);
    }

    private void connectionTypeChanged(NetworkState r3) {
        NetworkChangeDetector.ConnectionType r0 = getConnectionType(r3);
        String r4 = getWifiSSID(r3);
        if (r0 == this.connectionType) goto L5;
    L7:
        this.connectionType = r0;
        this.wifiSSID = r4;
        StringBuilder r5 = com.android.tools.r8.a.a("Network connectivity changed, type is: ");
        r5.append(this.connectionType);
        Logging.d("NetworkMonitorAutoDetect", r5.toString());
        this.observer.onConnectionTypeChanged(r0);
        return;
    L5:
        if (r4.equals(this.wifiSSID) == false) goto L7;
    }

    public static NetworkChangeDetector.ConnectionType getConnectionType(NetworkState r2) {
        return getConnectionType(r2.isConnected(), r2.getNetworkType(), r2.getNetworkSubType());
    }

    public static NetworkChangeDetector.ConnectionType getConnectionType(boolean r0, int r1, int r2) {
        if (r0 == false) goto L4;
        if (r1 != 0) goto L7;
    L32:
        switch(r2) {
            case 1: goto L42;
            case 2: goto L42;
            case 3: goto L40;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L40;
            case 7: goto L42;
            case 8: goto L40;
            case 9: goto L40;
            case 10: goto L40;
            case 11: goto L42;
            case 12: goto L40;
            case 13: goto L38;
            case 14: goto L40;
            case 15: goto L40;
            case 16: goto L42;
            case 17: goto L40;
            case 18: goto L38;
            case 19: goto L34;
            case 20: goto L36;
            default: goto L34;
        };
    L34:
        return NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
    L36:
        return NetworkChangeDetector.ConnectionType.CONNECTION_5G;
    L38:
        return NetworkChangeDetector.ConnectionType.CONNECTION_4G;
    L40:
        return NetworkChangeDetector.ConnectionType.CONNECTION_3G;
    L42:
        return NetworkChangeDetector.ConnectionType.CONNECTION_2G;
    L7:
        if (r1 == 1) goto L31;
        if (r1 == 9) goto L29;
        if (r1 == 17) goto L27;
        if (r1 == 4) goto L32;
        if (r1 == 5) goto L32;
        if (r1 == 6) goto L25;
        if (r1 == 7) goto L23;
        return NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN;
    L23:
        return NetworkChangeDetector.ConnectionType.CONNECTION_BLUETOOTH;
    L25:
        return NetworkChangeDetector.ConnectionType.CONNECTION_4G;
    L27:
        return NetworkChangeDetector.ConnectionType.CONNECTION_VPN;
    L29:
        return NetworkChangeDetector.ConnectionType.CONNECTION_ETHERNET;
    L31:
        return NetworkChangeDetector.ConnectionType.CONNECTION_WIFI;
    L4:
        return NetworkChangeDetector.ConnectionType.CONNECTION_NONE;
    }

    public static NetworkChangeDetector.ConnectionType getUnderlyingConnectionTypeForVpn(NetworkState r2) {
        if (r2.getNetworkType() == 17) goto L7;
        return NetworkChangeDetector.ConnectionType.CONNECTION_NONE;
    L7:
        return getConnectionType(r2.isConnected(), r2.getUnderlyingNetworkTypeForVpn(), r2.getUnderlyingNetworkSubtypeForVpn());
    }

    private String getWifiSSID(NetworkState r2) {
        if (getConnectionType(r2) == NetworkChangeDetector.ConnectionType.CONNECTION_WIFI) goto L7;
        return "";
    L7:
        return this.wifiManagerDelegate.getWifiSSID();
    }

    public static long networkToNetId(Network r2) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return org.chromium.base.compat.c.a(r2);
    L7:
        return Integer.parseInt(r2.toString());
    }

    private void registerReceiver() {
        if (this.isRegistered == false) goto L5;
        return;
    L5:
        this.isRegistered = true;
        this.context.registerReceiver(this, this.intentFilter);
    }

    public static void setIncludeWifiDirect(boolean r0) {
        includeWifiDirect = r0;
    }

    private void unregisterReceiver() {
        if (this.isRegistered == true) goto L5;
        return;
    L5:
        this.isRegistered = false;
        this.context.unregisterReceiver(this);
    }

    @Override // org.twebrtc.NetworkChangeDetector
    public void destroy() {
        ConnectivityManager.NetworkCallback r0 = this.allNetworkCallback;
        if (r0 == null) goto L5;
        this.connectivityManagerDelegate.releaseCallback(r0);
    L5:
        ConnectivityManager.NetworkCallback r1 = this.mobileNetworkCallback;
        if (r1 == null) goto L8;
        this.connectivityManagerDelegate.releaseCallback(r1);
    L8:
        WifiDirectManagerDelegate r2 = this.wifiDirectManagerDelegate;
        if (r2 == null) goto L11;
        r2.release();
    L11:
        unregisterReceiver();
    }

    @Override // org.twebrtc.NetworkChangeDetector
    @Nullable
    public List<NetworkChangeDetector.NetworkInformation> getActiveNetworkList() {
        List<NetworkChangeDetector.NetworkInformation> r0 = this.connectivityManagerDelegate.getActiveNetworkList();
        if (r0 != null) goto L6;
        return null;
    L6:
        ArrayList r1 = new ArrayList(r0);
        WifiDirectManagerDelegate r2 = this.wifiDirectManagerDelegate;
        if (r2 == null) goto L9;
        r1.addAll(r2.getActiveNetworkList());
    L9:
        return r1;
    }

    @Override // org.twebrtc.NetworkChangeDetector
    public NetworkChangeDetector.ConnectionType getCurrentConnectionType() {
        return getConnectionType(getCurrentNetworkState());
    }

    public NetworkState getCurrentNetworkState() {
        return this.connectivityManagerDelegate.getNetworkState();
    }

    public long getDefaultNetId() {
        return this.connectivityManagerDelegate.getDefaultNetId();
    }

    public boolean isReceiverRegisteredForTesting() {
        return this.isRegistered;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        NetworkState r4 = getCurrentNetworkState();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r3.getAction()) == false) goto L6;
        connectionTypeChanged(r4);
        return;
    }

    public void setConnectivityManagerDelegateForTests(ConnectivityManagerDelegate r1) {
        this.connectivityManagerDelegate = r1;
    }

    public void setWifiManagerDelegateForTests(WifiManagerDelegate r1) {
        this.wifiManagerDelegate = r1;
    }

    @Override // org.twebrtc.NetworkChangeDetector
    public boolean supportNetworkCallback() {
        return this.connectivityManagerDelegate.supportNetworkCallback();
    }
}
