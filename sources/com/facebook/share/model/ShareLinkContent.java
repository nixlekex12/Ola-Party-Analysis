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
public final class ShareLinkContent extends ShareContent<ShareLinkContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareLinkContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final String quote;

    @Metadata
    public static final class a extends ShareContent.a<ShareLinkContent, a> {

        @Nullable
        private String g;

        public a() {
        }

        @NotNull
        public ShareLinkContent n() {
            return new ShareLinkContent(this, null);
        }

        @Nullable
        public final String o() {
            return this.g;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareLinkContent> {
        b() {
        }

        @NotNull
        public ShareLinkContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new ShareLinkContent(r2);
        }

        @NotNull
        public ShareLinkContent[] b(int r1) {
            return new ShareLinkContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareLinkContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareLinkContent[] newArray(int r1) {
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

    public ShareLinkContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.quote = r2.readString();
    }

    private ShareLinkContent(a r1) {
        super(r1);
        this.quote = r1.o();
    }

    public /* synthetic */ ShareLinkContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getQuote() {
        return this.quote;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeString(this.quote);
    }
}
