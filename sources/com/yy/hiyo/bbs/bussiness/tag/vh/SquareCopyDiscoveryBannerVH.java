package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SquareCopyDiscoveryBannerVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.tag.bean.t> {

    @NotNull
    public static final b d = null;

    @NotNull
    private static final kotlin.j<String> f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.q2 b;

    @NotNull
    private final com.yy.appbase.ui.widget.banner.e c;

    public static final class a extends com.yy.appbase.ui.widget.banner.e {
        final /* synthetic */ SquareCopyDiscoveryBannerVH e;

        a(SquareCopyDiscoveryBannerVH r1) {
            this.e = r1;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemContainer");
            if (r2 >= this.e.getData().a().size()) goto L11;
            if (r2 < 0) goto L12;
            com.yy.appbase.recommend.bean.b r4 = this.e.getData().a().get(r2);
            com.yy.appbase.service.i0 r5 = (com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class);
            if (r4 == null) goto L8;
            String r6 = r4.b();
        L9:
            r5.FI(Uri.parse(r6));
            return;
        L8:
            r6 = null;
            goto L9
        L12:
            return;
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.t, SquareCopyDiscoveryBannerVH> {
            a() {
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
            protected SquareCopyDiscoveryBannerVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.q2 r8 = com.yy.hiyo.bbs.databinding.q2.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new SquareCopyDiscoveryBannerVH(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.q2.c(r9, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(b r0) {
            return r0.b();
        }

        private final String b() {
            return (String) SquareCopyDiscoveryBannerVH.s().getValue();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.t, SquareCopyDiscoveryBannerVH> c() {
            return new a();
        }
    }

    static {
        d = new b(null);
        f = kotlin.k.b(SquareCopyDiscoveryBannerVH$Companion$bgUrlFix$2.INSTANCE);
    }

    public SquareCopyDiscoveryBannerVH(@NotNull com.yy.hiyo.bbs.databinding.q2 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
        r3.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r3.b.dd(6);
        r3.b.Nc(true);
        a r0 = new a(this);
        this.c = r0;
        r3.b.Vc(r0);
    }

    public static final /* synthetic */ kotlin.j s() {
        return f;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.bbs.bussiness.tag.bean.t r1) {
        t(r1);
    }

    public void t(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.t r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        com.yy.appbase.ui.widget.banner.e r0 = this.c;
        List<com.yy.appbase.recommend.bean.b> r6 = r5.a();
        if (r6 == null) goto L8;
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L9;
        r1.add(((com.yy.appbase.recommend.bean.b) r7.next()).c() + b.a(d));
    L9:
        r0.m(r1);
        return;
    L8:
        r1 = null;
        goto L9
    }
}
