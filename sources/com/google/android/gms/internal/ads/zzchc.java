package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final class zzchc extends WebChromeClient {
    private final zzchd zza;

    public zzchc(zzchd r1) {
        this.zza = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Context zzb(WebView r1) {
        if ((r1 instanceof zzchd) == false) goto L5;
        zzchd r2 = (zzchd) r1;
        Activity r0 = r2.zzi();
        if (r0 == null) goto L10;
        return r0;
    L10:
        return r2.getContext();
    L5:
        return r1.getContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView r2) {
        if ((r2 instanceof zzchd) == true) goto L7;
        String r3 = "Tried to close a WebView that wasn't an AdWebView.";
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r3);
        return;
    L7:
        com.google.android.gms.ads.internal.overlay.zzm r4 = ((zzchd) r2).zzL();
        if (r4 != null) goto L10;
        r3 = "Tried to close an AdWebView not associated with an overlay.";
        goto L5
    L10:
        r4.zzb();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage r6) {
        String r0 = "JS: " + r6.message() + " (" + r6.sourceId() + ":" + r6.lineNumber() + ")";
        if (r0.contains("Application Cache") == true) goto L5;
        int r1 = zzchb.zza[r6.messageLevel().ordinal()];
        if (r1 != 1) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzg(r0);
    L22:
        return super.onConsoleMessage(r6);
    L9:
        if (r1 != 2) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r0);
        goto L22
    L11:
        if (r1 != 3) goto L13;
    L18:
        com.google.android.gms.ads.internal.util.client.zzm.zzi(r0);
        goto L22
    L13:
        if (r1 == 4) goto L18;
        if (r1 != 5) goto L18;
        com.google.android.gms.ads.internal.util.client.zzm.zze(r0);
        goto L22
    L5:
        return super.onConsoleMessage(r6);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView r1, boolean r2, boolean r3, Message r4) {
        WebView.WebViewTransport r5 = (WebView.WebViewTransport) r4.obj;
        WebView r6 = new WebView(r1.getContext());
        if (this.zza.zzH() == null) goto L5;
        r6.setWebViewClient(this.zza.zzH());
    L5:
        r5.setWebView(r6);
        r4.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String r4, String r5, long r6, long r8, long r10, WebStorage.QuotaUpdater r12) {
        long r7 = 5242880 - r10;
        if (r7 > 0) goto L7;
        r12.updateQuota(r6);
        return;
    L7:
        if (r6 != 0) goto L15;
        if (r8 <= r7) goto L11;
    L13:
        r8 = 0;
    L21:
        r12.updateQuota(r8);
        return;
    L11:
        if (r8 > 1048576) goto L13;
    L15:
        if (r8 != 0) goto L18;
        r8 = Math.min(r6 + Math.min(131072, r7), 1048576);
        goto L21
    L18:
        if (r8 > Math.min(1048576 - r6, r7)) goto L20;
        r6 = r6 + r8;
    L20:
        r8 = r6;
        goto L21
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String r4, GeolocationPermissions.Callback r5) {
        if (r5 == null) goto L12;
        zzchd r0 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzA(r0.getContext(), "android.permission.ACCESS_FINE_LOCATION") == true) goto L9;
        zzchd r1 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzA(r1.getContext(), "android.permission.ACCESS_COARSE_LOCATION") == true) goto L9;
        boolean r2 = false;
    L10:
        r5.invoke(r4, r2, true);
        return;
    L9:
        r2 = true;
        goto L10
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zza.zzL();
        if (r0 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get ad overlay when hiding custom view.");
        return;
    L6:
        r0.zzg();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView r10, String r11, String r12, JsResult r13) {
        return zza(zzb(r10), "alert", r11, r12, null, r13, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView r10, String r11, String r12, JsResult r13) {
        return zza(zzb(r10), "onBeforeUnload", r11, r12, null, r13, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView r10, String r11, String r12, JsResult r13) {
        return zza(zzb(r10), "confirm", r11, r12, null, r13, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView r10, String r11, String r12, String r13, JsPromptResult r14) {
        return zza(zzb(r10), "prompt", r11, r12, r13, null, r14, true);
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public final void onShowCustomView(View r2, int r3, WebChromeClient.CustomViewCallback r4) {
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zza.zzL();
        if (r0 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get ad overlay when showing custom view.");
        r4.onCustomViewHidden();
        return;
    L6:
        r0.zzC(r2, r4);
        r0.zzA(r3);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View r2, WebChromeClient.CustomViewCallback r3) {
        onShowCustomView(r2, -1, r3);
    }

    protected final boolean zza(Context r4, String r5, String r6, String r7, String r8, JsResult r9, JsPromptResult r10, boolean r11) {
        zzchd r1 = this.zza;     // Catch: WindowManager.BadTokenException -> L21
        if (r1 != null) goto L6;
    L15:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: WindowManager.BadTokenException -> L21
        AlertDialog.Builder r12 = com.google.android.gms.ads.internal.util.zzt.zzK(r4);     // Catch: WindowManager.BadTokenException -> L21
        r12.setTitle(r6);     // Catch: WindowManager.BadTokenException -> L21
        if (r11 == false) goto L19;
        LinearLayout r13 = new LinearLayout(r4);     // Catch: WindowManager.BadTokenException -> L21
        r13.setOrientation(1);     // Catch: WindowManager.BadTokenException -> L21
        TextView r14 = new TextView(r4);     // Catch: WindowManager.BadTokenException -> L21
        r14.setText(r7);     // Catch: WindowManager.BadTokenException -> L21
        EditText r15 = new EditText(r4);     // Catch: WindowManager.BadTokenException -> L21
        r15.setText(r8);     // Catch: WindowManager.BadTokenException -> L21
        r13.addView(r14);     // Catch: WindowManager.BadTokenException -> L21
        r13.addView(r15);     // Catch: WindowManager.BadTokenException -> L21
        AlertDialog r16 = r12.setView(r13).setPositiveButton(R.string.ok, new zzcha(r10, r15)).setNegativeButton(R.string.cancel, new zzcgz(r10)).setOnCancelListener(new zzcgy(r10)).create();     // Catch: WindowManager.BadTokenException -> L21
    L18:
        r16.show();     // Catch: WindowManager.BadTokenException -> L21
    L23:
        return true;
    L19:
        r16 = r12.setMessage(r7).setPositiveButton(R.string.ok, new zzcgx(r9)).setNegativeButton(R.string.cancel, new zzcgw(r9)).setOnCancelListener(new zzcgv(r9)).create();     // Catch: WindowManager.BadTokenException -> L21
        goto L18
    L6:
        if (r1.zzN() == null) goto L15;
        if (this.zza.zzN().zzd() == null) goto L15;
        com.google.android.gms.ads.internal.zzb r2 = this.zza.zzN().zzd();     // Catch: WindowManager.BadTokenException -> L21
        if (r2 == null) goto L15;
        if (r2.zzc() == true) goto L15;
        r2.zzb("window." + r5 + "('" + r7 + "')");     // Catch: WindowManager.BadTokenException -> L21
        return false;
    L21:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to display Dialog.", e);
        goto L23
    }
}
