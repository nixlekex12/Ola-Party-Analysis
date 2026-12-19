package com.google.android.libraries.places.internal;

import com.android.volley.i;
import com.android.volley.toolbox.j;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzdm extends j {
    final /* synthetic */ Map zza;

    zzdm(zzdn r7, int r8, String r9, JSONObject r10, i.b r11, i.a r12, Map r13) {
        this.zza = r13;
        super(0, r9, null, r11, r12);
    }

    @Override // com.android.volley.Request
    public final Map getHeaders() {
        return this.zza;
    }
}
