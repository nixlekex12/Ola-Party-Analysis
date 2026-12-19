package org.chromium.net;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class NetworkChangeNotifier {

    @SuppressLint({"StaticFieldLeak"})
    private static NetworkChangeNotifier f;
    private final ArrayList<Long> a;
    private final org.chromium.base.k<b> b;
    private final ConnectivityManager c;
    private NetworkChangeNotifierAutoDetect d;
    private int e;

    class a implements NetworkChangeNotifierAutoDetect.g {
        final /* synthetic */ NetworkChangeNotifier a;

        a(NetworkChangeNotifier r1) {
            this.a = r1;
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void a(int r2) {
            NetworkChangeNotifier.a(this.a, r2);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void b(long r2) {
            this.a.k(r2);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void c(long r2) {
            this.a.j(r2);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void d(long r2, int r4) {
            this.a.i(r2, r4);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void e(int r2) {
            this.a.f(r2);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void f(long[] r2) {
            this.a.l(r2);
        }
    }

    public interface b {
        void a(int r1);
    }

    interface c {
        @NativeClassQualifiedName
        void a(long r1, NetworkChangeNotifier r3, long[] r4);

        @NativeClassQualifiedName
        void b(long r1, NetworkChangeNotifier r3, int r4);

        @NativeClassQualifiedName
        void c(long r1, NetworkChangeNotifier r3, long r4);

        @NativeClassQualifiedName
        void d(long r1, NetworkChangeNotifier r3, long r4);

        @NativeClassQualifiedName
        void e(long r1, NetworkChangeNotifier r3, int r4, long r5);

        @NativeClassQualifiedName
        void f(long r1, NetworkChangeNotifier r3, long r4, int r6);
    }

    static {
    }

    @VisibleForTesting
    protected NetworkChangeNotifier() {
        this.a = new ArrayList();
        this.b = new org.chromium.base.k();
        this.c = (ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity");
    }

    static /* synthetic */ void a(NetworkChangeNotifier r0, int r1) {
        r0.p(r1);
    }

    private void b() {
        NetworkChangeNotifierAutoDetect r0 = this.d;
        if (r0 == null) goto L6;
        r0.o();
        this.d = null;
        return;
    }

    private void c(boolean r5) {
        int r2 = 0;
        if (this.e == 6) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == r5) goto L12;
        if (r5 == true) goto L10;
        r2 = 6;
    L10:
        p(r2);
        f(!r5 ? 1 : 0);
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static NetworkChangeNotifier d() {
        return f;
    }

    private boolean e() {
        if (Build.VERSION.SDK_INT >= 23) goto L10;
        if (ConnectivityManager.getProcessDefaultNetwork() != null) goto L14;
        return false;
    L14:
        return true;
    L10:
        if (org.chromium.base.compat.d.b(this.c) != null) goto L15;
        return false;
    L15:
        return true;
    }

    @CalledByNative
    public static void fakeConnectionSubtypeChanged(int r1) {
        n(false);
        d().f(r1);
    }

    @CalledByNative
    public static void fakeDefaultNetwork(long r1, int r3) {
        n(false);
        d().h(r3, r1);
    }

    @CalledByNative
    public static void fakeNetworkConnected(long r1, int r3) {
        n(false);
        d().i(r1, r3);
    }

    @CalledByNative
    public static void fakeNetworkDisconnected(long r1) {
        n(false);
        d().j(r1);
    }

    @CalledByNative
    public static void fakeNetworkSoonToBeDisconnected(long r1) {
        n(false);
        d().k(r1);
    }

    @CalledByNative
    public static void fakePurgeActiveNetworkList(long[] r1) {
        n(false);
        d().l(r1);
    }

    @CalledByNative
    public static void forceConnectivityState(boolean r1) {
        n(false);
        d().c(r1);
    }

    private void h(int r10, long r11) {
        Iterator<Long> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Long r1 = r0.next();
        n.g().e(r1.longValue(), this, r10, r11);
        goto L4
    L6:
        Iterator<b> r12 = this.b.iterator();
    L8:
        if (r12.hasNext() == false) goto L10;
        r12.next().a(r10);
        goto L8
    }

    @CalledByNative
    public static NetworkChangeNotifier init() {
        if (f != null) goto L6;
        f = new NetworkChangeNotifier();
    L6:
        return f;
    }

    @CalledByNative
    public static boolean isProcessBoundToNetwork() {
        return d().e();
    }

    public static void m() {
        d().o(true, new v());
    }

    public static void n(boolean r2) {
        d().o(r2, new w());
    }

    private void o(boolean r2, NetworkChangeNotifierAutoDetect.h r3) {
        if (r2 == true) goto L4;
        b();
        return;
    L4:
        if (this.d != null) goto L8;
        NetworkChangeNotifierAutoDetect r4 = new NetworkChangeNotifierAutoDetect(new a(this), r3);
        this.d = r4;
        NetworkChangeNotifierAutoDetect.f r5 = r4.q();
        p(r5.b());
        f(r5.a());
        return;
    }

    private void p(int r1) {
        this.e = r1;
        g(r1);
    }

    @CalledByNative
    public void addNativeObserver(long r2) {
        this.a.add(Long.valueOf(r2));
    }

    void f(int r6) {
        Iterator<Long> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Long r1 = r0.next();
        n.g().b(r1.longValue(), this, r6);
        goto L4
    }

    void g(int r3) {
        h(r3, getCurrentDefaultNetId());
    }

    @CalledByNative
    public int getCurrentConnectionSubtype() {
        NetworkChangeNotifierAutoDetect r0 = this.d;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.q().a();
    }

    @CalledByNative
    public int getCurrentConnectionType() {
        return this.e;
    }

    @CalledByNative
    public long getCurrentDefaultNetId() {
        NetworkChangeNotifierAutoDetect r0 = this.d;
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.r();
    }

    @CalledByNative
    public long[] getCurrentNetworksAndTypes() {
        NetworkChangeNotifierAutoDetect r0 = this.d;
        if (r0 != null) goto L6;
        return new long[0];
    L6:
        return r0.s();
    }

    void i(long r10, int r12) {
        Iterator<Long> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Long r1 = r0.next();
        n.g().f(r1.longValue(), this, r10, r12);
        goto L4
    }

    void j(long r9) {
        Iterator<Long> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Long r1 = r0.next();
        n.g().d(r1.longValue(), this, r9);
        goto L4
    }

    void k(long r9) {
        Iterator<Long> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Long r1 = r0.next();
        n.g().c(r1.longValue(), this, r9);
        goto L4
    }

    void l(long[] r6) {
        Iterator<Long> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Long r1 = r0.next();
        n.g().a(r1.longValue(), this, r6);
        goto L4
    }

    @CalledByNative
    public boolean registerNetworkCallbackFailed() {
        NetworkChangeNotifierAutoDetect r0 = this.d;
        if (r0 != null) goto L6;
        return false;
    L6:
        return r0.w();
    }

    @CalledByNative
    public void removeNativeObserver(long r2) {
        this.a.remove(Long.valueOf(r2));
    }
}
