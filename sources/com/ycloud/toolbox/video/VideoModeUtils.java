package com.ycloud.toolbox.video;

/* JADX INFO: loaded from: classes5.dex */
public class VideoModeUtils {

    public static final enum VideoMode extends Enum<VideoMode> {
        private static final /* synthetic */ VideoMode[] $VALUES = null;
        public static final VideoMode AspectFill = null;
        public static final VideoMode AspectFit = null;
        public static final VideoMode ScacleToFill = null;

        static {
            VideoMode r0 = new VideoMode("AspectFill", 0);
            AspectFill = r0;
            VideoMode r1 = new VideoMode("AspectFit", 1);
            AspectFit = r1;
            VideoMode r3 = new VideoMode("ScacleToFill", 2);
            ScacleToFill = r3;
            $VALUES = new VideoMode[]{r0, r1, r3};
        }

        private VideoMode(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoMode valueOf(String r1) {
            return (VideoMode) Enum.valueOf(VideoMode.class, r1);
        }

        public static VideoMode[] values() {
            return (VideoMode[]) $VALUES.clone();
        }
    }

    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;

        public a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
    }

    public static a a(int r4, int r5, int r6, int r7, VideoMode r8) {
        a r0 = new a(r4, r5);
        VideoMode r1 = VideoMode.AspectFit;
        if (r1 != r8) goto L5;
    L10:
        float r9 = r4;
        float r2 = r6 / r9;
        float r10 = r5;
        float r3 = r7 / r10;
        if (r1 != r8) goto L13;
        float r11 = Math.min(r2, r3);
    L14:
        int r12 = (int) (r9 * r11);
        int r13 = (int) (r10 * r11);
        r0.c = (r6 - r12) / 2;
        r0.d = (r7 - r13) / 2;
        r0.a = r12;
        r0.b = r13;
    L15:
        return r0;
    L13:
        r11 = Math.max(r2, r3);
        goto L14
    L5:
        if (VideoMode.AspectFill == r8) goto L10;
        if (VideoMode.ScacleToFill != r8) goto L15;
        r0.c = 0;
        r0.d = 0;
        r0.a = r6;
        r0.b = r7;
        goto L15
    }
}
