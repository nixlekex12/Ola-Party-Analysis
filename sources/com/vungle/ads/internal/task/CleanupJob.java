package com.vungle.ads.internal.task;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.util.i;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.io.IOException;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class CleanupJob implements Job {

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

        public static /* synthetic */ JobInfo makeJobInfo$default(a r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            return r0.makeJobInfo(r1);
        }

        @NotNull
        public final JobInfo makeJobInfo(@Nullable String r5) {
            boolean r1 = false;
            JobInfo r0 = new JobInfo("CleanupJob").setPriority(0);
            Bundle r2 = new Bundle();
            if (r5 == null) goto L5;
            r2.putString("AD_ID_KEY", r5);
        L5:
            JobInfo r3 = r0.setExtras(r2);
            if (r5 != null) goto L9;
            r1 = true;
        L9:
            return r3.setUpdateCurrent(r1);
        }
    }

    static {
        Companion = new a(null);
    }

    public CleanupJob(@NotNull Context r2, @NotNull p r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "pathProvider");
        this.context = r2;
        this.pathProvider = r3;
    }

    private final void checkIfSdkUpgraded() {
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        final Context r1 = this.context;
        j r2 = k.a(LazyThreadSafetyMode.SYNCHRONIZED, new CleanupJob$checkIfSdkUpgraded$$inlined$inject$1(r1));
        int r3 = m142checkIfSdkUpgraded$lambda3(r2).getInt("VERSION_CODE", -1);
        if (r3 < 70400) goto L5;
        return;
    L5:
        if (r3 >= 70000) goto L8;
        dropV6Data();
    L8:
        if (r3 >= 70100) goto L11;
        dropV700Data();
    L11:
        if (r3 >= 70301) goto L13;
        dropV730TempData();
    L13:
        m142checkIfSdkUpgraded$lambda3(r2).put("VERSION_CODE", 70400).apply();
    }

    /* JADX INFO: renamed from: checkIfSdkUpgraded$lambda-3, reason: not valid java name */
    private static final com.vungle.ads.internal.persistence.b m142checkIfSdkUpgraded$lambda3(j<com.vungle.ads.internal.persistence.b> r0) {
        return r0.getValue();
    }

    private final void dropV6Data() {
        o.Companion.d("CleanupJob", "CleanupJob: drop old files data");
        int r0 = Build.VERSION.SDK_INT;
        File r1 = new File(this.context.getNoBackupFilesDir(), "vungle_db");
        if (r1.exists() == false) goto L5;
        i.delete(r1);
        i.delete(new File(r1.getPath() + "-journal"));
    L6:
        SharedPreferences r2 = this.context.getSharedPreferences("com.vungle.sdk", 0);
        String r3 = r2.getString("cache_path", null);
        if (r0 < 24) goto L9;
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.context, "com.vungle.sdk");
    L10:
        File r4 = this.context.getNoBackupFilesDir();
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            context.noBackupFilesDir\n        }");
        i.delete(new File(r4, "vungle_settings"));
        if (r3 == null) goto L14;
        i.delete(new File(r3));
        return;
    L14:
        return;
    L9:
        r2.edit().clear().apply();
        goto L10
    L5:
        this.context.deleteDatabase("vungle_db");
        goto L6
    }

    private final void dropV700Data() {
        i.delete(new File(this.context.getApplicationInfo().dataDir, "vungle"));
    }

    private final void dropV730TempData() {
        i.delete(new File(this.pathProvider.getSharedPrefsDir(), "vungleSettings"));     // Catch: Exception -> L4
        i.delete(new File(this.pathProvider.getSharedPrefsDir(), "failedTpatSet"));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        o.Companion.e("CleanupJob", "Failed to delete temp data", e);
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
    public int onRunJob(@NotNull Bundle r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r4, "bundle");
        Intrinsics.checkNotNullParameter(r5, "jobRunner");
        File r6 = this.pathProvider.getDownloadDir();
        String r7 = r4.getString("AD_ID_KEY");
        if (r7 == null) goto L7;
        File r8 = this.pathProvider.getDownloadsDirForAd(r7);
        if (r8 == null) goto L7;
    L8:
        o.Companion.d("CleanupJob", "CleanupJob: Current directory snapshot");
    L15:
        return 1;
    L10:
        if (Intrinsics.c(r8, r6) == false) goto L12;
        checkIfSdkUpgraded();     // Catch: IOException -> L15
        i.deleteContents(r8);     // Catch: IOException -> L15
        return 0;
    L12:
        i.delete(r8);     // Catch: IOException -> L15
        return 0;
    L7:
        r8 = r6;
        goto L8
    }
}
