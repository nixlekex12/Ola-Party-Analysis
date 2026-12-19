package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpi {
    private static final Pattern zza = null;
    private final List zzb;

    static {
        zza = Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public zzfpi() {
        this.zzb = new ArrayList();
    }

    public final List zza() {
        return this.zzb;
    }

    public final void zzb(View r4, zzfoq r5, @Nullable String r6) {
        if (r4 == null) goto L18;
        if (zza.matcher("Ad overlay").matches() == false) goto L16;
        Iterator r7 = this.zzb.iterator();
    L7:
        if (r7.hasNext() == false) goto L11;
        zzfph r1 = (zzfph) r7.next();
        if (r1.zzb().get() != r4) goto L7;
    L12:
        if (r1 != null) goto L22;
        this.zzb.add(new zzfph(r4, r5, "Ad overlay"));
        return;
    L22:
        return;
    L11:
        r1 = null;
        goto L12
    L16:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
    L18:
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    public final void zzc() {
        this.zzb.clear();
    }
}
