package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class H5DetailGroupVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.y> implements com.yy.hiyo.channel.module.recommend.v6.viewholder.b {

    @NotNull
    public static final a m = null;

    @NotNull
    private static final kotlin.j<Pair<Integer, Integer>> n = null;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;
    private long i;

    @Nullable
    private com.opensource.svgaplayer.z j;

    @NotNull
    private List<List<String>> k;
    private int l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.H5DetailGroupVH$a$a, reason: collision with other inner class name */
        public static final class C1451a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y, H5DetailGroupVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1451a(com.yy.appbase.common.event.c r1) {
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
            protected H5DetailGroupVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_group_h5, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                H5DetailGroupVH r6 = new H5DetailGroupVH(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Pair a(a r0) {
            return r0.b();
        }

        private final Pair<Integer, Integer> b() {
            return (Pair) H5DetailGroupVH.z().getValue();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y, H5DetailGroupVH> c(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1451a(r2);
        }
    }

    public static final class b implements com.opensource.svgaplayer.e {
        final /* synthetic */ H5DetailGroupVH a;

        b(H5DetailGroupVH r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
            com.yy.base.logger.m.l("H5GroupVH", "onRepeat", new Object[0]);
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            int r0 = 0;
            com.yy.base.logger.m.l("H5GroupVH", "onFinished", new Object[0]);
            SVGADynamicEntity r1 = new SVGADynamicEntity();
            int r2 = H5DetailGroupVH.y(this.a);
            if (H5DetailGroupVH.A(this.a).size() > r2) goto L5;
            H5DetailGroupVH.F(this.a, 0);
        L7:
            if (H5DetailGroupVH.A(this.a).size() <= r0) goto L9;
            H5DetailGroupVH r3 = this.a;
            H5DetailGroupVH.E(r3, r1, (List) H5DetailGroupVH.A(r3).get(r0));
        L9:
            SVGAImageView r4 = H5DetailGroupVH.B(this.a);
            if (r4 == null) goto L12;
            r4.x(H5DetailGroupVH.C(this.a), r1);
        L12:
            SVGAImageView r5 = H5DetailGroupVH.B(this.a);
            if (r5 == null) goto L15;
            r5.A();
        L15:
            H5DetailGroupVH r6 = this.a;
            H5DetailGroupVH.F(r6, H5DetailGroupVH.y(r6) + 1);
            return;
        L5:
            r0 = r2;
            goto L7
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
            com.yy.base.logger.m.l("H5GroupVH", "onPause", new Object[0]);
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
            this.a.n(r3, this.b);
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

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ H5DetailGroupVH a;

        d(H5DetailGroupVH r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r5) {
            H5DetailGroupVH.G(this.a, r5);
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            if (H5DetailGroupVH.A(this.a).size() <= 0) goto L5;
            H5DetailGroupVH r1 = this.a;
            H5DetailGroupVH.E(r1, r0, (List) H5DetailGroupVH.A(r1).get(0));
        L5:
            if (r5 == null) goto L11;
            SVGAImageView r2 = H5DetailGroupVH.B(this.a);
            if (r2 == null) goto L9;
            r2.x(r5, r0);
        L9:
            H5DetailGroupVH.D(this.a);
            return;
        }
    }

    static {
        m = new a(null);
        n = kotlin.k.b(H5DetailGroupVH$Companion$bgSize$2.INSTANCE);
    }

    public H5DetailGroupVH(@NotNull final View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.d = kotlin.k.a(r0, new H5DetailGroupVH$mBackgroundView$2(r3));
        this.f = kotlin.k.a(r0, new H5DetailGroupVH$mTitleView$2(r3));
        this.g = kotlin.k.a(r0, new H5DetailGroupVH$mSvgaView$2(r3));
        this.h = kotlin.k.a(r0, new H5DetailGroupVH$mActionBtn$2(r3));
        this.k = new ArrayList();
        r3.setOnClickListener(new a1(this));
        com.yy.weight.press.d.d(r3, true);
    }

    public static final /* synthetic */ List A(H5DetailGroupVH r0) {
        return r0.k;
    }

    public static final /* synthetic */ SVGAImageView B(H5DetailGroupVH r0) {
        return r0.J();
    }

    public static final /* synthetic */ com.opensource.svgaplayer.z C(H5DetailGroupVH r0) {
        return r0.j;
    }

    public static final /* synthetic */ void D(H5DetailGroupVH r0) {
        r0.M();
    }

    public static final /* synthetic */ void E(H5DetailGroupVH r0, SVGADynamicEntity r1, List r2) {
        r0.O(r1, r2);
    }

    public static final /* synthetic */ void F(H5DetailGroupVH r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void G(H5DetailGroupVH r0, com.opensource.svgaplayer.z r1) {
        r0.j = r1;
    }

    private final TextView H() {
        return (TextView) this.h.getValue();
    }

    private final RecycleImageView I() {
        return (RecycleImageView) this.d.getValue();
    }

    private final SVGAImageView J() {
        return (SVGAImageView) this.g.getValue();
    }

    private final TextView K() {
        return (TextView) this.f.getValue();
    }

    private final List<List<String>> L(List<String> r9) {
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

    private final void M() {
        SVGAImageView r0 = J();
        if (r0 == null) goto L6;
        r0.setLoops(1);
    L6:
        SVGAImageView r1 = J();
        if (r1 == null) goto L9;
        r1.A();
    L9:
        SVGAImageView r2 = J();
        if (r2 == null) goto L14;
        r2.setCallback(new b(this));
        return;
    }

    private final void N(SVGADynamicEntity r3, String r4, String r5) {
        com.yy.base.imageloader.g.H(com.yy.base.g.b, r4 + com.yy.base.utils.x1.j(75), new c(r3, r5));
    }

    private final void O(SVGADynamicEntity r5, List<String> r6) {
        Iterator<T> r7 = r6.iterator();
        int r0 = 0;
    L4:
        if (r7.hasNext() == false) goto L41;
        Object r1 = r7.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        String r3 = (String) r1;
        if (r0 == 0) goto L37;
        if (r0 == 1) goto L34;
        if (r0 == 2) goto L31;
        if (r0 == 3) goto L28;
        if (r0 == 4) goto L25;
        if (r0 != 5) goto L40;
        if (com.yy.base.utils.p1.G(r3) == false) goto L40;
        String r4 = "6";
    L39:
        N(r5, r3, r4);
    L40:
        r0 = r2;
        goto L4
    L25:
        if (com.yy.base.utils.p1.G(r3) == false) goto L40;
        r4 = "5";
        goto L39
    L28:
        if (com.yy.base.utils.p1.G(r3) == false) goto L40;
        r4 = "4";
        goto L39
    L31:
        if (com.yy.base.utils.p1.G(r3) == false) goto L40;
        r4 = "3";
        goto L39
    L34:
        if (com.yy.base.utils.p1.G(r3) == false) goto L40;
        r4 = "1";
        goto L39
    L37:
        if (com.yy.base.utils.p1.G(r3) == false) goto L40;
        r4 = "2";
        goto L39
    }

    private final void reportShowEvent() {
        if (com.yy.base.utils.r.o(new Object[]{getData().t()}) == false) goto L8;
        String r0 = getData().t();
        String r1 = com.yy.hiyo.amongus.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r1, "URI");
        if (kotlin.text.h.U(r0, r1, false, 2, null) == false) goto L9;
        com.yy.hiyo.amongus.base.b.d(com.yy.hiyo.amongus.base.b.a, "gang_up_card_show", 0, 2, null);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void w(H5DetailGroupVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(H5DetailGroupVH r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.y r6 = r4.getData();
        if ((r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.g0) == false) goto L8;
        com.yy.appbase.common.event.b r7 = r4.t();
        if (r7 == null) goto L7;
        com.yy.appbase.common.event.b.a.a(r7, new com.yy.hiyo.channel.module.recommend.v2.common.c((com.yy.hiyo.channel.module.recommend.base.bean.g0) r6), null, 2, null);
    L7:
        com.yy.framework.core.v.r().a(com.yy.appbase.growth.l.p0);
        return;
    L8:
        com.yy.appbase.common.event.b r8 = r4.t();
        if (r8 == null) goto L13;
        com.yy.hiyo.channel.module.recommend.base.bean.y r9 = r4.getData();
        Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r8, new com.yy.hiyo.channel.module.recommend.v2.common.s(r9), null, 2, null);
        return;
    }

    public static final /* synthetic */ int y(H5DetailGroupVH r0) {
        return r0.l;
    }

    public static final /* synthetic */ kotlin.j z() {
        return n;
    }

    public void P(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.y r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.i = r5.c();
        boolean r0 = r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.g0;
        TextView r1 = K();
        if (r0 == false) goto L6;
        if (r1 == null) goto L17;
        com.yy.weight.extensions.k.E(r1);
    L17:
        if (r5.s() == null) goto L20;
        this.k.clear();
        this.k.addAll(L(r5.s()));
    L20:
        if (TextUtils.isEmpty(r5.q()) == true) goto L25;
        TextView r2 = H();
        if (r2 == null) goto L25;
        r2.setText(r5.q());
    L25:
        ImageData.Builder<Drawable> r6 = com.yy.base.imageloader.g.s0(I(), r5.r()).p(R.drawable.bg_party_master_group);
        a r3 = m;
        r6.y(((Number) a.a(r3).getFirst()).intValue(), ((Number) a.a(r3).getSecond()).intValue()).m();
        DyResLoader r7 = DyResLoader.a;
        SVGAImageView r4 = J();
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.channel.module.recommend.v.E;
        Intrinsics.checkNotNullExpressionValue(r8, "party_master_head");
        r7.k(r4, r8, new d(this));
        if (r0 == false) goto L29;
        com.yy.framework.core.v.r().a(com.yy.appbase.growth.l.o0);
        return;
    L29:
        return;
    L6:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.Y(r1);
    L8:
        TextView r9 = K();
        if (r9 == null) goto L17;
        String r10 = r5.d();
        if (r10 != null) goto L15;
        r10 = "";
    L15:
        r9.setText(r10);
        goto L17
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void f() {
        com.yy.base.logger.m.l("H5GroupVH", "pauseAnimation", new Object[0]);
        SVGAImageView r0 = J();
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.b
    public void j() {
        if (super.isViewHide() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("H5GroupVH", "resumeAnimation", new Object[0]);
        SVGAImageView r0 = J();
        if (r0 == null) goto L9;
        r0.A();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        reportShowEvent();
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
        P((com.yy.hiyo.channel.module.recommend.base.bean.y) r1);
    }
}
