package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPhotoSize extends VKApiModel implements Comparable<VKApiPhotoSize>, com.vk.sdk.api.model.a {
    public static Parcelable.Creator<VKApiPhotoSize> CREATOR;
    public int height;
    public String src;
    public char type;
    public int width;

    static class a implements Parcelable.Creator<VKApiPhotoSize> {
        a() {
        }

        public VKApiPhotoSize a(Parcel r3) {
            return new VKApiPhotoSize(r3, null);
        }

        public VKApiPhotoSize[] b(int r1) {
            return new VKApiPhotoSize[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPhotoSize createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPhotoSize[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private VKApiPhotoSize() {
    }

    private VKApiPhotoSize(Parcel r2) {
        this.src = r2.readString();
        this.width = r2.readInt();
        this.height = r2.readInt();
        this.type = (char) r2.readInt();
    }

    /* synthetic */ VKApiPhotoSize(Parcel r1, a r2) {
        this(r1);
    }

    public VKApiPhotoSize(JSONObject r2) throws JSONException {
        parse(r2, 0, 0);
    }

    public static VKApiPhotoSize create(String r1, char r2, int r3, int r4) {
        VKApiPhotoSize r0 = new VKApiPhotoSize();
        r0.src = r1;
        r0.type = r2;
        fillDimensions(r0, r3, r4);
        return r0;
    }

    public static VKApiPhotoSize create(String r0, int r1) {
        return create(r0, r1, r1);
    }

    public static VKApiPhotoSize create(String r3, int r4, int r5) {
        VKApiPhotoSize r0 = new VKApiPhotoSize();
        r0.src = r3;
        r0.width = r4;
        r0.height = r5;
        float r6 = r4 / r5;
        if (r4 > 75) goto L7;
        char r7 = 's';
    L5:
        r0.type = r7;
    L38:
        return r0;
    L7:
        if (r4 > 130) goto L13;
        if (r6 > 1.5f) goto L11;
        r7 = 'o';
        goto L5
    L11:
        r7 = 'm';
        goto L5
    L13:
        if (r4 > 200) goto L18;
        if (r6 > 1.5f) goto L18;
        r7 = 'p';
    L18:
        if (r4 > 320) goto L23;
        if (r6 > 1.5f) goto L23;
        r7 = 'q';
    L23:
        if (r4 > 604) goto L26;
        r7 = 'x';
        goto L5
    L26:
        if (r4 > 807) goto L29;
        r7 = 'y';
        goto L5
    L29:
        if (r4 > 1280) goto L34;
        if (r5 > 1024) goto L34;
        r7 = 'z';
    L34:
        if (r4 > 2560) goto L38;
        if (r5 > 2048) goto L38;
        r7 = 'w';
        goto L5
    }

    private static void fillDimensionOPQ(VKApiPhotoSize r1, float r2, int r3) {
        fillDimensionSMXY(r1, Math.min(1.5f, r2), r3);
    }

    private static void fillDimensionSMXY(VKApiPhotoSize r0, float r1, int r2) {
        r0.width = r2;
        r0.height = (int) Math.ceil(r2 / r1);
    }

    private static void fillDimensionZW(VKApiPhotoSize r1, float r2, int r3, int r4) {
        if (r2 <= 1.0f) goto L5;
        r1.width = r3;
        r1.height = (int) (r3 / r2);
        return;
    L5:
        r1.height = r4;
        r1.width = (int) (r4 * r2);
    }

    private static void fillDimensions(VKApiPhotoSize r3, int r4, int r5) {
        float r0 = r4 / r5;
        switch(r3.type) {
            case 109: goto L17;
            case 110: goto L22;
            case 111: goto L15;
            case 112: goto L13;
            case 113: goto L12;
            case 114: goto L22;
            case 115: goto L10;
            case 116: goto L22;
            case 117: goto L22;
            case 118: goto L22;
            case 119: goto L8;
            case 120: goto L7;
            case 121: goto L6;
            case 122: goto L5;
            default: goto L22;
        };
    L5:
        int r6 = Math.min(r4, 1280);
        int r1 = Segment.SHARE_MINIMUM;
    L9:
        fillDimensionZW(r3, r0, r6, Math.min(r5, r1));
        return;
    L6:
        int r7 = 807;
    L11:
        int r8 = Math.min(r4, r7);
    L18:
        fillDimensionSMXY(r3, r0, r8);
        return;
    L7:
        r7 = 604;
        goto L11
    L8:
        r6 = Math.min(r4, 2560);
        r1 = 2048;
        goto L9
    L10:
        r7 = 75;
        goto L11
    L12:
        int r9 = 320;
    L14:
        int r10 = Math.min(r4, r9);
    L16:
        fillDimensionOPQ(r3, r0, r10);
        return;
    L13:
        r9 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L14
    L15:
        r10 = Math.min(r4, 130);
        goto L16
    L17:
        r8 = Math.min(r4, 130);
        goto L18
    }

    public static VKApiPhotoSize parse(JSONObject r2, int r3, int r4) {
        VKApiPhotoSize r0 = new VKApiPhotoSize();
        r0.src = r2.optString("src");
        r0.width = r2.optInt("width");
        r0.height = r2.optInt("height");
        String r5 = r2.optString("type");
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r0.type = r5.charAt(0);
    L6:
        if (r0.width != 0) goto L8;
    L9:
        fillDimensions(r0, r3, r4);
    L10:
        return r0;
    L8:
        if (r0.height != 0) goto L10;
        goto L9
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(VKApiPhotoSize r2) {
        int r0 = this.width;
        int r3 = r2.width;
        if (r0 >= r3) goto L5;
        return -1;
    L5:
        if (r0 != r3) goto L7;
        return 0;
    L7:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(VKApiPhotoSize r1) {
        return compareTo2(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.a
    public int getId() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.src);
        r1.writeInt(this.width);
        r1.writeInt(this.height);
        r1.writeInt(this.type);
    }
}
