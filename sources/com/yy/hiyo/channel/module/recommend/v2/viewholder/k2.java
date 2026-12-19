package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.common.widget.LifecycleFrameLayout;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k2 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.z0> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.d0 d;
    private boolean f;

    @Nullable
    private com.yy.hiyo.dyres.inner.d g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.k2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1469a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.z0, k2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1469a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected k2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.d0 r8 = com.yy.hiyo.channel.module.recommend.databinding.d0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                k2 r9 = new k2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.d0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.z0, k2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1469a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ k2 a;

        b(k2 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append("DyResLoader loadSvga error, key=");
            r0.append(k2.y(this.a));
            r0.append(", ");
            if (r3 == null) goto L5;
            String r4 = r3.getMessage();
        L6:
            r0.append(r4);
            com.yy.base.logger.m.d("FTChannelNewListRankingVH", r0.toString(), new Object[0]);
            return;
        L5:
            r4 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r14) {
            if (r14 != null) goto L4;
            return;
        L4:
            k2.A(this.a, true);
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            String r1 = com.yy.base.utils.x1.j(75);
            Intrinsics.checkNotNullExpressionValue(r1, "getCircleThumbnailPostfi…ils.THUMBNAIL_SMALL_SIZE)");
            Iterator<T> r2 = this.a.getData().b().iterator();
        L6:
            if (r2.hasNext() == false) goto L19;
            com.yy.hiyo.channel.module.recommend.base.bean.a1 r3 = (com.yy.hiyo.channel.module.recommend.base.bean.a1) r2.next();
            if (CommonExtensionsKt.k(r3.a()) == false) goto L6;
            long r10 = r3.b();
            if (r10 == 1) goto L11;
            if (r10 == 2) goto L15;
            if (r10 != 3) goto L6;
            String r4 = r3.a() + r1;
            String r5 = "img_419";
        L12:
            r0.o(r4, r5);
            goto L6
        L15:
            r4 = r3.a() + r1;
            r5 = "img_415";
            goto L12
        L11:
            r4 = r3.a() + r1;
            r5 = "img_411";
            goto L12
        L19:
            Iterator<T> r6 = this.a.getData().a().iterator();
        L21:
            if (r6.hasNext() == false) goto L34;
            com.yy.hiyo.channel.module.recommend.base.bean.a1 r7 = (com.yy.hiyo.channel.module.recommend.base.bean.a1) r6.next();
            if (CommonExtensionsKt.k(r7.a()) == false) goto L21;
            long r11 = r7.b();
            if (r11 == 1) goto L26;
            if (r11 == 2) goto L30;
            if (r11 != 3) goto L21;
            String r8 = r7.a() + r1;
            String r12 = "img_456";
        L27:
            r0.o(r8, r12);
            goto L21
        L30:
            r8 = r7.a() + r1;
            r12 = "img_451";
            goto L27
        L26:
            r8 = r7.a() + r1;
            r12 = "img_423";
            goto L27
        L34:
            String r9 = com.yy.base.utils.x0.k(R.string.title_roomlist_charisma_ranking);
            r0.q(new StaticLayout(r9, 0, r9.length(), k2.z(this.a), 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "img_557");
            String r13 = com.yy.base.utils.x0.k(R.string.title_roomlist_contribution_ranking);
            r0.q(new StaticLayout(r13, 0, r13.length(), k2.z(this.a), 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "img_554");
            this.a.B().b.setImageDrawable(new com.opensource.svgaplayer.h(r14, r0));
            this.a.B().b.A();
        }
    }

    public static final class c implements com.opensource.svgaplayer.e {
        final /* synthetic */ k2 a;

        c(k2 r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r4, double r5) {
            k2 r6 = this.a;
            if (r5 >= 0.5d) goto L5;
            boolean r7 = true;
        L6:
            k2.A(r6, r7);
            return;
        L5:
            r7 = false;
            goto L6
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
            k2.A(this.a, true);
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    static {
        h = new a(null);
    }

    public k2(@NotNull com.yy.hiyo.channel.module.recommend.databinding.d0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        LifecycleFrameLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = true;
        this.itemView.setOnClickListener(new j2(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static final /* synthetic */ void A(k2 r0, boolean r1) {
        r0.f = r1;
    }

    private final TextPaint C() {
        TextPaint r0 = new TextPaint();
        r0.setColor(com.yy.base.utils.i.e("#ffffff"));
        r0.setTextSize(com.yy.base.utils.w0.n(11.0f));
        if (com.yy.base.utils.e0.i() == false) goto L5;
        Paint.Align r1 = Paint.Align.RIGHT;
    L6:
        r0.setTextAlign(r1);
        r0.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        return r0;
    L5:
        r1 = Paint.Align.LEFT;
        goto L6
    }

    public static /* synthetic */ void w(k2 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(k2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.j0(r2.f), null, 2, null);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.dyres.inner.d y(k2 r0) {
        return r0.g;
    }

    public static final /* synthetic */ TextPaint z(k2 r0) {
        return r0.C();
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.d0 B() {
        return this.d;
    }

    public void D(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.z0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        int r3 = com.yy.base.utils.a1.f().m() - com.yy.base.utils.w0.d(30.0f);
        ViewGroup.LayoutParams r0 = this.d.b.getLayoutParams();
        r0.width = r3;
        r0.height = (r3 * 130) / 660;
        this.itemView.setBackgroundResource(R.drawable.bg_ranking_round_rect);
        if (com.yy.base.utils.e0.i() == false) goto L5;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.module.recommend.v.G;
    L6:
        this.g = r4;
        this.d.b.setCallback(new c(this));
        return;
    L5:
        r4 = com.yy.hiyo.channel.module.recommend.v.F;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.hiyo.dyres.inner.d r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.d.b;
        Intrinsics.e(r0);
        r1.k(r2, r0, new b(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.d.b.I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.channel.module.recommend.base.bean.z0) r1);
    }
}
