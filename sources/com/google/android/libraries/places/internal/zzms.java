package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzms {
    public static Object zza(Object r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1.concat(" must not be null"));
    }

    public static String zzb(String r3) {
        if (r3.isEmpty() == true) goto L25;
        if (zzc(r3.charAt(0)) == false) goto L23;
        int r0 = 1;
    L8:
        if (r0 >= r3.length()) goto L21;
        char r1 = r3.charAt(r0);
        if (zzc(r1) == true) goto L20;
        if (r1 < '0') goto L16;
        if (r1 <= '9') goto L20;
    L16:
        if (r1 == '_') goto L20;
        throw new IllegalArgumentException("identifier must contain only ASCII letters, digits or underscore: ".concat(r3));
    L20:
        r0 = r0 + 1;
        goto L8
    L21:
        return r3;
    L23:
        throw new IllegalArgumentException("identifier must start with an ASCII letter: ".concat(r3));
    L25:
        throw new IllegalArgumentException("identifier must not be empty");
    }

    private static boolean zzc(char r3) {
        if (r3 < 'a') goto L7;
        if (r3 > 'z') goto L7;
        return true;
    L7:
        if (r3 >= 'A') goto L9;
        return false;
    L9:
        if (r3 <= 'Z') goto L15;
        return false;
    L15:
        return true;
    }
}
