package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.splitinstall.internal.zzbr;
import com.google.android.play.core.splitinstall.internal.zzbu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc {
    private static final com.google.android.play.core.splitinstall.internal.zzu zzb = null;
    private static final Intent zzc = null;

    @Nullable
    @VisibleForTesting
    com.google.android.play.core.splitinstall.internal.zzaf zza;
    private final String zzd;

    static {
        zzb = new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallService");
        zzc = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");
    }

    zzbc(Context r8, String r9) {
        this.zzd = r9;
        if (zzbu.zza(r8) == false) goto L6;
        this.zza = new com.google.android.play.core.splitinstall.internal.zzaf(zzbr.zza(r8), zzb, "SplitInstallService", zzc, zzak.zza, null);
        return;
    }

    static /* bridge */ /* synthetic */ Bundle zza() {
        return zzo();
    }

    static /* bridge */ /* synthetic */ Bundle zzb(com.google.android.play.core.splitinstall.internal.zzn r2) {
        Bundle r0 = zzo();
        r0.putParcelableArrayList("event_timestamps", new ArrayList(r2.zza()));
        return r0;
    }

    static /* bridge */ /* synthetic */ com.google.android.play.core.splitinstall.internal.zzu zzk() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ String zzl(zzbc r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ ArrayList zzm(Collection r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r1 = (String) r5.next();
        Bundle r2 = new Bundle();
        r2.putString("language", r1);
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    static /* bridge */ /* synthetic */ ArrayList zzn(Collection r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r1 = (String) r5.next();
        Bundle r2 = new Bundle();
        r2.putString("module_name", r1);
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    private static Bundle zzo() {
        Bundle r0 = new Bundle();
        r0.putInt("playcore_version_code", 11004);
        return r0;
    }

    private static Task zzp() {
        zzb.zzb("onError(%d)", new Object[]{-14});
        return Tasks.forException(new SplitInstallException(-14));
    }

    public final Task zzc(int r5) {
        if (this.zza == null) goto L5;
        zzb.zzd("cancelInstall(%d)", new Object[]{Integer.valueOf(r5)});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzas(this, r0, r5, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zzd(List r4) {
        if (this.zza == null) goto L5;
        zzb.zzd("deferredInstall(%s)", new Object[]{r4});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzan(this, r0, r4, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zze(List r4) {
        if (this.zza == null) goto L5;
        zzb.zzd("deferredLanguageInstall(%s)", new Object[]{r4});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzao(this, r0, r4, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zzf(List r4) {
        if (this.zza == null) goto L5;
        zzb.zzd("deferredLanguageUninstall(%s)", new Object[]{r4});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzap(this, r0, r4, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zzg(List r4) {
        if (this.zza == null) goto L5;
        zzb.zzd("deferredUninstall(%s)", new Object[]{r4});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzam(this, r0, r4, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zzh(int r5) {
        if (this.zza == null) goto L5;
        zzb.zzd("getSessionState(%d)", new Object[]{Integer.valueOf(r5)});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzaq(this, r0, r5, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zzi() {
        if (this.zza == null) goto L5;
        zzb.zzd("getSessionStates", new Object[0]);
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzar(this, r0, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }

    public final Task zzj(Collection r11, Collection r12, com.google.android.play.core.splitinstall.internal.zzn r13) {
        if (this.zza == null) goto L5;
        zzb.zzd("startInstall(%s,%s)", new Object[]{r11, r12});
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzal(this, r0, r11, r12, r13, r0), r0);
        return r0.getTask();
    L5:
        return zzp();
    }
}
