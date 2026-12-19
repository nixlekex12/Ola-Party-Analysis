package com.snapchat.kit.sdk.core.metrics;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Debug;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.snap.kit.common.model.DeviceEnvironmentInfo;
import com.snap.kit.common.model.OsType;
import com.snap.kit.common.model.Types;
import com.snap.kit.sdk.model.SnapKitStorySnapView;
import com.snap.kit.sdk.model.SnapKitStorySnapViews;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class l implements MetricPublisher<SnapKitStorySnapView> {
    private final SharedPreferences a;
    private final MetricsClient b;
    private final com.snapchat.kit.sdk.core.metrics.b.a c;
    private final String d;

    @Inject
    l(SharedPreferences r1, MetricsClient r2, com.snapchat.kit.sdk.core.metrics.b.a r3, @Named String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    private DeviceEnvironmentInfo a() {
        DeviceEnvironmentInfo.Builder r0 = new DeviceEnvironmentInfo.Builder().os_type(OsType.Enum.ANDROID);
        String r1 = Build.VERSION.RELEASE;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        DeviceEnvironmentInfo.Builder r2 = r0.os_version(r1).model(Build.MODEL).target_architecture(System.getProperty("os.arch")).locale(b());
        if (Debug.isDebuggerConnected() == false) goto L8;
        Types.Trilean r3 = Types.Trilean.TRUE;
    L9:
        DeviceEnvironmentInfo.Builder r4 = r2.running_with_debugger_attached(r3);
        Types.Trilean r5 = Types.Trilean.NONE;
        return r4.running_in_tests(r5).running_in_simulator(r5).is_app_prerelease(r5).build();
    L8:
        r3 = Types.Trilean.FALSE;
        goto L9
    }

    @NonNull
    private SnapKitStorySnapViews a(List<SnapKitStorySnapView> r2) {
        return new SnapKitStorySnapViews.Builder().views(r2).device_environment_info(a()).client_id(this.d).build();
    }

    @NonNull
    private String b() {
        Locale r0 = Locale.getDefault();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.toString();
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public List<c<SnapKitStorySnapView>> getPersistedEvents() {
        return this.c.a(SnapKitStorySnapView.ADAPTER, this.a.getString("unsent_snap_view_events", null));
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public void persistMetrics(List<c<SnapKitStorySnapView>> r3) {
        this.a.edit().putString("unsent_snap_view_events", this.c.a(r3)).apply();
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public void publishMetrics(List<SnapKitStorySnapView> r2, final MetricPublisher.PublishCallback r3) {
        this.b.postViewEvents(a(r2)).a(new AnonymousClass1(this, r3));
    }
}
