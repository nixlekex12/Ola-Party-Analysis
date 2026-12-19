package org.twebrtc;

import android.graphics.ImageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes12.dex */
public class CameraEnumerationAndroid {
    public static final ArrayList<Size> COMMON_RESOLUTIONS = null;

    public static class CaptureFormat {
        public final FramerateRange framerate;
        public final int height;
        public final int imageFormat;
        public final int width;

        public static class FramerateRange {
            public int max;
            public int min;

            public FramerateRange(int r1, int r2) {
                this.min = r1;
                this.max = r2;
            }

            public boolean equals(Object r4) {
                if ((r4 instanceof FramerateRange) == true) goto L5;
                return false;
            L5:
                FramerateRange r5 = (FramerateRange) r4;
                if (this.min == r5.min) goto L8;
                return false;
            L8:
                if (this.max != r5.max) goto L12;
                return true;
            L12:
                return false;
            }

            public int hashCode() {
                return ((this.min * 65537) + 1) + this.max;
            }

            public String toString() {
                StringBuilder r0 = com.android.tools.r8.a.a("[");
                r0.append(this.min / 1000.0f);
                r0.append(":");
                r0.append(this.max / 1000.0f);
                r0.append("]");
                return r0.toString();
            }
        }

        public CaptureFormat(int r2, int r3, int r4, int r5) {
            this.imageFormat = 17;
            this.width = r2;
            this.height = r3;
            this.framerate = new FramerateRange(r4, r5);
        }

        public CaptureFormat(int r2, int r3, FramerateRange r4) {
            this.imageFormat = 17;
            this.width = r2;
            this.height = r3;
            this.framerate = r4;
        }

        public static int frameSize(int r1, int r2, int r3) {
            if (r3 != 17) goto L7;
            int r4 = r1 * r2;
            return (ImageFormat.getBitsPerPixel(r3) * r4) / 8;
        L7:
            throw new UnsupportedOperationException("Don't know how to calculate the frame size of non-NV21 image formats.");
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof CaptureFormat) == true) goto L5;
            return false;
        L5:
            CaptureFormat r5 = (CaptureFormat) r4;
            if (this.width == r5.width) goto L8;
            return false;
        L8:
            if (this.height == r5.height) goto L10;
            return false;
        L10:
            if (this.framerate.equals(r5.framerate) == false) goto L15;
            return true;
        L15:
            return false;
        }

        public int frameSize() {
            return frameSize(this.width, this.height, 17);
        }

        public int hashCode() {
            int r0 = (((this.width * 65497) + this.height) * 251) + 1;
            return this.framerate.hashCode() + r0;
        }

        public String toString() {
            return this.width + "x" + this.height + "@" + this.framerate;
        }
    }

    public static abstract class ClosestComparator<T> implements Comparator<T> {
        public ClosestComparator() {
        }

        public /* synthetic */ ClosestComparator(AnonymousClass1 r1) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(T r1, T r2) {
            return diff(r1) - diff(r2);
        }

        public abstract int diff(T r1);
    }

    static {
        COMMON_RESOLUTIONS = new ArrayList(Arrays.asList(new Size[]{new Size(160, 120), new Size(240, 160), new Size(320, 240), new Size(400, 240), new Size(480, 320), new Size(640, 360), new Size(640, 480), new Size(768, 480), new Size(854, 480), new Size(800, 600), new Size(960, 540), new Size(960, 640), new Size(Segment.SHARE_MINIMUM, 576), new Size(Segment.SHARE_MINIMUM, 600), new Size(1280, 720), new Size(1280, Segment.SHARE_MINIMUM), new Size(1920, 1080), new Size(1920, 1440), new Size(2560, 1440), new Size(3840, 2160)}));
    }

    public CameraEnumerationAndroid() {
    }

    public static CaptureFormat.FramerateRange getClosestSupportedFramerateRange(List<CaptureFormat.FramerateRange> r1, final int r2) {
        return (CaptureFormat.FramerateRange) Collections.min(r1, new AnonymousClass1(r2));
    }

    public static Size getClosestSupportedSize(List<Size> r1, final int r2, final int r3) {
        return (Size) Collections.min(r1, new AnonymousClass2(r2, r3));
    }

    public static void reportCameraResolution(Histogram r1, Size r2) {
        r1.addSample(COMMON_RESOLUTIONS.indexOf(r2) + 1);
    }
}
