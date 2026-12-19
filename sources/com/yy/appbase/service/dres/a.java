package com.yy.appbase.service.dres;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class a implements Runnable {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.appbase.callback.b<String> c;

    @NotNull
    private final InterfaceC0767a d;

    /* JADX INFO: renamed from: com.yy.appbase.service.dres.a$a, reason: collision with other inner class name */
    public interface InterfaceC0767a {
        void a(@NotNull a r1);
    }

    public a(@NotNull String r2, @NotNull String r3, @NotNull com.yy.appbase.callback.b<String> r4, @NotNull InterfaceC0767a r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "path");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "timeoutCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final com.yy.appbase.callback.b<String> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.l("ResDownloadUtils", "timeout", new Object[0]);
        this.d.a(this);
    }
}
