package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NU extends WebChromeClient {
    public static byte[] A03;
    public static String[] A04;
    public final WeakReference<C3780Yn> A00;
    public final WeakReference<NS> A01;
    public final WeakReference<NO> A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 79;
        if (A04[5].charAt(31) != 'G') goto L8;
        A04[4] = "SJN5rebrF3WLAsOm1fkdotQMSgQRMUzH";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A03 = new byte[]{-108, -103, -108, 5, 40, 43, 36, -33, 2, 39, 46, 46, 50, 36, 49, -21, -8, -18, -4, -7, -13, -18, -72, -13, -8, -2, -17, -8, -2, -72, -21, -19, -2, -13, -7, -8, -72, -47, -49, -34, -23, -51, -39, -40, -34, -49, -40, -34, -53, -40, -50, -36, -39, -45, -50, -104, -45, -40, -34, -49, -40, -34, -104, -51, -53, -34, -49, -47, -39, -36, -29, -104, -71, -70, -81, -72, -85, -84, -74, -81, 12, -6, -9, -12, 11, -2, -6, 12};
    }

    static {
        A04 = new String[]{"YcV2lPdb1GD", "n5DgX5QSw4FQX59vcvxBmCs4C4mD4", "EksZFw55Ld98qazTViJtw6pSuONG6", "FQxvmp8vruM", "8OOSEuFQ7OrFhHkYKSo1UtYVyasxVGnA", "3ltH6wFp1GB97FT9l8RHOrWs4kHkX0iG", "Qgk2ZsNAH7VHvpqjGWkwA7olVBMIpezg", "lYuGhUBeP576iz9ihjd4qaMvDoX6gejl"};
        A01();
    }

    public NU(WeakReference<C3780Yn> r1, WeakReference<NS> r2, WeakReference<NO> r3) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = r3;
    }

    private boolean A02(ValueCallback r9) {
        C3780Yn r5 = this.A00.get();
        if (r5 != null) goto L5;
    L8:
        return false;
    L5:
        if (r5.A0D() == null) goto L8;
        if (U1.A0C() == false) goto L8;
        if (U1.A01() == null) goto L12;
        U1.A01().onReceiveValue(null);
        U1.A03(null);
    L12:
        U1.A03(r9);
        Intent r1 = new Intent(A00(15, 33, 59));     // Catch: Exception -> L15
        r1.addCategory(A00(48, 32, 27));     // Catch: Exception -> L15
        r1.setType(A00(0, 3, 27));     // Catch: Exception -> L15
        r5.A0D().startActivityForResult(Intent.createChooser(r1, A00(3, 12, 112)), 1001);     // Catch: Exception -> L15
        return true;
    L15:
        e = move-exception;
        AnonymousClass89 r6 = r5.A07();
        int r4 = C8A.A2b;
        C8B r3 = new C8B(e);
        r6.A9b(A00(80, 8, 70), r4, r3);
        U1.A03(null);
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage r5) {
        String r3 = r5.message();
        NO r2 = this.A02.get();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return true;
    L5:
        if (r5.messageLevel() != ConsoleMessage.MessageLevel.LOG) goto L11;
        if (r2 == null) goto L12;
        r2.A04(r3);
        return true;
    L12:
        return true;
    L11:
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView r2, int r3) {
        super.onProgressChanged(r2, r3);
        NO timingLogger = this.A02.get();
        if (timingLogger == null) goto L5;
        timingLogger.A03();
    L5:
        NS r0 = this.A01.get();
        if (r0 == null) goto L9;
        r0.ACn(r3);
        return;
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView r2, String r3) {
        super.onReceivedTitle(r2, r3);
        NS listener = this.A01.get();
        if (listener == null) goto L6;
        listener.ACq(r3);
        return;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView r2, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams r4) {
        return A02(filePathCallback);
    }
}
