package com.yy.videoplayer.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes10.dex */
public class VideoEntities$VideoParameters implements Parcelable {
    public static final Parcelable.Creator<VideoEntities$VideoParameters> CREATOR = null;
    public int bitRateInKbps;
    public int cameraFacing;
    public VideoEntities$CodecItem$CodecId codecId;
    public int frameRate;
    public int height;
    public boolean saveVideoToFile;
    public String videoFileName;
    public boolean videoStabilization;
    public int width;

    static class a implements Parcelable.Creator<VideoEntities$VideoParameters> {
        a() {
        }

        public VideoEntities$VideoParameters a(Parcel r2) {
            return new VideoEntities$VideoParameters(r2);
        }

        public VideoEntities$VideoParameters[] b(int r1) {
            return new VideoEntities$VideoParameters[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VideoEntities$VideoParameters createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VideoEntities$VideoParameters[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VideoEntities$VideoParameters() {
        this.width = 720;
        this.height = 1280;
        this.frameRate = 24;
        this.bitRateInKbps = 1200;
        this.codecId = VideoEntities$CodecItem$CodecId.HARD_ENCODER_H264;
        this.videoStabilization = true;
        this.cameraFacing = 1;
        this.videoFileName = "/storage/sdcard0/SimpleCapture.Video.HARD_ENCODER_H264";
    }

    public VideoEntities$VideoParameters(Parcel r2) {
        this.width = 720;
        this.height = 1280;
        this.frameRate = 24;
        this.bitRateInKbps = 1200;
        this.codecId = VideoEntities$CodecItem$CodecId.HARD_ENCODER_H264;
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
        this.codecId = (VideoEntities$CodecItem$CodecId) r2.readValue(getClass().getClassLoader());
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
