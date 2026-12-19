package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public class zzit {
    private final String zza;

    /* synthetic */ zzit(zzit r1, zzis r2) {
        this.zza = r1.zza;
    }

    private zzit(String r1) {
        this.zza = r1;
    }

    public static zzit zzb(String r1) {
        return new zzit(r1);
    }

    static /* bridge */ /* synthetic */ String zzd(zzit r0) {
        return r0.zza;
    }

    static final CharSequence zzf(@CheckForNull Object r1) {
        r1.getClass();
        if ((r1 instanceof CharSequence) == false) goto L6;
        return (CharSequence) r1;
    L6:
        return r1.toString();
    }

    public Appendable zza(Appendable r2, Iterator r3) throws IOException {
        if (r3.hasNext() == false) goto L7;
    L4:
        r2.append(zzf(r3.next()));
        if (r3.hasNext() == false) goto L7;
        r2.append(this.zza);
    L7:
        return r2;
    }

    public final zzit zzc() {
        return new zziq(this, this);
    }

    public final String zze(Iterable r2) {
        Iterator r3 = r2.iterator();
        StringBuilder r0 = new StringBuilder();
        zza(r0, r3);     // Catch: IOException -> L6
        return r0.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }
}
