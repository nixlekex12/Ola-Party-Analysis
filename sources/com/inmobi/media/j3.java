package com.inmobi.media;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class j3 extends androidx.browser.customtabs.i {
    public final /* synthetic */ i3 a;

    public j3(i3 r1) {
        this.a = r1;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(@NotNull ComponentName r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        i3 r3 = this.a;
        r3.a = null;
        i3.b r4 = r3.c;
        if (r4 == null) goto L7;
        r4.a();
        return;
    }

    @Override // androidx.browser.customtabs.i
    public void onCustomTabsServiceConnected(@NotNull ComponentName r2, @NotNull androidx.browser.customtabs.d r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "client");
        i3 r4 = this.a;
        r4.a = r3;
        i3.b r5 = r4.c;
        if (r5 == null) goto L7;
        r5.b();
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(@NotNull ComponentName r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        i3 r3 = this.a;
        r3.a = null;
        i3.b r4 = r3.c;
        if (r4 == null) goto L7;
        r4.a();
        return;
    }
}
