package com.yy.appbase.screen;

import android.content.IntentFilter;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ScreenBroadcastService implements a {

    @NotNull
    private final j a;

    @Nullable
    private ScreenBroadcastReceiver b;

    @NotNull
    private final j c;

    public ScreenBroadcastService() {
        this.a = k.b(ScreenBroadcastService$listeners$2.INSTANCE);
        this.c = k.b(new ScreenBroadcastService$screenStateListener$2(this));
    }

    public static final /* synthetic */ List b(ScreenBroadcastService r0) {
        return r0.e();
    }

    public static final /* synthetic */ void c(ScreenBroadcastService r0) {
        r0.h();
    }

    public static final /* synthetic */ void d(ScreenBroadcastService r0) {
        r0.i();
    }

    private final List<c> e() {
        return (List) this.a.getValue();
    }

    private final ScreenBroadcastService$screenStateListener$2.AnonymousClass1 f() {
        return (ScreenBroadcastService$screenStateListener$2.AnonymousClass1) this.c.getValue();
    }

    private final void h() {
        if (this.b != null) goto L6;
        this.b = new ScreenBroadcastReceiver(f());
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.SCREEN_ON");
        r0.addAction("android.intent.action.SCREEN_OFF");
        r0.addAction("android.intent.action.USER_PRESENT");
        g.b.registerReceiver(this.b, r0);
        m.l("ScreenBroadcastService", "registerBroadcast", new Object[0]);
        return;
    }

    private final void i() {
        if (this.b == null) goto L6;
        g.b.unregisterReceiver(this.b);
        this.b = null;
        m.l("ScreenBroadcastService", "unRegisterReceiver", new Object[0]);
        return;
    }

    @Override // com.yy.appbase.screen.a
    public void Gj(@NotNull final c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        ViewExtensionsKt.i(this, new ScreenBroadcastService$unregisterListener$1(this, r2));
    }

    @Override // com.yy.appbase.screen.a
    public void n3(@NotNull final c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        ViewExtensionsKt.i(this, new ScreenBroadcastService$registerListener$1(this, r2));
    }
}
