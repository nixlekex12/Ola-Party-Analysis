package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class p1 extends d<com.yy.hiyo.channel.module.recommend.base.bean.h0> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.x f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.p1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1476a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.h0, p1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1476a(com.yy.appbase.common.event.c r1) {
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
            protected p1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.x r8 = com.yy.hiyo.channel.module.recommend.databinding.x.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                p1 r9 = new p1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.x.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.h0, p1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1476a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public p1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.x r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r4;
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r5 = r4.c;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.module.recommend.v.i;
        Intrinsics.checkNotNullExpressionValue(r2, "channel_multi_video_banner");
        r1.m(r5, r2, true);
    }

    private static final void A(p1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        RoomTrack.INSTANCE.onMultiVideoBannerClick();
        r0.y();
    }

    public static /* synthetic */ void x(p1 r0, View r1) {
        A(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        YYSvgaImageView r0 = this.f.c;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        YYSvgaImageView r0 = this.f.c;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L11;
        this.f.c.A();
        return;
    L11:
        return;
    L5:
        if (r0.m() != true) goto L7;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.channel.module.recommend.base.bean.h0) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
    }

    public final void y() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.k0;
        Bundle r1 = new Bundle();
        r1.putBoolean("to_multi_video_list_page", false);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    public void z(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.h0 r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.itemView.setOnClickListener(new o1(this));
        YYTextView r0 = this.f.b;
        if (r0 == null) goto L6;
        r0.setText(com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.multi_video_on_air_num), new Object[]{Long.valueOf(r7.q())}));
    L6:
        YYTextView r8 = this.f.b;
        if (r8 == null) goto L9;
        FontUtils.d(r8, FontUtils.b(FontUtils.FontType.HagoNumber));
    L9:
        RoomTrack.INSTANCE.onMultiVideoBannerShow();
    }
}
