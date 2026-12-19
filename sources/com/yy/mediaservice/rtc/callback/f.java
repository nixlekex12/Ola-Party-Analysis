package com.yy.mediaservice.rtc.callback;

import com.thunder.livesdk.ThunderRtcVideoTransParam;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class f implements d {
    public f() {
    }

    @Override // com.yy.mediaservice.rtc.callback.d
    public void J(@Nullable String r1, @Nullable String r2, @Nullable ArrayList<ThunderRtcVideoTransParam> r3) {
    }

    @Override // com.yy.mediaservice.rtc.callback.d
    public void P() {
    }

    @Override // com.yy.mediaservice.rtc.callback.d
    public void R0(@Nullable String r1, @NotNull com.yy.hiyo.voice.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "stats");
    }

    @Override // com.yy.mediaservice.rtc.callback.d
    public void onRemoteVideoPlay(@NotNull String r1, int r2, int r3, int r4) {
        d.a.a(this, r1, r2, r3, r4);
    }

    @Override // com.yy.mediaservice.rtc.callback.d
    public void onRemoteVideoStopped(@NotNull String r1, boolean r2) {
        d.a.b(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.d
    public void onVideoSizeChanged(@NotNull String r1, int r2, int r3, int r4) {
        d.a.c(this, r1, r2, r3, r4);
    }
}
