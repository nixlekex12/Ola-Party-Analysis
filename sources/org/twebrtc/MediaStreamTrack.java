package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class MediaStreamTrack {
    public long nativeTrack;

    public static final enum MediaType extends Enum<MediaType> {
        public static final /* synthetic */ MediaType[] $VALUES = null;
        public static final MediaType MEDIA_TYPE_AUDIO = null;
        public static final MediaType MEDIA_TYPE_VIDEO = null;
        public final int nativeIndex;

        static {
            MediaType r0 = new MediaType("MEDIA_TYPE_AUDIO", 0, 0);
            MEDIA_TYPE_AUDIO = r0;
            MediaType r1 = new MediaType("MEDIA_TYPE_VIDEO", 1, 1);
            MEDIA_TYPE_VIDEO = r1;
            $VALUES = new MediaType[]{r0, r1};
        }

        public MediaType(String r1, int r2, int r3) {
            super(r1, r2);
            this.nativeIndex = r3;
        }

        @CalledByNative("MediaType")
        public static MediaType fromNativeIndex(int r5) {
            MediaType[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            MediaType r3 = r0[r2];
            if (r3.getNative() == r5) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            throw new IllegalArgumentException("Unknown native media type: " + r5);
        }

        public static MediaType valueOf(String r1) {
            return (MediaType) Enum.valueOf(MediaType.class, r1);
        }

        public static MediaType[] values() {
            return (MediaType[]) $VALUES.clone();
        }

        @CalledByNative("MediaType")
        public int getNative() {
            return this.nativeIndex;
        }
    }

    public static final enum State extends Enum<State> {
        public static final /* synthetic */ State[] $VALUES = null;
        public static final State ENDED = null;
        public static final State LIVE = null;

        static {
            State r0 = new State("LIVE", 0);
            LIVE = r0;
            State r1 = new State("ENDED", 1);
            ENDED = r1;
            $VALUES = new State[]{r0, r1};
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

    public MediaStreamTrack(long r4) {
        if (r4 == 0) goto L7;
        this.nativeTrack = r4;
        return;
    L7:
        throw new IllegalArgumentException("nativeTrack may not be null");
    }

    private void checkMediaStreamTrackExists() {
        if (this.nativeTrack == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("MediaStreamTrack has been disposed.");
    }

    @Nullable
    public static MediaStreamTrack createMediaStreamTrack(long r4) {
        if (r4 != 0) goto L5;
        return null;
    L5:
        String r1 = nativeGetKind(r4);
        if (r1.equals("audio") == false) goto L10;
        return new AudioTrack(r4);
    L10:
        if (r1.equals("video") == true) goto L12;
        return null;
    L12:
        return new VideoTrack(r4);
    }

    public static native boolean nativeGetEnabled(long r0);

    public static native String nativeGetId(long r0);

    public static native String nativeGetKind(long r0);

    public static native State nativeGetState(long r0);

    public static native boolean nativeSetEnabled(long r0, boolean r2);

    public void dispose() {
        checkMediaStreamTrackExists();
        JniCommon.nativeReleaseRef(this.nativeTrack);
        this.nativeTrack = 0;
    }

    public boolean enabled() {
        checkMediaStreamTrackExists();
        return nativeGetEnabled(this.nativeTrack);
    }

    public long getNativeMediaStreamTrack() {
        checkMediaStreamTrackExists();
        return this.nativeTrack;
    }

    public String id() {
        checkMediaStreamTrackExists();
        return nativeGetId(this.nativeTrack);
    }

    public String kind() {
        checkMediaStreamTrackExists();
        return nativeGetKind(this.nativeTrack);
    }

    public boolean setEnabled(boolean r3) {
        checkMediaStreamTrackExists();
        return nativeSetEnabled(this.nativeTrack, r3);
    }

    public State state() {
        checkMediaStreamTrackExists();
        return nativeGetState(this.nativeTrack);
    }
}
