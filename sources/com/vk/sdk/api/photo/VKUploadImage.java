package com.vk.sdk.api.photo;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.vk.sdk.d;
import com.vk.sdk.e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class VKUploadImage extends d implements Parcelable {
    public static final Parcelable.Creator<VKUploadImage> CREATOR = null;
    public final Bitmap mImageData;
    public final VKImageParameters mParameters;

    static class a implements Parcelable.Creator<VKUploadImage> {
        a() {
        }

        public VKUploadImage a(Parcel r3) {
            return new VKUploadImage(r3, null);
        }

        public VKUploadImage[] b(int r1) {
            return new VKUploadImage[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKUploadImage createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKUploadImage[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKUploadImage(Bitmap r1, VKImageParameters r2) {
        this.mImageData = r1;
        this.mParameters = r2;
    }

    private VKUploadImage(Parcel r2) {
        this.mImageData = (Bitmap) r2.readParcelable(Bitmap.class.getClassLoader());
        this.mParameters = (VKImageParameters) r2.readParcelable(VKImageParameters.class.getClassLoader());
    }

    /* synthetic */ VKUploadImage(Parcel r1, a r2) {
        this(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public File getTmpFile() {
        Context r0 = e.a();
        File r1 = null;
        if (r0 == null) goto L9;
        File r2 = r0.getExternalCacheDir();
        if (r2 != null) goto L7;
    L8:
        r2 = r0.getCacheDir();
    L17:
        r1 = File.createTempFile("tmpImg", String.format(".%s", new Object[]{this.mParameters.fileExtension()}), r2);     // Catch: IOException -> L16
        FileOutputStream r3 = new FileOutputStream(r1);     // Catch: IOException -> L16
        VKImageParameters r4 = this.mParameters;     // Catch: IOException -> L16
        if (r4.mImageType != VKImageParameters.VKImageType.Png) goto L13;
        this.mImageData.compress(Bitmap.CompressFormat.PNG, 100, r3);     // Catch: IOException -> L16
    L14:
        r3.close();     // Catch: IOException -> L16
        goto L15
    L13:
        this.mImageData.compress(Bitmap.CompressFormat.JPEG, (int) (r4.mJpegQuality * 100.0f), r3);     // Catch: IOException -> L16
    L15:
        return r1;
    L7:
        if (r2.canWrite() == true) goto L17;
    L9:
        r2 = null;
        goto L17
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(this.mImageData, 0);
        r2.writeParcelable(this.mParameters, 0);
    }
}
