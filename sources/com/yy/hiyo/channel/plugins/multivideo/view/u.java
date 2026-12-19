package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class u extends YYRelativeLayout {

    @NotNull
    public static final a f = null;
    private long a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private SVGAImageView c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ u a;

        b(u r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(u r0, Bitmap r1) {
            b(r0, r1);
        }

        private static final void b(u r2, Bitmap r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$bitmap");
            if (r2.V() == true) goto L8;
            RecycleImageView r0 = u.S(r2);
            if (r0 == null) goto L9;
            r0.setImageDrawable(new BitmapDrawable(r2.getContext().getResources(), r3));
            return;
        L9:
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onLoadFailed e:" + r4, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull final Bitmap r4) {
            Intrinsics.checkNotNullParameter(r4, "bitmap");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "requestAvatar,[onResourceReady bitmap:" + r4, new Object[0]);
            final u r0 = this.a;
            com.yy.base.taskexecutor.u.W(new v(r0, r4));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class c implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ u a;
        final /* synthetic */ long b;

        c(u r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r4, @Nullable String r5, @Nullable String r6) {
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "onFail uid:" + this.b + ", msg:" + r5 + ", rs:" + r6, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, @Nullable List<UserInfoKS> r4) {
            String r5 = com.yy.appbase.extensions.b.a(this);
            StringBuilder r0 = new StringBuilder();
            r0.append("showLoading onResponse:");
            if (r4 == null) goto L5;
            Integer r1 = Integer.valueOf(r4.size());
        L6:
            r0.append(r1);
            com.yy.base.logger.m.l(r5, r0.toString(), new Object[0]);
            if (r4 == null) goto L12;
            UserInfoKS r6 = (UserInfoKS) kotlin.collections.r.j0(r4);
            if (r6 == null) goto L13;
            u r7 = this.a;
            String r8 = r6.avatar;
            Intrinsics.checkNotNullExpressionValue(r8, "avatar");
            u.T(r7, r8);
            return;
        L13:
            return;
        L12:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    static {
        f = new a(null);
    }

    public u(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        super(r2);
        this.d = true;
    }

    public static final /* synthetic */ RecycleImageView S(u r0) {
        return r0.b;
    }

    public static final /* synthetic */ void T(u r0, String r1) {
        r0.W(r1);
    }

    private final void W(String r7) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "loadImage:" + r7, new Object[0]);
        if (p1.E(r7) == false) goto L5;
        return;
    L5:
        int r0 = a1.f().m() / 2;
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "load blur snap image: " + r7, new Object[0]);
        com.yy.base.imageloader.g.t0(getContext(), r7, new b(this)).y(r0, r0).u(DecodeFormat.PREFER_RGB_565).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.e(), new com.yy.base.imageloader.transform.a(15)}).m();
    }

    public final void U() {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "hideLoading", new Object[0]);
        this.d = true;
        if (getParent() != null) goto L5;
    L13:
        SVGAImageView r0 = this.c;
        if (r0 == null) goto L19;
        r0.I();
        return;
    L19:
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    public final boolean V() {
        return this.d;
    }

    public final void X(long r5, @NotNull ViewGroup r7, @NotNull ViewGroup.LayoutParams r8) {
        Intrinsics.checkNotNullParameter(r7, "container");
        Intrinsics.checkNotNullParameter(r8, "params");
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "showLoading uid:" + r5 + ", c:" + r7 + ", p:" + r8, new Object[0]);
        this.a = r5;
        this.d = false;
        r7.addView(this, r8);
        RecycleImageView r9 = new RecycleImageView(getContext());
        this.b = r9;
        r9.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.b, new RelativeLayout.LayoutParams(-1, -1));
        this.c = new YYSvgaImageView(getContext());
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(w0.d(60.0f), w0.d(60.0f));
        r10.addRule(13);
        addView(this.c, r10);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r5, new c(this, r5));
        com.yy.framework.core.ui.svga.i.m(this.c, "loading.svga", true);
        RecycleImageView r6 = this.b;
        if (r6 == null) goto L6;
        r6.setBackgroundResource(R.drawable.bg_live);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
