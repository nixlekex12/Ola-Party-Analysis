package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.UiThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzca implements zzd {
    private final Application zza;
    private final zzbw zzb;
    private final Handler zzc;
    private final Executor zzd;
    private final zze zze;
    private final zzan zzf;
    private final zzbb zzg;
    private final zzap zzh;

    zzca(Application r1, zzbw r2, Handler r3, Executor r4, zze r5, zzan r6, zzbb r7, zzap r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    @UiThread
    private final void zzg(JSONObject r3) {
        String r4 = r3.optString(RemoteMessageConst.Notification.URL);
        TextUtils.isEmpty(r4);
        Uri r5 = Uri.parse(r4);
        r5.getScheme();
        Intent r0 = new Intent("android.intent.action.VIEW", r5);     // Catch: ActivityNotFoundException -> L5
        this.zzb.startActivity(r0);     // Catch: ActivityNotFoundException -> L5
        return;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    public final Executor zza() {
        final Handler r0 = this.zzc;
        Objects.requireNonNull(r0);
        return new zzby(r0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    @UiThread
    public final boolean zzb(String r7, JSONObject r8) {
        byte r1 = -1;
        switch(r7.hashCode()) {
            case -1370505102: goto L15;
            case -278739366: goto L12;
            case 150940456: goto L9;
            case 1671672458: goto L6;
            default: goto L17;
        };
    L17:
        byte r9 = -1;
    L18:
        if (r9 == 0) goto L53;
        if (r9 == 1) goto L27;
        if (r9 == 2) goto L25;
        if (r9 == 3) goto L23;
        return false;
    L23:
        zzc();
        return true;
    L25:
        zzg(r8);
        return true;
    L27:
        String r10 = r8.optString("status");
        switch(r10.hashCode()) {
            case -954325659: goto L43;
            case -258041904: goto L40;
            case 429411856: goto L37;
            case 467888915: goto L34;
            case 1666911234: goto L31;
            default: goto L45;
        };
    L45:
        if (r1 == 0) goto L51;
        if (r1 == 1) goto L51;
        if (r1 == 2) goto L51;
        if (r1 == 3) goto L51;
        if (r1 == 4) goto L51;
        this.zzg.zzd(new zzg(1, "We are getting something wrong with the webview."));
    L52:
        return true;
    L51:
        this.zzg.zzc(3);
        goto L52
    L31:
        if (r10.equals("non_personalized") == false) goto L45;
        r1 = 2;
        goto L45
    L34:
        if (r10.equals("CONSENT_SIGNAL_PERSONALIZED_ADS") == false) goto L45;
        r1 = 1;
        goto L45
    L37:
        if (r10.equals("CONSENT_SIGNAL_SUFFICIENT") == false) goto L45;
        r1 = 4;
        goto L45
    L40:
        if (r10.equals("personalized") == false) goto L45;
        r1 = 0;
        goto L45
    L43:
        if (r10.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS") == false) goto L45;
        r1 = 3;
        goto L45
    L53:
        this.zzg.zze();
        return true;
    L6:
        if (r7.equals("dismiss") == false) goto L17;
        r9 = 1;
        goto L18
    L9:
        if (r7.equals("browser") == false) goto L17;
        r9 = 2;
        goto L18
    L12:
        if (r7.equals("configure_app_assets") == false) goto L17;
        r9 = 3;
        goto L18
    L15:
        if (r7.equals("load_complete") == false) goto L17;
        r9 = 0;
        goto L18
    }

    @UiThread
    public final void zzc() {
        Runnable r0 = new zzbz(this);
        this.zzd.execute(r0);
    }

    final /* synthetic */ void zzd() {
        JSONObject r0 = new JSONObject();
        Application r1 = this.zza;
        r0.put("app_name", r1.getPackageManager().getApplicationLabel(r1.getApplicationInfo()).toString());     // Catch: JSONException -> L10
        Drawable r2 = r1.getPackageManager().getApplicationIcon(r1.getApplicationInfo());     // Catch: JSONException -> L10
        if (r2 != null) goto L6;
        String r3 = null;
    L7:
        r0.put("app_icon", r3);     // Catch: JSONException -> L10
        r0.put("stored_infos_map", this.zzh.zzc());     // Catch: JSONException -> L10
        goto L8
    L6:
        Bitmap r4 = Bitmap.createBitmap(r2.getIntrinsicWidth(), r2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);     // Catch: JSONException -> L10
        Canvas r5 = new Canvas(r4);     // Catch: JSONException -> L10
        r2.setBounds(0, 0, r5.getWidth(), r5.getHeight());     // Catch: JSONException -> L10
        r2.draw(r5);     // Catch: JSONException -> L10
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: JSONException -> L10
        r4.compress(Bitmap.CompressFormat.PNG, 100, r6);     // Catch: JSONException -> L10
        r3 = "data:image/png;base64,".concat(String.valueOf(Base64.encodeToString(r6.toByteArray(), 2)));     // Catch: JSONException -> L10
    L8:
        this.zzg.zza().zzd("UMP_configureFormWithAppAssets", r0.toString());
    }

    final void zze(String r5) {
        Uri r6 = Uri.parse(r5);
        this.zze.zzb(r6.getQueryParameter("action"), r6.getQueryParameter("args"), new zzd[]{this, this.zzf});
    }

    final void zzf(int r5, String r6, String r7) {
        this.zzg.zzf(new zzg(2, String.format(Locale.US, "WebResourceError(%d, %s): %s", new Object[]{Integer.valueOf(r5), r7, r6})));
    }
}
