package com.snapchat.kit.sdk.core.metrics.business;

import android.os.Build;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class c implements MetricQueue<ServerEvent> {
    private final h a;
    private final com.snapchat.kit.sdk.core.metrics.a<ServerEvent> b;

    @Inject
    c(h r1, com.snapchat.kit.sdk.core.metrics.a<ServerEvent> r2) {
        this.a = r1;
        this.b = r2;
    }

    public void a(ServerEvent r3) {
        ServerEvent.Builder r4 = r3.newBuilder().sequence_id(Long.valueOf(this.a.b())).os_type("Android");
        String r0 = Build.VERSION.RELEASE;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        ServerEvent r5 = r4.os_version(r0).build();
        this.b.push(r5);
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricQueue
    public /* synthetic */ void push(ServerEvent r1) {
        a(r1);
    }
}
