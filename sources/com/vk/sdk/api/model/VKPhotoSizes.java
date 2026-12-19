package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKPhotoSizes extends VKList<VKApiPhotoSize> {
    public static Parcelable.Creator<VKPhotoSizes> CREATOR = null;
    private static float sQuality = 1.0f;
    private String mHeightThumb;
    private int mLastHeight;
    private int mLastWidth;
    private int mOriginalHeight;
    private int mOriginalWidth;
    private String mWidthThumb;
    private final VKList.b<VKApiPhotoSize> parser;

    class a implements VKList.b<VKApiPhotoSize> {
        final /* synthetic */ VKPhotoSizes a;

        a(VKPhotoSizes r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.model.VKList.b
        public /* bridge */ /* synthetic */ VKApiPhotoSize a(JSONObject r1) throws Exception {
            return b(r1);
        }

        public VKApiPhotoSize b(JSONObject r3) throws Exception {
            return VKApiPhotoSize.parse(r3, VKPhotoSizes.access$000(this.a), VKPhotoSizes.access$100(this.a));
        }
    }

    static class b implements Parcelable.Creator<VKPhotoSizes> {
        b() {
        }

        public VKPhotoSizes a(Parcel r3) {
            return new VKPhotoSizes(r3, null);
        }

        public VKPhotoSizes[] b(int r1) {
            return new VKPhotoSizes[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKPhotoSizes createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKPhotoSizes[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new b();
    }

    public VKPhotoSizes() {
        this.mOriginalWidth = 1;
        this.mOriginalHeight = 1;
        this.parser = new a(this);
    }

    private VKPhotoSizes(Parcel r2) {
        super(r2);
        this.mOriginalWidth = 1;
        this.mOriginalHeight = 1;
        this.parser = new a(this);
        this.mOriginalWidth = r2.readInt();
        this.mOriginalHeight = r2.readInt();
        this.mWidthThumb = r2.readString();
        this.mLastWidth = r2.readInt();
    }

    /* synthetic */ VKPhotoSizes(Parcel r1, a r2) {
        this(r1);
    }

    public VKPhotoSizes(JSONArray r2) {
        this.mOriginalWidth = 1;
        this.mOriginalHeight = 1;
        this.parser = new a(this);
        fill(r2);
    }

    static /* synthetic */ int access$000(VKPhotoSizes r0) {
        return r0.mOriginalWidth;
    }

    static /* synthetic */ int access$100(VKPhotoSizes r0) {
        return r0.mOriginalHeight;
    }

    private String getImageForHeight(int r4) {
        if (this.mHeightThumb == null) goto L7;
        if (this.mLastHeight == r4) goto L7;
    L9:
        return this.mHeightThumb;
    L7:
        if (isEmpty() == true) goto L9;
        this.mLastHeight = r4;
        this.mHeightThumb = null;
        int r5 = (int) (r4 * sQuality);
        Iterator<VKApiPhotoSize> r0 = iterator();
    L12:
        if (r0.hasNext() == false) goto L17;
        VKApiPhotoSize r1 = r0.next();
        if (r1.height < r5) goto L12;
        this.mHeightThumb = r1.src;
    L17:
        return this.mHeightThumb;
    }

    private String getImageForWidth(int r4) {
        if (this.mWidthThumb == null) goto L7;
        if (this.mLastWidth == r4) goto L7;
    L9:
        return this.mWidthThumb;
    L7:
        if (isEmpty() == true) goto L9;
        this.mLastWidth = r4;
        this.mWidthThumb = null;
        int r5 = (int) (r4 * sQuality);
        Iterator<VKApiPhotoSize> r0 = iterator();
    L12:
        if (r0.hasNext() == false) goto L17;
        VKApiPhotoSize r1 = r0.next();
        if (r1.width < r5) goto L12;
        this.mWidthThumb = r1.src;
    L17:
        return this.mWidthThumb;
    }

    public static void setQuality(float r0) {
        sQuality = r0;
    }

    @Override // com.vk.sdk.api.model.VKList, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void fill(JSONArray r2) {
        fill(r2, this.parser);
        sort();
    }

    public void fill(JSONArray r1, int r2, int r3) {
        setOriginalDimension(r2, r3);
        fill(r1);
    }

    public String getByType(char r4) {
        Iterator<VKApiPhotoSize> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        VKApiPhotoSize r1 = r0.next();
        if (r1.type != r4) goto L4;
        return r1.src;
    L9:
        return null;
    }

    public String getImageForDimension(int r1, int r2) {
        if (r1 < r2) goto L5;
        return getImageForWidth(r1);
    L5:
        return getImageForHeight(r2);
    }

    public void setOriginalDimension(int r1, int r2) {
        if (r1 == 0) goto L4;
        this.mOriginalWidth = r1;
    L4:
        if (r2 == 0) goto L7;
        this.mOriginalHeight = r2;
        return;
    }

    public void sort() {
        Collections.sort(this);
    }

    @Override // com.vk.sdk.api.model.VKList, android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        super.writeToParcel(r1, r2);
        r1.writeInt(this.mOriginalWidth);
        r1.writeInt(this.mOriginalHeight);
        r1.writeString(this.mWidthThumb);
        r1.writeInt(this.mLastWidth);
    }
}
