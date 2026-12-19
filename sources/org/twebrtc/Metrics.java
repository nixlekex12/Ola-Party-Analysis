package org.twebrtc;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class Metrics {
    public final Map<String, HistogramInfo> map;

    public static class HistogramInfo {
        public final int bucketCount;
        public final int max;
        public final int min;
        public final Map<Integer, Integer> samples;

        @CalledByNative("HistogramInfo")
        public HistogramInfo(int r2, int r3, int r4) {
            this.samples = new HashMap();
            this.min = r2;
            this.max = r3;
            this.bucketCount = r4;
        }

        @CalledByNative("HistogramInfo")
        public void addSample(int r2, int r3) {
            this.samples.put(Integer.valueOf(r2), Integer.valueOf(r3));
        }
    }

    @CalledByNative
    public Metrics() {
        this.map = new HashMap();
    }

    @CalledByNative
    private void add(String r2, HistogramInfo r3) {
        this.map.put(r2, r3);
    }

    public static void enable() {
        nativeEnable();
    }

    public static Metrics getAndReset() {
        return nativeGetAndReset();
    }

    public static native void nativeEnable();

    public static native Metrics nativeGetAndReset();
}
