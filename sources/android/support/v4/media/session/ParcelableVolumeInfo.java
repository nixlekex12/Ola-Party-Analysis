package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = null;
    public int audioStream;
    public int controlType;
    public int currentVolume;
    public int maxVolume;
    public int volumeType;

    static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        public ParcelableVolumeInfo a(Parcel r2) {
            return new ParcelableVolumeInfo(r2);
        }

        public ParcelableVolumeInfo[] b(int r1) {
            return new ParcelableVolumeInfo[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ParcelableVolumeInfo createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ParcelableVolumeInfo[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ParcelableVolumeInfo(int r1, int r2, int r3, int r4, int r5) {
        this.volumeType = r1;
        this.audioStream = r2;
        this.controlType = r3;
        this.maxVolume = r4;
        this.currentVolume = r5;
    }

    public ParcelableVolumeInfo(Parcel r2) {
        this.volumeType = r2.readInt();
        this.controlType = r2.readInt();
        this.maxVolume = r2.readInt();
        this.currentVolume = r2.readInt();
        this.audioStream = r2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.volumeType);
        r1.writeInt(this.controlType);
        r1.writeInt(this.maxVolume);
        r1.writeInt(this.currentVolume);
        r1.writeInt(this.audioStream);
    }
}
