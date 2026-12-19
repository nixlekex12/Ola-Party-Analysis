package com.google.android.gms.common.internal.service;

import android.content.Context;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public final class zao extends GoogleApi implements TelemetryLoggingClient {
    public static final /* synthetic */ int zab = 0;
    private static final Api.ClientKey zac = null;
    private static final Api.AbstractClientBuilder zad = null;
    private static final Api zae = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zac = r0;
        zan r1 = new zan();
        zad = r1;
        zae = new Api("ClientTelemetry.API", r1, r0);
    }

    public zao(Context r3, TelemetryLoggingOptions r4) {
        super(r3, zae, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.common.internal.TelemetryLoggingClient
    public final Task<Void> log(final TelemetryData r5) {
        TaskApiCall.Builder r0 = TaskApiCall.builder();
        r0.setFeatures(new Feature[]{com.google.android.gms.internal.base.zaf.zaa});
        r0.setAutoResolveMissingFeatures(false);
        r0.run(new zam(r5));
        return doBestEffortWrite(r0.build());
    }
}
