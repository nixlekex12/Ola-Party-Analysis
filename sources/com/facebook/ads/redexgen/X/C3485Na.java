package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3485Na {
    public static String[] A07;
    public final String A00;
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<C0S> A03;
    public final WeakReference<InterfaceC3486Nb> A04;
    public final WeakReference<RE> A05;
    public final WeakReference<C3659Ts> A06;

    static {
        A07 = new String[]{"FOFLIt4izaDLaQDOMIXk8qYNT283z5pM", "oiToeohcscvINDKXEsytRf9HFldaqPXB", "4ipPd9h88IiL3d99rWL92oIsRR1k6HBA", "hPx", "0GhefH5NzI2ypbPnqUG75Cq8VmhNX1", "2b6", "snO0JYp8WiAdMwbOevXppfTs6iFhTSIS", "awSLBYFe7Md8cHgboMT9P3Pgh1wlsZGE"};
    }

    public C3485Na(C3659Ts r3, InterfaceC3486Nb r4, RE r5, AtomicBoolean r6, AtomicBoolean r7, C3780Yn r8) {
        this.A00 = C3485Na.class.getSimpleName();
        this.A06 = new WeakReference(r3);
        this.A04 = new WeakReference(r4);
        this.A05 = new WeakReference(r5);
        this.A01 = new WeakReference(r6);
        this.A02 = new WeakReference(r7);
        this.A03 = new WeakReference(r8.A0E());
    }

    private C0S A00() {
        C0S funnel = this.A03.get();
        if (funnel == null) goto L5;
        return funnel;
    L5:
        return new C3915bb();
    }

    @JavascriptInterface
    public void alert(String r2) {
        Log.e(this.A00, r2);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return LJ.A01(C8J.A02());
    }

    @JavascriptInterface
    public void logFunnel(int r2, String r3) {
        A00().AGz(r2, r3);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AH0();
        if (this.A06.get() != null) goto L5;
        return;
    L5:
        if (this.A01.get() != null) goto L7;
        return;
    L7:
        if (this.A02.get() == null) goto L23;
        boolean r3 = this.A02.get().get();
        String[] r2 = A07;
        String r1 = r2[4];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L21;
        A07[1] = "xXjDpbk5Vvc7CvrBd08NYXaJ46SIZN7q";
        if (r3 == false) goto L24;
        this.A01.get().set(true);
        A00().AH1();
        if (this.A06.get().isShown() == false) goto L16;
        A00().AH2();
        new Handler(Looper.getMainLooper()).post(new C3661Tu(this.A05));
    L16:
        InterfaceC3486Nb r4 = this.A04.get();
        if (r4 == null) goto L25;
        new Handler(Looper.getMainLooper()).post(new NZ(this, r4));
        return;
    L25:
        return;
    L24:
        return;
    L21:
        throw new RuntimeException();
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C3659Ts webView = this.A06.get();
        if (webView != null) goto L5;
    L6:
        A00().AH3(true);
        return;
    L5:
        if (webView.A06() == true) goto L6;
        InterfaceC3486Nb listener = this.A04.get();
        if (listener == null) goto L12;
        A00().AH3(false);
        listener.ACU();
        return;
    L12:
        A00().AH3(true);
    }
}
