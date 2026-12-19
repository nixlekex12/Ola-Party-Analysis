package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.internal.z0;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareVideoContent;
import com.huawei.hms.api.FailedBinderCallBack;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final Bundle a(ShareLinkContent r1, boolean r2) {
        return d(r1, r2);
    }

    private final Bundle b(SharePhotoContent r1, List<String> r2, boolean r3) {
        Bundle r4 = d(r1, r3);
        r4.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList(r2));
        return r4;
    }

    @JvmStatic
    @Nullable
    public static final Bundle c(@NotNull UUID r1, @NotNull ShareContent<?, ?> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, FailedBinderCallBack.CALLER_ID);
        Intrinsics.checkNotNullParameter(r2, "shareContent");
        if ((r2 instanceof ShareLinkContent) == false) goto L6;
        return a.a((ShareLinkContent) r2, r3);
    L6:
        if ((r2 instanceof SharePhotoContent) == false) goto L11;
        h r0 = h.a;
        SharePhotoContent r4 = (SharePhotoContent) r2;
        List<String> r5 = h.i(r4, r1);
        if (r5 != null) goto L14;
        r5 = r.m();
    L14:
        return a.b(r4, r5, r3);
    L11:
        boolean r6 = r2 instanceof ShareVideoContent;
        return null;
    }

    private final Bundle d(ShareContent<?, ?> r4, boolean r5) {
        Bundle r0 = new Bundle();
        z0 r1 = z0.a;
        z0.t0(r0, "com.facebook.platform.extra.LINK", r4.getContentUrl());
        z0.s0(r0, "com.facebook.platform.extra.PLACE", r4.getPlaceId());
        z0.s0(r0, "com.facebook.platform.extra.REF", r4.getRef());
        r0.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", r5);
        List<String> r6 = r4.getPeopleIds();
        if (r6 != null) goto L5;
    L8:
        boolean r7 = true;
    L9:
        if (r7 == true) goto L11;
        r0.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList(r6));
    L11:
        return r0;
    L5:
        if (r6.isEmpty() == true) goto L8;
        r7 = false;
        goto L9
    }
}
