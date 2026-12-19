package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpl {
    private static final zzfpl zza = null;

    static {
        zza = new zzfpl();
    }

    private zzfpl() {
    }

    public static final zzfpl zza() {
        return zza;
    }

    public static final boolean zzj(WebView r1, String r2) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r2) == false) goto L13;
        return false;
    L13:
        r1.evaluateJavascript(r2, null);     // Catch: IllegalStateException -> L8
        return true;
    L8:
        r1.loadUrl("javascript: ".concat(String.valueOf(r2)));
        return true;
    }

    @VisibleForTesting
    final void zzb(WebView r5, String r6, Object... r7) {
        if (r5 == null) goto L26;
        StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
        r0.append("if(window.omidBridge!==undefined){omidBridge.");
        r0.append(r6);
        r0.append("(");
        int r8 = r7.length;
        int r1 = 0;
    L4:
        if (r1 >= r8) goto L17;
        Object r2 = r7[r1];
        if (r2 != null) goto L10;
        String r3 = "null";
    L8:
        r0.append(r3);
    L16:
        r0.append(",");
        r1 = r1 + 1;
        goto L4
    L10:
        if ((r2 instanceof String) == false) goto L15;
        r3 = r2.toString();
        if (r3.startsWith("{") == true) goto L8;
        r0.append('\"');
        r0.append(r3);
        r0.append('\"');
        goto L16
    L15:
        r0.append(r2);
        goto L16
    L17:
        r0.setLength(r0.length() - 1);
        r0.append(")}");
        String r9 = r0.toString();
        Handler r10 = r5.getHandler();
        if (r10 != null) goto L20;
    L24:
        zzj(r5, r9);
        return;
    L20:
        if (Looper.myLooper() == r10.getLooper()) goto L24;
        r10.post(new zzfpk(this, r5, r9));
        return;
    L26:
        zzfog.zza.booleanValue();
    }

    public final void zzc(WebView r3, String r4) {
        zzb(r3, "finishSession", new Object[]{r4});
    }

    public final void zzd(WebView r3, String r4, JSONObject r5) {
        zzb(r3, "init", new Object[]{r5, r4});
    }

    public final void zze(WebView r3, String r4, float r5) {
        zzb(r3, "setDeviceVolume", new Object[]{Float.valueOf(r5), r4});
    }

    public final void zzf(WebView r3, @NonNull JSONObject r4) {
        zzb(r3, "setLastActivity", new Object[]{r4});
    }

    public final void zzg(WebView r3, String r4, String r5) {
        zzb(r3, "setNativeViewHierarchy", new Object[]{r5, r4});
    }

    public final void zzh(WebView r3, String r4, String r5) {
        zzb(r3, "setState", new Object[]{r5, r4});
    }

    public final void zzi(WebView r3, String r4, JSONObject r5, JSONObject r6, JSONObject r7) {
        zzb(r3, "startSession", new Object[]{r4, r5, r6, r7});
    }
}
