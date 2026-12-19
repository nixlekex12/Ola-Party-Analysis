package com.yy.mediaservice;

import android.content.Context;
import android.media.AudioManager;
import com.yy.audioengine.AudioUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l0 {

    @NotNull
    public static final l0 a = null;

    static {
        a = new l0();
    }

    private l0() {
    }

    public static /* synthetic */ void a(Context r0) {
        d(r0);
    }

    public static /* synthetic */ void b(Context r0) {
        f(r0);
    }

    @JvmStatic
    public static final void c(@NotNull final Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        com.yy.base.taskexecutor.u.q(new j0(r1));
    }

    private static final void d(Context r4) {
        Intrinsics.checkNotNullParameter(r4, "$context");
        com.yy.base.logger.m.l("MediaUtils", "closeSpeaker", new Object[0]);
        Object r5 = r4.getSystemService("audio");     // Catch: Exception -> L9
        Intrinsics.f(r5, "null cannot be cast to non-null type android.media.AudioManager");     // Catch: Exception -> L9
        AudioManager r6 = (AudioManager) r5;     // Catch: Exception -> L9
        if (r6.isSpeakerphoneOn() == false) goto L14;
        r6.setSpeakerphoneOn(false);     // Catch: Exception -> L9
        int r1 = r6.getStreamVolume(0);     // Catch: Exception -> L9
        if (r1 == (-1)) goto L15;
        r6.setStreamVolume(0, r1, 0);     // Catch: Exception -> L9
        return;
    L15:
        return;
    L14:
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("MediaUtils", "closeSpeaker exception", new Object[0]);
    }

    @JvmStatic
    public static final void e(@NotNull final Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        com.yy.base.taskexecutor.u.q(new k0(r1));
    }

    private static final void f(Context r4) {
        Intrinsics.checkNotNullParameter(r4, "$context");
        com.yy.base.logger.m.l("MediaUtils", "openSpeaker", new Object[0]);
        Object r5 = r4.getSystemService("audio");     // Catch: Exception -> L7
        Intrinsics.f(r5, "null cannot be cast to non-null type android.media.AudioManager");     // Catch: Exception -> L7
        AudioManager r6 = (AudioManager) r5;     // Catch: Exception -> L7
        if (r6.isSpeakerphoneOn() == true) goto L12;
        r6.setSpeakerphoneOn(true);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("MediaUtils", "openSpeaker exception", new Object[0]);
    }

    @JvmStatic
    @Nullable
    public static final byte[] g(@Nullable byte[] r0, int r1, int r2) {
        return AudioUtils.transPCM2AAC(r0, r1, r2);
    }
}
