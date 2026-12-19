package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Locale;
import pl.droidsonroids.gif.annotations.Beta;

/* JADX INFO: loaded from: classes12.dex */
public class GifAnimationMetaData implements Serializable, Parcelable {
    public static final Parcelable.Creator<GifAnimationMetaData> CREATOR = null;
    private static final long serialVersionUID = 5692363926580237325L;
    private final int mDuration;
    private final int mHeight;
    private final int mImageCount;
    private final int mLoopCount;
    private final long mMetadataBytesCount;
    private final long mPixelsBytesCount;
    private final int mWidth;

    class a implements Parcelable.Creator<GifAnimationMetaData> {
        a() {
        }

        public GifAnimationMetaData a(Parcel r3) {
            return new GifAnimationMetaData(r3, null);
        }

        public GifAnimationMetaData[] b(int r1) {
            return new GifAnimationMetaData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GifAnimationMetaData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GifAnimationMetaData[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public GifAnimationMetaData(@Nullable ContentResolver r1, @NonNull Uri r2) throws IOException {
        this(GifInfoHandle.r(r1, r2));
    }

    public GifAnimationMetaData(@NonNull AssetFileDescriptor r2) throws IOException {
        this(new GifInfoHandle(r2));
    }

    public GifAnimationMetaData(@NonNull AssetManager r1, @NonNull String r2) throws IOException {
        this(r1.openFd(r2));
    }

    public GifAnimationMetaData(@NonNull Resources r1, @DrawableRes @RawRes int r2) throws Resources.NotFoundException, IOException {
        this(r1.openRawResourceFd(r2));
    }

    private GifAnimationMetaData(Parcel r3) {
        this.mLoopCount = r3.readInt();
        this.mDuration = r3.readInt();
        this.mHeight = r3.readInt();
        this.mWidth = r3.readInt();
        this.mImageCount = r3.readInt();
        this.mMetadataBytesCount = r3.readLong();
        this.mPixelsBytesCount = r3.readLong();
    }

    /* synthetic */ GifAnimationMetaData(Parcel r1, a r2) {
        this(r1);
    }

    public GifAnimationMetaData(@NonNull File r1) throws IOException {
        this(r1.getPath());
    }

    public GifAnimationMetaData(@NonNull FileDescriptor r2) throws IOException {
        this(new GifInfoHandle(r2));
    }

    public GifAnimationMetaData(@NonNull InputStream r2) throws IOException {
        this(new GifInfoHandle(r2));
    }

    public GifAnimationMetaData(@NonNull String r2) throws IOException {
        this(new GifInfoHandle(r2));
    }

    public GifAnimationMetaData(@NonNull ByteBuffer r2) throws IOException {
        this(new GifInfoHandle(r2));
    }

    private GifAnimationMetaData(GifInfoHandle r3) {
        this.mLoopCount = r3.h();
        this.mDuration = r3.f();
        this.mWidth = r3.n();
        this.mHeight = r3.g();
        this.mImageCount = r3.l();
        this.mMetadataBytesCount = r3.i();
        this.mPixelsBytesCount = r3.b();
        r3.t();
    }

    public GifAnimationMetaData(@NonNull byte[] r2) throws IOException {
        this(new GifInfoHandle(r2));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAllocationByteCount() {
        return this.mPixelsBytesCount;
    }

    @Beta
    public long getDrawableAllocationByteCount(@Nullable c r5, @IntRange int r6) {
        if (r6 < 1) goto L14;
        if (r6 > 65535) goto L14;
        int r7 = r6 * r6;
        if (r5 != null) goto L8;
    L10:
        int r8 = ((this.mWidth * this.mHeight) * 4) / r7;
    L12:
        return (this.mPixelsBytesCount / ((long) r7)) + r8;
    L8:
        if (r5.g.isRecycled() == true) goto L10;
        r8 = r5.g.getAllocationByteCount();
    L14:
        throw new IllegalStateException("Sample size " + r6 + " out of range <1, \uffff>");
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getLoopCount() {
        return this.mLoopCount;
    }

    public long getMetadataAllocationByteCount() {
        return this.mMetadataBytesCount;
    }

    public int getNumberOfFrames() {
        return this.mImageCount;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isAnimated() {
        if (this.mImageCount > 1) goto L5;
    L7:
        return false;
    L5:
        if (this.mDuration <= 0) goto L7;
        return true;
    }

    @NonNull
    public String toString() {
        int r0 = this.mLoopCount;
        if (r0 != 0) goto L5;
        String r1 = "Infinity";
    L6:
        String r2 = String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, loops: %s, duration: %d", new Object[]{Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), Integer.valueOf(this.mImageCount), r1, Integer.valueOf(this.mDuration)});
        if (isAnimated() == true) goto L9;
        return r2;
    L9:
        return "Animated " + r2;
    L5:
        r1 = Integer.toString(r0);
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.mLoopCount);
        r3.writeInt(this.mDuration);
        r3.writeInt(this.mHeight);
        r3.writeInt(this.mWidth);
        r3.writeInt(this.mImageCount);
        r3.writeLong(this.mMetadataBytesCount);
        r3.writeLong(this.mPixelsBytesCount);
    }
}
