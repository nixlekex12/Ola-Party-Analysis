package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements d0.a {

    @NotNull
    public AdConfig a;

    @NotNull
    public final AtomicBoolean b;

    @NotNull
    public final AtomicBoolean c;

    @NotNull
    public final HashMap<String, WeakReference<e0>> d;

    public b0(@NotNull AdConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "adConfig");
        this.a = r2;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        h0.a("AdQualityBeaconExecutor", "adding listener to dao");
        vc.a(new tf(this));
    }

    public static final void a(b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d0 r0 = c0.a.b();
        r0.getClass();
        Intrinsics.checkNotNullParameter(r2, "queueUpdateListener");
        r0.b = r2;
    }

    @Override // com.inmobi.media.d0.a
    public void a() {
        h0.a("AdQualityBeaconExecutor", "item update callback received");
        if (this.c.get() == false) goto L6;
        h0.a("AdQualityBeaconExecutor", "resume executor");
        this.c.set(false);
        z r0 = new z(this);
        Intrinsics.checkNotNullParameter(r0, "execute");
        c0.a.b(new b(r0));
        return;
    }

    @Override // com.inmobi.media.d0.a
    public void b() {
    }

    public final void c() {
        if (this.b.get() == false) goto L7;
        h0.a("AdQualityBeaconExecutor", "executor already started. ignore.");
        return;
    L7:
        if (this.a.getAdQuality().getEnabled() == true) goto L10;
        h0.a("AdQualityBeaconExecutor", "kill switch encountered. skip");
        return;
    L10:
        h0.a("AdQualityBeaconExecutor", "beacon executor starting");
        z r0 = new z(this);
        Intrinsics.checkNotNullParameter(r0, "execute");
        c0.a.b(new b(r0));
    }
}
