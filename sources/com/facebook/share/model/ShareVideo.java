package com.facebook.share.model;

import android.net.Uri;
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
public final class ShareVideo extends ShareMedia<ShareVideo, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareVideo> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final Uri localUrl;

    @NotNull
    private final ShareMedia.Type mediaType;

    @Metadata
    public static final class a extends ShareMedia.a<ShareVideo, a> {

        @Nullable
        private Uri c;

        public a() {
        }

        @NotNull
        public ShareVideo d() {
            return new ShareVideo(this, null);
        }

        @Nullable
        public final Uri e() {
            return this.c;
        }

        @NotNull
        public a f(@Nullable ShareVideo r1) {
            if (r1 != null) goto L5;
            return this;
        L5:
            return h(r1.getLocalUrl());
        }

        @NotNull
        public final a g(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return f((ShareVideo) r2.readParcelable(ShareVideo.class.getClassLoader()));
        }

        @NotNull
        public final a h(@Nullable Uri r1) {
            this.c = r1;
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareVideo> {
        b() {
        }

        @NotNull
        public ShareVideo a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new ShareVideo(r2);
        }

        @NotNull
        public ShareVideo[] b(int r1) {
            return new ShareVideo[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareVideo createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareVideo[] newArray(int r1) {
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

    public ShareVideo(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.mediaType = ShareMedia.Type.VIDEO;
        this.localUrl = (Uri) r2.readParcelable(Uri.class.getClassLoader());
    }

    private ShareVideo(a r2) {
        super(r2);
        this.mediaType = ShareMedia.Type.VIDEO;
        this.localUrl = r2.e();
    }

    public /* synthetic */ ShareVideo(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Uri getLocalUrl() {
        return this.localUrl;
    }

    @Override // com.facebook.share.model.ShareMedia
    @NotNull
    public ShareMedia.Type getMediaType() {
        return this.mediaType;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeParcelable(this.localUrl, 0);
    }
}
