package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.b0> implements com.yy.hiyo.channel.module.recommend.v6.viewholder.b {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.v d;
    private long f;

    @NotNull
    private SVGADynamicEntity g;

    @Nullable
    private com.opensource.svgaplayer.z h;

    @NotNull
    private List<List<String>> i;
    private int j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.e1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1460a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.b0, e1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1460a(com.yy.appbase.common.event.c r1) {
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
            protected e1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.v r8 = com.yy.hiyo.channel.module.recommend.databinding.v.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                e1 r9 = new e1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.v.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.b0, e1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1460a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.opensource.svgaplayer.e {
        final /* synthetic */ e1 a;

        b(e1 r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
            com.yy.base.logger.m.l("PartyMasterGroupVH", "onRepeat", new Object[0]);
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            int r0 = 0;
            com.yy.base.logger.m.l("PartyMasterGroupVH", "onFinished", new Object[0]);
            if (this.a.C().isEmpty() == false) goto L6;
            com.yy.base.logger.m.l("PartyMasterGroupVH", "innerPlayAnim onFinished dataList.isEmpty()", new Object[0]);
            return;
        L6:
            SVGADynamicEntity r1 = new SVGADynamicEntity();
            int r2 = this.a.A();
            if (this.a.C().size() > r2) goto L9;
            this.a.H(0);
            r2 = 0;
        L9:
            List<String> r3 = this.a.C().get(r2);
            e1 r4 = this.a;
            Iterator<T> r5 = r3.iterator();
        L11:
            if (r5.hasNext() == false) goto L33;
            Object r6 = r5.next();
            int r7 = r0 + 1;
            if (r0 >= 0) goto L15;
            kotlin.collections.r.v();
        L15:
            String r8 = (String) r6;
            if (r0 == 0) goto L28;
            if (r0 == 1) goto L25;
            if (r0 != 2) goto L31;
            if (com.yy.base.utils.p1.G(r8) == false) goto L31;
            String r9 = "img_36";
        L30:
            e1.z(r4, r1, r8, r9);
        L31:
            r0 = r7;
            goto L11
        L25:
            if (com.yy.base.utils.p1.G(r8) == false) goto L31;
            r9 = "img_20";
            goto L30
        L28:
            if (com.yy.base.utils.p1.G(r8) == false) goto L31;
            r9 = "img_16";
            goto L30
        L33:
            if (this.a.B().c == null) goto L42;
            this.a.B().c.x(this.a.D(), r1);
            this.a.B().c.A();
            e1 r10 = this.a;
            r10.H(r10.A() + 1);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
            com.yy.base.logger.m.l("PartyMasterGroupVH", "onPause", new Object[0]);
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;

        c(SVGADynamicEntity r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            com.yy.weight.image.a r4 = com.yy.weight.image.a.d(r3);
            r4.j(com.yy.base.utils.w0.d(14.0f));
            SVGADynamicEntity r0 = this.a;
            Bitmap r5 = com.yy.weight.image.a.c(r4);
            Intrinsics.checkNotNullExpressionValue(r5, "drawableToBitmap(drawable)");
            r0.n(r5, this.b);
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

    @SourceDebugExtension
    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e1 a;

        d(e1 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r8) {
            this.a.J(r8);
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            if (this.a.C().size() <= 0) goto L28;
            int r2 = 0;
            List<String> r1 = this.a.C().get(0);
            e1 r3 = this.a;
            Iterator<T> r4 = r1.iterator();
        L6:
            if (r4.hasNext() == false) goto L28;
            Object r5 = r4.next();
            int r6 = r2 + 1;
            if (r2 >= 0) goto L10;
            kotlin.collections.r.v();
        L10:
            String r7 = (String) r5;
            if (r2 == 0) goto L24;
            if (r2 == 1) goto L21;
            if (r2 != 2) goto L27;
            if (com.yy.base.utils.p1.G(r7) == false) goto L27;
            String r9 = "img_36";
        L26:
            e1.z(r3, r0, r7, r9);
        L27:
            r2 = r6;
            goto L6
        L21:
            if (com.yy.base.utils.p1.G(r7) == false) goto L27;
            r9 = "img_20";
            goto L26
        L24:
            if (com.yy.base.utils.p1.G(r7) == false) goto L27;
            r9 = "img_16";
        L28:
            if (r8 != null) goto L30;
            return;
        L30:
            if (this.a.B().c == null) goto L40;
            this.a.B().c.x(r8, r0);
            e1.y(this.a);
            return;
        }
    }

    static {
        k = new a(null);
    }

    public e1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.v r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.g = new SVGADynamicEntity();
        this.i = new ArrayList();
        this.itemView.setOnClickListener(new d1(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final List<List<String>> E(List<String> r9) {
        ArrayList r0 = new ArrayList();
        int r1 = r9.size();
        int r2 = 0;
        int r3 = 6;
        int r4 = kotlin.internal.c.c(0, r1, 6);
        if (r4 < 0) goto L12;
    L4:
        int r5 = r2 + 6;
        if (r5 <= r1) goto L7;
        r3 = r1 - r2;
    L7:
        List<String> r6 = r9.subList(r2, r2 + r3);
        if ((!r6.isEmpty()) == false) goto L10;
        r0.add(r6);
    L10:
        if (r2 == r4) goto L12;
        r2 = r5;
    L12:
        return r0;
    }

    private final void F() {
        this.d.c.setLoops(1);
        this.d.c.A();
        this.d.c.setCallback(new b(this));
    }

    private final void G(SVGADynamicEntity r5, String r6, String r7) {
        com.yy.base.imageloader.g.H(com.yy.base.g.b, r6 + com.yy.base.utils.x1.v(CommonExtensionsKt.d(96).intValue(), CommonExtensionsKt.d(96).intValue(), false), new c(r5, r7));
    }

    public static /* synthetic */ void w(e1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(e1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.b0 r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.x0(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ void y(e1 r0) {
        r0.F();
    }

    public static final /* synthetic */ void z(e1 r0, SVGADynamicEntity r1, String r2, String r3) {
        r0.G(r1, r2, r3);
    }

    public final int A() {
        return this.j;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.v B() {
        return this.d;
    }

    @NotNull
    public final List<List<String>> C() {
        return this.i;
    }

    @Nullable
    public final com.opensource.svgaplayer.z D() {
        return this.h;
    }

    public final void H(int r1) {
        this.j = r1;
    }

    public void I(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.b0 r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.f = r7.c();
        YYTextView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvTitle");
        com.yy.weight.extensions.k.I(r0);
        SpannableStringBuilder r1 = new SpannableStringBuilder('1' + com.yy.base.utils.x0.k(R.string.party_title_listen_together));
        Drawable r2 = com.yy.base.utils.x0.e(R.drawable.icon_radio_station_title);
        r2.setBounds(0, 0, com.yy.base.utils.w0.d(22.0f), com.yy.base.utils.w0.d(22.0f));
        r1.setSpan(new com.yy.weight.span.h(r2, 2, 0.0f), 0, 1, 1);
        this.d.d.setText(r1);
        if (r7.q() == null) goto L5;
        this.i.clear();
        this.i.addAll(E(r7.q()));
    L5:
        YYSvgaImageView r8 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.svgaHeadList");
        DyResLoader r3 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.module.recommend.v.D;
        Intrinsics.checkNotNullExpressionValue(r4, "party_listen_together");
        r3.k(r8, r4, new d(this));
    }

    public final void J(@Nullable com.opensource.svgaplayer.z r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void f() {
        if (this.d.c == null) goto L6;
        com.yy.base.logger.m.l("ListenTogetherGroupVH", "pauseAnimation", new Object[0]);
        this.d.c.I();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void j() {
        if (super.isViewHide() == false) goto L6;
        return;
    L6:
        if (this.d.c == null) goto L9;
        com.yy.base.logger.m.l("ListenTogetherGroupVH", "resumeAnimation", new Object[0]);
        this.d.c.A();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.hiyo.channel.base.hiido.a.a.o(2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        f();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        j();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        I((com.yy.hiyo.channel.module.recommend.base.bean.b0) r1);
    }
}
