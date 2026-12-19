package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareContent.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class ShareContent<M extends ShareContent<M, B>, B extends a<M, B>> implements ShareModel {

    @Nullable
    private final Uri contentUrl;

    @Nullable
    private final String pageId;

    @Nullable
    private final List<String> peopleIds;

    @Nullable
    private final String placeId;

    @Nullable
    private final String ref;

    @Nullable
    private final ShareHashtag shareHashtag;

    @Metadata
    public static abstract class a<M extends ShareContent<M, B>, B extends a<M, B>> {

        @Nullable
        private Uri a;

        @Nullable
        private List<String> b;

        @Nullable
        private String c;

        @Nullable
        private String d;

        @Nullable
        private String e;

        @Nullable
        private ShareHashtag f;

        public a() {
        }

        @Nullable
        public final Uri a() {
            return this.a;
        }

        @Nullable
        public final ShareHashtag b() {
            return this.f;
        }

        @Nullable
        public final String c() {
            return this.d;
        }

        @Nullable
        public final List<String> d() {
            return this.b;
        }

        @Nullable
        public final String e() {
            return this.c;
        }

        @Nullable
        public final String f() {
            return this.e;
        }

        @NotNull
        public B g(@Nullable M r3) {
            if (r3 != null) goto L5;
            return this;
        L5:
            return (B) h(r3.getContentUrl()).j(r3.getPeopleIds()).k(r3.getPlaceId()).i(r3.getPageId()).l(r3.getRef()).m(r3.getShareHashtag());
        }

        @NotNull
        public final B h(@Nullable Uri r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final B i(@Nullable String r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final B j(@Nullable List<String> r1) {
            if (r1 != null) goto L4;
            List<String> r2 = null;
        L5:
            this.b = r2;
            return this;
        L4:
            r2 = Collections.unmodifiableList(r1);
            goto L5
        }

        @NotNull
        public final B k(@Nullable String r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final B l(@Nullable String r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final B m(@Nullable ShareHashtag r1) {
            this.f = r1;
            return this;
        }
    }

    protected ShareContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.contentUrl = (Uri) r2.readParcelable(Uri.class.getClassLoader());
        this.peopleIds = readUnmodifiableStringList(r2);
        this.placeId = r2.readString();
        this.pageId = r2.readString();
        this.ref = r2.readString();
        this.shareHashtag = new ShareHashtag.a().d(r2).a();
    }

    protected ShareContent(@NotNull a<M, B> r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        this.contentUrl = r2.a();
        this.peopleIds = r2.d();
        this.placeId = r2.e();
        this.pageId = r2.c();
        this.ref = r2.f();
        this.shareHashtag = r2.b();
    }

    private final List<String> readUnmodifiableStringList(Parcel r2) {
        ArrayList r0 = new ArrayList();
        r2.readStringList(r0);
        if (r0.isEmpty() == false) goto L6;
        return null;
    L6:
        return Collections.unmodifiableList(r0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Uri getContentUrl() {
        return this.contentUrl;
    }

    @Nullable
    public final String getPageId() {
        return this.pageId;
    }

    @Nullable
    public final List<String> getPeopleIds() {
        return this.peopleIds;
    }

    @Nullable
    public final String getPlaceId() {
        return this.placeId;
    }

    @Nullable
    public final String getRef() {
        return this.ref;
    }

    @Nullable
    public final ShareHashtag getShareHashtag() {
        return this.shareHashtag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        r2.writeParcelable(this.contentUrl, 0);
        r2.writeStringList(this.peopleIds);
        r2.writeString(this.placeId);
        r2.writeString(this.pageId);
        r2.writeString(this.ref);
        r2.writeParcelable(this.shareHashtag, 0);
    }
}
