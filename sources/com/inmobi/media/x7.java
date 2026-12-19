package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class x7 implements w7 {

    @NotNull
    public final w7 a;

    @NotNull
    public final AtomicBoolean b;

    public x7(@NotNull w7 r2) {
        Intrinsics.checkNotNullParameter(r2, "mediaChangeReceiver");
        this.a = r2;
        this.b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.w7
    public void a() {
        if (this.b.getAndSet(false) == false) goto L6;
        this.a.a();
        return;
    }

    @Override // com.inmobi.media.w7
    public void b() {
        if (this.b.getAndSet(true) == true) goto L6;
        this.a.b();
        return;
    }
}
