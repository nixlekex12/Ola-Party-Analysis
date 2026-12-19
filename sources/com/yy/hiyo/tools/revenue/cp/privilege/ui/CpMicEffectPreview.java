package com.yy.hiyo.tools.revenue.cp.privilege.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.tools.revenue.databinding.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CpMicEffectPreview extends YYConstraintLayout {

    @NotNull
    public static final a g = null;

    @NotNull
    private final r d;

    @Nullable
    private com.yy.hiyo.tools.revenue.cp.privilege.data.a f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements g.d {
        final /* synthetic */ String a;
        final /* synthetic */ SVGADynamicEntity b;
        final /* synthetic */ String c;

        b(String r1, SVGADynamicEntity r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("CpMicEffectPreview", "loadImage onLoadFailed url :" + this.a, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.b.n(r3, this.c);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ CpMicEffectPreview a;

        c(CpMicEffectPreview r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (r2 == null) goto L5;
            CpMicEffectPreview.r3(this.a, r2);
            return;
        }
    }

    static {
        g = new a(null);
    }

    public CpMicEffectPreview(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        r r6 = r.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…tPreviewBinding::inflate)");
        this.d = r6;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        DyResLoader r0 = DyResLoader.a;
        RecycleImageView r7 = r6.b;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.tools.revenue.a.i;
        Intrinsics.checkNotNullExpressionValue(r2, "icon_cp_mic_default_bg");
        r0.f(r7, r2);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = r.b(r8, this);
        goto L7
    }

    public CpMicEffectPreview(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        r r8 = r.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tPreviewBinding::inflate)");
        this.d = r8;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        DyResLoader r9 = DyResLoader.a;
        RecycleImageView r10 = r8.b;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.tools.revenue.a.i;
        Intrinsics.checkNotNullExpressionValue(r0, "icon_cp_mic_default_bg");
        r9.f(r10, r0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = r.b(r11, this);
        goto L7
    }

    public static final /* synthetic */ void r3(CpMicEffectPreview r0, z r1) {
        r0.setDynamicSvga(r1);
    }

    private final void s3(String r3, String r4, SVGADynamicEntity r5) {
        g.H(getContext(), r3, new b(r3, r5, r4));
    }

    private final void setDynamicSvga(z r5) {
        SVGADynamicEntity r0 = new SVGADynamicEntity();
        com.yy.hiyo.tools.revenue.cp.privilege.data.a r1 = this.f;
        String r2 = "";
        if (r1 == null) goto L6;
        String r3 = r1.a();
        if (r3 == null) goto L6;
    L7:
        s3(r3, "touxiang1", r0);
        com.yy.hiyo.tools.revenue.cp.privilege.data.a r4 = this.f;
        if (r4 == null) goto L13;
        String r6 = r4.b();
        if (r6 == null) goto L13;
        r2 = r6;
    L13:
        s3(r2, "touxiang2", r0);
        h r7 = new h(r5, r0);
        this.d.c.setImageDrawable(r7);
        this.d.c.A();
        return;
    L6:
        r3 = "";
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void onHide() {
        this.d.c.I();
    }

    public final void onShow() {
        this.d.c.A();
    }

    public final void setData(@NotNull com.yy.hiyo.tools.revenue.cp.privilege.data.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.f = r3;
        i.l(this.d.c, r3.c(), new c(this));
    }
}
