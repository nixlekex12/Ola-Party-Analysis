package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.p1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.u0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1482a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, u0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1482a(com.yy.appbase.common.event.c r1) {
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
            protected u0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.p1 r8 = com.yy.hiyo.channel.module.recommend.databinding.p1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                u0 r9 = new u0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.p1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, u0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1482a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public u0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.p1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new t0(this));
        YYTextView r5 = r4.g;
        if (r5 == null) goto L5;
        com.yy.weight.extensions.k.H(r5);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(u0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(u0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.c) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.c r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (r7.getChannelAvatar().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        StringBuilder r1 = new StringBuilder();
        String r2 = r7.getOwnerAvatar();
    L10:
        r1.append(r2);
        r1.append(com.yy.base.utils.x1.s(75));
        String r3 = r1.toString();
        com.yy.base.imageloader.g.K(this.d.c, r3, R.drawable.icon_default_photo);
        this.d.d.setText(r7.getName());
        long r4 = r7.getChannelOnlineCount();
        YYTextView r5 = this.d.g;
        if (r4 <= 1000) goto L13;
        StringBuilder r6 = new StringBuilder();
        r6.append((int) (r7.getChannelOnlineCount() / ((long) 1000)));
        r6.append('k');
        String r8 = r6.toString();
    L14:
        r5.setText(r8);
        String r9 = r7.getBackgroundColor();
        int r10 = r9.hashCode();
        if (r10 != (-1876876146)) goto L17;
        r9.equals("#007CFE");
    L31:
        YYLinearLayout r11 = this.d.f;
        Drawable r12 = com.yy.base.utils.x0.e(R.drawable.bg_white_border_007cfe_corner_20);
    L32:
        r11.setBackground(r12);
        return;
    L17:
        if (r10 == (-1676548007)) goto L26;
        if (r10 != (-1226716867)) goto L31;
        if (r9.equals("#FF7D7D") == false) goto L31;
        r11 = this.d.f;
        int r13 = R.drawable.bg_white_border_ff7d7d_corner_20;
    L29:
        r12 = com.yy.base.utils.x0.e(r13);
        goto L32
    L26:
        if (r9.equals("#7052FF") == false) goto L31;
        r11 = this.d.f;
        r13 = R.drawable.bg_white_border_7052ff_corner_20;
        goto L29
    L13:
        r8 = String.valueOf(r7.getChannelOnlineCount());
        goto L14
    L9:
        r1 = new StringBuilder();
        r2 = r7.getChannelAvatar();
        goto L10
    L5:
        r0 = false;
        goto L7
    }
}
