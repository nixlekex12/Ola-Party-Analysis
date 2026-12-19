package com.huawei.hms.common.webserverpic;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class WebServerPic {
    public static final Parcelable.Creator<WebServerPic> CREATOR = null;
    private final int height;
    private final Uri url;
    private final int width;

    static {
        CREATOR = new WebServerPicCreator();
    }

    public WebServerPic(Uri r2) throws IllegalArgumentException {
        this(r2, 0, 0);
    }

    public WebServerPic(Uri r1, int r2, int r3) throws IllegalArgumentException {
        this.url = r1;
        this.width = r2;
        this.height = r3;
        if (r1 == null) goto L10;
        if (r2 < 0) goto L8;
        if (r3 < 0) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("width and height should be positive or 0");
    L10:
        throw new IllegalArgumentException("url is not able to be null");
    }

    public final int getHeight() {
        return this.height;
    }

    public final Uri getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String toString() {
        return String.format(Locale.ENGLISH, "Image %dx%d %s", new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), this.url.toString()});
    }

    public final void writeToParcel(Parcel r5, int r6) {
        Preconditions.checkNotNull(r5);
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, getUrl(), r6, false);
        SafeParcelWriter.writeInt(r5, 2, getWidth());
        SafeParcelWriter.writeInt(r5, 3, getHeight());
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
