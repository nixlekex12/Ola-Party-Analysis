package com.yy.hiyo.videorecord;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
public class VideoConstant {
    public static final String a = null;
    public static int b;

    public static final enum PlayState extends Enum<PlayState> {
        private static final /* synthetic */ PlayState[] $VALUES = null;
        public static final PlayState ERROR = null;
        public static final PlayState IDLE = null;
        public static final PlayState LOADING = null;
        public static final PlayState PAUSING = null;
        public static final PlayState PLAYING = null;
        private int playState;

        static {
            PlayState r0 = new PlayState("ERROR", 0, -1);
            ERROR = r0;
            PlayState r1 = new PlayState("IDLE", 1, 0);
            IDLE = r1;
            PlayState r3 = new PlayState("LOADING", 2, 1);
            LOADING = r3;
            PlayState r5 = new PlayState("PLAYING", 3, 2);
            PLAYING = r5;
            PlayState r7 = new PlayState("PAUSING", 4, 3);
            PAUSING = r7;
            $VALUES = new PlayState[]{r0, r1, r3, r5, r7};
        }

        private PlayState(String r1, int r2, int r3) {
            super(r1, r2);
            this.playState = r3;
        }

        public static PlayState valueOf(String r1) {
            return (PlayState) Enum.valueOf(PlayState.class, r1);
        }

        public static PlayState[] values() {
            return (PlayState[]) $VALUES.clone();
        }

        public int getPlayState() {
            return this.playState;
        }
    }

    public @interface VideoScaleType {
    }

    public static final enum VideoType extends Enum<VideoType> {
        private static final /* synthetic */ VideoType[] $VALUES = null;
        public static final VideoType DETAIL = null;
        public static final VideoType LIST = null;
        private int type;

        static {
            VideoType r0 = new VideoType("LIST", 0, 1);
            LIST = r0;
            VideoType r1 = new VideoType("DETAIL", 1, 2);
            DETAIL = r1;
            $VALUES = new VideoType[]{r0, r1};
        }

        private VideoType(String r1, int r2, int r3) {
            super(r1, r2);
            this.type = r3;
        }

        public static VideoType valueOf(String r1) {
            return (VideoType) Enum.valueOf(VideoType.class, r1);
        }

        public static VideoType[] values() {
            return (VideoType[]) $VALUES.clone();
        }

        public int getType() {
            return this.type;
        }
    }

    public static final enum Volume extends Enum<Volume> {
        private static final /* synthetic */ Volume[] $VALUES = null;
        public static final Volume MUTE = null;
        public static final Volume VOICE = null;
        private boolean state;

        static {
            Volume r0 = new Volume("MUTE", 0, true);
            MUTE = r0;
            Volume r1 = new Volume("VOICE", 1, false);
            VOICE = r1;
            $VALUES = new Volume[]{r0, r1};
        }

        private Volume(String r1, int r2, boolean r3) {
            super(r1, r2);
            this.state = r3;
        }

        public static Volume valueOf(String r1) {
            return (Volume) Enum.valueOf(Volume.class, r1);
        }

        public static Volume[] values() {
            return (Volume[]) $VALUES.clone();
        }

        public boolean getState() {
            return this.state;
        }
    }

    static {
        a = "/video/" + com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyy-MM-dd");
        b = 50;
    }

    public static int a(View r4) {
        if (r4 != null) goto L5;
    L15:
        return -1;
    L5:
        if (r4.isShown() == false) goto L15;
        int r1 = r4.getContext().getResources().getDisplayMetrics().widthPixels;
        Rect r2 = new Rect();
        if (r4.getGlobalVisibleRect(r2) == true) goto L10;
        return -1;
    L10:
        if (r2.top <= 0) goto L15;
        if (r2.left >= r1) goto L15;
        return (int) ((((double) (r2.width() * r2.height())) / ((double) (r4.getWidth() * r4.getHeight()))) * 100.0d);
    }
}
