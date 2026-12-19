package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ShareHashtag implements ShareModel {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareHashtag> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final String hashtag;

    @Metadata
    public static final class a {

        @Nullable
        private String a;

        public a() {
        }

        @NotNull
        public ShareHashtag a() {
            return new ShareHashtag(this, null);
        }

        @Nullable
        public final String b() {
            return this.a;
        }

        @NotNull
        public a c(@Nullable ShareHashtag r1) {
            if (r1 != null) goto L5;
            return this;
        L5:
            return e(r1.getHashtag());
        }

        @NotNull
        public final a d(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return c((ShareHashtag) r2.readParcelable(ShareHashtag.class.getClassLoader()));
        }

        @NotNull
        public final a e(@Nullable String r1) {
            this.a = r1;
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareHashtag> {
        b() {
        }

        @NotNull
        public ShareHashtag a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new ShareHashtag(r2);
        }

        @NotNull
        public ShareHashtag[] b(int r1) {
            return new ShareHashtag[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareHashtag createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareHashtag[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new c(null);
        CREATOR = new b();
    }

    public ShareHashtag(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.hashtag = r2.readString();
    }

    private ShareHashtag(a r1) {
        this.hashtag = r1.b();
    }

    public /* synthetic */ ShareHashtag(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getHashtag() {
        return this.hashtag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "dest");
        r1.writeString(this.hashtag);
    }
}
