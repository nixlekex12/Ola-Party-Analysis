package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzey extends zzhc {
    private char zza;
    private long zzb;

    @GuardedBy
    private String zzc;
    private final zzew zzd;
    private final zzew zze;
    private final zzew zzf;
    private final zzew zzg;
    private final zzew zzh;
    private final zzew zzi;
    private final zzew zzj;
    private final zzew zzk;
    private final zzew zzl;

    zzey(zzgi r4) {
        super(r4);
        this.zzb = -1;
        this.zzd = new zzew(this, 6, false, false);
        this.zze = new zzew(this, 6, true, false);
        this.zzf = new zzew(this, 6, false, true);
        this.zzg = new zzew(this, 5, false, false);
        this.zzh = new zzew(this, 5, true, false);
        this.zzi = new zzew(this, 5, false, true);
        this.zzj = new zzew(this, 4, false, false);
        this.zzk = new zzew(this, 3, false, false);
        this.zzl = new zzew(this, 2, false, false);
    }

    static /* bridge */ /* synthetic */ char zza(zzey r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ long zzb(zzey r2) {
        return r2.zzb;
    }

    protected static Object zzn(String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new zzex(r1);
    }

    static String zzo(boolean r2, String r3, Object r4, Object r5, Object r6) {
        String r0 = "";
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        String r7 = zzp(r2, r4);
        String r8 = zzp(r2, r5);
        String r9 = zzp(r2, r6);
        StringBuilder r10 = new StringBuilder();
        if (TextUtils.isEmpty(r3) == true) goto L8;
        r10.append(r3);
        r0 = ": ";
    L8:
        String r1 = ", ";
        if (TextUtils.isEmpty(r7) == true) goto L12;
        r10.append(r0);
        r10.append(r7);
        r0 = ", ";
    L12:
        if (TextUtils.isEmpty(r8) == true) goto L14;
        r10.append(r0);
        r10.append(r8);
    L16:
        if (TextUtils.isEmpty(r9) == true) goto L19;
        r10.append(r1);
        r10.append(r9);
    L19:
        return r10.toString();
    L14:
        r1 = r0;
        goto L16
    }

    @VisibleForTesting
    static String zzp(boolean r8, Object r9) {
        String r0 = "";
        if (r9 != null) goto L6;
        return "";
    L6:
        if ((r9 instanceof Integer) == false) goto L8;
        r9 = Long.valueOf(((Integer) r9).intValue());
    L8:
        int r3 = 0;
        if ((r9 instanceof Long) == false) goto L23;
        if (r8 == false) goto L12;
        Long r10 = (Long) r9;
        if (Math.abs(r10.longValue()) >= 100) goto L18;
        return r9.toString();
    L18:
        if (r9.toString().charAt(0) != '-') goto L20;
        r0 = "-";
    L20:
        String r11 = String.valueOf(Math.abs(r10.longValue()));
        return r0 + Math.round(Math.pow(10.0d, r11.length() - 1)) + "..." + r0 + Math.round(Math.pow(10.0d, r11.length()) - 1.0d);
    L12:
        return r9.toString();
    L23:
        if ((r9 instanceof Boolean) == false) goto L27;
        return r9.toString();
    L27:
        if ((r9 instanceof Throwable) == false) goto L46;
        Throwable r12 = (Throwable) r9;
        if (r8 == false) goto L31;
        String r13 = r12.getClass().getName();
    L32:
        StringBuilder r1 = new StringBuilder(r13);
        String r14 = zzy(zzgi.class.getCanonicalName());
        StackTraceElement[] r15 = r12.getStackTrace();
        int r2 = r15.length;
    L33:
        if (r3 >= r2) goto L44;
        StackTraceElement r4 = r15[r3];
        if (r4.isNativeMethod() == true) goto L42;
        String r5 = r4.getClassName();
        if (r5 == null) goto L42;
        if (zzy(r5).equals(r14) == false) goto L42;
        r1.append(": ");
        r1.append(r4);
    L42:
        r3 = r3 + 1;
    L44:
        return r1.toString();
    L31:
        r13 = r12.toString();
        goto L32
    L46:
        if ((r9 instanceof zzex) == true) goto L48;
        if (r8 == false) goto L52;
        return "-";
    L52:
        return r9.toString();
    L48:
        return zzex.zza((zzex) r9);
    }

    static /* bridge */ /* synthetic */ void zzr(zzey r0, long r1) {
        r0.zzb = 61000;
    }

    static /* bridge */ /* synthetic */ void zzs(zzey r0, char r1) {
        r0.zza = r1;
    }

    private static String zzy(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return "";
    L6:
        int r0 = r2.lastIndexOf(46);
        if (r0 != (-1)) goto L10;
        return r2;
    L10:
        return r2.substring(0, r0);
    }

    public final zzew zzc() {
        return this.zzk;
    }

    public final zzew zzd() {
        return this.zzd;
    }

    public final zzew zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    protected final boolean zzf() {
        return false;
    }

    public final zzew zzh() {
        return this.zze;
    }

    public final zzew zzi() {
        return this.zzj;
    }

    public final zzew zzj() {
        return this.zzl;
    }

    public final zzew zzk() {
        return this.zzg;
    }

    public final zzew zzl() {
        return this.zzi;
    }

    public final zzew zzm() {
        return this.zzh;
    }

    @VisibleForTesting
    @EnsuresNonNull
    protected final String zzq() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == null) goto L6;
    L10:
        Preconditions.checkNotNull(this.zzc);     // Catch: Throwable -> L13
        String r0 = this.zzc;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L6:
        if (this.zzs.zzy() == null) goto L9;
        String r1 = this.zzs.zzy();     // Catch: Throwable -> L13
    L8:
        this.zzc = r1;     // Catch: Throwable -> L13
        goto L10
    L9:
        r1 = this.zzs.zzf().zzn();     // Catch: Throwable -> L13
        goto L8
    }

    protected final void zzt(int r8, boolean r9, boolean r10, String r11, Object r12, Object r13, Object r14) {
        if (r9 == false) goto L4;
    L6:
        if (r10 == false) goto L8;
        return;
    L8:
        if (r8 < 5) goto L22;
        Preconditions.checkNotNull(r11);
        zzgf r15 = this.zzs.zzo();
        if (r15 != null) goto L13;
        return;
    L13:
        if (r15.zzx() == true) goto L16;
        return;
    L16:
        if (r8 < 9) goto L18;
        int r2 = 8;
    L19:
        r15.zzp(new zzev(this, r2, r11, r12, r13, r14));
        return;
    L18:
        r2 = r8;
        goto L19
    L22:
        return;
    L4:
        if (Log.isLoggable(zzq(), r8) == false) goto L6;
        zzo(false, r11, r12, r13, r14);
        goto L6
    }
}
