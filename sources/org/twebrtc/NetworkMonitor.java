package org.twebrtc;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class NetworkMonitor {
    public volatile NetworkChangeDetector.ConnectionType currentConnectionType;
    public final ArrayList<Long> nativeNetworkObservers;

    @Nullable
    public NetworkChangeDetector networkChangeDetector;
    public NetworkChangeDetectorFactory networkChangeDetectorFactory;
    public final Object networkChangeDetectorLock;
    public final ArrayList<NetworkObserver> networkObservers;
    public int numObservers;

    public static class InstanceHolder {
        public static final NetworkMonitor instance = null;

        static {
            instance = new NetworkMonitor(null);
        }

        public InstanceHolder() {
        }
    }

    public interface NetworkObserver {
        void onConnectionTypeChanged(NetworkChangeDetector.ConnectionType r1);
    }

    public NetworkMonitor() {
        this.networkChangeDetectorFactory = new AnonymousClass1(this);
        this.networkChangeDetectorLock = new Object();
        this.nativeNetworkObservers = new ArrayList();
        this.networkObservers = new ArrayList();
        this.numObservers = 0;
        this.currentConnectionType = NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN;
    }

    public /* synthetic */ NetworkMonitor(AnonymousClass1 r1) {
        this();
    }

    public static /* synthetic */ void access$100(NetworkMonitor r0, NetworkChangeDetector.ConnectionType r1) {
        r0.updateCurrentConnectionType(r1);
    }

    public static /* synthetic */ void access$200(NetworkMonitor r0, NetworkChangeDetector.NetworkInformation r1) {
        r0.notifyObserversOfNetworkConnect(r1);
    }

    public static /* synthetic */ void access$300(NetworkMonitor r0, long r1) {
        r0.notifyObserversOfNetworkDisconnect(r1);
    }

    public static /* synthetic */ void access$400(NetworkMonitor r0, List r1, int r2) {
        r0.notifyObserversOfNetworkPreference(r1, r2);
    }

    @Deprecated
    public static void addNetworkObserver(NetworkObserver r1) {
        getInstance().addObserver(r1);
    }

    @CalledByNative
    public static int androidSdkInt() {
        return Build.VERSION.SDK_INT;
    }

    public static void assertIsTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected to be true");
    }

    public static NetworkMonitorAutoDetect createAndSetAutoDetectForTest(Context r1, String r2) {
        NetworkMonitor r0 = getInstance();
        NetworkChangeDetector r3 = r0.createNetworkChangeDetector(r1, r2);
        r0.networkChangeDetector = r3;
        return (NetworkMonitorAutoDetect) r3;
    }

    private NetworkChangeDetector createNetworkChangeDetector(Context r3, final String r4) {
        return this.networkChangeDetectorFactory.create(new AnonymousClass2(this, r4), r3);
    }

    private NetworkChangeDetector.ConnectionType getCurrentConnectionType() {
        return this.currentConnectionType;
    }

    @CalledByNative
    public static NetworkMonitor getInstance() {
        return InstanceHolder.instance;
    }

    private List<Long> getNativeNetworkObserversSync() {
        ArrayList<Long> r0 = this.nativeNetworkObservers;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.nativeNetworkObservers);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public static void init(Context r0) {
    }

    public static boolean isOnline() {
        if (getInstance().getCurrentConnectionType() == NetworkChangeDetector.ConnectionType.CONNECTION_NONE) goto L5;
        return true;
    L5:
        return false;
    }

    private native void nativeNotifyConnectionTypeChanged(long r1);

    private native void nativeNotifyOfActiveNetworkList(long r1, NetworkChangeDetector.NetworkInformation[] r3);

    private native void nativeNotifyOfNetworkConnect(long r1, NetworkChangeDetector.NetworkInformation r3);

    private native void nativeNotifyOfNetworkDisconnect(long r1, long r3);

    private native void nativeNotifyOfNetworkPreference(long r1, NetworkChangeDetector.ConnectionType r3, int r4);

    @CalledByNative
    private boolean networkBindingSupported() {
        Object r0 = this.networkChangeDetectorLock;
        monitor-enter(r0);
        NetworkChangeDetector r1 = this.networkChangeDetector;     // Catch: Throwable -> L12
        if (r1 != null) goto L7;
    L9:
        boolean r2 = false;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L7:
        if (r1.supportNetworkCallback() == false) goto L9;
        r2 = true;
    L12:
        th = move-exception;
        throw th;
    }

    private void notifyObserversOfConnectionTypeChange(NetworkChangeDetector.ConnectionType r4) {
        Iterator<Long> r0 = getNativeNetworkObserversSync().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        nativeNotifyConnectionTypeChanged(r0.next().longValue());
        goto L4
    L6:
        ArrayList<NetworkObserver> r1 = this.networkObservers;
        monitor-enter(r1);
        ArrayList r2 = new ArrayList(this.networkObservers);     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        Iterator r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        ((NetworkObserver) r3.next()).onConnectionTypeChanged(r4);
        goto L12
    L14:
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private void notifyObserversOfNetworkConnect(NetworkChangeDetector.NetworkInformation r4) {
        Iterator<Long> r0 = getNativeNetworkObserversSync().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        nativeNotifyOfNetworkConnect(r0.next().longValue(), r4);
        goto L4
    }

    private void notifyObserversOfNetworkDisconnect(long r4) {
        Iterator<Long> r0 = getNativeNetworkObserversSync().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        nativeNotifyOfNetworkDisconnect(r0.next().longValue(), r4);
        goto L4
    }

    private void notifyObserversOfNetworkPreference(List<NetworkChangeDetector.ConnectionType> r6, int r7) {
        List<Long> r0 = getNativeNetworkObserversSync();
        Iterator<NetworkChangeDetector.ConnectionType> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L9;
        NetworkChangeDetector.ConnectionType r1 = r8.next();
        Iterator<Long> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        nativeNotifyOfNetworkPreference(r2.next().longValue(), r1, r7);
        goto L7
    }

    @Deprecated
    public static void removeNetworkObserver(NetworkObserver r1) {
        getInstance().removeObserver(r1);
    }

    @CalledByNative
    private void startMonitoring(@Nullable Context r3, long r4, String r6) {
        Logging.d("NetworkMonitor", "Start monitoring with native observer " + r4 + " fieldTrialsString: " + r6);
        if (r3 != null) goto L6;
        r3 = ContextUtils.getApplicationContext();
    L6:
        startMonitoring(r3, r6);
        ArrayList<Long> r5 = this.nativeNetworkObservers;
        monitor-enter(r5);
        this.nativeNetworkObservers.add(Long.valueOf(r4));     // Catch: Throwable -> L12
        monitor-exit(r5);     // Catch: Throwable -> L12
        updateObserverActiveNetworkList(r4);
        notifyObserversOfConnectionTypeChange(this.currentConnectionType);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private void stopMonitoring(long r3) {
        Logging.d("NetworkMonitor", "Stop monitoring with native observer " + r3);
        stopMonitoring();
        ArrayList<Long> r0 = this.nativeNetworkObservers;
        monitor-enter(r0);
        this.nativeNetworkObservers.remove(Long.valueOf(r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void updateCurrentConnectionType(NetworkChangeDetector.ConnectionType r1) {
        this.currentConnectionType = r1;
        notifyObserversOfConnectionTypeChange(r1);
    }

    private void updateObserverActiveNetworkList(long r3) {
        Object r0 = this.networkChangeDetectorLock;
        monitor-enter(r0);
        NetworkChangeDetector r1 = this.networkChangeDetector;     // Catch: Throwable -> L13
        if (r1 != null) goto L7;
        List<NetworkChangeDetector.NetworkInformation> r2 = null;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L13
        if (r2 != null) goto L11;
        return;
    L11:
        nativeNotifyOfActiveNetworkList(r3, (NetworkChangeDetector.NetworkInformation[]) r2.toArray(new NetworkChangeDetector.NetworkInformation[r2.size()]));
        return;
    L7:
        r2 = r1.getActiveNetworkList();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public void addObserver(NetworkObserver r3) {
        ArrayList<NetworkObserver> r0 = this.networkObservers;
        monitor-enter(r0);
        this.networkObservers.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public NetworkChangeDetector getNetworkChangeDetector() {
        Object r0 = this.networkChangeDetectorLock;
        monitor-enter(r0);
        NetworkChangeDetector r1 = this.networkChangeDetector;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public int getNumObservers() {
        Object r0 = this.networkChangeDetectorLock;
        monitor-enter(r0);
        int r1 = this.numObservers;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void removeObserver(NetworkObserver r3) {
        ArrayList<NetworkObserver> r0 = this.networkObservers;
        monitor-enter(r0);
        this.networkObservers.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setNetworkChangeDetectorFactory(NetworkChangeDetectorFactory r2) {
        if (this.numObservers != 0) goto L5;
        boolean r0 = true;
    L6:
        assertIsTrue(r0);
        this.networkChangeDetectorFactory = r2;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Deprecated
    public void startMonitoring() {
        startMonitoring(ContextUtils.getApplicationContext(), "");
    }

    @Deprecated
    public void startMonitoring(Context r2) {
        startMonitoring(r2, "");
    }

    public void startMonitoring(Context r3, String r4) {
        Object r0 = this.networkChangeDetectorLock;
        monitor-enter(r0);
        this.numObservers++;     // Catch: Throwable -> L10
        if (this.networkChangeDetector != null) goto L7;
        this.networkChangeDetector = createNetworkChangeDetector(r3, r4);     // Catch: Throwable -> L10
    L7:
        this.currentConnectionType = this.networkChangeDetector.getCurrentConnectionType();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void stopMonitoring() {
        Object r0 = this.networkChangeDetectorLock;
        monitor-enter(r0);
        int r1 = this.numObservers - 1;     // Catch: Throwable -> L9
        this.numObservers = r1;     // Catch: Throwable -> L9
        if (r1 != 0) goto L7;
        this.networkChangeDetector.destroy();     // Catch: Throwable -> L9
        this.networkChangeDetector = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
