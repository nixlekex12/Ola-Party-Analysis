package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgv {
    private String zza;

    zzfgv(JsonReader r6) throws IOException {
        r6.beginObject();
        String r0 = "";
    L4:
        if (r6.hasNext() == false) goto L22;
        String r1 = r6.nextName();
        int r2 = r1.hashCode();
        if (r2 == (-1724546052)) goto L14;
        if (r2 == 3059181) goto L11;
    L16:
        byte r3 = -1;
    L17:
        if (r3 != 0) goto L18;
        r6.nextInt();
        goto L4
    L18:
        if (r3 != 1) goto L19;
        r0 = r6.nextString();
        goto L4
    L19:
        r6.skipValue();
        goto L4
    L11:
        if (r1.equals("code") == false) goto L16;
        r3 = 0;
        goto L17
    L14:
        if (r1.equals("description") == false) goto L16;
        r3 = 1;
        goto L17
    L22:
        r6.endObject();
        this.zza = r0;
    }

    public final String zza() {
        return this.zza;
    }
}
