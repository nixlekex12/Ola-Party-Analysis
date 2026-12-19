package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzmw implements zzmv {
    zzmw() {
    }

    @Override // com.google.android.libraries.places.internal.zzmv
    public final StackTraceElement zza(Class r6, int r7) {
        StackTraceElement[] r8 = new Throwable().getStackTrace();
        String r9 = r6.getName();
        int r1 = 3;
        boolean r2 = false;
    L4:
        if (r1 >= r8.length) goto L12;
        if (r8[r1].getClassName().equals(r9) == false) goto L8;
        r2 = true;
    L11:
        r1 = r1 + 1;
        goto L4
    L8:
        if (r2 == true) goto L13;
        r2 = false;
    L13:
        if (r1 != (-1)) goto L15;
        return null;
    L15:
        return r8[r1];
    L12:
        r1 = -1;
        goto L13
    }
}
