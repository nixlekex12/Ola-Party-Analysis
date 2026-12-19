package com.yy.mediaservice;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p0 extends q0 {

    @NotNull
    private final com.yy.mediaservice.rtc.api.b g;

    @NotNull
    private final y h;

    public p0(@NotNull com.yy.mediaservice.rtc.api.b r3, @NotNull com.yy.mediaservice.rtccomponent.c r4, @NotNull y r5) {
        Intrinsics.checkNotNullParameter(r3, "audioPublishApi");
        Intrinsics.checkNotNullParameter(r4, "rtcAudioComponent");
        Intrinsics.checkNotNullParameter(r5, "musicCallback");
        super(r4, null, 2, null);
        this.g = r3;
        this.h = r5;
    }

    @Override // com.yy.mediaservice.q0, com.yy.mediaservice.rtc.api.d
    public void c() {
        super.c();
        this.g.U(2);
    }

    @Override // com.yy.mediaservice.q0, com.yy.mediaservice.rtc.api.d
    public void pause() {
        super.pause();
        this.g.d0(2);
    }

    @Override // com.yy.mediaservice.q0, com.yy.mediaservice.rtc.api.d
    public void resume() {
        super.resume();
        this.g.U(2);
    }

    @Override // com.yy.mediaservice.q0, com.yy.mediaservice.rtc.api.d
    public void stop() {
        boolean r0 = this.h.a();
        super.stop();
        if (r0 == false) goto L6;
        this.g.d0(2);
        return;
    }
}
