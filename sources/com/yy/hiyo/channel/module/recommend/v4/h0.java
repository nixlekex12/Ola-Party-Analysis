package com.yy.hiyo.channel.module.recommend.v4;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.core.ui.UnRecycleSvgaView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.widget.b> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final SVGADynamicEntity d;
    private int f;
    private UnRecycleSvgaView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v4.h0$a$a, reason: collision with other inner class name */
        public static final class C1498a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.widget.b, h0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1498a(com.yy.appbase.common.event.c r1) {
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
            protected h0 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_discovery_more_group, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                h0 r6 = new h0(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.widget.b, h0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1498a(r2);
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ String a;
        final /* synthetic */ h0 b;

        b(String r1, h0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.l("DiscoveryMoreGroupVH", "gameIcon loadFial:" + this.a + ", count:" + h0.z(this.b) + '!', new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r6) {
            int r1 = 0;
            com.yy.base.logger.m.l("DiscoveryMoreGroupVH", "gameIcon loadSuccess:" + this.a + ", count:" + h0.z(this.b) + '!', new Object[0]);
            if (r6 == null) goto L5;
            h0 r0 = this.b;
            h0.A(r0).n(r6, "key" + (h0.z(r0) + 1));
        L5:
            h0 r7 = this.b;
            h0.B(r7, h0.z(r7) + 1);
            h0.z(r7);
            int r8 = h0.z(this.b);
            com.yy.hiyo.channel.module.recommend.base.widget.b r2 = this.b.getData();
            if (r2 == null) goto L10;
            List<String> r3 = r2.a();
            if (r3 == null) goto L10;
            r1 = r3.size();
        L10:
            if (r8 >= r1) goto L14;
            if (h0.z(this.b) >= 6) goto L14;
            return;
        L14:
            if (h0.y(this.b).m() == true) goto L18;
            h0.C(this.b);
            return;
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

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ h0 a;

        c(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.l("DiscoveryMoreGroupVH", "startIconsSvgaReal loadSvgaCover fail!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull com.opensource.svgaplayer.z r4) {
            Intrinsics.checkNotNullParameter(r4, "svgaVideoEntity");
            com.yy.base.logger.m.l("DiscoveryMoreGroupVH", "startIconsSvgaReal loadSvgaCover success!", new Object[0]);
            h0.y(this.a).x(r4, h0.A(this.a));
            h0.y(this.a).A();
            UnRecycleSvgaView r5 = h0.y(this.a);
            Intrinsics.checkNotNullExpressionValue(r5, "avatarSvga");
            com.yy.weight.extensions.k.Y(r5);
        }
    }

    static {
        h = new a(null);
    }

    public h0(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = new SVGADynamicEntity();
        this.g = (UnRecycleSvgaView) r3.findViewById(R.id.avatar_svga);
        com.yy.weight.press.d.b r0 = new com.yy.weight.press.d.b();
        r0.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        Unit r1 = Unit.a;
        com.yy.weight.press.d.e(r3, true, r0);
        r3.setOnClickListener(new g0(this));
    }

    public static final /* synthetic */ SVGADynamicEntity A(h0 r0) {
        return r0.d;
    }

    public static final /* synthetic */ void B(h0 r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void C(h0 r0) {
        r0.G();
    }

    private final void D(Context r2, String r3) {
        com.yy.base.imageloader.g.H(r2, r3, new b(r3, this));
    }

    private final void F(com.yy.hiyo.channel.module.recommend.base.widget.b r4) {
        Iterator<T> r5 = r4.a().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r0 = (String) r5.next();
        Context r1 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.context");
        D(r1, r0);
        goto L4
    }

    private final void G() {
        DyResLoader r0 = DyResLoader.a;
        UnRecycleSvgaView r1 = this.g;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.appbase.c.h;
        Intrinsics.checkNotNullExpressionValue(r2, "more_game_switch");
        r0.k(r1, r2, new c(this));
    }

    public static /* synthetic */ void w(h0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(h0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.v(), null, 2, null);
        return;
    }

    public static final /* synthetic */ UnRecycleSvgaView y(h0 r0) {
        return r0.g;
    }

    public static final /* synthetic */ int z(h0 r0) {
        return r0.f;
    }

    public void E(@NotNull com.yy.hiyo.channel.module.recommend.base.widget.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f = 0;
        this.d.b();
        UnRecycleSvgaView r1 = this.g;
        if (r1 == null) goto L6;
        r1.setLoops(-1);
    L6:
        UnRecycleSvgaView r2 = this.g;
        if (r2 == null) goto L10;
        r2.setClearsAfterStop(false);
    L10:
        F(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        this.g.I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        int r0 = this.f;
        com.yy.hiyo.channel.module.recommend.base.widget.b r1 = getData();
        if (r1 == null) goto L7;
        List<String> r2 = r1.a();
        if (r2 == null) goto L7;
        int r3 = r2.size();
    L8:
        if (r0 >= r3) goto L12;
        if (this.f >= 6) goto L12;
        return;
    L12:
        if (this.g.m() == true) goto L16;
        G();
        return;
    L16:
        return;
    L7:
        r3 = 0;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((com.yy.hiyo.channel.module.recommend.base.widget.b) r1);
    }
}
