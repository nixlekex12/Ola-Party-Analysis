package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap extends zzhc {
    private long zza;
    private String zzb;
    private AccountManager zzc;
    private Boolean zzd;
    private long zze;

    zzap(zzgi r1) {
        super(r1);
    }

    @WorkerThread
    final long zza() {
        zzg();
        return this.zze;
    }

    public final long zzb() {
        zzu();
        return this.zza;
    }

    public final String zzc() {
        zzu();
        return this.zzb;
    }

    @WorkerThread
    final void zzd() {
        zzg();
        this.zzd = null;
        this.zze = 0;
    }

    @WorkerThread
    final boolean zze() {
        zzg();
        long r1 = this.zzs.zzaw().currentTimeMillis();
        if ((r1 - this.zze) <= 86400000) goto L5;
        this.zzd = null;
    L5:
        Boolean r3 = this.zzd;
        if (r3 != null) goto L34;
        if (ContextCompat.checkSelfPermission(this.zzs.zzav(), "android.permission.GET_ACCOUNTS") == 0) goto L13;
        this.zzs.zzaz().zzm().zza("Permission error checking for dasher/unicorn accounts");
    L10:
        this.zze = r1;
        this.zzd = Boolean.FALSE;
        return false;
    L13:
        if (this.zzc != null) goto L35;
        this.zzc = AccountManager.get(this.zzs.zzav());
    L35:
        Account[] r4 = this.zzc.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();     // Catch: Throwable -> L27 IOException -> L29 AuthenticatorException -> L31
        if (r4 != null) goto L18;
    L21:
        Account[] r0 = this.zzc.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();     // Catch: Throwable -> L27 IOException -> L29 AuthenticatorException -> L31
        if (r0 == null) goto L10;
        if (r0.length <= 0) goto L10;
        this.zzd = Boolean.TRUE;     // Catch: Throwable -> L27 IOException -> L29 AuthenticatorException -> L31
        this.zze = r1;     // Catch: Throwable -> L27 IOException -> L29 AuthenticatorException -> L31
        return true;
    L18:
        if (r4.length <= 0) goto L21;
        this.zzd = Boolean.TRUE;     // Catch: Throwable -> L27 IOException -> L29 AuthenticatorException -> L31
        this.zze = r1;     // Catch: Throwable -> L27 IOException -> L29 AuthenticatorException -> L31
        return true;
    L27:
        e = move-exception;
        this.zzs.zzaz().zzh().zzb("Exception checking account types", e);
        goto L10
    L34:
        return r3.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    protected final boolean zzf() {
        Calendar r0 = Calendar.getInstance();
        this.zza = TimeUnit.MINUTES.convert(r0.get(15) + r0.get(16), TimeUnit.MILLISECONDS);
        Locale r1 = Locale.getDefault();
        String r2 = r1.getLanguage();
        Locale r3 = Locale.ENGLISH;
        this.zzb = r2.toLowerCase(r3) + "-" + r1.getCountry().toLowerCase(r3);
        return false;
    }
}
