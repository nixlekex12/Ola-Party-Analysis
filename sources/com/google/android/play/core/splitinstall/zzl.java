package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.b;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.splitinstall.internal.zzby;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzl implements SplitInstallManager {
    private final zzby zza;
    private final zzby zzb;
    private final zzby zzc;

    zzl(zzby r1, zzby r2, zzby r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    private final SplitInstallManager zzc() {
        if (this.zzc.zza() == null) goto L5;
        zzby r0 = this.zzb;
    L7:
        return (SplitInstallManager) r0.zza();
    L5:
        r0 = this.zza;
        goto L7
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<Void> cancelInstall(int r2) {
        return zzc().cancelInstall(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<Void> deferredInstall(List<String> r2) {
        return zzc().deferredInstall(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<Void> deferredLanguageInstall(List<Locale> r2) {
        return zzc().deferredLanguageInstall(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<Void> deferredLanguageUninstall(List<Locale> r2) {
        return zzc().deferredLanguageUninstall(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<Void> deferredUninstall(List<String> r2) {
        return zzc().deferredUninstall(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Set<String> getInstalledLanguages() {
        return zzc().getInstalledLanguages();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Set<String> getInstalledModules() {
        return zzc().getInstalledModules();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<SplitInstallSessionState> getSessionState(int r2) {
        return zzc().getSessionState(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<List<SplitInstallSessionState>> getSessionStates() {
        return zzc().getSessionStates();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void registerListener(@NonNull SplitInstallStateUpdatedListener r2) {
        zzc().registerListener(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState r2, @NonNull Activity r3, int r4) throws IntentSender.SendIntentException {
        return zzc().startConfirmationDialogForResult(r2, r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState r2, @NonNull b<IntentSenderRequest> r3) {
        return zzc().startConfirmationDialogForResult(r2, r3);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState r2, @NonNull IntentSenderForResultStarter r3, int r4) throws IntentSender.SendIntentException {
        return zzc().startConfirmationDialogForResult(r2, r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Integer> startInstall(@NonNull SplitInstallRequest r2) {
        return zzc().startInstall(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void unregisterListener(@NonNull SplitInstallStateUpdatedListener r2) {
        zzc().unregisterListener(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void zza(@NonNull SplitInstallStateUpdatedListener r2) {
        zzc().zza(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void zzb(@NonNull SplitInstallStateUpdatedListener r2) {
        zzc().zzb(r2);
    }
}
