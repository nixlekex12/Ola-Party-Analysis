package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class SharePhoto extends ShareMedia<SharePhoto, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SharePhoto> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final Bitmap bitmap;

    @Nullable
    private final String caption;

    @Nullable
    private final Uri imageUrl;

    @NotNull
    private final ShareMedia.Type mediaType;
    private final boolean userGenerated;

    @Metadata
    public static final class a extends ShareMedia.a<SharePhoto, a> {

        @NotNull
        public static final C0336a g = null;

        @Nullable
        private Bitmap c;

        @Nullable
        private Uri d;
        private boolean e;

        @Nullable
        private String f;

        /* JADX INFO: renamed from: com.facebook.share.model.SharePhoto$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0336a {
            private C0336a() {
            }

            public /* synthetic */ C0336a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final List<SharePhoto> a(@NotNull Parcel r4) {
                Intrinsics.checkNotNullParameter(r4, "parcel");
                List<ShareMedia<?, ?>> r5 = ShareMedia.a.b.a(r4);
                ArrayList r0 = new ArrayList();
                Iterator<T> r6 = r5.iterator();
            L4:
                if (r6.hasNext() == false) goto L8;
                Object r1 = r6.next();
                if ((r1 instanceof SharePhoto) == false) goto L4;
                r0.add(r1);
                goto L4
            L8:
                return r0;
            }

            public final void b(@NotNull Parcel r2, int r3, @NotNull List<SharePhoto> r4) {
                Intrinsics.checkNotNullParameter(r2, "out");
                Intrinsics.checkNotNullParameter(r4, "photos");
                Object[] r5 = r4.toArray(new SharePhoto[0]);
                if (r5 == null) goto L7;
                r2.writeParcelableArray((SharePhoto[]) r5, r3);
                return;
            L7:
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }

        static {
            g = new C0336a(null);
        }

        public a() {
        }

        @NotNull
        public SharePhoto d() {
            return new SharePhoto(this, null);
        }

        @Nullable
        public final Bitmap e() {
            return this.c;
        }

        @Nullable
        public final String f() {
            return this.f;
        }

        @Nullable
        public final Uri g() {
            return this.d;
        }

        public final boolean h() {
            return this.e;
        }

        @NotNull
        public a i(@Nullable SharePhoto r3) {
            if (r3 != null) goto L5;
            return this;
        L5:
            return ((a) super.b(r3)).k(r3.getBitmap()).m(r3.getImageUrl()).n(r3.getUserGenerated()).l(r3.getCaption());
        }

        @NotNull
        public final a j(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return i((SharePhoto) r2.readParcelable(SharePhoto.class.getClassLoader()));
        }

        @NotNull
        public final a k(@Nullable Bitmap r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a l(@Nullable String r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final a m(@Nullable Uri r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final a n(boolean r1) {
            this.e = r1;
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<SharePhoto> {
        b() {
        }

        @NotNull
        public SharePhoto a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new SharePhoto(r2);
        }

        @NotNull
        public SharePhoto[] b(int r1) {
            return new SharePhoto[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SharePhoto createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SharePhoto[] newArray(int r1) {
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

    public SharePhoto(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.mediaType = ShareMedia.Type.PHOTO;
        this.bitmap = (Bitmap) r2.readParcelable(Bitmap.class.getClassLoader());
        this.imageUrl = (Uri) r2.readParcelable(Uri.class.getClassLoader());
        if (r2.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.userGenerated = r0;
        this.caption = r2.readString();
        return;
    L5:
        r0 = false;
        goto L6
    }

    private SharePhoto(a r2) {
        super(r2);
        this.mediaType = ShareMedia.Type.PHOTO;
        this.bitmap = r2.e();
        this.imageUrl = r2.g();
        this.userGenerated = r2.h();
        this.caption = r2.f();
    }

    public /* synthetic */ SharePhoto(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Nullable
    public final String getCaption() {
        return this.caption;
    }

    @Nullable
    public final Uri getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.facebook.share.model.ShareMedia
    @NotNull
    public ShareMedia.Type getMediaType() {
        return this.mediaType;
    }

    public final boolean getUserGenerated() {
        return this.userGenerated;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeParcelable(this.bitmap, 0);
        r2.writeParcelable(this.imageUrl, 0);
        r2.writeByte(this.userGenerated ? 1 : 0);
        r2.writeString(this.caption);
    }
}
