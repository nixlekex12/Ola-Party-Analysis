package com.facebook.share.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ShareFeedContent extends ShareContent<ShareFeedContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareFeedContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final String link;

    @Nullable
    private final String linkCaption;

    @Nullable
    private final String linkDescription;

    @Nullable
    private final String linkName;

    @Nullable
    private final String mediaSource;

    @Nullable
    private final String picture;

    @Nullable
    private final String toId;

    @Metadata
    public static final class a extends ShareContent.a<ShareFeedContent, a> {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareFeedContent> {
        b() {
        }

        @NotNull
        public ShareFeedContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new ShareFeedContent(r2);
        }

        @NotNull
        public ShareFeedContent[] b(int r1) {
            return new ShareFeedContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareFeedContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareFeedContent[] newArray(int r1) {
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

    public ShareFeedContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.toId = r2.readString();
        this.link = r2.readString();
        this.linkName = r2.readString();
        this.linkCaption = r2.readString();
        this.linkDescription = r2.readString();
        this.picture = r2.readString();
        this.mediaSource = r2.readString();
    }

    private ShareFeedContent(a r1) {
        super(r1);
        throw null;
    }

    public /* synthetic */ ShareFeedContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getLinkCaption() {
        return this.linkCaption;
    }

    @Nullable
    public final String getLinkDescription() {
        return this.linkDescription;
    }

    @Nullable
    public final String getLinkName() {
        return this.linkName;
    }

    @Nullable
    public final String getMediaSource() {
        return this.mediaSource;
    }

    @Nullable
    public final String getPicture() {
        return this.picture;
    }

    @Nullable
    public final String getToId() {
        return this.toId;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeString(this.toId);
        r2.writeString(this.link);
        r2.writeString(this.linkName);
        r2.writeString(this.linkCaption);
        r2.writeString(this.linkDescription);
        r2.writeString(this.picture);
        r2.writeString(this.mediaSource);
    }
}
