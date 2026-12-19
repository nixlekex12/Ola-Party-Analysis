package com.google.android.gms.auth;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class CookieUtil {
    private CookieUtil() {
    }

    @NonNull
    public static String getCookieUrl(@NonNull String r1, @Nullable Boolean r2) {
        Preconditions.checkNotEmpty(r1);
        if (true == zza(r2)) goto L5;
        String r3 = "http";
    L7:
        return r3 + "://" + r1;
    L5:
        r3 = "https";
        goto L7
    }

    @NonNull
    public static String getCookieValue(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable Boolean r5, @Nullable Boolean r6, @Nullable Long r7) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        StringBuilder r0 = new StringBuilder(r1);
        r0.append('=');
        if (TextUtils.isEmpty(r2) == true) goto L8;
        r0.append(r2);
    L8:
        if (zza(r5) == false) goto L11;
        r0.append(";HttpOnly");
    L11:
        if (zza(r6) == false) goto L14;
        r0.append(";Secure");
    L14:
        if (TextUtils.isEmpty(r3) == true) goto L17;
        r0.append(";Domain=");
        r0.append(r3);
    L17:
        if (TextUtils.isEmpty(r4) == true) goto L19;
        r0.append(";Path=");
        r0.append(r4);
    L19:
        if (r7 == null) goto L24;
        if (r7.longValue() <= 0) goto L24;
        r0.append(";Max-Age=");
        r0.append(r7);
    L24:
        if (TextUtils.isEmpty(null) == true) goto L27;
        r0.append(";Priority=null");
    L27:
        if (TextUtils.isEmpty(null) == true) goto L30;
        r0.append(";SameSite=null");
    L30:
        if (zza(null) == false) goto L33;
        r0.append(";SameParty");
    L33:
        return r0.toString();
    }

    private static boolean zza(@Nullable Boolean r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.booleanValue() == false) goto L9;
        return true;
    L9:
        return false;
    }
}
