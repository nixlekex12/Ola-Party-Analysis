package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class TurnCustomizer {
    public long nativeTurnCustomizer;

    public TurnCustomizer(long r1) {
        this.nativeTurnCustomizer = r1;
    }

    private void checkTurnCustomizerExists() {
        if (this.nativeTurnCustomizer == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("TurnCustomizer has been disposed.");
    }

    public static native void nativeFreeTurnCustomizer(long r0);

    public void dispose() {
        checkTurnCustomizerExists();
        nativeFreeTurnCustomizer(this.nativeTurnCustomizer);
        this.nativeTurnCustomizer = 0;
    }

    @CalledByNative
    public long getNativeTurnCustomizer() {
        checkTurnCustomizerExists();
        return this.nativeTurnCustomizer;
    }
}
