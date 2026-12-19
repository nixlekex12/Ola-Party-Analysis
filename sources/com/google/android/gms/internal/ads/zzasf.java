package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasf extends zzars {
    public zzasf() {
        throw null;
    }

    public zzasf(zzase r1, SSLSocketFactory r2) {
    }

    @VisibleForTesting
    static List zza(Map r6) {
        ArrayList r0 = new ArrayList(r6.size());
        Iterator r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        Map.Entry r1 = (Map.Entry) r7.next();
        if (r1.getKey() == null) goto L4;
        Iterator r2 = ((List) r1.getValue()).iterator();
    L9:
        if (r2.hasNext() == false) goto L4;
        String r3 = (String) r2.next();
        r0.add(new zzaqw((String) r1.getKey(), r3));
        goto L9
    L11:
        return r0;
    }
}
