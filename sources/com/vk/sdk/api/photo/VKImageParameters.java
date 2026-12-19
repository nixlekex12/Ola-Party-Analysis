package com.vk.sdk.api.photo;

import android.os.Parcel;
import android.os.Parcelable;
import com.vk.sdk.d;

/* JADX INFO: loaded from: classes4.dex */
public class VKImageParameters extends d implements Parcelable {
    public static final Parcelable.Creator<VKImageParameters> CREATOR = null;
    public VKImageType mImageType;
    public float mJpegQuality;

    static final enum VKImageType extends Enum<VKImageType> {
        private static final /* synthetic */ VKImageType[] $VALUES = null;
        public static final VKImageType Jpg = null;
        public static final VKImageType Png = null;

        static {
            VKImageType r0 = new VKImageType("Jpg", 0);
            Jpg = r0;
            VKImageType r1 = new VKImageType("Png", 1);
            Png = r1;
            $VALUES = new VKImageType[]{r0, r1};
        }

        private VKImageType(String r1, int r2) {
            super(r1, r2);
        }

        public static VKImageType valueOf(String r1) {
            return (VKImageType) Enum.valueOf(VKImageType.class, r1);
        }

        public static VKImageType[] values() {
            return (VKImageType[]) $VALUES.clone();
        }
    }

    static class a implements Parcelable.Creator<VKImageParameters> {
        a() {
        }

        public VKImageParameters a(Parcel r3) {
            return new VKImageParameters(r3, null);
        }

        public VKImageParameters[] b(int r1) {
            return new VKImageParameters[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKImageParameters createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKImageParameters[] newArray(int r1) {
            return b(r1);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[VKImageType.values().length];
            a = r0;
            r0[VKImageType.Jpg.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[VKImageType.Png.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
        CREATOR = new a();
    }

    public VKImageParameters() {
        this.mImageType = VKImageType.Png;
    }

    private VKImageParameters(Parcel r3) {
        this.mImageType = VKImageType.Png;
        int r0 = r3.readInt();
        if (r0 != (-1)) goto L5;
        VKImageType r1 = null;
    L6:
        this.mImageType = r1;
        this.mJpegQuality = r3.readFloat();
        return;
    L5:
        r1 = VKImageType.values()[r0];
        goto L6
    }

    /* synthetic */ VKImageParameters(Parcel r1, a r2) {
        this(r1);
    }

    public static VKImageParameters jpgImage(float r2) {
        VKImageParameters r0 = new VKImageParameters();
        r0.mImageType = VKImageType.Jpg;
        r0.mJpegQuality = r2;
        return r0;
    }

    public static VKImageParameters pngImage() {
        VKImageParameters r0 = new VKImageParameters();
        r0.mImageType = VKImageType.Png;
        return r0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String fileExtension() {
        int r0 = b.a[this.mImageType.ordinal()];
        if (r0 != 1) goto L5;
        return "jpg";
    L5:
        if (r0 == 2) goto L8;
        return "file";
    L8:
        return "png";
    }

    public String mimeType() {
        int r0 = b.a[this.mImageType.ordinal()];
        if (r0 != 1) goto L5;
        return "image/jpeg";
    L5:
        if (r0 == 2) goto L8;
        return "application/octet-stream";
    L8:
        return "image/png";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        VKImageType r3 = this.mImageType;
        if (r3 != null) goto L5;
        int r4 = -1;
    L6:
        r1.writeInt(r4);
        r1.writeFloat(this.mJpegQuality);
        return;
    L5:
        r4 = r3.ordinal();
        goto L6
    }
}
