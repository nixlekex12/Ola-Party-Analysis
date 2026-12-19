package com.yy.hiyo.channel.module.recommend.base.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.common.event.c;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.banner.e;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BannerVH extends BaseVH<com.yy.appbase.recommend.bean.a> {

    @NotNull
    public static final b h = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.databinding.a d;

    @NotNull
    private final j f;

    @NotNull
    private final e g;

    public static final class a extends e {
        final /* synthetic */ BannerVH e;

        a(BannerVH r1) {
            this.e = r1;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r5, @NotNull View r6) {
            Intrinsics.checkNotNullParameter(r6, "itemContainer");
            if (r5 >= this.e.getData().a().size()) goto L9;
            if (r5 < 0) goto L10;
            com.yy.appbase.recommend.bean.b r7 = this.e.getData().a().get(r5);
            com.yy.appbase.common.event.b r0 = BannerVH.w(this.e);
            if (r0 == null) goto L11;
            com.yy.appbase.common.event.b.a.a(r0, new com.yy.appbase.recommend.common.a(r7, null, this.e.getData(), r5), null, 2, null);
            return;
        L11:
            return;
        L10:
            return;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public /* bridge */ /* synthetic */ void i(int r1, View r2) {
            n(r1, (RecycleImageView) r2);
        }

        public void n(int r3, @NotNull RecycleImageView r4) {
            Intrinsics.checkNotNullParameter(r4, "itemView");
            if (r3 >= this.e.getData().a().size()) goto L9;
            if (r3 < 0) goto L10;
            com.yy.appbase.recommend.bean.b r5 = this.e.getData().a().get(r3);
            com.yy.appbase.common.event.b r6 = BannerVH.w(this.e);
            if (r6 == null) goto L11;
            com.yy.appbase.common.event.b.a.a(r6, new com.yy.appbase.recommend.common.b(r5), null, 2, null);
            return;
        L11:
            return;
        L10:
            return;
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.appbase.recommend.bean.a, BannerVH> {
            final /* synthetic */ c b;

            a(c r1) {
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
            protected BannerVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.base.databinding.a r8 = com.yy.hiyo.channel.module.recommend.base.databinding.a.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                BannerVH r9 = new BannerVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.base.databinding.a.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.a, BannerVH> a(@Nullable c r2) {
            return new a(r2);
        }
    }

    static {
        h = new b(null);
    }

    public BannerVH(@NotNull com.yy.hiyo.channel.module.recommend.base.databinding.a r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = k.b(BannerVH$urlFix$2.INSTANCE);
        r4.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r4.b.dd(6);
        r4.b.Nc(true);
        a r1 = new a(this);
        this.g = r1;
        r4.b.Vc(r1);
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b w(BannerVH r0) {
        return r0.t();
    }

    private final String x() {
        return (String) this.f.getValue();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.a) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        e r0 = this.g;
        List<com.yy.appbase.recommend.bean.b> r6 = r5.a();
        ArrayList r1 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r1.add(((com.yy.appbase.recommend.bean.b) r7.next()).c() + x());
        goto L4
    L6:
        r0.m(r1);
    }
}
