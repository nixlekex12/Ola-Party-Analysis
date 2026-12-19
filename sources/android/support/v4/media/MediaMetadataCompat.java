package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR = null;
    static final androidx.collection.a<String, Integer> METADATA_KEYS_TYPE = null;
    private static final String[] PREFERRED_BITMAP_ORDER = null;
    private static final String[] PREFERRED_DESCRIPTION_ORDER = null;
    private static final String[] PREFERRED_URI_ORDER = null;
    final Bundle mBundle;
    private MediaDescriptionCompat mDescription;
    private Object mMetadataObj;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface BitmapKey {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LongKey {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface RatingKey {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TextKey {
    }

    static class a implements Parcelable.Creator<MediaMetadataCompat> {
        a() {
        }

        public MediaMetadataCompat a(Parcel r2) {
            return new MediaMetadataCompat(r2);
        }

        public MediaMetadataCompat[] b(int r1) {
            return new MediaMetadataCompat[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ MediaMetadataCompat createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ MediaMetadataCompat[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        androidx.collection.a<String, Integer> r0 = new androidx.collection.a();
        METADATA_KEYS_TYPE = r0;
        r0.put("android.media.metadata.TITLE", 1);
        r0.put("android.media.metadata.ARTIST", 1);
        r0.put("android.media.metadata.DURATION", 0);
        r0.put("android.media.metadata.ALBUM", 1);
        r0.put("android.media.metadata.AUTHOR", 1);
        r0.put("android.media.metadata.WRITER", 1);
        r0.put("android.media.metadata.COMPOSER", 1);
        r0.put("android.media.metadata.COMPILATION", 1);
        r0.put("android.media.metadata.DATE", 1);
        r0.put("android.media.metadata.YEAR", 0);
        r0.put("android.media.metadata.GENRE", 1);
        r0.put("android.media.metadata.TRACK_NUMBER", 0);
        r0.put("android.media.metadata.NUM_TRACKS", 0);
        r0.put("android.media.metadata.DISC_NUMBER", 0);
        r0.put("android.media.metadata.ALBUM_ARTIST", 1);
        r0.put("android.media.metadata.ART", 2);
        r0.put("android.media.metadata.ART_URI", 1);
        r0.put("android.media.metadata.ALBUM_ART", 2);
        r0.put("android.media.metadata.ALBUM_ART_URI", 1);
        r0.put("android.media.metadata.USER_RATING", 3);
        r0.put("android.media.metadata.RATING", 3);
        r0.put("android.media.metadata.DISPLAY_TITLE", 1);
        r0.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        r0.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        r0.put("android.media.metadata.DISPLAY_ICON", 2);
        r0.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        r0.put("android.media.metadata.MEDIA_ID", 1);
        r0.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        r0.put("android.media.metadata.MEDIA_URI", 1);
        r0.put("android.media.metadata.ADVERTISEMENT", 0);
        r0.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        PREFERRED_DESCRIPTION_ORDER = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        PREFERRED_BITMAP_ORDER = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        PREFERRED_URI_ORDER = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new a();
    }

    MediaMetadataCompat(Bundle r2) {
        Bundle r0 = new Bundle(r2);
        this.mBundle = r0;
        MediaSessionCompat.a(r0);
    }

    MediaMetadataCompat(Parcel r2) {
        this.mBundle = r2.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    public static MediaMetadataCompat fromMediaMetadata(Object r2) {
        if (r2 == null) goto L5;
        Parcel r0 = Parcel.obtain();
        g.b(r2, r0, 0);
        r0.setDataPosition(0);
        MediaMetadataCompat r1 = CREATOR.createFromParcel(r0);
        r0.recycle();
        r1.mMetadataObj = r2;
        return r1;
    L5:
        return null;
    }

    public boolean containsKey(String r2) {
        return this.mBundle.containsKey(r2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap getBitmap(String r3) {
        return (Bitmap) this.mBundle.getParcelable(r3);
    L4:
        e = move-exception;
        Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e);
        return null;
    }

    public Bundle getBundle() {
        return new Bundle(this.mBundle);
    }

    public MediaDescriptionCompat getDescription() {
        MediaDescriptionCompat r0 = this.mDescription;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = getString("android.media.metadata.MEDIA_ID");
        CharSequence[] r2 = new CharSequence[3];
        CharSequence r3 = getText("android.media.metadata.DISPLAY_TITLE");
        if (TextUtils.isEmpty(r3) == true) goto L8;
        r2[0] = r3;
        r2[1] = getText("android.media.metadata.DISPLAY_SUBTITLE");
        r2[2] = getText("android.media.metadata.DISPLAY_DESCRIPTION");
    L16:
        int r4 = 0;
    L17:
        String[] r5 = PREFERRED_BITMAP_ORDER;
        Uri r8 = null;
        if (r4 >= r5.length) goto L23;
        Bitmap r6 = getBitmap(r5[r4]);
        if (r6 != null) goto L24;
        r4 = r4 + 1;
    L24:
        int r7 = 0;
    L25:
        String[] r9 = PREFERRED_URI_ORDER;
        if (r7 >= r9.length) goto L31;
        String r10 = getString(r9[r7]);
        if (TextUtils.isEmpty(r10) == false) goto L29;
        r7 = r7 + 1;
        goto L25
    L29:
        Uri r11 = Uri.parse(r10);
    L32:
        String r12 = getString("android.media.metadata.MEDIA_URI");
        if (TextUtils.isEmpty(r12) == true) goto L35;
        r8 = Uri.parse(r12);
    L35:
        MediaDescriptionCompat.b r13 = new MediaDescriptionCompat.b();
        r13.f(r1);
        r13.i(r2[0]);
        r13.h(r2[1]);
        r13.b(r2[2]);
        r13.d(r6);
        r13.e(r11);
        r13.g(r8);
        Bundle r14 = new Bundle();
        if (this.mBundle.containsKey("android.media.metadata.BT_FOLDER_TYPE") == false) goto L39;
        r14.putLong("android.media.extra.BT_FOLDER_TYPE", getLong("android.media.metadata.BT_FOLDER_TYPE"));
    L39:
        if (this.mBundle.containsKey("android.media.metadata.DOWNLOAD_STATUS") == false) goto L42;
        r14.putLong("android.media.extra.DOWNLOAD_STATUS", getLong("android.media.metadata.DOWNLOAD_STATUS"));
    L42:
        if (r14.isEmpty() == true) goto L44;
        r13.c(r14);
    L44:
        MediaDescriptionCompat r15 = r13.a();
        this.mDescription = r15;
        return r15;
    L31:
        r11 = null;
        goto L32
    L23:
        r6 = null;
        goto L24
    L8:
        int r16 = 0;
        int r17 = 0;
    L9:
        if (r16 >= 3) goto L16;
        String[] r18 = PREFERRED_DESCRIPTION_ORDER;
        if (r17 >= r18.length) goto L16;
        int r19 = r17 + 1;
        CharSequence r20 = getText(r18[r17]);
        if (TextUtils.isEmpty(r20) == true) goto L15;
        r2[r16] = r20;
        r16 = r16 + 1;
    L15:
        r17 = r19;
        goto L9
    }

    public long getLong(String r4) {
        return this.mBundle.getLong(r4, 0);
    }

    public Object getMediaMetadata() {
        if (this.mMetadataObj != null) goto L6;
        Parcel r0 = Parcel.obtain();
        writeToParcel(r0, 0);
        r0.setDataPosition(0);
        this.mMetadataObj = g.a(r0);
        r0.recycle();
    L6:
        return this.mMetadataObj;
    }

    public RatingCompat getRating(String r3) {
        return RatingCompat.fromRating(this.mBundle.getParcelable(r3));
    L4:
        e = move-exception;
        Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e);
        return null;
    }

    public String getString(String r2) {
        CharSequence r3 = this.mBundle.getCharSequence(r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.toString();
    }

    public CharSequence getText(String r2) {
        return this.mBundle.getCharSequence(r2);
    }

    public Set<String> keySet() {
        return this.mBundle.keySet();
    }

    public int size() {
        return this.mBundle.size();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeBundle(this.mBundle);
    }
}
