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
public final class ShareVideoContent extends ShareContent<ShareVideoContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final String contentDescription;

    @Nullable
    private final String contentTitle;

    @Nullable
    private final SharePhoto previewPhoto;

    @Nullable
    private final ShareVideo video;

    @Metadata
    public static final class a extends ShareContent.a<ShareVideoContent, a> {

        @Nullable
        private String g;

        @Nullable
        private String h;

        @Nullable
        private SharePhoto i;

        @Nullable
        private ShareVideo j;

        public a() {
        }

        @NotNull
        public ShareVideoContent n() {
            return new ShareVideoContent(this, null);
        }

        @Nullable
        public final String o() {
            return this.g;
        }

        @Nullable
        public final String p() {
            return this.h;
        }

        @Nullable
        public final SharePhoto q() {
            return this.i;
        }

        @Nullable
        public final ShareVideo r() {
            return this.j;
        }

        @NotNull
        public final a s(@Nullable ShareVideo r2) {
            if (r2 != null) goto L4;
            return this;
        L4:
            this.j = new ShareVideo.a().f(r2).d();
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareVideoContent> {
        b() {
        }

        @NotNull
        public ShareVideoContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new ShareVideoContent(r2);
        }

        @NotNull
        public ShareVideoContent[] b(int r1) {
            return new ShareVideoContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareVideoContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareVideoContent[] newArray(int r1) {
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

    public ShareVideoContent(@NotNull Parcel r3) {
        Intrinsics.checkNotNullParameter(r3, "parcel");
        super(r3);
        this.contentDescription = r3.readString();
        this.contentTitle = r3.readString();
        SharePhoto.a r0 = new SharePhoto.a().j(r3);
        if (r0.g() == null) goto L5;
    L8:
        SharePhoto r1 = r0.d();
    L9:
        this.previewPhoto = r1;
        this.video = new ShareVideo.a().g(r3).d();
        return;
    L5:
        if (r0.e() != null) goto L8;
        r1 = null;
        goto L9
    }

    private ShareVideoContent(a r2) {
        super(r2);
        this.contentDescription = r2.o();
        this.contentTitle = r2.p();
        this.previewPhoto = r2.q();
        this.video = r2.r();
    }

    public /* synthetic */ ShareVideoContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Nullable
    public final String getContentTitle() {
        return this.contentTitle;
    }

    @Nullable
    public final SharePhoto getPreviewPhoto() {
        return this.previewPhoto;
    }

    @Nullable
    public final ShareVideo getVideo() {
        return this.video;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeString(this.contentDescription);
        r2.writeString(this.contentTitle);
        r2.writeParcelable(this.previewPhoto, 0);
        r2.writeParcelable(this.video, 0);
    }
}
