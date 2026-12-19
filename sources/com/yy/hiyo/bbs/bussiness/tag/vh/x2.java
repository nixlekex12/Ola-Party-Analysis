package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x2 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.i> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.v1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.x2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1170a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.i, x2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1170a(com.yy.appbase.common.event.c r1) {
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
            protected x2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.v1 r8 = com.yy.hiyo.bbs.databinding.v1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                x2 r9 = new x2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.v1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.i, x2> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1170a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public x2(@NotNull com.yy.hiyo.bbs.databinding.v1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new w2(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(x2 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(x2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.bbs.bussiness.tag.bean.i r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.bbs.bussiness.tag.event.h(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.appbase.common.event.b r0 = t();
        if (r0 == null) goto L6;
        com.yy.hiyo.bbs.bussiness.tag.bean.i r2 = getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r0, new com.yy.hiyo.bbs.bussiness.tag.event.i(r2), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.i) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.i r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        YYTextView r0 = this.d.f;
        if (r7.getKtvData() == null) goto L14;
        com.yy.appbase.recommend.bean.k r1 = r7.getKtvData();
        Intrinsics.e(r1);
        String r2 = r1.b();
        if (r2 != null) goto L7;
    L10:
        boolean r3 = true;
    L11:
        if (r3 == true) goto L14;
        com.yy.appbase.recommend.bean.k r4 = r7.getKtvData();
        Intrinsics.e(r4);
        String r5 = r4.b();
    L15:
        r0.setText(r5);
        com.yy.base.imageloader.g.R(this.d.c, r7.getOwnerAvatar() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_male);
        long r6 = r7.getChannelOnlineCount();
        YYTextView r8 = this.d.g;
        if (r6 <= 1000) goto L18;
        StringBuilder r9 = new StringBuilder();
        r9.append((int) (r7.getChannelOnlineCount() / ((long) 1000)));
        r9.append('k');
        String r10 = r9.toString();
    L19:
        r8.setText(r10);
        Drawable r11 = this.d.d.getBackground();
        if ((r11 instanceof GradientDrawable) == false) goto L22;
        GradientDrawable r12 = (GradientDrawable) r11;
    L23:
        if (r12 == null) goto L26;
        r12.setColor(com.yy.appbase.recommend.data.a.a.d(r7.e()).a());
        return;
    L26:
        return;
    L22:
        r12 = null;
        goto L23
    L18:
        r10 = String.valueOf(r7.getChannelOnlineCount());
        goto L19
    L7:
        if (r2.length() == 0) goto L10;
        r3 = false;
    L14:
        r5 = com.yy.base.utils.x0.k(R.string.short_tips_ktv_holder_default);
        goto L15
    }
}
