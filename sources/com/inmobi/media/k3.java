package com.inmobi.media;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class k3 extends androidx.browser.customtabs.c {
    public final /* synthetic */ i3 a;

    public k3(i3 r1) {
        this.a = r1;
    }

    @Override // androidx.browser.customtabs.c
    public void onNavigationEvent(int r3, @Nullable Bundle r4) {
        super.onNavigationEvent(r3, r4);
        i3.a r0 = i3.d;
        Intrinsics.checkNotNullExpressionValue("i3", "LOG_TAG");
        Intrinsics.o("onNavigationEvent ", Integer.valueOf(r3));
        i3.b r1 = this.a.c;
        if (r1 == null) goto L7;
        r1.a(r3, r4);
        return;
    }
}
