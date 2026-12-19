package com.google.android.gms.signin;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class SignInOptions implements Api.ApiOptions.Optional {

    @NonNull
    public static final SignInOptions zaa = null;
    private final boolean zab;
    private final boolean zac;

    @Nullable
    private final String zad;
    private final boolean zae;

    @Nullable
    private final String zaf;

    @Nullable
    private final String zag;
    private final boolean zah;

    @Nullable
    private final Long zai;

    @Nullable
    private final Long zaj;

    static {
        zaa = new SignInOptions(false, false, null, false, null, null, false, null, null, null);
    }

    /* synthetic */ SignInOptions(boolean r1, boolean r2, String r3, boolean r4, String r5, String r6, boolean r7, Long r8, Long r9, zaf r10) {
    }

    public final boolean equals(@Nullable Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof SignInOptions) == true) goto L8;
        return false;
    L8:
        boolean r5 = ((SignInOptions) r4).zab;
        if (Objects.equal(null, null) == true) goto L11;
    L19:
        return false;
    L11:
        if (Objects.equal(null, null) == false) goto L19;
        if (Objects.equal(null, null) == false) goto L19;
        if (Objects.equal(null, null) == false) goto L19;
        if (Objects.equal(null, null) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        Boolean r1 = Boolean.FALSE;
        return Objects.hashCode(new Object[]{r1, r1, null, r1, r1, null, null, null, null});
    }
}
