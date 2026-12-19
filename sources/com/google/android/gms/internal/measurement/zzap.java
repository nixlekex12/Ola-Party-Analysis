package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzap {
    public static final zzap zzf = null;
    public static final zzap zzg = null;
    public static final zzap zzh = null;
    public static final zzap zzi = null;
    public static final zzap zzj = null;
    public static final zzap zzk = null;
    public static final zzap zzl = null;
    public static final zzap zzm = null;

    static {
        zzf = new zzau();
        zzg = new zzan();
        zzh = new zzag("continue");
        zzi = new zzag("break");
        zzj = new zzag("return");
        zzk = new zzaf(Boolean.TRUE);
        zzl = new zzaf(Boolean.FALSE);
        zzm = new zzat("");
    }

    zzap zzbQ(String r1, zzg r2, List r3);

    zzap zzd();

    Boolean zzg();

    Double zzh();

    String zzi();

    Iterator zzl();
}
