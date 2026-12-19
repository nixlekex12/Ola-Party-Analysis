package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgu {
    public final int zza;
    public final int zzb;
    public final boolean zzc;

    public zzfgu(int r1, int r2, boolean r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static List zza(JsonReader r6) throws IllegalStateException, IOException, NumberFormatException {
        ArrayList r0 = new ArrayList();
        r6.beginArray();
    L4:
        if (r6.hasNext() == false) goto L19;
        r6.beginObject();
        int r1 = 0;
        int r2 = 0;
        boolean r3 = false;
    L7:
        if (r6.hasNext() == false) goto L18;
        String r4 = r6.nextName();
        if ("width".equals(r4) == true) goto L10;
        if ("height".equals(r4) == true) goto L13;
        if ("is_fluid_height".equals(r4) == true) goto L16;
        r6.skipValue();
        goto L7
    L16:
        r3 = r6.nextBoolean();
        goto L7
    L13:
        r2 = r6.nextInt();
        goto L7
    L10:
        r1 = r6.nextInt();
        goto L7
    L18:
        r6.endObject();
        r0.add(new zzfgu(r1, r2, r3));
        goto L4
    L19:
        r6.endArray();
        return r0;
    }
}
