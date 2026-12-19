package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzara {
    public final int zza;
    public final byte[] zzb;

    @Nullable
    public final Map zzc;

    @Nullable
    public final List zzd;
    public final boolean zze;

    private zzara(int r1, byte[] r2, @Nullable Map r3, @Nullable List r4, boolean r5, long r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        if (r4 != null) goto L5;
        List r7 = null;
    L6:
        this.zzd = r7;
        this.zze = r5;
        return;
    L5:
        r7 = Collections.unmodifiableList(r4);
        goto L6
    }

    @Deprecated
    public zzara(int r9, byte[] r10, @Nullable Map r11, boolean r12, long r13) {
        this(r9, r10, r11, zza(r11), r12, r13);
    }

    public zzara(int r9, byte[] r10, boolean r11, long r12, @Nullable List r14) {
        if (r14 != null) goto L6;
        Map r0 = null;
    L12:
        this(r9, r10, r0, r14, r11, r12);
        return;
    L6:
        if (r14.isEmpty() == false) goto L8;
        r0 = Collections.emptyMap();
        goto L12
    L8:
        r0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator r1 = r14.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        zzaqw r2 = (zzaqw) r1.next();
        r0.put(r2.zza(), r2.zzb());
        goto L10
    }

    @Deprecated
    public zzara(byte[] r9, @Nullable Map r10) {
        this(CrashConfig.DEFAULT_MAX_NO_OF_LINES, r9, r10, zza(r10), false, 0);
    }

    @Nullable
    private static List zza(@Nullable Map r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.isEmpty() == true) goto L8;
        ArrayList r0 = new ArrayList(r4.size());
        Iterator r5 = r4.entrySet().iterator();
    L11:
        if (r5.hasNext() == false) goto L13;
        Map.Entry r1 = (Map.Entry) r5.next();
        r0.add(new zzaqw((String) r1.getKey(), (String) r1.getValue()));
        goto L11
    L13:
        return r0;
    L8:
        return Collections.emptyList();
    }
}
