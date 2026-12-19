package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbxu;
import com.google.android.gms.internal.ads.zzdul;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzax {
    public final String zza;
    public String zzb;
    public zzbxu zzc;
    public Bundle zzd;
    private long zze;
    private long zzf;

    public zzax(JsonReader r8, zzbxu r9) throws IOException {
        this.zzd = new Bundle();
        this.zze = -1;
        this.zzf = -1;
        this.zzc = r9;
        HashMap r10 = new HashMap();
        r8.beginObject();
        String r1 = "";
    L4:
        if (r8.hasNext() == false) goto L37;
        String r2 = r8.nextName();
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        switch(r2.hashCode()) {
            case -1573145462: goto L21;
            case -995427962: goto L18;
            case -271442291: goto L15;
            case 1725551537: goto L12;
            default: goto L23;
        };
    L23:
        byte r3 = -1;
    L24:
        if (r3 != 0) goto L25;
        r1 = r8.nextString();
        goto L4
    L25:
        if (r3 != 1) goto L26;
        r10 = new HashMap();
        r8.beginObject();
    L33:
        if (r8.hasNext() == false) goto L35;
        r10.put(r8.nextName(), r8.nextString());
        goto L33
    L35:
        r8.endObject();
        goto L4
    L26:
        if (r3 != 2) goto L27;
        this.zze = r8.nextLong();
        goto L4
    L27:
        if (r3 != 3) goto L28;
        this.zzf = r8.nextLong();
        goto L4
    L28:
        r8.skipValue();
        goto L4
    L12:
        if (r2.equals("end_time") == false) goto L23;
        r3 = 3;
        goto L24
    L15:
        if (r2.equals("signal_dictionary") == false) goto L23;
        r3 = 1;
        goto L24
    L18:
        if (r2.equals("params") == false) goto L23;
        r3 = 0;
        goto L24
    L21:
        if (r2.equals("start_time") == false) goto L23;
        r3 = 2;
        goto L24
    L37:
        this.zza = r1;
        r8.endObject();
        Iterator r11 = r10.entrySet().iterator();
    L39:
        if (r11.hasNext() == false) goto L45;
        Map.Entry r12 = (Map.Entry) r11.next();
        if (r12.getKey() == null) goto L39;
        if (r12.getValue() == null) goto L39;
        this.zzd.putString((String) r12.getKey(), (String) r12.getValue());
        goto L39
    L45:
        zzbeg r13 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13)).booleanValue() == false) goto L76;
        zzbxu r14 = this.zzc;
        if (r14 == null) goto L77;
        Bundle r15 = r14.zzm;
        if (r15 == null) goto L78;
        r15.putLong(zzdul.zzh.zza(), this.zze);
        this.zzc.zzm.putLong(zzdul.zzi.zza(), this.zzf);
        return;
    L78:
        return;
    L77:
        return;
    }
}
