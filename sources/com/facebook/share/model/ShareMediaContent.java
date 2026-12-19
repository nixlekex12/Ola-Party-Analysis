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

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ShareMediaContent extends ShareContent<ShareMediaContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareMediaContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @NotNull
    private final List<ShareMedia<?, ?>> media;

    @Metadata
    public static final class a extends ShareContent.a<ShareMediaContent, a> {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareMediaContent> {
        b() {
        }

        @NotNull
        public ShareMediaContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new ShareMediaContent(r2);
        }

        @NotNull
        public ShareMediaContent[] b(int r1) {
            return new ShareMediaContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareMediaContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareMediaContent[] newArray(int r1) {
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

    public ShareMediaContent(@NotNull Parcel r5) {
        Intrinsics.checkNotNullParameter(r5, "source");
        super(r5);
        Parcelable[] r6 = r5.readParcelableArray(ShareMedia.class.getClassLoader());
        if (r6 != null) goto L5;
        List<ShareMedia<?, ?>> r7 = null;
    L12:
        if (r7 != null) goto L14;
        r7 = r.m();
    L14:
        this.media = r7;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        int r1 = r6.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        ShareMedia r3 = (ShareMedia) r6[r2];
        if (r3 == null) goto L10;
        r0.add(r3);
    L10:
        r2 = r2 + 1;
        goto L6
    L11:
        r7 = r0;
        goto L12
    }

    private ShareMediaContent(a r1) {
        super(r1);
        throw null;
    }

    public /* synthetic */ ShareMediaContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final List<ShareMedia<?, ?>> getMedia() {
        return this.media;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "out");
        super.writeToParcel(r3, r4);
        Object[] r0 = this.media.toArray(new ShareMedia[0]);
        if (r0 == null) goto L7;
        r3.writeParcelableArray((Parcelable[]) r0, r4);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
