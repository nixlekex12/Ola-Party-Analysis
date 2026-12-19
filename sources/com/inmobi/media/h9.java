package com.inmobi.media;

import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h9 extends PublisherCallbacks {

    @NotNull
    private WeakReference<InMobiNative> a;

    public h9(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "inMobiNative");
        this.a = new WeakReference(r2);
    }

    @NotNull
    public final WeakReference<InMobiNative> getNativeRef() {
        return this.a;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public abstract byte getType();

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onImraidLog(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "log");
        InMobiNative r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        k8 r1 = r0.getMPubListener();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.onImraidLog(r0, r3);
    }

    public final void setNativeRef(@NotNull WeakReference<InMobiNative> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
