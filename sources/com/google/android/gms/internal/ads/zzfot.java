package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzfot implements androidx.webkit.c.a {
    final /* synthetic */ zzfou zza;

    zzfot(zzfou r1) {
        this.zza = r1;
    }

    @Override // androidx.webkit.c.a
    public final void onPostMessage(WebView r1, WebMessageCompat r2, Uri r3, boolean r4, androidx.webkit.a r5) {
        JSONObject r6 = new JSONObject(r2.b());     // Catch: JSONException -> L13
        String r7 = r6.getString("method");     // Catch: JSONException -> L13
        String r8 = r6.getJSONObject(RemoteMessageConst.DATA).getString("adSessionId");     // Catch: JSONException -> L13
        if (r7.equals("startSession") == false) goto L6;
        zzfou.zzd(this.zza, r8);     // Catch: JSONException -> L13
        return;
    L6:
        if (r7.equals("finishSession") == true) goto L9;
        zzfog.zza.booleanValue();     // Catch: JSONException -> L13
        return;
    L9:
        zzfou.zzb(this.zza, r8);     // Catch: JSONException -> L13
        return;
    L13:
        e = move-exception;
        zzfpz.zza("Error parsing JS message in JavaScriptSessionService.", e);
    }
}
