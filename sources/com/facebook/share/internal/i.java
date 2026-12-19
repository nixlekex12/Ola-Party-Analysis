package com.facebook.share.internal;

import android.annotation.SuppressLint;
import android.os.Bundle;
import com.facebook.internal.z0;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @JvmStatic
    @NotNull
    public static final Bundle a(@NotNull ShareLinkContent r3) {
        Intrinsics.checkNotNullParameter(r3, "shareLinkContent");
        Bundle r0 = c(r3);
        z0 r1 = z0.a;
        z0.t0(r0, "href", r3.getContentUrl());
        z0.s0(r0, "quote", r3.getQuote());
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final Bundle b(@NotNull SharePhotoContent r3) {
        Intrinsics.checkNotNullParameter(r3, "sharePhotoContent");
        Bundle r0 = c(r3);
        List<SharePhoto> r4 = r3.getPhotos();
        if (r4 != null) goto L5;
        r4 = r.m();
    L5:
        ArrayList r1 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        r1.add(String.valueOf(((SharePhoto) r5.next()).getImageUrl()));
        goto L7
    L9:
        Object[] r6 = r1.toArray(new String[0]);
        if (r6 == null) goto L14;
        r0.putStringArray("media", (String[]) r6);
        return r0;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @JvmStatic
    @NotNull
    public static final Bundle c(@NotNull ShareContent<?, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "shareContent");
        Bundle r0 = new Bundle();
        z0 r1 = z0.a;
        ShareHashtag r3 = r2.getShareHashtag();
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        z0.s0(r0, "hashtag", r4);
        return r0;
    L5:
        r4 = r3.getHashtag();
        goto L6
    }

    @JvmStatic
    @NotNull
    public static final Bundle d(@NotNull ShareFeedContent r3) {
        Intrinsics.checkNotNullParameter(r3, "shareFeedContent");
        Bundle r0 = new Bundle();
        z0 r1 = z0.a;
        z0.s0(r0, RemoteMessageConst.TO, r3.getToId());
        z0.s0(r0, "link", r3.getLink());
        z0.s0(r0, "picture", r3.getPicture());
        z0.s0(r0, "source", r3.getMediaSource());
        z0.s0(r0, "name", r3.getLinkName());
        z0.s0(r0, "caption", r3.getLinkCaption());
        z0.s0(r0, "description", r3.getLinkDescription());
        return r0;
    }

    @JvmStatic
    @SuppressLint({"DeprecatedMethod"})
    @NotNull
    public static final Bundle e(@NotNull ShareLinkContent r3) {
        Intrinsics.checkNotNullParameter(r3, "shareLinkContent");
        Bundle r0 = new Bundle();
        z0 r1 = z0.a;
        z0.s0(r0, "link", z0.Q(r3.getContentUrl()));
        z0.s0(r0, "quote", r3.getQuote());
        ShareHashtag r4 = r3.getShareHashtag();
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        z0.s0(r0, "hashtag", r5);
        return r0;
    L5:
        r5 = r4.getHashtag();
        goto L6
    }
}
