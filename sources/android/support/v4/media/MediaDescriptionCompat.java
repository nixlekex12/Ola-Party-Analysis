package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = null;
    private final CharSequence mDescription;
    private Object mDescriptionObj;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        public MediaDescriptionCompat a(Parcel r1) {
            return MediaDescriptionCompat.fromMediaDescription(c.a(r1));
        }

        public MediaDescriptionCompat[] b(int r1) {
            return new MediaDescriptionCompat[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ MediaDescriptionCompat createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ MediaDescriptionCompat[] newArray(int r1) {
            return b(r1);
        }
    }

    public static final class b {
        private String a;
        private CharSequence b;
        private CharSequence c;
        private CharSequence d;
        private Bitmap e;
        private Uri f;
        private Bundle g;
        private Uri h;

        public b() {
        }

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        public b b(@Nullable CharSequence r1) {
            this.d = r1;
            return this;
        }

        public b c(@Nullable Bundle r1) {
            this.g = r1;
            return this;
        }

        public b d(@Nullable Bitmap r1) {
            this.e = r1;
            return this;
        }

        public b e(@Nullable Uri r1) {
            this.f = r1;
            return this;
        }

        public b f(@Nullable String r1) {
            this.a = r1;
            return this;
        }

        public b g(@Nullable Uri r1) {
            this.h = r1;
            return this;
        }

        public b h(@Nullable CharSequence r1) {
            this.c = r1;
            return this;
        }

        public b i(@Nullable CharSequence r1) {
            this.b = r1;
            return this;
        }
    }

    static {
        CREATOR = new a();
    }

    MediaDescriptionCompat(Parcel r3) {
        this.mMediaId = r3.readString();
        this.mTitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        this.mSubtitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        this.mDescription = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        ClassLoader r0 = MediaDescriptionCompat.class.getClassLoader();
        this.mIcon = (Bitmap) r3.readParcelable(r0);
        this.mIconUri = (Uri) r3.readParcelable(r0);
        this.mExtras = r3.readBundle(r0);
        this.mMediaUri = (Uri) r3.readParcelable(r0);
    }

    MediaDescriptionCompat(String r1, CharSequence r2, CharSequence r3, CharSequence r4, Bitmap r5, Uri r6, Bundle r7, Uri r8) {
        this.mMediaId = r1;
        this.mTitle = r2;
        this.mSubtitle = r3;
        this.mDescription = r4;
        this.mIcon = r5;
        this.mIconUri = r6;
        this.mExtras = r7;
        this.mMediaUri = r8;
    }

    public static MediaDescriptionCompat fromMediaDescription(Object r9) {
        Bundle r0 = null;
        if (r9 == null) goto L24;
        int r1 = Build.VERSION.SDK_INT;
        b r2 = new b();
        r2.f(c.f(r9));
        r2.i(c.h(r9));
        r2.h(c.g(r9));
        r2.b(c.b(r9));
        r2.d(c.d(r9));
        r2.e(c.e(r9));
        Bundle r3 = c.c(r9);
        if (r3 == null) goto L7;
        MediaSessionCompat.a(r3);
        Uri r5 = (Uri) r3.getParcelable("android.support.v4.media.description.MEDIA_URI");
    L8:
        if (r5 != null) goto L10;
    L15:
        r0 = r3;
    L16:
        r2.c(r0);
        if (r5 == null) goto L20;
        r2.g(r5);
    L22:
        MediaDescriptionCompat r4 = r2.a();
        r4.mDescriptionObj = r9;
        return r4;
    L20:
        if (r1 < 23) goto L22;
        r2.g(f.a(r9));
        goto L22
    L10:
        if (r3.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") == true) goto L12;
    L14:
        r3.remove("android.support.v4.media.description.MEDIA_URI");
        r3.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
        goto L15
    L12:
        if (r3.size() != 2) goto L14;
    L7:
        r5 = null;
        goto L8
    L24:
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public CharSequence getDescription() {
        return this.mDescription;
    }

    @Nullable
    public Bundle getExtras() {
        return this.mExtras;
    }

    @Nullable
    public Bitmap getIconBitmap() {
        return this.mIcon;
    }

    @Nullable
    public Uri getIconUri() {
        return this.mIconUri;
    }

    public Object getMediaDescription() {
        Object r0 = this.mDescriptionObj;
        if (r0 != null) goto L16;
        int r1 = Build.VERSION.SDK_INT;
        Object r2 = c.a.b();
        c.a.g(r2, this.mMediaId);
        c.a.i(r2, this.mTitle);
        c.a.h(r2, this.mSubtitle);
        c.a.c(r2, this.mDescription);
        c.a.e(r2, this.mIcon);
        c.a.f(r2, this.mIconUri);
        Bundle r3 = this.mExtras;
        if (r1 < 23) goto L7;
    L11:
        c.a.d(r2, r3);
        if (r1 < 23) goto L14;
        f.a.a(r2, this.mMediaUri);
    L14:
        Object r4 = c.a.a(r2);
        this.mDescriptionObj = r4;
        return r4;
    L7:
        if (this.mMediaUri == null) goto L11;
        if (r3 != null) goto L10;
        r3 = new Bundle();
        r3.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
    L10:
        r3.putParcelable("android.support.v4.media.description.MEDIA_URI", this.mMediaUri);
        goto L11
    L16:
        return r0;
    }

    @Nullable
    public String getMediaId() {
        return this.mMediaId;
    }

    @Nullable
    public Uri getMediaUri() {
        return this.mMediaUri;
    }

    @Nullable
    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    @Nullable
    public CharSequence getTitle() {
        return this.mTitle;
    }

    public String toString() {
        return this.mTitle + ", " + this.mSubtitle + ", " + this.mDescription;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        c.i(getMediaDescription(), r2, r3);
    }
}
