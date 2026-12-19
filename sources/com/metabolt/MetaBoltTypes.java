package com.metabolt;

import com.metabolt.impl.MTBFaceShapeVideoData;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MetaBoltTypes {

    public static final class MTBAvatarViewType {
        public MTBAvatarViewType() {
        }
    }

    public static final class MTBErrorCode {
        public MTBErrorCode() {
        }
    }

    public static class MTBFaceShapeData {
        public MTBFaceShapeData() {
        }

        public static MTBFaceShapeData createFaceShapeVideoData(MTBVideoFrame r1, boolean r2, int r3) {
            return new MTBFaceShapeVideoData(r1, r2, r3);
        }
    }

    public static final class MTBLogLevel {
        public MTBLogLevel() {
        }
    }

    public static class MTBPixelFormat {
        public MTBPixelFormat() {
        }
    }

    public static class MTBQualityLevel {
        public MTBQualityLevel() {
        }
    }

    public static final class MTBServiceState {
        public MTBServiceState() {
        }
    }

    public static class MTBVideoFrame {
        public int height;
        public int pixelFormat;
        private final List<byte[]> videoDataList;
        private final List<Integer> videoDataStrideList;
        public int width;

        public MTBVideoFrame() {
            this.videoDataList = new LinkedList();
            this.videoDataStrideList = new LinkedList();
        }

        private void onInitFromNV21Data(byte[] r1, int r2, int r3, int r4, int r5, int r6) {
            reset();
            this.width = r4;
            this.height = r5;
            this.pixelFormat = r6;
            this.videoDataList.add(r1);
            this.videoDataStrideList.add(Integer.valueOf(r2));
            this.videoDataStrideList.add(Integer.valueOf(r3));
        }

        private void onInitFromNV21PlanesData(byte[] r1, int r2, byte[] r3, int r4, int r5, int r6, int r7) {
            reset();
            this.width = r5;
            this.height = r6;
            this.pixelFormat = r7;
            this.videoDataList.add(r1);
            this.videoDataList.add(r3);
            this.videoDataStrideList.add(Integer.valueOf(r2));
            this.videoDataStrideList.add(Integer.valueOf(r4));
        }

        private void reset() {
            this.width = 0;
            this.height = 0;
            this.pixelFormat = 0;
            this.videoDataList.clear();
            this.videoDataStrideList.clear();
        }

        public List<byte[]> getVideoDataList() {
            return this.videoDataList;
        }

        public List<Integer> getVideoDataStrideList() {
            return this.videoDataStrideList;
        }

        public void initFromNV12Data(byte[] r8, int r9, int r10) {
            onInitFromNV21Data(r8, r9, r9, r9, r10, 6);
        }

        public void initFromNV12Data(byte[] r8, int r9, int r10, int r11) {
            onInitFromNV21Data(r8, r9, r9, r10, r11, 6);
        }

        public void initFromNV12PlanesData(byte[] r9, int r10, byte[] r11, int r12, int r13, int r14) {
            onInitFromNV21PlanesData(r9, r10, r11, r12, r13, r14, 6);
        }

        public void initFromNV21Data(byte[] r8, int r9, int r10) {
            onInitFromNV21Data(r8, r9, r9, r9, r10, 7);
        }

        public void initFromNV21Data(byte[] r8, int r9, int r10, int r11) {
            onInitFromNV21Data(r8, r9, r9, r10, r11, 7);
        }

        public void initFromNV21PlanesData(byte[] r9, int r10, byte[] r11, int r12, int r13, int r14) {
            onInitFromNV21PlanesData(r9, r10, r11, r12, r13, r14, 7);
        }
    }

    public MetaBoltTypes() {
    }
}
