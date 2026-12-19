package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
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
public final class ShareStoryContent extends ShareContent<ShareStoryContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareStoryContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final String attributionLink;

    @Nullable
    private final ShareMedia<?, ?> backgroundAsset;

    @Nullable
    private final List<String> backgroundColorList;

    @Nullable
    private final SharePhoto stickerAsset;

    @Metadata
    public static final class a extends ShareContent.a<ShareStoryContent, a> {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareStoryContent> {
        b() {
        }

        @NotNull
        public ShareStoryContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new ShareStoryContent(r2);
        }

        @NotNull
        public ShareStoryContent[] b(int r1) {
            return new ShareStoryContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareStoryContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareStoryContent[] newArray(int r1) {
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

    public ShareStoryContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.backgroundAsset = (ShareMedia) r2.readParcelable(ShareMedia.class.getClassLoader());
        this.stickerAsset = (SharePhoto) r2.readParcelable(SharePhoto.class.getClassLoader());
        this.backgroundColorList = readUnmodifiableStringList(r2);
        this.attributionLink = r2.readString();
    }

    private ShareStoryContent(a r1) {
        super(r1);
        throw null;
    }

    public /* synthetic */ ShareStoryContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    private final List<String> readUnmodifiableStringList(Parcel r2) {
        ArrayList r0 = new ArrayList();
        r2.readStringList(r0);
        if (r0.isEmpty() == false) goto L6;
        return null;
    L6:
        return r.U0(r0);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getAttributionLink() {
        return this.attributionLink;
    }

    @Nullable
    public final ShareMedia<?, ?> getBackgroundAsset() {
        return this.backgroundAsset;
    }

    @Nullable
    public final List<String> getBackgroundColorList() {
        List<String> r0 = this.backgroundColorList;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r.U0(r0);
    }

    @Nullable
    public final SharePhoto getStickerAsset() {
        return this.stickerAsset;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeParcelable(this.backgroundAsset, 0);
        r2.writeParcelable(this.stickerAsset, 0);
        r2.writeStringList(getBackgroundColorList());
        r2.writeString(this.attributionLink);
    }
}
