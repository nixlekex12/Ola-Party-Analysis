package com.vungle.ads.internal.task;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.util.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class g implements a {

    @NotNull
    private final Context context;

    @NotNull
    private final p pathProvider;

    public g(@NotNull Context r2, @NotNull p r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "pathProvider");
        this.context = r2;
        this.pathProvider = r3;
    }

    @Override // com.vungle.ads.internal.task.a
    @NotNull
    public Job create(@NotNull String r4) throws UnknownTagException {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L17;
        if (Intrinsics.c(r4, "CleanupJob") == false) goto L11;
        return new CleanupJob(this.context, this.pathProvider);
    L11:
        if (Intrinsics.c(r4, "ResendTpatJob") == false) goto L15;
        return new ResendTpatJob(this.context, this.pathProvider);
    L15:
        throw new UnknownTagException("Unknown Job Type " + r4);
    L17:
        throw new UnknownTagException("Job tag is null");
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final p getPathProvider() {
        return this.pathProvider;
    }
}
