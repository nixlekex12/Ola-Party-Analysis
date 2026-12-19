package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzavn {
    private static final String zza = "zzavn";

    static {
    }

    public zzavn() {
    }

    protected static HashMap zza(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(r2.getBytes(), 0))).readObject();
    L6:
        return null;
    L11:
        return null;
    }

    public final String toString() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();     // Catch: IOException -> L4
        ObjectOutputStream r1 = new ObjectOutputStream(r0);     // Catch: IOException -> L4
        r1.writeObject(zzb());     // Catch: IOException -> L4
        r1.close();     // Catch: IOException -> L4
        return Base64.encodeToString(r0.toByteArray(), 0);
    L4:
        return null;
    }

    protected abstract HashMap zzb();
}
