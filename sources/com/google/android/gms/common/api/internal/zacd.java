package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
final class zacd implements OnCompleteListener {
    private final GoogleApiManager zaa;
    private final int zab;
    private final ApiKey zac;
    private final long zad;
    private final long zae;

    @VisibleForTesting
    zacd(GoogleApiManager r1, int r2, ApiKey r3, long r4, long r6, @Nullable String r8, @Nullable String r9) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
        this.zad = r4;
        this.zae = r6;
    }

    @Nullable
    static zacd zaa(GoogleApiManager r12, int r13, ApiKey r14) {
        if (r12.zaD() == true) goto L5;
        return null;
    L5:
        RootTelemetryConfiguration r0 = RootTelemetryConfigManager.getInstance().getConfig();
        if (r0 != null) goto L8;
        boolean r1 = true;
    L25:
        if (r1 == false) goto L27;
        long r5 = System.currentTimeMillis();
    L28:
        if (r1 == false) goto L30;
        long r7 = SystemClock.elapsedRealtime();
    L32:
        return new zacd(r12, r13, r14, r5, r7, null, null);
    L30:
        r7 = 0;
        goto L32
    L27:
        r5 = 0;
        goto L28
    L8:
        if (r0.getMethodInvocationTelemetryEnabled() == true) goto L10;
        return null;
    L10:
        r1 = r0.getMethodTimingTelemetryEnabled();
        zabq r2 = r12.zai(r14);
        if (r2 == null) goto L25;
        if ((r2.zaf() instanceof BaseGmsClient) == true) goto L15;
        return null;
    L15:
        BaseGmsClient r3 = (BaseGmsClient) r2.zaf();
        if (r3.hasConnectionInfo() == false) goto L25;
        if (r3.isConnecting() == true) goto L25;
        ConnectionTelemetryConfiguration r4 = zab(r2, r3, r13);
        if (r4 != null) goto L22;
        return null;
    L22:
        r2.zaq();
        r1 = r4.getMethodTimingTelemetryEnabled();
        goto L25
    }

    @Nullable
    private static ConnectionTelemetryConfiguration zab(zabq r2, BaseGmsClient r3, int r4) {
        ConnectionTelemetryConfiguration r5 = r3.getTelemetryConfiguration();
        if (r5 != null) goto L5;
    L20:
        return null;
    L5:
        if (r5.getMethodInvocationTelemetryEnabled() == false) goto L20;
        int[] r1 = r5.getMethodInvocationMethodKeyAllowlist();
        if (r1 != null) goto L15;
        int[] r6 = r5.getMethodInvocationMethodKeyDisallowlist();
        if (r6 == null) goto L18;
        if (ArrayUtils.contains(r6, r4) == true) goto L20;
    L18:
        if (r2.zac() >= r5.getMaxMethodInvocationsLogged()) goto L20;
        return r5;
    L15:
        if (ArrayUtils.contains(r1, r4) == true) goto L18;
        goto L20
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    @WorkerThread
    public final void onComplete(@NonNull Task r23) {
        if (this.zaa.zaD() == true) goto L5;
        return;
    L5:
        RootTelemetryConfiguration r1 = RootTelemetryConfigManager.getInstance().getConfig();
        if (r1 != null) goto L8;
    L11:
        zabq r2 = this.zaa.zai(this.zac);
        if (r2 != null) goto L14;
        return;
    L14:
        if ((r2.zaf() instanceof BaseGmsClient) == false) goto L58;
        BaseGmsClient r3 = (BaseGmsClient) r2.zaf();
        boolean r6 = true;
        if (this.zad <= 0) goto L19;
        boolean r4 = true;
    L20:
        int r20 = r3.getGCoreServiceId();
        if (r1 == null) goto L37;
        r4 = r4 & r1.getMethodTimingTelemetryEnabled();
        int r10 = r1.getBatchPeriodMillis();
        int r11 = r1.getMaxMethodInvocationsInBatch();
        int r5 = r1.getVersion();
        if (r3.hasConnectionInfo() == true) goto L25;
    L36:
        int r7 = r10;
        int r8 = r11;
    L38:
        GoogleApiManager r9 = this.zaa;
        if (r23.isSuccessful() == false) goto L42;
        int r12 = 0;
        int r13 = 0;
    L52:
        if (r4 == false) goto L54;
        long r14 = this.zad;
        long r15 = System.currentTimeMillis();
        long r16 = r15;
        long r17 = r14;
        int r21 = (int) (SystemClock.elapsedRealtime() - this.zae);
    L55:
        r9.zaw(new MethodInvocation(this.zab, r12, r13, r17, r16, null, null, r20, r21), r5, r7, r8);
        return;
    L54:
        r17 = 0;
        r16 = 0;
        r21 = -1;
        goto L55
    L42:
        if (r23.isCanceled() == false) goto L45;
        r12 = 100;
    L44:
        r13 = -1;
        goto L52
    L45:
        Exception r18 = r23.getException();
        if ((r18 instanceof ApiException) == false) goto L51;
        Status r19 = ((ApiException) r18).getStatus();
        int r22 = r19.getStatusCode();
        ConnectionResult r24 = r19.getConnectionResult();
        if (r24 != null) goto L50;
        r12 = r22;
        goto L44
    L50:
        r13 = r24.getErrorCode();
        r12 = r22;
        goto L52
    L51:
        r12 = 101;
        goto L44
    L25:
        if (r3.isConnecting() == true) goto L36;
        ConnectionTelemetryConfiguration r25 = zab(r2, r3, this.zab);
        if (r25 != null) goto L30;
        return;
    L30:
        if (r25.getMethodTimingTelemetryEnabled() == true) goto L32;
    L34:
        r6 = false;
    L35:
        r11 = r25.getMaxMethodInvocationsLogged();
        r4 = r6;
        goto L36
    L32:
        if (this.zad <= 0) goto L34;
    L37:
        r5 = 0;
        r7 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        r8 = 100;
        goto L38
    L19:
        r4 = false;
        goto L20
    L58:
        return;
    L8:
        if (r1.getMethodInvocationTelemetryEnabled() == true) goto L11;
    }
}
