package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class MediaSource {
    public long nativeSource;
    public final RefCountDelegate refCountDelegate;

    public static final enum State extends Enum<State> {
        public static final /* synthetic */ State[] $VALUES = null;
        public static final State ENDED = null;
        public static final State INITIALIZING = null;
        public static final State LIVE = null;
        public static final State MUTED = null;

        static {
            State r0 = new State("INITIALIZING", 0);
            INITIALIZING = r0;
            State r1 = new State("LIVE", 1);
            LIVE = r1;
            State r3 = new State("ENDED", 2);
            ENDED = r3;
            State r5 = new State("MUTED", 3);
            MUTED = r5;
            $VALUES = new State[]{r0, r1, r3, r5};
        }

        public State(String r1, int r2) {
            super(r1, r2);
        }

        @CalledByNative("State")
        public static State fromNativeIndex(int r1) {
            return values()[r1];
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public MediaSource(final long r3) {
        this.refCountDelegate = new RefCountDelegate(new AnonymousClass1(this, r3));
        this.nativeSource = r3;
    }

    private void checkMediaSourceExists() {
        if (this.nativeSource == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("MediaSource has been disposed.");
    }

    public static native State nativeGetState(long r0);

    public void dispose() {
        checkMediaSourceExists();
        this.refCountDelegate.release();
        this.nativeSource = 0;
    }

    public long getNativeMediaSource() {
        checkMediaSourceExists();
        return this.nativeSource;
    }

    public void runWithReference(Runnable r2) {
        if (this.refCountDelegate.safeRetain() == true) goto L10;
        return;
    L10:
        r2.run();     // Catch: Throwable -> L6
        this.refCountDelegate.release();
        return;
    L6:
        th = move-exception;
        this.refCountDelegate.release();
        throw th;
    }

    public State state() {
        checkMediaSourceExists();
        return nativeGetState(this.nativeSource);
    }
}
