package android.support.v4.media;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = null;
    private Object mRatingObj;
    private final int mRatingStyle;
    private final float mRatingValue;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StarStyle {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Style {
    }

    static class a implements Parcelable.Creator<RatingCompat> {
        a() {
        }

        public RatingCompat a(Parcel r3) {
            return new RatingCompat(r3.readInt(), r3.readFloat());
        }

        public RatingCompat[] b(int r1) {
            return new RatingCompat[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ RatingCompat createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ RatingCompat[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    RatingCompat(int r1, float r2) {
        this.mRatingStyle = r1;
        this.mRatingValue = r2;
    }

    public static RatingCompat fromRating(Object r4) {
        RatingCompat r0 = null;
        if (r4 == null) goto L14;
        Rating r1 = (Rating) r4;
        int r2 = r1.getRatingStyle();
        if (r1.isRated() == false) goto L12;
        switch(r2) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L7:
        return null;
    L8:
        r0 = newPercentageRating(r1.getPercentRating());
    L13:
        r0.mRatingObj = r4;
        goto L14
    L9:
        r0 = newStarRating(r2, r1.getStarRating());
        goto L13
    L10:
        r0 = newThumbRating(r1.isThumbUp());
        goto L13
    L11:
        r0 = newHeartRating(r1.hasHeart());
        goto L13
    L12:
        r0 = newUnratedRating(r2);
    L14:
        return r0;
    }

    public static RatingCompat newHeartRating(boolean r2) {
        if (r2 == false) goto L5;
        float r3 = 1.0f;
    L7:
        return new RatingCompat(1, r3);
    L5:
        r3 = 0.0f;
        goto L7
    }

    public static RatingCompat newPercentageRating(float r2) {
        if (r2 >= 0.0f) goto L5;
    L9:
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    L5:
        if (r2 > 100.0f) goto L9;
        return new RatingCompat(6, r2);
    }

    public static RatingCompat newStarRating(int r4, float r5) {
        if (r4 != 3) goto L5;
        float r0 = 3.0f;
    L15:
        if (r5 >= 0.0f) goto L17;
    L21:
        String r6 = "Trying to set out of range star-based rating";
    L9:
        Log.e("Rating", r6);
        return null;
    L17:
        if (r5 > r0) goto L21;
        return new RatingCompat(r4, r5);
    L5:
        if (r4 != 4) goto L7;
        r0 = 4.0f;
        goto L15
    L7:
        if (r4 == 5) goto L11;
        r6 = "Invalid rating style (" + r4 + ") for a star rating";
        goto L9
    L11:
        r0 = 5.0f;
        goto L15
    }

    public static RatingCompat newThumbRating(boolean r2) {
        if (r2 == false) goto L5;
        float r3 = 1.0f;
    L7:
        return new RatingCompat(2, r3);
    L5:
        r3 = 0.0f;
        goto L7
    }

    public static RatingCompat newUnratedRating(int r2) {
        switch(r2) {
            case 1: goto L6;
            case 2: goto L6;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L6;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return new RatingCompat(r2, -1.0f);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.mRatingStyle;
    }

    public float getPercentRating() {
        if (this.mRatingStyle == 6) goto L5;
        return -1.0f;
    L5:
        if (isRated() == true) goto L8;
        return -1.0f;
    L8:
        return this.mRatingValue;
    }

    public Object getRating() {
        if (this.mRatingObj != null) goto L17;
        if (isRated() == false) goto L14;
        int r0 = this.mRatingStyle;
        switch(r0) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L11;
            case 6: goto L10;
            default: goto L8;
        };
    L8:
        return null;
    L10:
        Rating r1 = Rating.newPercentageRating(getPercentRating());
    L15:
        this.mRatingObj = r1;
        goto L17
    L11:
        r1 = Rating.newStarRating(r0, getStarRating());
        goto L15
    L12:
        r1 = Rating.newThumbRating(isThumbUp());
        goto L15
    L13:
        r1 = Rating.newHeartRating(hasHeart());
        goto L15
    L14:
        r1 = Rating.newUnratedRating(this.mRatingStyle);
    L17:
        return this.mRatingObj;
    }

    public int getRatingStyle() {
        return this.mRatingStyle;
    }

    public float getStarRating() {
        int r0 = this.mRatingStyle;
        if (r0 == 3) goto L10;
        if (r0 == 4) goto L10;
        if (r0 == 5) goto L10;
        return -1.0f;
    L10:
        if (isRated() == true) goto L12;
        return -1.0f;
    L12:
        return this.mRatingValue;
    }

    public boolean hasHeart() {
        if (this.mRatingStyle == 1) goto L6;
        return false;
    L6:
        if (this.mRatingValue != 1.0f) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isRated() {
        if (this.mRatingValue < 0.0f) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isThumbUp() {
        if (this.mRatingStyle == 2) goto L6;
        return false;
    L6:
        if (this.mRatingValue != 1.0f) goto L9;
        return true;
    L9:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Rating:style=");
        r0.append(this.mRatingStyle);
        r0.append(" rating=");
        float r1 = this.mRatingValue;
        if (r1 >= 0.0f) goto L5;
        String r2 = "unrated";
    L6:
        r0.append(r2);
        return r0.toString();
    L5:
        r2 = String.valueOf(r1);
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.mRatingStyle);
        r1.writeFloat(this.mRatingValue);
    }
}
