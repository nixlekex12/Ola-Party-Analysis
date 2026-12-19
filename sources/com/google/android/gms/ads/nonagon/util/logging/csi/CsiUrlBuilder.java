package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.ads.zzbge;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CsiUrlBuilder {
    private final String zza;

    public CsiUrlBuilder() {
        this.zza = (String) zzbge.zzb.zze();
    }

    @NonNull
    public String generateUrl(@NonNull Map<String, String> r4) {
        Uri.Builder r0 = Uri.parse(this.zza).buildUpon();
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        Map.Entry<String, String> r1 = r5.next();
        r0.appendQueryParameter(r1.getKey(), r1.getValue());
        goto L4
    L7:
        return r0.build().toString();
    }
}
