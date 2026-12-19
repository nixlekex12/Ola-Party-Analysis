package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public interface ThunderCustomVideoSource {
    boolean onDispose();

    boolean onInitialize(ThunderVideoFrameConsumer r1);

    boolean onStart();

    boolean onStop();
}
