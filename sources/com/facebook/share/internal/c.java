package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.z0;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final Bundle a(ShareCameraEffectContent r3, Bundle r4, boolean r5) {
        Bundle r6 = h(r3, r5);
        z0 r0 = z0.a;
        z0.s0(r6, "effect_id", r3.getEffectId());
        if (r4 == null) goto L12;
        r6.putBundle("effect_textures", r4);
    L12:
        a r7 = a.a;     // Catch: JSONException -> L9
        JSONObject r8 = a.a(r3.getArguments());     // Catch: JSONException -> L9
        if (r8 == null) goto L8;
        z0.s0(r6, "effect_arguments", r8.toString());     // Catch: JSONException -> L9
    L8:
        return r6;
    L9:
        e = move-exception;
        throw new FacebookException(Intrinsics.o("Unable to create a JSON Object from the provided CameraEffectArguments: ", e.getMessage()));
    }

    private final Bundle b(ShareLinkContent r3, boolean r4) {
        Bundle r5 = h(r3, r4);
        z0 r0 = z0.a;
        z0.s0(r5, "QUOTE", r3.getQuote());
        z0.t0(r5, "MESSENGER_LINK", r3.getContentUrl());
        z0.t0(r5, "TARGET_DISPLAY", r3.getContentUrl());
        return r5;
    }

    private final Bundle c(ShareMediaContent r1, List<Bundle> r2, boolean r3) {
        Bundle r4 = h(r1, r3);
        r4.putParcelableArrayList("MEDIA", new ArrayList(r2));
        return r4;
    }

    private final Bundle d(SharePhotoContent r1, List<String> r2, boolean r3) {
        Bundle r4 = h(r1, r3);
        r4.putStringArrayList("PHOTOS", new ArrayList(r2));
        return r4;
    }

    private final Bundle e(ShareStoryContent r2, Bundle r3, Bundle r4, boolean r5) {
        Bundle r6 = h(r2, r5);
        if (r3 == null) goto L5;
        r6.putParcelable("bg_asset", r3);
    L5:
        if (r4 == null) goto L7;
        r6.putParcelable("interactive_asset_uri", r4);
    L7:
        List<String> r7 = r2.getBackgroundColorList();
        if (r7 != null) goto L10;
    L13:
        boolean r8 = true;
    L14:
        if (r8 == true) goto L16;
        r6.putStringArrayList("top_background_color_list", new ArrayList(r7));
    L16:
        z0 r9 = z0.a;
        z0.s0(r6, "content_url", r2.getAttributionLink());
        return r6;
    L10:
        if (r7.isEmpty() == true) goto L13;
        r8 = false;
        goto L14
    }

    private final Bundle f(ShareVideoContent r3, String r4, boolean r5) {
        Bundle r6 = h(r3, r5);
        z0 r0 = z0.a;
        z0.s0(r6, "TITLE", r3.getContentTitle());
        z0.s0(r6, "DESCRIPTION", r3.getContentDescription());
        z0.s0(r6, "VIDEO", r4);
        return r6;
    }

    @JvmStatic
    @Nullable
    public static final Bundle g(@NotNull UUID r2, @NotNull ShareContent<?, ?> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, FailedBinderCallBack.CALLER_ID);
        Intrinsics.checkNotNullParameter(r3, "shareContent");
        if ((r3 instanceof ShareLinkContent) == false) goto L6;
        return a.b((ShareLinkContent) r3, r4);
    L6:
        if ((r3 instanceof SharePhotoContent) == false) goto L12;
        h r0 = h.a;
        SharePhotoContent r5 = (SharePhotoContent) r3;
        List<String> r6 = h.i(r5, r2);
        if (r6 != null) goto L29;
        r6 = r.m();
    L29:
        return a.d(r5, r6, r4);
    L12:
        if ((r3 instanceof ShareVideoContent) == false) goto L15;
        h r1 = h.a;
        ShareVideoContent r7 = (ShareVideoContent) r3;
        String r8 = h.o(r7, r2);
        return a.f(r7, r8, r4);
    L15:
        if ((r3 instanceof ShareMediaContent) == false) goto L21;
        h r9 = h.a;
        ShareMediaContent r10 = (ShareMediaContent) r3;
        List<Bundle> r11 = h.g(r10, r2);
        if (r11 != null) goto L31;
        r11 = r.m();
    L31:
        return a.c(r10, r11, r4);
    L21:
        if ((r3 instanceof ShareCameraEffectContent) == false) goto L24;
        h r12 = h.a;
        ShareCameraEffectContent r13 = (ShareCameraEffectContent) r3;
        Bundle r14 = h.m(r13, r2);
        return a.a(r13, r14, r4);
    L24:
        if ((r3 instanceof ShareStoryContent) == false) goto L26;
        h r15 = h.a;
        ShareStoryContent r16 = (ShareStoryContent) r3;
        Bundle r17 = h.f(r16, r2);
        Bundle r18 = h.l(r16, r2);
        return a.e(r16, r17, r18, r4);
    L26:
        return null;
    }

    private final Bundle h(ShareContent<?, ?> r4, boolean r5) {
        Bundle r0 = new Bundle();
        z0 r1 = z0.a;
        z0.t0(r0, "LINK", r4.getContentUrl());
        z0.s0(r0, "PLACE", r4.getPlaceId());
        z0.s0(r0, "PAGE", r4.getPageId());
        z0.s0(r0, "REF", r4.getRef());
        z0.s0(r0, "REF", r4.getRef());
        r0.putBoolean("DATA_FAILURES_FATAL", r5);
        List<String> r6 = r4.getPeopleIds();
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
        r0.putStringArrayList("FRIENDS", new ArrayList(r6));
    L11:
        ShareHashtag r7 = r4.getShareHashtag();
        if (r7 != null) goto L14;
        String r8 = null;
    L15:
        z0.s0(r0, "HASHTAG", r8);
        return r0;
    L14:
        r8 = r7.getHashtag();
        goto L15
    L5:
        if (r6.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }
}
