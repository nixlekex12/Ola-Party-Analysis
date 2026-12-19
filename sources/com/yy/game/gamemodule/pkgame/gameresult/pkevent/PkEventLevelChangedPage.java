package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkEventLevelChangedPage extends FrameLayout {

    @NotNull
    private final com.yy.game.databinding.h a;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ Function1<Bitmap, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Bitmap, Unit> r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            this.a.invoke(null);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r2) {
            this.a.invoke(r2);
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

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ DanInfo b;
        final /* synthetic */ PkEventLevelChangedPage c;

        public static final class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ PkEventLevelChangedPage a;

            a(PkEventLevelChangedPage r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
                PkEventLevelChangedPage.e(this.a).d.H(0.8d, true);
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        b(Bitmap r1, DanInfo r2, PkEventLevelChangedPage r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r5) {
            Intrinsics.checkNotNullParameter(r5, "svgaVideoEntity");
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            Bitmap r1 = this.a;
            if (r1 == null) goto L5;
            r0.n(r1, "huaban");
        L6:
            com.opensource.svgaplayer.h r2 = new com.opensource.svgaplayer.h(r5, r0);
            PkEventLevelChangedPage.e(this.c).d.setFillMode(SVGAImageView.FillMode.Forward);
            PkEventLevelChangedPage.e(this.c).d.setLoops(-1);
            PkEventLevelChangedPage.e(this.c).d.setImageDrawable(r2);
            PkEventLevelChangedPage.e(this.c).d.A();
            PkEventLevelChangedPage.e(this.c).d.setClearsAfterStop(false);
            PkEventLevelChangedPage.e(this.c).d.setCallback(new a(this.c));
            return;
        L5:
            String r3 = this.b.icon;
            Intrinsics.checkNotNullExpressionValue(r3, "levelInfo.icon");
            r0.o(r3, "huaban");
            goto L6
        }
    }

    @JvmOverloads
    public PkEventLevelChangedPage(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.h r7 = com.yy.game.databinding.h.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, tru…ownGradeBinding::inflate)");
        this.a = r7;
        AppCompatTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.title");
        com.yy.weight.extensions.k.I(r8);
        r7.b().setOnClickListener(new d(this));
        setAlpha(0.0f);
        setScaleX(0.5f);
        setScaleY(0.5f);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.game.databinding.h.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ PkEventLevelChangedPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(PkEventLevelChangedPage r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(boolean r0, PkEventLevelChangedPage r1, DanInfo r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void c(PkEventLevelChangedPage r0) {
        h(r0);
    }

    private static final void d(PkEventLevelChangedPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g();
    }

    public static final /* synthetic */ com.yy.game.databinding.h e(PkEventLevelChangedPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void f(PkEventLevelChangedPage r0, DanInfo r1, Bitmap r2) {
        r0.m(r1, r2);
    }

    private final void g() {
        ViewCompat.e(this).b(0.0f).r(new e(this)).o();
    }

    private static final void h(PkEventLevelChangedPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private final void i(String r3, Function1<? super Bitmap, Unit> r4) {
        com.yy.base.imageloader.g.H(getContext(), r3, new a(r4));
    }

    private static final void k(boolean r1, final PkEventLevelChangedPage r2, final DanInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$levelInfo");
        if (r1 == false) goto L5;
        r2.n(r3);
    L6:
        String r4 = r3.icon;
        Intrinsics.checkNotNullExpressionValue(r4, "levelInfo.icon");
        r2.i(r4, new PkEventLevelChangedPage$startAnim$1$1(r2, r3));
        ViewCompat.e(r2).b(1.0f).g(1.0f).h(1.0f).o();
        com.yy.game.module.matchgame.service.a.c(com.yy.game.module.matchgame.service.a.a, "pk_challnge_pop_change_show", null, 2, null);
        return;
    L5:
        r2.l(r3);
        goto L6
    }

    private final void l(DanInfo r10) {
        com.yy.base.logger.m.l("PkEventLevelChangedPage", "startDownGradeAnim levelInfo = " + r10, new Object[0]);
        this.a.f.setShadowLayer((float) w0.d((float) 4), 0.0f, 2.0f, -3808267);
        this.a.f.setText(R.string.pk_event_down_grade);
        this.a.f.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) this.a.f.getMeasuredHeight(), -1, -3808267, Shader.TileMode.CLAMP));
    }

    private final void m(DanInfo r4, Bitmap r5) {
        String r0 = com.yy.game.a.Z.f();
        com.yy.framework.core.ui.svga.i.l(this.a.d, r0, new b(r5, r4, this));
    }

    private final void n(DanInfo r10) {
        com.yy.base.logger.m.l("PkEventLevelChangedPage", "startUpgradeAnim levelInfo = " + r10, new Object[0]);
        this.a.f.setShadowLayer((float) w0.d((float) 4), 0.0f, 2.0f, -410092);
        this.a.f.setText(R.string.pk_event_upgrade);
        this.a.f.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) w0.d((float) 60), -1, -410092, Shader.TileMode.REPEAT));
    }

    public final boolean j(final boolean r2, @NotNull final DanInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "levelInfo");
        return post(new c(r2, this, r3));
    }
}
