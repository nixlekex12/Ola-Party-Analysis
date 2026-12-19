package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class ScopeUtil {
    private ScopeUtil() {
    }

    @NonNull
    @KeepForSdk
    public static String[] toScopeString(@NonNull Set<Scope> r3) {
        Preconditions.checkNotNull(r3, "scopes can't be null.");
        Scope[] r4 = (Scope[]) r3.toArray(new Scope[r3.size()]);
        Preconditions.checkNotNull(r4, "scopes can't be null.");
        String[] r0 = new String[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = r4[r1].getScopeUri();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }
}
