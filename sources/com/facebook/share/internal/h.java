package com.facebook.share.internal;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.appevents.c0;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.o0;
import com.facebook.internal.q0;
import com.facebook.internal.z0;
import com.facebook.l;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.w;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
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
public final class h {

    @NotNull
    public static final h a = null;

    @Metadata
    public static final class a extends d {
        final /* synthetic */ l<com.facebook.share.a> b;

        a(l<com.facebook.share.a> r1) {
            this.b = r1;
            super(r1);
        }

        @Override // com.facebook.share.internal.d
        public void a(@NotNull com.facebook.internal.a r2) {
            Intrinsics.checkNotNullParameter(r2, "appCall");
            h r3 = h.a;
            h.q(this.b);
        }

        @Override // com.facebook.share.internal.d
        public void b(@NotNull com.facebook.internal.a r2, @NotNull FacebookException r3) {
            Intrinsics.checkNotNullParameter(r2, "appCall");
            Intrinsics.checkNotNullParameter(r3, "error");
            h r4 = h.a;
            h.r(this.b, r3);
        }

        @Override // com.facebook.share.internal.d
        public void c(@NotNull com.facebook.internal.a r3, @Nullable Bundle r4) {
            Intrinsics.checkNotNullParameter(r3, "appCall");
            if (r4 == null) goto L15;
            String r5 = h.h(r4);
            if (r5 != null) goto L7;
        L13:
            h.s(this.b, h.j(r4));
            return;
        L7:
            if (kotlin.text.h.z("post", r5, true) == true) goto L13;
            if (kotlin.text.h.z("cancel", r5, true) == false) goto L12;
            h.q(this.b);
            return;
        L12:
            h.r(this.b, new FacebookException("UnknownError"));
            return;
        }
    }

    static {
        a = new h();
    }

    private h() {
    }

    public static /* synthetic */ boolean a(int r0, l r1, int r2, Intent r3) {
        return x(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean b(int r0, int r1, Intent r2) {
        return z(r0, r1, r2);
    }

    private final com.facebook.internal.a c(int r1, int r2, Intent r3) {
        UUID r4 = q0.r(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return com.facebook.internal.a.d.b(r4, r1);
    }

    private final o0.a d(UUID r1, Uri r2, Bitmap r3) {
        if (r3 != null) goto L8;
        if (r2 != null) goto L9;
        return null;
    L9:
        return o0.e(r1, r2);
    L8:
        return o0.d(r1, r3);
    }

    private final o0.a e(UUID r4, ShareMedia<?, ?> r5) {
        Uri r1 = null;
        Bitmap r2 = null;
        if ((r5 instanceof SharePhoto) == false) goto L7;
        SharePhoto r6 = (SharePhoto) r5;
        r2 = r6.getBitmap();
        Uri r7 = r6.getImageUrl();
    L5:
        Bitmap r3 = r2;
        r1 = r7;
        Bitmap r8 = r3;
    L11:
        return d(r4, r1, r8);
    L7:
        if ((r5 instanceof ShareVideo) == false) goto L9;
        r7 = ((ShareVideo) r5).getLocalUrl();
        goto L5
    L9:
        r8 = null;
        goto L11
    }

    @JvmStatic
    @Nullable
    public static final Bundle f(@Nullable ShareStoryContent r2, @NotNull UUID r3) {
        Intrinsics.checkNotNullParameter(r3, "appCallId");
        Bundle r0 = null;
        if (r2 != null) goto L5;
    L14:
        return r0;
    L5:
        if (r2.getBackgroundAsset() == null) goto L14;
        ShareMedia<?, ?> r4 = r2.getBackgroundAsset();
        o0.a r5 = a.e(r3, r4);
        if (r5 != null) goto L10;
        return null;
    L10:
        r0 = new Bundle();
        r0.putString("type", r4.getMediaType().name());
        r0.putString("uri", r5.b());
        String r6 = n(r5.e());
        if (r6 == null) goto L13;
        z0.s0(r0, "extension", r6);
    L13:
        o0 r7 = o0.a;
        o0.a(r.e(r5));
        goto L14
    }

    @JvmStatic
    @Nullable
    public static final List<Bundle> g(@Nullable ShareMediaContent r7, @NotNull UUID r8) {
        Intrinsics.checkNotNullParameter(r8, "appCallId");
        if (r7 != null) goto L5;
        List<ShareMedia<?, ?>> r9 = null;
    L6:
        if (r9 != null) goto L8;
        return null;
    L8:
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L10:
        if (r10.hasNext() == false) goto L17;
        ShareMedia<?, ?> r3 = (ShareMedia) r10.next();
        o0.a r4 = a.e(r8, r3);
        if (r4 != null) goto L14;
        Bundle r5 = null;
    L15:
        if (r5 == null) goto L10;
        r2.add(r5);
        goto L10
    L14:
        r1.add(r4);
        r5 = new Bundle();
        r5.putString("type", r3.getMediaType().name());
        r5.putString("uri", r4.b());
        goto L15
    L17:
        o0.a(r1);
        return r2;
    L5:
        r9 = r7.getMedia();
        goto L6
    }

    @JvmStatic
    @Nullable
    public static final String h(@NotNull Bundle r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
        String r0 = "completionGesture";
        if (r2.containsKey("completionGesture") == true) goto L7;
        r0 = "com.facebook.platform.extra.COMPLETION_GESTURE";
    L7:
        return r2.getString(r0);
    }

    @JvmStatic
    @Nullable
    public static final List<String> i(@Nullable SharePhotoContent r3, @NotNull UUID r4) {
        Intrinsics.checkNotNullParameter(r4, "appCallId");
        if (r3 != null) goto L5;
        List<SharePhoto> r5 = null;
    L6:
        if (r5 != null) goto L8;
        return null;
    L8:
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L14;
        o0.a r1 = a.e(r4, (SharePhoto) r6.next());
        if (r1 == null) goto L10;
        r0.add(r1);
        goto L10
    L14:
        ArrayList r7 = new ArrayList(r.w(r0, 10));
        Iterator r8 = r0.iterator();
    L16:
        if (r8.hasNext() == false) goto L18;
        r7.add(((o0.a) r8.next()).b());
        goto L16
    L18:
        o0.a(r0);
        return r7;
    L5:
        r5 = r3.getPhotos();
        goto L6
    }

    @JvmStatic
    @Nullable
    public static final String j(@NotNull Bundle r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
        if (r2.containsKey("postId") == true) goto L5;
        String r0 = "com.facebook.platform.extra.POST_ID";
        if (r2.containsKey("com.facebook.platform.extra.POST_ID") == true) goto L11;
        r0 = "post_id";
    L11:
        return r2.getString(r0);
    L5:
        return r2.getString("postId");
    }

    @JvmStatic
    @NotNull
    public static final d k(@Nullable l<com.facebook.share.a> r1) {
        return new a(r1);
    }

    @JvmStatic
    @Nullable
    public static final Bundle l(@Nullable ShareStoryContent r3, @NotNull UUID r4) {
        Intrinsics.checkNotNullParameter(r4, "appCallId");
        if (r3 != null) goto L5;
    L15:
        return null;
    L5:
        if (r3.getStickerAsset() == null) goto L15;
        new ArrayList().add(r3.getStickerAsset());
        o0.a r5 = a.e(r4, r3.getStickerAsset());
        if (r5 != null) goto L10;
        return null;
    L10:
        Bundle r6 = new Bundle();
        r6.putString("uri", r5.b());
        String r0 = n(r5.e());
        if (r0 == null) goto L13;
        z0.s0(r6, "extension", r0);
    L13:
        o0 r1 = o0.a;
        o0.a(r.e(r5));
        return r6;
    }

    @JvmStatic
    @Nullable
    public static final Bundle m(@Nullable ShareCameraEffectContent r7, @NotNull UUID r8) {
        Intrinsics.checkNotNullParameter(r8, "appCallId");
        if (r7 != null) goto L5;
        CameraEffectTextures r9 = null;
    L6:
        if (r9 != null) goto L8;
        return null;
    L8:
        Bundle r0 = new Bundle();
        ArrayList r1 = new ArrayList();
        Iterator<String> r2 = r9.keySet().iterator();
    L10:
        if (r2.hasNext() == false) goto L14;
        String r3 = r2.next();
        o0.a r4 = a.d(r8, r9.getTextureUri(r3), r9.getTextureBitmap(r3));
        if (r4 == null) goto L10;
        r1.add(r4);
        r0.putString(r3, r4.b());
        goto L10
    L14:
        o0.a(r1);
        return r0;
    L5:
        r9 = r7.getTextures();
        goto L6
    }

    @JvmStatic
    @Nullable
    public static final String n(@Nullable Uri r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        String r8 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "uri.toString()");
        int r1 = kotlin.text.h.m0(r8, '.', 0, false, 6, null);
        if (r1 == (-1)) goto L10;
        String r0 = r8.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r0, "(this as java.lang.String).substring(startIndex)");
        return r0;
    L10:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String o(@Nullable ShareVideoContent r1, @NotNull UUID r2) {
        Intrinsics.checkNotNullParameter(r2, "appCallId");
        if (r1 != null) goto L5;
    L4:
        Uri r3 = null;
    L9:
        if (r3 != null) goto L11;
        return null;
    L11:
        o0.a r4 = o0.e(r2, r3);
        o0.a(r.e(r4));
        return r4.b();
    L5:
        ShareVideo r5 = r1.getVideo();
        if (r5 == null) goto L4;
        r3 = r5.getLocalUrl();
        goto L9
    }

    @JvmStatic
    public static final boolean p(int r2, int r3, @Nullable Intent r4, @Nullable d r5) {
        com.facebook.internal.a r6 = a.c(r2, r3, r4);
        if (r6 != null) goto L6;
        return false;
    L6:
        o0 r7 = o0.a;
        o0.c(r6.c());
        if (r5 != null) goto L9;
        return true;
    L9:
        Bundle r0 = null;
        if (r4 == null) goto L12;
        FacebookException r1 = q0.t(q0.s(r4));
    L13:
        if (r1 != null) goto L15;
        if (r4 == null) goto L20;
        r0 = q0.A(r4);
    L20:
        r5.c(r6, r0);
    L21:
        return true;
    L15:
        if ((r1 instanceof FacebookOperationCanceledException) == false) goto L17;
        r5.a(r6);
        goto L21
    L17:
        r5.b(r6, r1);
        goto L21
    L12:
        r1 = null;
        goto L13
    }

    @JvmStatic
    public static final void q(@Nullable l<com.facebook.share.a> r3) {
        a.t("cancelled", null);
        if (r3 == null) goto L7;
        r3.onCancel();
        return;
    }

    @JvmStatic
    public static final void r(@Nullable l<com.facebook.share.a> r3, @NotNull FacebookException r4) {
        Intrinsics.checkNotNullParameter(r4, "ex");
        a.t("error", r4.getMessage());
        if (r3 == null) goto L7;
        r3.a(r4);
        return;
    }

    @JvmStatic
    public static final void s(@Nullable l<com.facebook.share.a> r3, @Nullable String r4) {
        a.t("succeeded", null);
        if (r3 == null) goto L7;
        r3.onSuccess(new com.facebook.share.a(r4));
        return;
    }

    private final void t(String r4, String r5) {
        c0 r1 = new c0(w.l());
        Bundle r0 = new Bundle();
        r0.putString("fb_share_dialog_outcome", r4);
        if (r5 == null) goto L5;
        r0.putString("error_message", r5);
    L5:
        r1.g("fb_share_dialog_result", r0);
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest u(@Nullable AccessToken r11, @NotNull Uri r12, @Nullable GraphRequest.b r13) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(r12, "imageUri");
        String r0 = r12.getPath();
        if (z0.c0(r12) == false) goto L8;
        if (r0 == null) goto L8;
        return v(r11, new File(r0), r13);
    L8:
        if (z0.Z(r12) == false) goto L12;
        GraphRequest.ParcelableResourceWithMimeType r1 = new GraphRequest.ParcelableResourceWithMimeType(r12, "image/png");
        Bundle r5 = new Bundle(1);
        r5.putParcelable("file", r1);
        return new GraphRequest(r11, "me/staging_resources", r5, HttpMethod.POST, r13, null, 32, null);
    L12:
        throw new FacebookException("The image Uri must be either a file:// or content:// Uri");
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest v(@Nullable AccessToken r11, @Nullable File r12, @Nullable GraphRequest.b r13) throws FileNotFoundException {
        GraphRequest.ParcelableResourceWithMimeType r0 = new GraphRequest.ParcelableResourceWithMimeType(ParcelFileDescriptor.open(r12, 268435456), "image/png");
        Bundle r5 = new Bundle(1);
        r5.putParcelable("file", r0);
        return new GraphRequest(r11, "me/staging_resources", r5, HttpMethod.POST, r13, null, 32, null);
    }

    @JvmStatic
    public static final void w(final int r1, @Nullable com.facebook.i r2, @Nullable final l<com.facebook.share.a> r3) {
        if ((r2 instanceof CallbackManagerImpl) == false) goto L7;
        ((CallbackManagerImpl) r2).b(r1, new g(r1, r3));
        return;
    L7:
        throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
    }

    private static final boolean x(int r0, l r1, int r2, Intent r3) {
        return p(r0, r2, r3, k(r1));
    }

    @JvmStatic
    public static final void y(final int r2) {
        CallbackManagerImpl.b.c(r2, new f(r2));
    }

    private static final boolean z(int r1, int r2, Intent r3) {
        return p(r1, r2, r3, k(null));
    }
}
