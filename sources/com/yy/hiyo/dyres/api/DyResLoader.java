package com.yy.hiyo.dyres.api;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.dyres.inner.DrDownloadInfo;
import com.yy.hiyo.dyres.inner.DyResDownloader;
import java.lang.ref.WeakReference;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DyResLoader {

    @NotNull
    public static final DyResLoader a = null;

    @NotNull
    private static final j b = null;

    public static final class a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ WeakReference<RecycleImageView> a;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;

        a(WeakReference<RecycleImageView> r1, com.yy.hiyo.dyres.inner.d r2, boolean r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "filePath");
            RecycleImageView r0 = this.a.get();
            if (r0 == null) goto L17;
            r0.setTag(R.id.dyres_image_drawable_id, this.b);
            ViewGroup.LayoutParams r1 = r0.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(r1, "imageView.layoutParams");
            int r2 = r0.getMeasuredHeight();
            int r3 = r0.getMeasuredWidth();
            int r4 = r1.width;
            if (r4 <= 0) goto L7;
            r3 = r4;
        L7:
            int r5 = r1.height;
            if (r5 <= 0) goto L11;
            r2 = r5;
        L11:
            if (this.c == true) goto L15;
            if (r2 <= 0) goto L15;
            if (r3 <= 0) goto L15;
            g.s0(r0, r6).w(true).y(o.s(r3, this.d), o.s(r2, this.d)).m();
            return;
        L15:
            g.Q(r0, r6);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.d("DyResLoader", "loadImage fail with dr: %s, msg: %s", new Object[]{this.b, r4});
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ WeakReference<SVGAImageView> a;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d b;
        final /* synthetic */ boolean c;
        final /* synthetic */ d d;
        final /* synthetic */ com.yy.framework.core.ui.svga.a e;

        b(WeakReference<SVGAImageView> r1, com.yy.hiyo.dyres.inner.d r2, boolean r3, d r4, com.yy.framework.core.ui.svga.a r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r10) {
            Intrinsics.checkNotNullParameter(r10, "filePath");
            SVGAImageView r1 = this.a.get();
            if (r1 == null) goto L6;
            r1.setTag(R.id.dyres_svga_drawable_id, this.b);
            i.o(r1, r10, this.c, 0, 0, null, null, this.d);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            m.d("DyResLoader", "getDynamicRes 3 path is empty, msg: %s, dr: %s", new Object[]{r3, this.b});
            com.yy.framework.core.ui.svga.a r4 = this.e;
            if (r4 == null) goto L6;
            r4.onFailed(new Exception("get svga url failed."));
            return;
        }
    }

    public static final class c implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ Context a;
        final /* synthetic */ com.yy.framework.core.ui.svga.a b;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d c;

        c(Context r1, com.yy.framework.core.ui.svga.a r2, com.yy.hiyo.dyres.inner.d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            i.q(this.a, r3, this.b);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            m.d("DyResLoader", "getDynamicRes 3 path is empty, msg: %s, dr: %s", new Object[]{r3, this.c});
            com.yy.framework.core.ui.svga.a r4 = this.b;
            if (r4 == null) goto L6;
            r4.onFailed(new Exception("get svga url failed."));
            return;
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.framework.core.ui.svga.a a;

        d(com.yy.framework.core.ui.svga.a r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(com.yy.framework.core.ui.svga.a r0) {
            b(r0);
        }

        private static final void b(com.yy.framework.core.ui.svga.a r2) {
            if (r2 == null) goto L5;
            r2.onFailed(new Exception("load svga failed."));
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            if (u.O() == false) goto L7;
            com.yy.framework.core.ui.svga.a r4 = this.a;
            if (r4 == null) goto L9;
            r4.onFailed(new Exception("load svga failed."));
            return;
        L9:
            return;
        L7:
            final com.yy.framework.core.ui.svga.a r5 = this.a;
            u.W(new com.yy.hiyo.dyres.api.a(r5));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            com.yy.framework.core.ui.svga.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFinished(r2);
            return;
        }
    }

    static {
        a = new DyResLoader();
        b = k.b(DyResLoader$downloader$2.INSTANCE);
    }

    private DyResLoader() {
    }

    private final DyResDownloader a() {
        return (DyResDownloader) b.getValue();
    }

    private final void h(RecycleImageView r4, com.yy.hiyo.dyres.inner.d r5, boolean r6, boolean r7) {
        Drawable r0 = null;
        if (r4 == null) goto L5;
        Object r1 = r4.getTag(R.id.dyres_image_drawable_id);
    L7:
        if ((r1 instanceof com.yy.hiyo.dyres.inner.d) == false) goto L9;
        com.yy.hiyo.dyres.inner.d r2 = (com.yy.hiyo.dyres.inner.d) r1;
    L10:
        if (r4 == null) goto L13;
        r0 = r4.getDrawable();
    L13:
        if (Intrinsics.c(r2, r5) == false) goto L16;
        if (r0 == null) goto L16;
        return;
    L16:
        c(r5, new a(new WeakReference(r4), r5, r7, r6));
        return;
    L9:
        r2 = null;
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    static /* synthetic */ void i(DyResLoader r0, RecycleImageView r1, com.yy.hiyo.dyres.inner.d r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = true;
    L8:
        r0.h(r1, r2, r3, r4);
    }

    @NotNull
    public final DrDownloadInfo b(@NotNull com.yy.hiyo.dyres.inner.d r2) {
        Intrinsics.checkNotNullParameter(r2, "dr");
        return a().w(r2);
    }

    public final void c(@NotNull com.yy.hiyo.dyres.inner.d r2, @Nullable com.yy.hiyo.dyres.api.b r3) {
        Intrinsics.checkNotNullParameter(r2, "dr");
        a().B(r2, r3);
    }

    @NotNull
    public final String d(@NotNull com.yy.hiyo.dyres.inner.d r2) {
        Intrinsics.checkNotNullParameter(r2, "dr");
        return b(r2).b();
    }

    public final void e() {
        a().F();
    }

    public final void f(@Nullable RecycleImageView r9, @NotNull com.yy.hiyo.dyres.inner.d r10) {
        Intrinsics.checkNotNullParameter(r10, "dr");
        i(this, r9, r10, false, false, 12, null);
    }

    public final void g(@Nullable RecycleImageView r2, @NotNull com.yy.hiyo.dyres.inner.d r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dr");
        h(r2, r3, r4, false);
    }

    public final void j(@NotNull Context r2, @NotNull com.yy.hiyo.dyres.inner.d r3, @Nullable com.yy.framework.core.ui.svga.a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "dr");
        c(r3, new c(r2, r4, r3));
    }

    public final void k(@Nullable SVGAImageView r2, @NotNull com.yy.hiyo.dyres.inner.d r3, @NotNull com.yy.framework.core.ui.svga.a r4) {
        Intrinsics.checkNotNullParameter(r3, "dr");
        Intrinsics.checkNotNullParameter(r4, "callback");
        l(r2, r3, r4, false);
    }

    public final void l(@Nullable SVGAImageView r7, @NotNull com.yy.hiyo.dyres.inner.d r8, @Nullable com.yy.framework.core.ui.svga.a r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "dr");
        if (r7 != null) goto L7;
        if (r9 == null) goto L7;
        r9.onFailed(new NullPointerException("svgaImageView is null"));
        return;
    L7:
        z r0 = null;
        if (r7 == null) goto L10;
        Object r1 = r7.getTag(R.id.dyres_svga_drawable_id);
    L12:
        if ((r1 instanceof com.yy.hiyo.dyres.inner.d) == false) goto L14;
        com.yy.hiyo.dyres.inner.d r2 = (com.yy.hiyo.dyres.inner.d) r1;
    L15:
        if (r7 == null) goto L17;
        Drawable r3 = r7.getDrawable();
    L19:
        if ((r3 instanceof h) == false) goto L21;
        h r4 = (h) r3;
    L23:
        if (Intrinsics.c(r2, r8) == false) goto L32;
        if (r4 == null) goto L26;
        r0 = r4.f();
    L26:
        if (r0 == null) goto L32;
        if (r10 == false) goto L29;
        r7.A();
    L29:
        if (r9 == null) goto L39;
        r9.onFinished(r4.f());
        return;
    L39:
        return;
    L32:
        d r5 = new d(r9);
        WeakReference r6 = new WeakReference(r7);
        if (com.yy.base.utils.g.e() == true) goto L35;
    L37:
        c(r8, new b(r6, r8, r10, r5, r9));
        return;
    L35:
        if (d1.g("force_not_notify_winndow_shown_from_env", false) == false) goto L37;
        m.e("Test", new RuntimeException("222222222" + r8.d()));
        goto L37
    L21:
        r4 = null;
        goto L23
    L17:
        r3 = null;
        goto L19
    L14:
        r2 = null;
        goto L15
    L10:
        r1 = null;
        goto L12
    }

    public final void m(@Nullable SVGAImageView r2, @NotNull com.yy.hiyo.dyres.inner.d r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dr");
        l(r2, r3, null, r4);
    }

    public final void n(boolean r2) {
        a().R(r2);
    }
}
