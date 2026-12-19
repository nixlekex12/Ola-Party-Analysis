package com.facebook.share.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookException;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.w;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final c b = null;

    @NotNull
    private static final c c = null;

    @NotNull
    private static final c d = null;

    @NotNull
    private static final c e = null;

    @Metadata
    private static final class a extends c {
        public a() {
        }

        @Override // com.facebook.share.internal.e.c
        public void b(@NotNull ShareLinkContent r2) {
            Intrinsics.checkNotNullParameter(r2, "linkContent");
            z0 r0 = z0.a;
            if (z0.e0(r2.getQuote()) == false) goto L6;
            return;
        L6:
            throw new FacebookException("Cannot share link content with quote using the share api");
        }

        @Override // com.facebook.share.internal.e.c
        public void d(@NotNull ShareMediaContent r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaContent");
            throw new FacebookException("Cannot share ShareMediaContent using the share api");
        }

        @Override // com.facebook.share.internal.e.c
        public void e(@NotNull SharePhoto r2) {
            Intrinsics.checkNotNullParameter(r2, "photo");
            e.e(e.a, r2, this);
        }

        @Override // com.facebook.share.internal.e.c
        public void i(@NotNull ShareVideoContent r2) {
            Intrinsics.checkNotNullParameter(r2, "videoContent");
            z0 r0 = z0.a;
            if (z0.e0(r2.getPlaceId()) == false) goto L14;
            if (z0.f0(r2.getPeopleIds()) == false) goto L12;
            if (z0.e0(r2.getRef()) == false) goto L10;
            return;
        L10:
            throw new FacebookException("Cannot share video content with referrer URL using the share api");
        L12:
            throw new FacebookException("Cannot share video content with people IDs using the share api");
        L14:
            throw new FacebookException("Cannot share video content with place IDs using the share api");
        }
    }

    @Metadata
    private static final class b extends c {
        public b() {
        }

        @Override // com.facebook.share.internal.e.c
        public void g(@Nullable ShareStoryContent r2) {
            e.h(e.a, r2, this);
        }
    }

    @Metadata
    public static class c {
        public c() {
        }

        public void a(@NotNull ShareCameraEffectContent r2) {
            Intrinsics.checkNotNullParameter(r2, "cameraEffectContent");
            e.a(e.a, r2);
        }

        public void b(@NotNull ShareLinkContent r2) {
            Intrinsics.checkNotNullParameter(r2, "linkContent");
            e.b(e.a, r2, this);
        }

        public void c(@NotNull ShareMedia<?, ?> r2) {
            Intrinsics.checkNotNullParameter(r2, "medium");
            e.s(r2, this);
        }

        public void d(@NotNull ShareMediaContent r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaContent");
            e.c(e.a, r2, this);
        }

        public void e(@NotNull SharePhoto r2) {
            Intrinsics.checkNotNullParameter(r2, "photo");
            e.f(e.a, r2, this);
        }

        public void f(@NotNull SharePhotoContent r2) {
            Intrinsics.checkNotNullParameter(r2, "photoContent");
            e.d(e.a, r2, this);
        }

        public void g(@Nullable ShareStoryContent r2) {
            e.h(e.a, r2, this);
        }

        public void h(@Nullable ShareVideo r2) {
            e.i(e.a, r2, this);
        }

        public void i(@NotNull ShareVideoContent r2) {
            Intrinsics.checkNotNullParameter(r2, "videoContent");
            e.j(e.a, r2, this);
        }
    }

    @Metadata
    private static final class d extends c {
        public d() {
        }

        @Override // com.facebook.share.internal.e.c
        public void d(@NotNull ShareMediaContent r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaContent");
            throw new FacebookException("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // com.facebook.share.internal.e.c
        public void e(@NotNull SharePhoto r2) {
            Intrinsics.checkNotNullParameter(r2, "photo");
            e.g(e.a, r2, this);
        }

        @Override // com.facebook.share.internal.e.c
        public void i(@NotNull ShareVideoContent r2) {
            Intrinsics.checkNotNullParameter(r2, "videoContent");
            throw new FacebookException("Cannot share ShareVideoContent via web sharing dialogs");
        }
    }

    static {
        a = new e();
        b = new d();
        c = new c();
        d = new a();
        e = new b();
    }

    private e() {
    }

    private final void A(ShareVideoContent r2, c r3) {
        r3.h(r2.getVideo());
        SharePhoto r4 = r2.getPreviewPhoto();
        if (r4 == null) goto L6;
        r3.e(r4);
        return;
    }

    public static final /* synthetic */ void a(e r0, ShareCameraEffectContent r1) {
        r0.l(r1);
    }

    public static final /* synthetic */ void b(e r0, ShareLinkContent r1, c r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ void c(e r0, ShareMediaContent r1, c r2) {
        r0.r(r1, r2);
    }

    public static final /* synthetic */ void d(e r0, SharePhotoContent r1, c r2) {
        r0.u(r1, r2);
    }

    public static final /* synthetic */ void e(e r0, SharePhoto r1, c r2) {
        r0.v(r1, r2);
    }

    public static final /* synthetic */ void f(e r0, SharePhoto r1, c r2) {
        r0.w(r1, r2);
    }

    public static final /* synthetic */ void g(e r0, SharePhoto r1, c r2) {
        r0.x(r1, r2);
    }

    public static final /* synthetic */ void h(e r0, ShareStoryContent r1, c r2) {
        r0.y(r1, r2);
    }

    public static final /* synthetic */ void i(e r0, ShareVideo r1, c r2) {
        r0.z(r1, r2);
    }

    public static final /* synthetic */ void j(e r0, ShareVideoContent r1, c r2) {
        r0.A(r1, r2);
    }

    private final void k(ShareContent<?, ?> r2, c r3) throws FacebookException {
        if (r2 == null) goto L23;
        if ((r2 instanceof ShareLinkContent) == false) goto L7;
        r3.b((ShareLinkContent) r2);
        return;
    L7:
        if ((r2 instanceof SharePhotoContent) == false) goto L10;
        r3.f((SharePhotoContent) r2);
        return;
    L10:
        if ((r2 instanceof ShareVideoContent) == false) goto L13;
        r3.i((ShareVideoContent) r2);
        return;
    L13:
        if ((r2 instanceof ShareMediaContent) == false) goto L16;
        r3.d((ShareMediaContent) r2);
        return;
    L16:
        if ((r2 instanceof ShareCameraEffectContent) == false) goto L19;
        r3.a((ShareCameraEffectContent) r2);
        return;
    L19:
        if ((r2 instanceof ShareStoryContent) == false) goto L29;
        r3.g((ShareStoryContent) r2);
        return;
    L29:
        return;
    L23:
        throw new FacebookException("Must provide non-null content to share");
    }

    private final void l(ShareCameraEffectContent r2) {
        if (z0.e0(r2.getEffectId()) == true) goto L6;
        return;
    L6:
        throw new FacebookException("Must specify a non-empty effectId");
    }

    @JvmStatic
    public static final void m(@Nullable ShareContent<?, ?> r2) {
        a.k(r2, c);
    }

    @JvmStatic
    public static final void n(@Nullable ShareContent<?, ?> r2) {
        a.k(r2, c);
    }

    @JvmStatic
    public static final void o(@Nullable ShareContent<?, ?> r2) {
        a.k(r2, e);
    }

    @JvmStatic
    public static final void p(@Nullable ShareContent<?, ?> r2) {
        a.k(r2, b);
    }

    private final void q(ShareLinkContent r1, c r2) {
        Uri r3 = r1.getContentUrl();
        if (r3 != null) goto L5;
        return;
    L5:
        if (z0.g0(r3) == false) goto L8;
        return;
    L8:
        throw new FacebookException("Content Url must be an http:// or https:// url");
    }

    private final void r(ShareMediaContent r5, c r6) {
        List<ShareMedia<?, ?>> r7 = r5.getMedia();
        if (r7 == null) goto L16;
        if (r7.isEmpty() == true) goto L16;
        if (r7.size() > 6) goto L13;
        Iterator<ShareMedia<?, ?>> r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L12;
        r6.c(r8.next());
        goto L10
    L12:
        return;
    L13:
        d0 r9 = d0.a;
        String r10 = String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "java.lang.String.format(locale, format, *args)");
        throw new FacebookException(r10);
    L16:
        throw new FacebookException("Must specify at least one medium in ShareMediaContent.");
    }

    @JvmStatic
    public static final void s(@NotNull ShareMedia<?, ?> r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r4, "medium");
        Intrinsics.checkNotNullParameter(r5, "validator");
        if ((r4 instanceof SharePhoto) == false) goto L6;
        r5.e((SharePhoto) r4);
        return;
    L6:
        if ((r4 instanceof ShareVideo) == false) goto L9;
        r5.h((ShareVideo) r4);
        return;
    L9:
        d0 r0 = d0.a;
        String r6 = String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{r4.getClass().getSimpleName()}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(locale, format, *args)");
        throw new FacebookException(r6);
    }

    private final void t(SharePhoto r2) {
        if (r2 == null) goto L11;
        Bitmap r0 = r2.getBitmap();
        Uri r3 = r2.getImageUrl();
        if (r0 != null) goto L9;
        if (r3 == null) goto L8;
        return;
    L8:
        throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
    L9:
        return;
    L11:
        throw new FacebookException("Cannot share a null SharePhoto");
    }

    private final void u(SharePhotoContent r5, c r6) {
        List<SharePhoto> r7 = r5.getPhotos();
        if (r7 == null) goto L16;
        if (r7.isEmpty() == true) goto L16;
        if (r7.size() > 6) goto L13;
        Iterator<SharePhoto> r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L12;
        r6.e(r8.next());
        goto L10
    L12:
        return;
    L13:
        d0 r9 = d0.a;
        String r10 = String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "java.lang.String.format(locale, format, *args)");
        throw new FacebookException(r10);
    L16:
        throw new FacebookException("Must specify at least one Photo in SharePhotoContent.");
    }

    private final void v(SharePhoto r1, c r2) {
        t(r1);
        Bitmap r3 = r1.getBitmap();
        Uri r4 = r1.getImageUrl();
        if (r3 == null) goto L5;
        return;
    L5:
        if (z0.g0(r4) == true) goto L8;
        return;
    L8:
        throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
    }

    private final void w(SharePhoto r1, c r2) {
        v(r1, r2);
        if (r1.getBitmap() != null) goto L6;
        z0 r3 = z0.a;
        if (z0.g0(r1.getImageUrl()) == false) goto L6;
        return;
    L6:
        a1 r4 = a1.a;
        a1.d(w.l());
    }

    private final void x(SharePhoto r1, c r2) {
        t(r1);
    }

    private final void y(ShareStoryContent r2, c r3) {
        if (r2 == null) goto L15;
        if (r2.getBackgroundAsset() != null) goto L8;
        if (r2.getStickerAsset() == null) goto L15;
    L8:
        if (r2.getBackgroundAsset() == null) goto L11;
        r3.c(r2.getBackgroundAsset());
    L11:
        if (r2.getStickerAsset() == null) goto L16;
        r3.e(r2.getStickerAsset());
        return;
    L16:
        return;
    L15:
        throw new FacebookException("Must pass the Facebook app a background asset, a sticker asset, or both");
    }

    private final void z(ShareVideo r1, c r2) {
        if (r1 == null) goto L16;
        Uri r3 = r1.getLocalUrl();
        if (r3 == null) goto L14;
        if (z0.Z(r3) == false) goto L8;
        return;
    L8:
        if (z0.c0(r3) == false) goto L11;
        return;
    L11:
        throw new FacebookException("ShareVideo must reference a video that is on the device");
    L14:
        throw new FacebookException("ShareVideo does not have a LocalUrl specified");
    L16:
        throw new FacebookException("Cannot share a null ShareVideo");
    }
}
