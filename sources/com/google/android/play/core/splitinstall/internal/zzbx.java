package com.google.android.play.core.splitinstall.internal;

import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbx extends RuntimeException {
    private zzbx(Exception r2) {
        super("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", r2);
    }

    public static Object zzc(Callable r1) {
        r1.getClass();
        return r1.call();
    L8:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        throw new zzbx(e);
    }

    @Override // java.lang.Throwable
    public final /* bridge */ /* synthetic */ Throwable getCause() {
        return zza();
    }

    public final synchronized Exception zza() {
        monitor-enter(this);
        Throwable r0 = super.getCause();     // Catch: Throwable -> L6
        r0.getClass();     // Catch: Throwable -> L6
        Exception r1 = (Exception) r0;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r1;
    L6:
        th = move-exception;
        throw th;
    }

    public final Exception zzb(Class r14) {
        int r2 = 0;
        Class[] r1 = {r14};
        int r3 = 0;
    L3:
        if (r3 > 0) goto L33;
        Class r4 = r1[r3];
        if ((!RuntimeException.class.isAssignableFrom(r4)) == false) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        Object[] r5 = new Object[2];
        r5[0] = "getCause";
        r5[1] = r4;
        int r0 = 0;
    L7:
        if (r0 >= 2) goto L16;
        Object r6 = r5[r0];
        if (r6 != null) goto L38;
        String r7 = "null";
    L15:
        r5[r0] = r7;
        r0 = r0 + 1;
        goto L7
    L38:
        r7 = r6.toString();     // Catch: Exception -> L13
    L13:
        e = move-exception;
        String r8 = r6.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(r6));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r8), e);
        r7 = "<" + r8 + " threw " + e.getClass().getName() + ">";
        goto L15
    L16:
        StringBuilder r9 = new StringBuilder(118);
        int r10 = 0;
    L18:
        if (r2 >= 2) goto L23;
        int r11 = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", r10);
        if (r11 == (-1)) goto L23;
        r9.append("The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", r10, r11);
        r9.append(r5[r2]);
        r10 = r11 + 2;
        r2 = r2 + 1;
    L23:
        r9.append("The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", r10, 86);
        if (r2 >= 2) goto L30;
        r9.append(" [");
        int r12 = r2 + 1;
        r9.append(r5[r2]);
    L26:
        if (r12 >= 2) goto L28;
        r9.append(", ");
        r9.append(r5[r12]);
        r12 = r12 + 1;
        goto L26
    L28:
        r9.append(']');
    L30:
        throw new IllegalArgumentException(r9.toString());
    L33:
        if (r14.isInstance(zza()) == true) goto L35;
        Exception r13 = zza();
        ClassCastException r15 = new ClassCastException(String.format("getCause(%s) doesn't match underlying exception", new Object[]{r14}));
        r15.initCause(r13);
        throw r15;
    L35:
        return (Exception) r14.cast(zza());
    }
}
