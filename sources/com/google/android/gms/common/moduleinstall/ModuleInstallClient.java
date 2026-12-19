package com.google.android.gms.common.moduleinstall;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
public interface ModuleInstallClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @NonNull
    Task<ModuleAvailabilityResponse> areModulesAvailable(@NonNull OptionalModuleApi... r1);

    @NonNull
    Task<Void> deferredInstall(@NonNull OptionalModuleApi... r1);

    @NonNull
    Task<ModuleInstallIntentResponse> getInstallModulesIntent(@NonNull OptionalModuleApi... r1);

    @NonNull
    @ResultIgnorabilityUnspecified
    Task<ModuleInstallResponse> installModules(@NonNull ModuleInstallRequest r1);

    @NonNull
    Task<Void> releaseModules(@NonNull OptionalModuleApi... r1);

    @NonNull
    @ResultIgnorabilityUnspecified
    Task<Boolean> unregisterListener(@NonNull InstallStatusListener r1);
}
