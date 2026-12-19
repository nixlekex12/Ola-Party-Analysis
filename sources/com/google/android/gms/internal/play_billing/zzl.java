package com.google.android.gms.internal.play_billing;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl extends zzk {
    public static boolean zza(@CheckForNull Object r2, @CheckForNull Object r3) {
        if (r2 == r3) goto L9;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.equals(r3) == true) goto L9;
        return false;
    L9:
        return true;
    }
}
