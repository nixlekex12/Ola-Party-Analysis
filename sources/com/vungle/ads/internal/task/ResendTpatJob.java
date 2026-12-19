package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.p;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ResendTpatJob implements Job {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Context context;

    @NotNull
    private final p pathProvider;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final JobInfo makeJobInfo() {
            return new JobInfo("ResendTpatJob").setPriority(0).setUpdateCurrent(true);
        }
    }

    static {
        Companion = new a(null);
    }

    public ResendTpatJob(@NotNull Context r2, @NotNull p r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "pathProvider");
        this.context = r2;
        this.pathProvider = r3;
    }

    /* JADX INFO: renamed from: onRunJob$lambda-0, reason: not valid java name */
    private static final VungleApiClient m143onRunJob$lambda0(j<VungleApiClient> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onRunJob$lambda-1, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m144onRunJob$lambda1(j<? extends com.vungle.ads.internal.executor.a> r0) {
        return r0.getValue();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final p getPathProvider() {
        return this.pathProvider;
    }

    @Override // com.vungle.ads.internal.task.Job
    public int onRunJob(@NotNull Bundle r12, @NotNull c r13) {
        Intrinsics.checkNotNullParameter(r12, "bundle");
        Intrinsics.checkNotNullParameter(r13, "jobRunner");
        ServiceLocator.Companion r14 = ServiceLocator.Companion;
        final Context r15 = this.context;
        LazyThreadSafetyMode r16 = LazyThreadSafetyMode.SYNCHRONIZED;
        j r17 = k.a(r16, new ResendTpatJob$onRunJob$$inlined$inject$1(r15));
        final Context r0 = this.context;
        j r18 = k.a(r16, new ResendTpatJob$onRunJob$$inlined$inject$2(r0));
        String r2 = null;
        String r3 = null;
        String r4 = null;
        new com.vungle.ads.internal.network.g(m143onRunJob$lambda0(r17), r2, r3, r4, m144onRunJob$lambda1(r18).getIoExecutor(), this.pathProvider, null, 64, null).resendStoredTpats$vungle_ads_release(m144onRunJob$lambda1(r18).getJobExecutor());
        return 0;
    }
}
