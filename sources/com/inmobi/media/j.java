package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    @Nullable
    public AdEvents a;

    @Nullable
    public MediaEvents b;

    public j(@NotNull AdSession r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "adSession");
        if (Intrinsics.c(r3, "native_video_ad") == false) goto L5;
        b(r2);
    L5:
        a(r2);
    }

    public final void a(AdSession r1) {
        this.a = AdEvents.createAdEvents(r1);
    }

    public final void b(AdSession r1) {
        this.b = MediaEvents.createMediaEvents(r1);
    }
}
