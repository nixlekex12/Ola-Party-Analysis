package com.google.android.gms.common.moduleinstall.internal;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.InstallStatusListener;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallClient;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zay extends GoogleApi implements ModuleInstallClient {
    public static final /* synthetic */ int zab = 0;
    private static final Api.ClientKey zac = null;
    private static final Api.AbstractClientBuilder zad = null;
    private static final Api zae = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zac = r0;
        zaq r1 = new zaq();
        zad = r1;
        zae = new Api("ModuleInstall.API", r1, r0);
    }

    public zay(Activity r4) {
        super(r4, zae, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public zay(Context r4) {
        super(r4, zae, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    static final ApiFeatureRequest zad(boolean r4, OptionalModuleApi... r5) {
        Preconditions.checkNotNull(r5, "Requested APIs must not be null.");
        int r0 = r5.length;
        int r1 = 0;
        if (r0 <= 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "Please provide at least one OptionalModuleApi.");
    L7:
        if (r1 >= r0) goto L10;
        Preconditions.checkNotNull(r5[r1], "Requested API must not be null.");
        r1 = r1 + 1;
        goto L7
    L10:
        return ApiFeatureRequest.zaa(Arrays.asList(r5), r4);
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.google.android.gms.common.moduleinstall.ModuleInstallClient
    public final Task<ModuleAvailabilityResponse> areModulesAvailable(OptionalModuleApi... r5) {
        final ApiFeatureRequest r6 = zad(false, r5);
        if (r6.getApiFeatures().isEmpty() == true) goto L5;
        TaskApiCall.Builder r1 = TaskApiCall.builder();
        r1.setFeatures(new Feature[]{com.google.android.gms.internal.base.zav.zaa});
        r1.setMethodKey(27301);
        r1.setAutoResolveMissingFeatures(false);
        r1.run(new zap(this, r6));
        return doRead(r1.build());
    L5:
        return Tasks.forResult(new ModuleAvailabilityResponse(true, 0));
    }

    @Override // com.google.android.gms.common.moduleinstall.ModuleInstallClient
    public final Task<Void> deferredInstall(OptionalModuleApi... r5) {
        final ApiFeatureRequest r6 = zad(false, r5);
        if (r6.getApiFeatures().isEmpty() == true) goto L7;
        TaskApiCall.Builder r1 = TaskApiCall.builder();
        r1.setFeatures(new Feature[]{com.google.android.gms.internal.base.zav.zaa});
        r1.setMethodKey(27302);
        r1.setAutoResolveMissingFeatures(false);
        r1.run(new zan(this, r6));
        return doRead(r1.build());
    L7:
        return Tasks.forResult(null);
    }

    @Override // com.google.android.gms.common.moduleinstall.ModuleInstallClient
    public final Task<ModuleInstallIntentResponse> getInstallModulesIntent(OptionalModuleApi... r5) {
        final ApiFeatureRequest r6 = zad(true, r5);
        if (r6.getApiFeatures().isEmpty() == true) goto L5;
        TaskApiCall.Builder r1 = TaskApiCall.builder();
        r1.setFeatures(new Feature[]{com.google.android.gms.internal.base.zav.zaa});
        r1.setMethodKey(27307);
        r1.run(new zam(this, r6));
        return doRead(r1.build());
    L5:
        return Tasks.forResult(new ModuleInstallIntentResponse(null));
    }

    @Override // com.google.android.gms.common.moduleinstall.ModuleInstallClient
    public final Task<ModuleInstallResponse> installModules(ModuleInstallRequest r12) {
        final ApiFeatureRequest r5 = ApiFeatureRequest.fromModuleInstallRequest(r12);
        final InstallStatusListener r4 = r12.getListener();
        Executor r13 = r12.getListenerExecutor();
        if (r5.getApiFeatures().isEmpty() == false) goto L6;
        return Tasks.forResult(new ModuleInstallResponse(0));
    L6:
        if (r4 != null) goto L8;
        TaskApiCall.Builder r14 = TaskApiCall.builder();
        r14.setFeatures(new Feature[]{com.google.android.gms.internal.base.zav.zaa});
        r14.setAutoResolveMissingFeatures(true);
        r14.setMethodKey(27304);
        r14.run(new zao(this, r5));
        return doRead(r14.build());
    L8:
        Preconditions.checkNotNull(r4);
        if (r13 != null) goto L11;
        ListenerHolder r15 = registerListener(r4, InstallStatusListener.class.getSimpleName());
    L12:
        final zaab r0 = new zaab(r15);
        final AtomicReference r9 = new AtomicReference();
        RemoteCall r10 = new zai(this, r9, r4, r5, r0);
        RemoteCall r1 = new zaj(this, r0);
        RegistrationMethods.Builder r2 = RegistrationMethods.builder();
        r2.withHolder(r15);
        r2.setFeatures(new Feature[]{com.google.android.gms.internal.base.zav.zaa});
        r2.setAutoResolveMissingFeatures(true);
        r2.register(r10);
        r2.unregister(r1);
        r2.setMethodKey(27305);
        return doRegisterEventListener(r2.build()).onSuccessTask(new zak(r9));
    L11:
        r15 = ListenerHolders.createListenerHolder(r4, r13, InstallStatusListener.class.getSimpleName());
        goto L12
    }

    @Override // com.google.android.gms.common.moduleinstall.ModuleInstallClient
    public final Task<Void> releaseModules(OptionalModuleApi... r5) {
        final ApiFeatureRequest r6 = zad(false, r5);
        if (r6.getApiFeatures().isEmpty() == true) goto L7;
        TaskApiCall.Builder r1 = TaskApiCall.builder();
        r1.setFeatures(new Feature[]{com.google.android.gms.internal.base.zav.zaa});
        r1.setMethodKey(27303);
        r1.setAutoResolveMissingFeatures(false);
        r1.run(new zal(this, r6));
        return doRead(r1.build());
    L7:
        return Tasks.forResult(null);
    }

    @Override // com.google.android.gms.common.moduleinstall.ModuleInstallClient
    @ResultIgnorabilityUnspecified
    public final Task<Boolean> unregisterListener(InstallStatusListener r2) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(r2, InstallStatusListener.class.getSimpleName()), 27306);
    }
}
