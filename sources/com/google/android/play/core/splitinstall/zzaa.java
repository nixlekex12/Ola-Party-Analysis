package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.IntentSender;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.b;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa implements SplitInstallManager {
    private final zzbc zza;
    private final zzx zzb;
    private final zzs zzc;
    private final zzbe zzd;
    private final Handler zze;

    zzaa(zzbc r3, zzx r4, zzs r5, zzbe r6) {
        this.zze = new Handler(Looper.getMainLooper());
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    static /* bridge */ /* synthetic */ zzx zzc(zzaa r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ List zzd(List r0) {
        return zze(r0);
    }

    private static List zze(List r2) {
        ArrayList r0 = new ArrayList(r2.size());
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(((Locale) r3.next()).toLanguageTag());
        goto L4
    L6:
        return r0;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> cancelInstall(int r2) {
        return this.zza.zzc(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredInstall(List<String> r2) {
        return this.zza.zzd(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredLanguageInstall(List<Locale> r2) {
        return this.zza.zze(zze(r2));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredLanguageUninstall(List<Locale> r2) {
        return this.zza.zzf(zze(r2));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredUninstall(List<String> r2) {
        this.zzd.zzc(r2);
        return this.zza.zzg(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledLanguages() {
        Set<String> r0 = this.zzc.zzd();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return Collections.emptySet();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledModules() {
        return this.zzc.zzc();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<SplitInstallSessionState> getSessionState(int r2) {
        return this.zza.zzh(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<List<SplitInstallSessionState>> getSessionStates() {
        return this.zza.zzi();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void registerListener(SplitInstallStateUpdatedListener r2) {
        monitor-enter(this);
        this.zzb.zzb(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState r2, Activity r3, int r4) throws IntentSender.SendIntentException {
        return startConfirmationDialogForResult(r2, new zzz(this, r3), r4);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState r3, b<IntentSenderRequest> r4) {
        if (r3.status() == 8) goto L5;
        return false;
    L5:
        if (r3.resolutionIntent() == null) goto L11;
        r4.b(new IntentSenderRequest.b(r3.resolutionIntent().getIntentSender()).a());
        return true;
    L11:
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState r9, IntentSenderForResultStarter r10, int r11) throws IntentSender.SendIntentException {
        if (r9.status() == 8) goto L5;
        return false;
    L5:
        if (r9.resolutionIntent() == null) goto L11;
        r10.startIntentSenderForResult(r9.resolutionIntent().getIntentSender(), r11, null, 0, 0, 0, null);
        return true;
    L11:
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Integer> startInstall(SplitInstallRequest r6) {
        com.google.android.play.core.splitinstall.internal.zzn r0 = new com.google.android.play.core.splitinstall.internal.zzn();
        r0.zzb(1);
        r6.getLanguages().isEmpty();
        List<Locale> r1 = r6.getLanguages();
        if (r1.isEmpty() == true) goto L13;
        Set r2 = this.zzc.zzd();
        if (r2 == null) goto L13;
        HashSet r3 = new HashSet();
        Iterator<Locale> r4 = r1.iterator();
    L9:
        if (r4.hasNext() == false) goto L12;
        r3.add(r4.next().getLanguage());
        goto L9
    L12:
        if (r2.containsAll(r3) == true) goto L13;
    L20:
        this.zzd.zzd(r6.getModuleNames());
        return this.zza.zzj(r6.getModuleNames(), zze(r6.getLanguages()), r0);
    L13:
        List<String> r5 = r6.getModuleNames();
        if (this.zzc.zzc().containsAll(r5) == false) goto L20;
        if (Collections.disjoint(r6.getModuleNames(), this.zzd.zza()) == false) goto L20;
        this.zze.post(new zzy(this, r6));
        return Tasks.forResult(0);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void unregisterListener(SplitInstallStateUpdatedListener r2) {
        monitor-enter(this);
        this.zzb.zzd(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void zza(SplitInstallStateUpdatedListener r2) {
        monitor-enter(this);
        this.zzb.zzi(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void zzb(SplitInstallStateUpdatedListener r2) {
        monitor-enter(this);
        this.zzb.zzj(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
