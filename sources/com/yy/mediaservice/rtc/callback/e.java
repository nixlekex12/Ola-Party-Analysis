package com.yy.mediaservice.rtc.callback;

import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class e implements b {
    public e() {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
        b.a.a(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapturePcmData(@Nullable byte[] r1, int r2, int r3, int r4) {
        b.a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureStatusChange(@NotNull MediaConstant$AudioStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "curStatus");
        b.a.c(this, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureTimestamp(int r1) {
        b.a.d(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayData(@Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7) {
        b.a.e(this, r1, r2, r4, r6, r7);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlaySpectrumData(@Nullable byte[] r1) {
        b.a.f(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayTimestamp(@NotNull Map<Long, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "audioVolumeMap");
        b.a.g(this, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvMediaExtraInfo(@Nullable String r1, @Nullable MediaEntity r2) {
        b.a.h(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvUserAppMsgData(@Nullable byte[] r1, @Nullable String r2) {
        b.a.i(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onSpeakingChanged(@NotNull Map<Long, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "speakList");
        b.a.j(this, r2);
    }
}
