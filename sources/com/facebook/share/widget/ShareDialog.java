package com.facebook.share.widget;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.c0;
import com.facebook.internal.h;
import com.facebook.internal.i;
import com.facebook.internal.o0;
import com.facebook.l;
import com.facebook.share.internal.CameraEffectFeature;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.internal.ShareStoryFeature;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class ShareDialog extends i<ShareContent<?, ?>, com.facebook.share.a> {

    @NotNull
    public static final b k = null;
    private static final String l = null;
    private static final int m = 0;
    private boolean h;
    private boolean i;

    @NotNull
    private final List<i<ShareContent<?, ?>, com.facebook.share.a>.b> j;

    @Metadata
    public static final enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode AUTOMATIC = null;
        public static final Mode FEED = null;
        public static final Mode NATIVE = null;
        public static final Mode WEB = null;

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{AUTOMATIC, NATIVE, WEB, FEED};
        }

        static {
            AUTOMATIC = new Mode("AUTOMATIC", 0);
            NATIVE = new Mode("NATIVE", 1);
            WEB = new Mode("WEB", 2);
            FEED = new Mode("FEED", 3);
            $VALUES = $values();
        }

        private Mode(String r1, int r2) {
            super(r1, r2);
        }

        public static Mode valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Mode) Enum.valueOf(Mode.class, r1);
        }

        public static Mode[] values() {
            Mode[] r0 = $VALUES;
            return (Mode[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    private final class a extends i<ShareContent<?, ?>, com.facebook.share.a>.b {

        @NotNull
        private Object c;
        final /* synthetic */ ShareDialog d;

        /* JADX INFO: renamed from: com.facebook.share.widget.ShareDialog$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0337a implements h.a {
            final /* synthetic */ com.facebook.internal.a a;
            final /* synthetic */ ShareContent<?, ?> b;
            final /* synthetic */ boolean c;

            C0337a(com.facebook.internal.a r1, ShareContent<?, ?> r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.facebook.internal.h.a
            @Nullable
            public Bundle a() {
                com.facebook.share.internal.b r0 = com.facebook.share.internal.b.a;
                return com.facebook.share.internal.b.c(this.a.c(), this.b, this.c);
            }

            @Override // com.facebook.internal.h.a
            @Nullable
            public Bundle getParameters() {
                com.facebook.share.internal.c r0 = com.facebook.share.internal.c.a;
                return com.facebook.share.internal.c.g(this.a.c(), this.b, this.c);
            }
        }

        public a(ShareDialog r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.d = r2;
            super(r2);
            this.c = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ boolean a(ShareContent<?, ?> r1, boolean r2) {
            return d(r1, r2);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ com.facebook.internal.a b(ShareContent<?, ?> r1) {
            return e(r1);
        }

        @Override // com.facebook.internal.i.b
        @NotNull
        public Object c() {
            return this.c;
        }

        public boolean d(@NotNull ShareContent<?, ?> r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CONTENT);
            if ((r1 instanceof ShareCameraEffectContent) == true) goto L5;
        L7:
            return false;
        L5:
            if (b.a(ShareDialog.k, r1.getClass()) == false) goto L7;
            return true;
        }

        @Nullable
        public com.facebook.internal.a e(@NotNull ShareContent<?, ?> r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
            com.facebook.share.internal.e.n(r5);
            com.facebook.internal.a r0 = this.d.e();
            boolean r1 = this.d.t();
            com.facebook.internal.f r2 = b.c(ShareDialog.k, r5.getClass());
            if (r2 != null) goto L6;
            return null;
        L6:
            h r3 = h.a;
            h.j(r0, new C0337a(r0, r5, r1), r2);
            return r0;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(b r0, Class r1) {
            return r0.e(r1);
        }

        public static final /* synthetic */ boolean b(b r0, ShareContent r1) {
            return r0.f(r1);
        }

        public static final /* synthetic */ com.facebook.internal.f c(b r0, Class r1) {
            return r0.h(r1);
        }

        private final boolean e(Class<? extends ShareContent<?, ?>> r1) {
            com.facebook.internal.f r2 = h(r1);
            if (r2 != null) goto L5;
        L7:
            return false;
        L5:
            if (h.b(r2) == false) goto L7;
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final boolean f(ShareContent<?, ?> r1) {
            if (g(r1.getClass()) == true) goto L6;
            return false;
        L6:
            return true;
        }

        private final boolean g(Class<? extends ShareContent<?, ?>> r2) {
            if (ShareLinkContent.class.isAssignableFrom(r2) == false) goto L5;
        L10:
            return true;
        L5:
            if (SharePhotoContent.class.isAssignableFrom(r2) == true) goto L7;
        L9:
            return false;
        L7:
            if (AccessToken.Companion.k() == false) goto L9;
            goto L9
        }

        private final com.facebook.internal.f h(Class<? extends ShareContent<?, ?>> r2) {
            if (ShareLinkContent.class.isAssignableFrom(r2) == false) goto L6;
            return ShareDialogFeature.SHARE_DIALOG;
        L6:
            if (SharePhotoContent.class.isAssignableFrom(r2) == false) goto L9;
            return ShareDialogFeature.PHOTOS;
        L9:
            if (ShareVideoContent.class.isAssignableFrom(r2) == false) goto L12;
            return ShareDialogFeature.VIDEO;
        L12:
            if (ShareMediaContent.class.isAssignableFrom(r2) == false) goto L15;
            return ShareDialogFeature.MULTIMEDIA;
        L15:
            if (ShareCameraEffectContent.class.isAssignableFrom(r2) == false) goto L18;
            return CameraEffectFeature.SHARE_CAMERA_EFFECT;
        L18:
            if (ShareStoryContent.class.isAssignableFrom(r2) == true) goto L27;
            return null;
        L27:
            return ShareStoryFeature.SHARE_STORY_ASSET;
        }

        @JvmStatic
        public boolean d(@NotNull Class<? extends ShareContent<?, ?>> r2) {
            Intrinsics.checkNotNullParameter(r2, "contentType");
            if (g(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (e(r2) == true) goto L8;
            return false;
        }
    }

    @Metadata
    private final class c extends i<ShareContent<?, ?>, com.facebook.share.a>.b {

        @NotNull
        private Object c;
        final /* synthetic */ ShareDialog d;

        public c(ShareDialog r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.d = r2;
            super(r2);
            this.c = Mode.FEED;
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ boolean a(ShareContent<?, ?> r1, boolean r2) {
            return d(r1, r2);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ com.facebook.internal.a b(ShareContent<?, ?> r1) {
            return e(r1);
        }

        @Override // com.facebook.internal.i.b
        @NotNull
        public Object c() {
            return this.c;
        }

        public boolean d(@NotNull ShareContent<?, ?> r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CONTENT);
            if ((r1 instanceof ShareLinkContent) == false) goto L5;
        L8:
            return true;
        L5:
            if ((r1 instanceof ShareFeedContent) == true) goto L8;
            return false;
        }

        @Nullable
        public com.facebook.internal.a e(@NotNull ShareContent<?, ?> r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            ShareDialog r0 = this.d;
            ShareDialog.r(r0, ShareDialog.q(r0), r4, Mode.FEED);
            com.facebook.internal.a r1 = this.d.e();
            if ((r4 instanceof ShareLinkContent) == false) goto L6;
            com.facebook.share.internal.e.p(r4);
            com.facebook.share.internal.i r2 = com.facebook.share.internal.i.a;
            Bundle r5 = com.facebook.share.internal.i.e((ShareLinkContent) r4);
        L8:
            h.l(r1, "feed", r5);
            return r1;
        L6:
            if ((r4 instanceof ShareFeedContent) == false) goto L10;
            com.facebook.share.internal.i r3 = com.facebook.share.internal.i.a;
            r5 = com.facebook.share.internal.i.d((ShareFeedContent) r4);
            goto L8
        L10:
            return null;
        }
    }

    @Metadata
    private final class d extends i<ShareContent<?, ?>, com.facebook.share.a>.b {

        @NotNull
        private Object c;
        final /* synthetic */ ShareDialog d;

        @Metadata
        public static final class a implements h.a {
            final /* synthetic */ com.facebook.internal.a a;
            final /* synthetic */ ShareContent<?, ?> b;
            final /* synthetic */ boolean c;

            a(com.facebook.internal.a r1, ShareContent<?, ?> r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.facebook.internal.h.a
            @Nullable
            public Bundle a() {
                com.facebook.share.internal.b r0 = com.facebook.share.internal.b.a;
                return com.facebook.share.internal.b.c(this.a.c(), this.b, this.c);
            }

            @Override // com.facebook.internal.h.a
            @Nullable
            public Bundle getParameters() {
                com.facebook.share.internal.c r0 = com.facebook.share.internal.c.a;
                return com.facebook.share.internal.c.g(this.a.c(), this.b, this.c);
            }
        }

        public d(ShareDialog r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.d = r2;
            super(r2);
            this.c = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ boolean a(ShareContent<?, ?> r1, boolean r2) {
            return d(r1, r2);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ com.facebook.internal.a b(ShareContent<?, ?> r1) {
            return e(r1);
        }

        @Override // com.facebook.internal.i.b
        @NotNull
        public Object c() {
            return this.c;
        }

        public boolean d(@NotNull ShareContent<?, ?> r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            if ((r4 instanceof ShareCameraEffectContent) == false) goto L5;
            return false;
        L5:
            if ((r4 instanceof ShareStoryContent) == false) goto L8;
            return false;
        L8:
            if (r5 == false) goto L10;
        L28:
            boolean r6 = true;
        L29:
            if (r6 == true) goto L31;
            return false;
        L31:
            if (b.a(ShareDialog.k, r4.getClass()) == false) goto L36;
            return true;
        L36:
            return false;
        L10:
            if (r4.getShareHashtag() == null) goto L12;
            h r7 = h.a;
            r6 = h.b(ShareDialogFeature.HASHTAG);
        L14:
            if ((r4 instanceof ShareLinkContent) == false) goto L29;
            String r2 = ((ShareLinkContent) r4).getQuote();
            if (r2 != null) goto L18;
        L21:
            boolean r3 = true;
        L22:
            if (r3 == true) goto L29;
            if (r6 == false) goto L27;
            h r8 = h.a;
            if (h.b(ShareDialogFeature.LINK_SHARE_QUOTES) == true) goto L28;
        L27:
            r6 = false;
            goto L29
        L18:
            if (r2.length() == 0) goto L21;
            r3 = false;
            goto L22
        L12:
            r6 = true;
            goto L14
        }

        @Nullable
        public com.facebook.internal.a e(@NotNull ShareContent<?, ?> r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
            ShareDialog r0 = this.d;
            ShareDialog.r(r0, ShareDialog.q(r0), r5, Mode.NATIVE);
            com.facebook.share.internal.e.n(r5);
            com.facebook.internal.a r1 = this.d.e();
            boolean r2 = this.d.t();
            com.facebook.internal.f r3 = b.c(ShareDialog.k, r5.getClass());
            if (r3 != null) goto L6;
            return null;
        L6:
            h r4 = h.a;
            h.j(r1, new a(r1, r5, r2), r3);
            return r1;
        }
    }

    @Metadata
    private final class e extends i<ShareContent<?, ?>, com.facebook.share.a>.b {

        @NotNull
        private Object c;
        final /* synthetic */ ShareDialog d;

        @Metadata
        public static final class a implements h.a {
            final /* synthetic */ com.facebook.internal.a a;
            final /* synthetic */ ShareContent<?, ?> b;
            final /* synthetic */ boolean c;

            a(com.facebook.internal.a r1, ShareContent<?, ?> r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.facebook.internal.h.a
            @Nullable
            public Bundle a() {
                com.facebook.share.internal.b r0 = com.facebook.share.internal.b.a;
                return com.facebook.share.internal.b.c(this.a.c(), this.b, this.c);
            }

            @Override // com.facebook.internal.h.a
            @Nullable
            public Bundle getParameters() {
                com.facebook.share.internal.c r0 = com.facebook.share.internal.c.a;
                return com.facebook.share.internal.c.g(this.a.c(), this.b, this.c);
            }
        }

        public e(ShareDialog r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.d = r2;
            super(r2);
            this.c = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ boolean a(ShareContent<?, ?> r1, boolean r2) {
            return d(r1, r2);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ com.facebook.internal.a b(ShareContent<?, ?> r1) {
            return e(r1);
        }

        @Override // com.facebook.internal.i.b
        @NotNull
        public Object c() {
            return this.c;
        }

        public boolean d(@NotNull ShareContent<?, ?> r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CONTENT);
            if ((r1 instanceof ShareStoryContent) == true) goto L5;
        L7:
            return false;
        L5:
            if (b.a(ShareDialog.k, r1.getClass()) == false) goto L7;
            return true;
        }

        @Nullable
        public com.facebook.internal.a e(@NotNull ShareContent<?, ?> r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
            com.facebook.share.internal.e.o(r5);
            com.facebook.internal.a r0 = this.d.e();
            boolean r1 = this.d.t();
            com.facebook.internal.f r2 = b.c(ShareDialog.k, r5.getClass());
            if (r2 != null) goto L6;
            return null;
        L6:
            h r3 = h.a;
            h.j(r0, new a(r0, r5, r1), r2);
            return r0;
        }
    }

    @Metadata
    private final class f extends i<ShareContent<?, ?>, com.facebook.share.a>.b {

        @NotNull
        private Object c;
        final /* synthetic */ ShareDialog d;

        public f(ShareDialog r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.d = r2;
            super(r2);
            this.c = Mode.WEB;
        }

        private final SharePhotoContent e(SharePhotoContent r9, UUID r10) {
            SharePhotoContent.a r0 = new SharePhotoContent.a().r(r9);
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            int r3 = r9.getPhotos().size() - 1;
            if (r3 < 0) goto L12;
            int r4 = 0;
        L5:
            int r5 = r4 + 1;
            SharePhoto r6 = r9.getPhotos().get(r4);
            Bitmap r7 = r6.getBitmap();
            if (r7 == null) goto L8;
            o0.a r8 = o0.d(r10, r7);
            r6 = new SharePhoto.a().i(r6).m(Uri.parse(r8.b())).k(null).d();
            r2.add(r8);
        L8:
            r1.add(r6);
            if (r5 > r3) goto L12;
            r4 = r5;
        L12:
            r0.s(r1);
            o0.a(r2);
            return r0.p();
        }

        private final String g(ShareContent<?, ?> r2) {
            if ((r2 instanceof ShareLinkContent) == false) goto L5;
        L8:
            return "share";
        L5:
            if ((r2 instanceof SharePhotoContent) == true) goto L8;
            return null;
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ boolean a(ShareContent<?, ?> r1, boolean r2) {
            return d(r1, r2);
        }

        @Override // com.facebook.internal.i.b
        public /* bridge */ /* synthetic */ com.facebook.internal.a b(ShareContent<?, ?> r1) {
            return f(r1);
        }

        @Override // com.facebook.internal.i.b
        @NotNull
        public Object c() {
            return this.c;
        }

        public boolean d(@NotNull ShareContent<?, ?> r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CONTENT);
            return b.b(ShareDialog.k, r1);
        }

        @Nullable
        public com.facebook.internal.a f(@NotNull ShareContent<?, ?> r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            ShareDialog r0 = this.d;
            ShareDialog.r(r0, ShareDialog.q(r0), r4, Mode.WEB);
            com.facebook.internal.a r1 = this.d.e();
            com.facebook.share.internal.e.p(r4);
            if ((r4 instanceof ShareLinkContent) == false) goto L6;
            com.facebook.share.internal.i r2 = com.facebook.share.internal.i.a;
            Bundle r3 = com.facebook.share.internal.i.a((ShareLinkContent) r4);
        L8:
            h r5 = h.a;
            h.l(r1, g(r4), r3);
            return r1;
        L6:
            if ((r4 instanceof SharePhotoContent) == false) goto L10;
            r3 = com.facebook.share.internal.i.b(e((SharePhotoContent) r4, r1.c()));
            goto L8
        L10:
            return null;
        }
    }

    @Metadata
    public /* synthetic */ class g {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Mode.values().length];
            r0[Mode.AUTOMATIC.ordinal()] = 1;
            r0[Mode.WEB.ordinal()] = 2;
            r0[Mode.NATIVE.ordinal()] = 3;
            a = r0;
        }
    }

    static {
        k = new b(null);
        l = ShareDialog.class.getSimpleName();
        m = CallbackManagerImpl.RequestCodeOffset.Share.toRequestCode();
    }

    public ShareDialog(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        this(r2, m);
    }

    public ShareDialog(@NotNull Activity r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        super(r4, r5);
        this.i = true;
        this.j = r.g(new i.b[]{new d(this), new c(this), new f(this), new a(this), new e(this)});
        com.facebook.share.internal.h.y(r5);
    }

    public ShareDialog(@NotNull Fragment r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        this(new c0(r2), r3);
    }

    public ShareDialog(@NotNull androidx.fragment.app.Fragment r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        this(new c0(r2), r3);
    }

    public ShareDialog(@NotNull c0 r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "fragmentWrapper");
        super(r4, r5);
        this.i = true;
        this.j = r.g(new i.b[]{new d(this), new c(this), new f(this), new a(this), new e(this)});
        com.facebook.share.internal.h.y(r5);
    }

    public static final /* synthetic */ Activity q(ShareDialog r0) {
        return r0.f();
    }

    public static final /* synthetic */ void r(ShareDialog r0, Context r1, ShareContent r2, Mode r3) {
        r0.u(r1, r2, r3);
    }

    @JvmStatic
    public static boolean s(@NotNull Class<? extends ShareContent<?, ?>> r1) {
        return k.d(r1);
    }

    private final void u(Context r3, ShareContent<?, ?> r4, Mode r5) {
        if (this.i == false) goto L5;
        r5 = Mode.AUTOMATIC;
    L5:
        int r6 = g.a[r5.ordinal()];
        String r1 = "unknown";
        if (r6 != 1) goto L8;
        String r7 = "automatic";
    L15:
        com.facebook.internal.f r8 = b.c(k, r4.getClass());
        if (r8 != ShareDialogFeature.SHARE_DIALOG) goto L19;
        r1 = "status";
    L24:
        com.facebook.appevents.c0 r9 = com.facebook.appevents.c0.b.a(r3, w.m());
        Bundle r10 = new Bundle();
        r10.putString("fb_share_dialog_show", r7);
        r10.putString("fb_share_dialog_content_type", r1);
        r9.g("fb_share_dialog_show", r10);
        return;
    L19:
        if (r8 != ShareDialogFeature.PHOTOS) goto L22;
        r1 = "photo";
        goto L24
    L22:
        if (r8 != ShareDialogFeature.VIDEO) goto L24;
        r1 = "video";
        goto L24
    L8:
        if (r6 != 2) goto L10;
        r7 = "web";
        goto L15
    L10:
        if (r6 == 3) goto L12;
        r7 = "unknown";
        goto L15
    L12:
        r7 = "native";
        goto L15
    }

    @Override // com.facebook.internal.i
    @NotNull
    protected com.facebook.internal.a e() {
        return new com.facebook.internal.a(h(), null, 2, null);
    }

    @Override // com.facebook.internal.i
    @NotNull
    protected List<i<ShareContent<?, ?>, com.facebook.share.a>.b> g() {
        return this.j;
    }

    @Override // com.facebook.internal.i
    protected void l(@NotNull CallbackManagerImpl r2, @NotNull l<com.facebook.share.a> r3) {
        Intrinsics.checkNotNullParameter(r2, "callbackManager");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.facebook.share.internal.h r0 = com.facebook.share.internal.h.a;
        com.facebook.share.internal.h.w(h(), r2, r3);
    }

    public boolean t() {
        return this.h;
    }
}
