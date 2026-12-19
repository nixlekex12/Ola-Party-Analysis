package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqe {
    public static final zzbqb zza = null;
    public static final zzbpz zzb = null;
    private static final Charset zzc = null;

    static {
        zzc = Charset.forName("UTF-8");
        zza = new zzbqd();
        zzb = new zzbqc();
    }

    static /* synthetic */ InputStream zza(JSONObject r2) throws JSONException {
        return new ByteArrayInputStream(r2.toString().getBytes(zzc));
    }
}
