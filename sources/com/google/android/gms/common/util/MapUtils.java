package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MapUtils {
    public MapUtils() {
    }

    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder r5, @NonNull HashMap<String, String> r6) {
        r5.append("{");
        Iterator<String> r0 = r6.keySet().iterator();
        boolean r2 = true;
    L4:
        if (r0.hasNext() == false) goto L13;
        String r3 = r0.next();
        if (r2 == true) goto L8;
        r5.append(",");
    L8:
        String r4 = r6.get(r3);
        r5.append("\"");
        r5.append(r3);
        r5.append("\":");
        if (r4 != null) goto L11;
        r5.append("null");
    L12:
        r2 = false;
        goto L4
    L11:
        r5.append("\"");
        r5.append(r4);
        r5.append("\"");
        goto L12
    L13:
        r5.append("}");
    }
}
