package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfqp extends zzfqq {
    protected final HashSet zza;
    protected final JSONObject zzb;
    protected final long zzc;

    public zzfqp(zzfqi r1, HashSet r2, JSONObject r3, long r4) {
        super(r1);
        this.zza = new HashSet(r2);
        this.zzb = r3;
        this.zzc = r4;
    }
}
