package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class SharePhotoContent extends ShareContent<SharePhotoContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SharePhotoContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @NotNull
    private final List<SharePhoto> photos;

    @Metadata
    public static final class a extends ShareContent.a<SharePhotoContent, a> {

        @NotNull
        private final List<SharePhoto> g;

        public a() {
            this.g = new ArrayList();
        }

        @NotNull
        public final a n(@Nullable SharePhoto r3) {
            if (r3 == null) goto L4;
            this.g.add(new SharePhoto.a().i(r3).d());
        L4:
            return this;
        }

        @NotNull
        public final a o(@Nullable List<SharePhoto> r2) {
            if (r2 == null) goto L7;
            Iterator<SharePhoto> r3 = r2.iterator();
        L5:
            if (r3.hasNext() == false) goto L7;
            n(r3.next());
        L7:
            return this;
        }

        @NotNull
        public SharePhotoContent p() {
            return new SharePhotoContent(this, null);
        }

        @NotNull
        public final List<SharePhoto> q() {
            return this.g;
        }

        @NotNull
        public a r(@Nullable SharePhotoContent r2) {
            if (r2 != null) goto L5;
            return this;
        L5:
            return ((a) super.g(r2)).o(r2.getPhotos());
        }

        @NotNull
        public final a s(@Nullable List<SharePhoto> r2) {
            this.g.clear();
            o(r2);
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<SharePhotoContent> {
        b() {
        }

        @NotNull
        public SharePhotoContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new SharePhotoContent(r2);
        }

        @NotNull
        public SharePhotoContent[] b(int r1) {
            return new SharePhotoContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SharePhotoContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SharePhotoContent[] newArray(int r1) {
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

    public SharePhotoContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.photos = r.U0(SharePhoto.a.g.a(r2));
    }

    private SharePhotoContent(a r1) {
        super(r1);
        this.photos = r.U0(r1.q());
    }

    public /* synthetic */ SharePhotoContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final List<SharePhoto> getPhotos() {
        return this.photos;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "out");
        super.writeToParcel(r3, r4);
        SharePhoto.a.g.b(r3, r4, this.photos);
    }
}
