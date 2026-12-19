package com.yy.mediaframework.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.Constant;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class VideoEntities {

    public static class BitRateItem {
        public int bitrateInKbps;
        public String showText;

        public BitRateItem(int r3) {
            this.bitrateInKbps = r3;
            this.showText = "" + r3 + "Kbps";
        }

        public String toString() {
            return this.showText;
        }
    }

    public static class CameraItem {
        public int cameraFacing;
        public String showText;

        public CameraItem(int r2) {
            this.cameraFacing = r2;
            if (r2 != 1) goto L5;
            String r3 = "前置";
        L6:
            this.showText = r3;
            return;
        L5:
            r3 = "后置";
            goto L6
        }

        public String toString() {
            return this.showText;
        }
    }

    public static class CameraPreviewConfig {
        private int mCameraFacing;
        private int mOrientation;
        private int mPreviewHeight;
        private int mPreviewWidth;
        private CameraInterface.CameraResolutionMode mResMode;

        public CameraPreviewConfig() {
            this.mResMode = CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
        }

        public CameraPreviewConfig(int r2, int r3, int r4, int r5) {
            this.mResMode = CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
            this.mPreviewWidth = r2;
            this.mPreviewHeight = r3;
            this.mCameraFacing = r4;
            this.mOrientation = r5;
        }

        public void assign(CameraPreviewConfig r2) {
            this.mPreviewWidth = r2.mPreviewWidth;
            this.mPreviewHeight = r2.mPreviewHeight;
            this.mCameraFacing = r2.mCameraFacing;
            this.mOrientation = r2.mOrientation;
            this.mResMode = r2.mResMode;
        }

        public int getCameraFacing() {
            return this.mCameraFacing;
        }

        public int getHeight() {
            return this.mPreviewHeight;
        }

        public int getOrientation() {
            return this.mOrientation;
        }

        public CameraInterface.CameraResolutionMode getResMode() {
            return this.mResMode;
        }

        public int getWidth() {
            return this.mPreviewWidth;
        }

        public void setCameraFacing(int r1) {
            this.mCameraFacing = r1;
        }

        public void setOrientation(int r1) {
            this.mOrientation = r1;
        }

        public void setPreviewSize(int r1, int r2) {
            this.mPreviewWidth = r1;
            this.mPreviewHeight = r2;
        }

        public void setResMode(CameraInterface.CameraResolutionMode r1) {
            this.mResMode = r1;
        }

        public String toString() {
            return String.format(Locale.getDefault(), "CameraPreviewConfig: Size(%d x %d), facing：%d, Orientation: %d", new Object[]{Integer.valueOf(this.mPreviewWidth), Integer.valueOf(this.mPreviewHeight), Integer.valueOf(this.mCameraFacing), Integer.valueOf(this.mOrientation)});
        }
    }

    public static class CodecItem {
        public CodecId codecId;
        public String showText;

        public static final enum CodecId extends Enum<CodecId> {
            private static final /* synthetic */ CodecId[] $VALUES = null;
            public static final CodecId HARD_ENCODER_H264 = null;
            public static final CodecId HARD_ENCODER_H265 = null;
            public static final CodecId SOFT_ENCODER_X264 = null;

            static {
                CodecId r0 = new CodecId("SOFT_ENCODER_X264", 0);
                SOFT_ENCODER_X264 = r0;
                CodecId r1 = new CodecId("HARD_ENCODER_H264", 1);
                HARD_ENCODER_H264 = r1;
                CodecId r3 = new CodecId("HARD_ENCODER_H265", 2);
                HARD_ENCODER_H265 = r3;
                $VALUES = new CodecId[]{r0, r1, r3};
            }

            private CodecId(String r1, int r2) {
                super(r1, r2);
            }

            public static CodecId valueOf(String r1) {
                return (CodecId) Enum.valueOf(CodecId.class, r1);
            }

            public static CodecId[] values() {
                return (CodecId[]) $VALUES.clone();
            }
        }

        public CodecItem(CodecId r3) {
            this.codecId = r3;
            this.showText = "" + r3;
        }

        public String toString() {
            return this.showText;
        }
    }

    public static class FrameRateItem {
        public int frameRate;
        public String showText;

        public FrameRateItem(int r3) {
            this.frameRate = r3;
            this.showText = "" + r3 + "fps";
        }

        public String toString() {
            return this.showText;
        }
    }

    public static class RectSize {
        public int mHeight;
        public int mWidth;

        public RectSize(int r1, int r2) {
            this.mWidth = r1;
            this.mHeight = r2;
        }
    }

    public static class ResolutionItem {
        public int height;
        public String showText;
        public int width;

        public ResolutionItem(int r3, int r4) {
            this.width = r3;
            this.height = r4;
            this.showText = "" + r3 + "x" + r4;
        }

        public String toString() {
            return this.showText;
        }
    }

    public static class ScreenRecordConfig {
        private int mScreenHeight;
        private int mScreenWidth;

        public ScreenRecordConfig() {
        }

        public int getHeight() {
            return this.mScreenHeight;
        }

        public int getWidth() {
            return this.mScreenWidth;
        }

        public void setScreenSize(int r1, int r2) {
            this.mScreenWidth = r1;
            this.mScreenHeight = r2;
        }
    }

    public static class VideoData {
        public byte[] data;
        public long pts;

        public VideoData() {
        }
    }

    public static class VideoInfo {
        public double bitRateInKbps;
        public double frameRate;
        public int height;
        public boolean videoStabilization;
        public int width;

        public VideoInfo() {
        }
    }

    public static class VideoParameters implements Parcelable {
        public static final Parcelable.Creator<VideoParameters> CREATOR = null;
        public int bitRateInKbps;
        public int cameraFacing;
        public CodecItem.CodecId codecId;
        public int frameRate;
        public int height;
        public boolean saveVideoToFile;
        public String videoFileName;
        public boolean videoStabilization;
        public int width;

        static {
            CREATOR = new AnonymousClass1();
        }

        public VideoParameters() {
            this.width = 720;
            this.height = 1280;
            this.frameRate = 24;
            this.bitRateInKbps = 1200;
            this.codecId = CodecItem.CodecId.HARD_ENCODER_H264;
            this.videoStabilization = true;
            this.cameraFacing = 1;
            this.videoFileName = "/storage/sdcard0/SimpleCapture.Video.HARD_ENCODER_H264";
        }

        public VideoParameters(Parcel r2) {
            this.width = 720;
            this.height = 1280;
            this.frameRate = 24;
            this.bitRateInKbps = 1200;
            this.codecId = CodecItem.CodecId.HARD_ENCODER_H264;
            this.videoStabilization = true;
            this.cameraFacing = 1;
            this.videoFileName = "/storage/sdcard0/SimpleCapture.Video.HARD_ENCODER_H264";
            this.width = r2.readInt();
            this.height = r2.readInt();
            this.frameRate = r2.readInt();
            this.bitRateInKbps = r2.readInt();
            this.cameraFacing = r2.readInt();
            this.videoFileName = r2.readString();
            this.videoStabilization = ((Boolean) r2.readValue(getClass().getClassLoader())).booleanValue();
            this.saveVideoToFile = ((Boolean) r2.readValue(getClass().getClassLoader())).booleanValue();
            this.codecId = (CodecItem.CodecId) r2.readValue(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.width);
            r1.writeInt(this.height);
            r1.writeInt(this.frameRate);
            r1.writeInt(this.bitRateInKbps);
            r1.writeInt(this.cameraFacing);
            r1.writeString(this.videoFileName);
            r1.writeValue(Boolean.valueOf(this.videoStabilization));
            r1.writeValue(Boolean.valueOf(this.saveVideoToFile));
            r1.writeValue(this.codecId);
        }
    }

    public static class VideoSizes {
        public int mVideoHeight;
        public int mVideoParentHeight;
        public int mVideoParentWidth;
        public int mVideoSurfaceHeight;
        public int mVideoSurfaceWidth;
        public int mVideoWidth;
        public int mViewHeight;
        public int mViewWidth;
        public int mViewX;
        public int mViewY;

        public VideoSizes() {
            this.mVideoWidth = 64;
            this.mVideoHeight = 64;
            this.mVideoSurfaceWidth = 64;
            this.mVideoSurfaceHeight = 64;
            this.mVideoParentWidth = 64;
            this.mVideoParentHeight = 64;
        }

        public String toString() {
            return String.format(Locale.getDefault(), "mViewX = %d, mViewY = %d, \nmViewWidth = %d, mViewHeight = %d, \nmVideoWidth = %d, mVideoHeight = %d, \nmVideoSurfaceWidth = %d, mVideoSurfaceHeight = %d", new Object[]{Integer.valueOf(this.mViewX), Integer.valueOf(this.mViewY), Integer.valueOf(this.mViewWidth), Integer.valueOf(this.mViewHeight), Integer.valueOf(this.mVideoWidth), Integer.valueOf(this.mVideoHeight), Integer.valueOf(this.mVideoSurfaceWidth), Integer.valueOf(this.mVideoSurfaceHeight)});
        }
    }

    public static class WaterMark {
        public int height;
        public int offsetx;
        public int offsety;
        public Constant.WaterMarkOrigin origin;
        public byte[] rgba32data;
        public int width;

        public WaterMark() {
        }
    }

    public VideoEntities() {
    }
}
