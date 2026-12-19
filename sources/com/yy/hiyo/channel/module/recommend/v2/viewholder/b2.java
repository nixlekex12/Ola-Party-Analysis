package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b2 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.v0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.i1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.b2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1457a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.v0, b2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1457a(com.yy.appbase.common.event.c r1) {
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
            protected b2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.i1 r8 = com.yy.hiyo.channel.module.recommend.databinding.i1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                b2 r9 = new b2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.i1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.v0, b2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1457a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public b2(@NotNull com.yy.hiyo.channel.module.recommend.databinding.i1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new a2(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(b2 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b2 r10, View r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r10.getData().e() == true) goto L5;
        com.yy.appbase.common.event.b r12 = r10.t();
        if (r12 == null) goto L17;
        com.yy.hiyo.channel.module.recommend.base.bean.v0 r13 = r10.getData();
        Intrinsics.checkNotNullExpressionValue(r13, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.module.recommend.v2.common.h0 r9 = new com.yy.hiyo.channel.module.recommend.v2.common.h0(r13, null, null, 6, null);
    L13:
        com.yy.appbase.common.event.b.a.a(r12, r9, null, 2, null);
        return;
    L17:
        return;
    L5:
        if (r10.d.d.isDownloading() == false) goto L7;
        r10.d.d.pause();
        return;
    L7:
        r12 = r10.t();
        if (r12 == null) goto L16;
        com.yy.hiyo.channel.module.recommend.base.bean.v0 r14 = r10.getData();
        Intrinsics.checkNotNullExpressionValue(r14, RemoteMessageConst.DATA);
        r9 = new com.yy.hiyo.channel.module.recommend.v2.common.h0(r14, null, null, 6, null);
        goto L13
    }

    private final void y() {
        int r0 = com.yy.base.utils.w0.d(52.0f);
        this.d.d.setType(1);
        this.d.d.setProgressBarWidth(r0);
        this.d.d.setDefaultProgressBarWidth(r0);
        this.d.d.setDefaultLightWidth(r0);
        this.d.d.setBorderRadius(10);
        this.d.d.setProgressShow(false);
        this.d.d.setMarkBackground(com.yy.base.utils.i.e("#4d000000"));
        this.d.d.setGameInfo(getData().a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.channel.module.recommend.base.bean.v0) r1);
    }

    public void z(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.v0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        com.yy.base.imageloader.g.Q(this.d.b, r3.b() + com.yy.base.utils.x1.s(75));
        this.d.c.setText(r3.c());
        if (r3.e() == false) goto L5;
        this.d.d.setVisibility(0);
        y();
        return;
    L5:
        this.d.d.setVisibility(8);
    }
}
