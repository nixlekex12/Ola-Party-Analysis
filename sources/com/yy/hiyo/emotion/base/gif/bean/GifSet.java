package com.yy.hiyo.emotion.base.gif.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.yy.hiyo.emotion.base.gif.provider.GifProviderManager;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GifSet implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<GifSet> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final Gif gif;

    @Nullable
    private final Gif nanoGif;

    @Nullable
    private final Gif tinyGif;
    private final int type;

    public static final class a implements Parcelable.Creator<GifSet> {
        a() {
        }

        @NotNull
        public GifSet a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new GifSet(r2);
        }

        @NotNull
        public GifSet[] b(int r1) {
            return new GifSet[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GifSet createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GifSet[] newArray(int r1) {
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

    public GifSet(@GifProviderManager.GifProviderType int r1, @Nullable Gif r2, @Nullable Gif r3, @Nullable Gif r4) {
        this.type = r1;
        this.gif = r2;
        this.tinyGif = r3;
        this.nanoGif = r4;
    }

    public /* synthetic */ GifSet(int r2, Gif r3, Gif r4, Gif r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = null;
    L8:
        this(r2, r3, r4, r5);
    }

    public GifSet(@NotNull Parcel r5) {
        Intrinsics.checkNotNullParameter(r5, "source");
        this(r5.readInt(), (Gif) r5.readParcelable(Gif.class.getClassLoader()), (Gif) r5.readParcelable(Gif.class.getClassLoader()), (Gif) r5.readParcelable(Gif.class.getClassLoader()));
    }

    public static /* synthetic */ GifSet copy$default(GifSet r0, int r1, Gif r2, Gif r3, Gif r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.type;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.gif;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.tinyGif;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.nanoGif;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    public final int component1() {
        return this.type;
    }

    @Nullable
    public final Gif component2() {
        return this.gif;
    }

    @Nullable
    public final Gif component3() {
        return this.tinyGif;
    }

    @Nullable
    public final Gif component4() {
        return this.nanoGif;
    }

    @NotNull
    public final GifSet copy(@GifProviderManager.GifProviderType int r2, @Nullable Gif r3, @Nullable Gif r4, @Nullable Gif r5) {
        return new GifSet(r2, r3, r4, r5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GifSet) == true) goto L8;
        return false;
    L8:
        GifSet r6 = (GifSet) r5;
        if (this.type == r6.type) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.gif, r6.gif) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.tinyGif, r6.tinyGif) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.nanoGif, r6.nanoGif) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final Gif getGif() {
        return this.gif;
    }

    @Nullable
    public final Gif getNanoGif() {
        return this.nanoGif;
    }

    @Nullable
    public final Gif getTinyGif() {
        return this.tinyGif;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int r0 = this.type * 31;
        Gif r1 = this.gif;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Gif r5 = this.tinyGif;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        Gif r8 = this.nanoGif;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return r7 + r2;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "GifSet(type=" + this.type + ", gif=" + this.gif + ", tinyGif=" + this.tinyGif + ", nanoGif=" + this.nanoGif + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        r2.writeInt(this.type);
        r2.writeParcelable(this.gif, 0);
        r2.writeParcelable(this.tinyGif, 0);
        r2.writeParcelable(this.nanoGif, 0);
    }
}
