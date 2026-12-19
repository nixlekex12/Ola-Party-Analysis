package com.facebook.ads;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdSizeApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSize implements Serializable {

    @Deprecated
    public static final AdSize BANNER_320_50 = null;
    public static final AdSize BANNER_HEIGHT_50 = null;
    public static final AdSize BANNER_HEIGHT_90 = null;
    public static final AdSize INTERSTITIAL = null;
    public static final AdSize RECTANGLE_HEIGHT_250 = null;
    private final int UNDEFINED;

    @Nullable
    private AdSizeApi mAdSizeApi;
    private final int mInitHeight;
    private final int mInitSizeType;
    private final int mInitWidth;

    static {
        BANNER_320_50 = new AdSize(4);
        INTERSTITIAL = new AdSize(100);
        BANNER_HEIGHT_50 = new AdSize(5);
        BANNER_HEIGHT_90 = new AdSize(6);
        RECTANGLE_HEIGHT_250 = new AdSize(7);
    }

    private AdSize(int r2) {
        this.UNDEFINED = -1;
        this.mInitSizeType = r2;
        this.mInitWidth = -1;
        this.mInitHeight = -1;
    }

    public AdSize(int r2, int r3) {
        this.UNDEFINED = -1;
        this.mInitSizeType = -1;
        this.mInitWidth = r2;
        this.mInitHeight = r3;
    }

    public static AdSize fromWidthAndHeight(int r2, int r3) {
        AdSize r0 = INTERSTITIAL;
        if (r0.getHeight() == r3) goto L5;
    L7:
        AdSize r1 = BANNER_320_50;
        if (r1.getHeight() == r3) goto L10;
    L12:
        AdSize r4 = BANNER_HEIGHT_50;
        if (r4.getHeight() == r3) goto L15;
    L17:
        AdSize r5 = BANNER_HEIGHT_90;
        if (r5.getHeight() == r3) goto L20;
    L22:
        AdSize r6 = RECTANGLE_HEIGHT_250;
        if (r6.getHeight() != r3) goto L28;
        if (r6.getWidth() != r2) goto L28;
        return r6;
    L28:
        throw new IllegalArgumentException("Can't create AdSize using this width and height.");
    L20:
        if (r5.getWidth() != r2) goto L22;
        return r5;
    L15:
        if (r4.getWidth() != r2) goto L17;
        return r4;
    L10:
        if (r1.getWidth() != r2) goto L12;
        return r1;
    L5:
        if (r0.getWidth() != r2) goto L7;
        return r0;
    }

    private AdSizeApi getAdSizeApi(int r2) {
        if (this.mAdSizeApi != null) goto L6;
        this.mAdSizeApi = DynamicLoaderFactory.makeLoaderUnsafe().createAdSizeApi(r2);
    L6:
        return this.mAdSizeApi;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L18:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L18;
        AdSize r6 = (AdSize) r5;
        if (getWidth() == r6.getWidth()) goto L14;
        return false;
    L14:
        if (getHeight() == r6.getHeight()) goto L19;
        return false;
    L19:
        return true;
    }

    public int getHeight() {
        int r0 = this.mInitSizeType;
        if (r0 == (-1)) goto L7;
        return getAdSizeApi(r0).getHeight();
    L7:
        return this.mInitHeight;
    }

    public int getWidth() {
        int r0 = this.mInitSizeType;
        if (r0 == (-1)) goto L7;
        return getAdSizeApi(r0).getWidth();
    L7:
        return this.mInitWidth;
    }

    public int hashCode() {
        return (getWidth() * 31) + getHeight();
    }
}
