package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.b;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public interface SplitInstallManager {
    @NonNull
    Task<Void> cancelInstall(int r1);

    @NonNull
    Task<Void> deferredInstall(List<String> r1);

    @NonNull
    Task<Void> deferredLanguageInstall(List<Locale> r1);

    @NonNull
    Task<Void> deferredLanguageUninstall(List<Locale> r1);

    @NonNull
    Task<Void> deferredUninstall(List<String> r1);

    @NonNull
    Set<String> getInstalledLanguages();

    @NonNull
    Set<String> getInstalledModules();

    @NonNull
    Task<SplitInstallSessionState> getSessionState(int r1);

    @NonNull
    Task<List<SplitInstallSessionState>> getSessionStates();

    void registerListener(@NonNull SplitInstallStateUpdatedListener r1);

    boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState r1, @NonNull Activity r2, int r3) throws IntentSender.SendIntentException;

    boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState r1, @NonNull b<IntentSenderRequest> r2);

    boolean startConfirmationDialogForResult(@NonNull SplitInstallSessionState r1, @NonNull IntentSenderForResultStarter r2, int r3) throws IntentSender.SendIntentException;

    Task<Integer> startInstall(@NonNull SplitInstallRequest r1);

    void unregisterListener(@NonNull SplitInstallStateUpdatedListener r1);

    void zza(@NonNull SplitInstallStateUpdatedListener r1);

    void zzb(@NonNull SplitInstallStateUpdatedListener r1);
}
