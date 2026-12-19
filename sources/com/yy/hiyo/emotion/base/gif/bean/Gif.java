package com.yy.hiyo.emotion.base.gif.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Gif implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<Gif> CREATOR = null;

    @NotNull
    public static final b Companion = null;
    private final int height;
    private final int size;

    @Nullable
    private final String url;
    private final int width;

    public static final class a implements Parcelable.Creator<Gif> {
        a() {
        }

        @NotNull
        public Gif a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new Gif(r2);
        }

        @NotNull
        public Gif[] b(int r1) {
            return new Gif[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Gif createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Gif[] newArray(int r1) {
            return b(r1);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new b(null);
        CREATOR = new a();
    }

    public Gif(@NotNull Parcel r4) {
        Intrinsics.checkNotNullParameter(r4, "source");
        this(r4.readString(), r4.readInt(), r4.readInt(), r4.readInt());
    }

    public Gif(@Nullable String r1, int r2, int r3, int r4) {
        this.url = r1;
        this.size = r2;
        this.width = r3;
        this.height = r4;
    }

    public static /* synthetic */ Gif copy$default(Gif r0, String r1, int r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.url;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.size;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.width;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.height;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @Nullable
    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.size;
    }

    public final int component3() {
        return this.width;
    }

    public final int component4() {
        return this.height;
    }

    @NotNull
    public final Gif copy(@Nullable String r2, int r3, int r4, int r5) {
        return new Gif(r2, r3, r4, r5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Gif) == true) goto L8;
        return false;
    L8:
        Gif r6 = (Gif) r5;
        if (Intrinsics.c(this.url, r6.url) == true) goto L12;
        return false;
    L12:
        if (this.size == r6.size) goto L15;
        return false;
    L15:
        if (this.width == r6.width) goto L18;
        return false;
    L18:
        if (this.height == r6.height) goto L20;
        return false;
    L20:
        return true;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getSize() {
        return this.size;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        String r0 = this.url;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (((((r1 * 31) + this.size) * 31) + this.width) * 31) + this.height;
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "Gif(url=" + this.url + ", size=" + this.size + ", width=" + this.width + ", height=" + this.height + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "dest");
        r1.writeString(this.url);
        r1.writeInt(this.size);
        r1.writeInt(this.width);
        r1.writeInt(this.height);
    }
}
