package com.google.android.libraries.places.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzir {
    public static final Appendable zza(Appendable r2, Iterator r3, zzit r4, String r5) throws IOException {
        if (r3.hasNext() == false) goto L8;
        Map.Entry r6 = (Map.Entry) r3.next();
        r2.append(zzit.zzf(r6.getKey()));
    L5:
        r2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r2.append(zzit.zzf(r6.getValue()));
        if (r3.hasNext() == false) goto L8;
        r2.append(zzit.zzd(r4));
        r6 = (Map.Entry) r3.next();
        r2.append(zzit.zzf(r6.getKey()));
    L8:
        return r2;
    }
}
