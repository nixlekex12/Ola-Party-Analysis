package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.w;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.GetTabBannersForActivityReq;
import net.ihago.money.api.appconfigcenter.GetTabBannersForActivityRes;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i extends m<com.yy.hiyo.newchannellist.b> {

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.i d;

    @SourceDebugExtension
    public static final class a extends com.yy.appbase.ui.widget.banner.e {
        final /* synthetic */ com.yy.hiyo.newchannellist.b e;
        final /* synthetic */ i f;

        /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.v5.listui.holder.i$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2187a implements Runnable {
            final /* synthetic */ a a;
            final /* synthetic */ com.yy.hiyo.newchannellist.b b;

            public RunnableC2187a(a r1, com.yy.hiyo.newchannellist.b r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a r0 = this.a;
                List<com.yy.hiyo.newchannellist.a> r1 = this.b.H();
                ArrayList r2 = new ArrayList(kotlin.collections.r.w(r1, 10));
                Iterator<T> r3 = r1.iterator();
            L4:
                if (r3.hasNext() == false) goto L6;
                r2.add(((com.yy.hiyo.newchannellist.a) r3.next()).I());
                goto L4
            L6:
                r0.m(r2);
            }
        }

        a(com.yy.hiyo.newchannellist.b r3, i r4) {
            this.e = r3;
            this.f = r4;
            com.yy.base.taskexecutor.u.X(new RunnableC2187a(this, r3), 0);
        }

        @Override // com.yy.appbase.ui.widget.banner.e, com.yy.appbase.ui.widget.banner.b
        public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
            return j(r1, r2);
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r7, @NotNull View r8) {
            Intrinsics.checkNotNullParameter(r8, "itemContainer");
            if (r7 >= this.e.H().size()) goto L7;
            if (r7 < 0) goto L8;
            com.yy.hiyo.newchannellist.a r1 = this.e.H().get(r7);
            com.yy.hiyo.newchannellist.v5.listui.n.a.a(this.f.w(), r1, this.f.getBindingAdapterPosition(), null, 4, null);
            return;
        L8:
            return;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public /* bridge */ /* synthetic */ void i(int r1, View r2) {
            n(r1, (RecycleImageView) r2);
        }

        @Override // com.yy.appbase.ui.widget.banner.e
        @NotNull
        public RecycleImageView j(@Nullable Context r3, int r4) {
            RecycleImageView r0 = new RecycleImageView(r3);
            r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
            r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            com.yy.base.imageloader.g.C(r0, k(r4), Integer.MIN_VALUE, Integer.MIN_VALUE);
            return r0;
        }

        public void n(int r7, @NotNull RecycleImageView r8) {
            Intrinsics.checkNotNullParameter(r8, "itemView");
            super.i(r7, r8);
            com.yy.hiyo.newchannellist.a r5 = (com.yy.hiyo.newchannellist.a) kotlin.collections.r.k0(this.e.H(), r7);
            if (r5 == null) goto L6;
            i r9 = this.f;
            com.yy.hiyo.newchannellist.b r10 = this.e;
            List<?> r11 = i.D(r9).s();
            Intrinsics.checkNotNullExpressionValue(r11, "adapter.items");
            int r4 = kotlin.collections.r.m0(r11, r10);
            r10.K(r5);
            com.yy.hiyo.newchannellist.hiido.a.a.n(r10.y(), r10.f(), r4, r5);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.newchannellist.b c;
        final /* synthetic */ i d;

        public b(int r1, long r2, com.yy.hiyo.newchannellist.b r4, i r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("BannerListItemHolder", "updateBannerByLocation: " + this.a + ", tabId " + this.b, new Object[0]);
            p0.a r0 = p0.a;
            Object r1 = net.ihago.money.api.appconfigcenter.b.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
            GetTabBannersForActivityReq r2 = new GetTabBannersForActivityReq.Builder().location(Integer.valueOf(this.a)).build();
            Intrinsics.checkNotNullExpressionValue(r2, "Builder()\n              …\n                .build()");
            GetTabBannersForActivityRes r3 = (GetTabBannersForActivityRes) ((net.ihago.money.api.appconfigcenter.b) ((com.yy.hiyo.proto.l) r1)).a(r2).e().getRes();
            if (r3 == null) goto L5;
            List<RoomBanner> r4 = r3.banners;
        L6:
            if (r4 != null) goto L8;
            r4 = kotlin.collections.r.m();
        L8:
            ArrayList r5 = new ArrayList(kotlin.collections.r.w(r4, 10));
            Iterator<T> r6 = r4.iterator();
        L10:
            if (r6.hasNext() == false) goto L12;
            RoomBanner r7 = (RoomBanner) r6.next();
            Intrinsics.checkNotNullExpressionValue(r7, "it");
            r5.add(w.j(r7));
            goto L10
        L12:
            this.c.L(true);
            com.yy.hiyo.newchannellist.b r8 = this.c;
            if (r5.isEmpty() == false) goto L15;
            List<com.yy.hiyo.newchannellist.a> r9 = this.c.H();
        L16:
            r8.M(r9);
            com.yy.base.logger.m.l("BannerListItemHolder", "updateBannerByLocation response " + r5, new Object[0]);
            com.yy.base.taskexecutor.u.X(new c(this.d, this.c), 0);
            return;
        L15:
            r9 = r5;
            goto L16
        L5:
            r4 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.newchannellist.b b;

        public c(i r1, com.yy.hiyo.newchannellist.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.E(this.a, this.b);
        }
    }

    public i(@NotNull me.drakeet.multitype.f r2, @NotNull ViewGroup r3, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r4, @NotNull com.yy.hiyo.newchannellist.databinding.i r5) {
        Intrinsics.checkNotNullParameter(r2, "adapter");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r6 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.root");
        super(r6, r4);
        this.c = r2;
        this.d = r5;
        r5.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r5.b.dd(6);
        r5.b.Nc(true);
        View r7 = r5.b.findViewById(R.id.circleIndicator);
        Intrinsics.checkNotNullExpressionValue(r7, "binding.banner.findViewB…ew>(R.id.circleIndicator)");
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        if (r8 == null) goto L7;
        ViewGroup.MarginLayoutParams r9 = (ViewGroup.MarginLayoutParams) r8;
        r9.topMargin = w0.d(5);
        r7.setLayoutParams(r9);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public /* synthetic */ i(me.drakeet.multitype.f r1, ViewGroup r2, com.yy.hiyo.newchannellist.v5.listui.n r3, com.yy.hiyo.newchannellist.databinding.i r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = com.yy.hiyo.newchannellist.databinding.i.c(LayoutInflater.from(r2.getContext()), r2, false);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ me.drakeet.multitype.f D(i r0) {
        return r0.c;
    }

    public static final /* synthetic */ void E(i r0, com.yy.hiyo.newchannellist.b r1) {
        r0.G(r1);
    }

    private final void G(com.yy.hiyo.newchannellist.b r5) {
        com.yy.base.logger.m.l("BannerListItemHolder", "updateBanner: " + r5, new Object[0]);
        this.d.b.Vc(new a(r5, this));
        r5.K((com.yy.hiyo.newchannellist.a) kotlin.collections.r.k0(r5.H(), 0));
        this.d.b.Ec();
    }

    private final void H(com.yy.hiyo.newchannellist.b r9, long r10, int r12) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(r12, r10, r9, this), 0, r0.a());
    }

    public void F(@NotNull com.yy.hiyo.newchannellist.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.logger.m.l("BannerListItemHolder", "setData: " + r4, new Object[0]);
        if (r4.J() == false) goto L5;
        H(r4, r4.y(), r4.I());
        return;
    L5:
        G(r4);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        F((com.yy.hiyo.newchannellist.b) r1);
    }
}
