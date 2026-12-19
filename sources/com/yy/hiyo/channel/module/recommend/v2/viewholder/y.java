package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Color;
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
import com.yy.base.utils.FontUtils;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.z1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.y$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1487a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, y> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1487a(com.yy.appbase.common.event.c r1) {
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
            protected y q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.z1 r8 = com.yy.hiyo.channel.module.recommend.databinding.z1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                y r9 = new y(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.z1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, y> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1487a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public y(@NotNull com.yy.hiyo.channel.module.recommend.databinding.z1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new x(this));
        com.yy.weight.press.d.d(this.itemView, true);
        YYTextView r5 = r4.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.onlineCountsTv");
        com.yy.weight.extensions.k.H(r5);
    }

    public static /* synthetic */ void w(y r0, View r1) {
        x(r0, r1);
    }

    private static final void x(y r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    private final void z(List<String> r9) {
        String r0 = com.yy.base.utils.x1.v(com.yy.base.utils.w0.d(30.0f), com.yy.base.utils.w0.d(30.0f), true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(\n …nUtils.dip2Px(30f), true)");
        int r1 = r9.size();
        if (r1 != 1) goto L5;
        this.d.b.setVisibility(8);
        this.d.c.setVisibility(8);
        CircleImageView r2 = this.d.d;
        StringBuilder r3 = new StringBuilder();
        String r10 = r9.get(0);
    L12:
        r3.append(r10);
        r3.append(r0);
        String r11 = r3.toString();
    L13:
        com.yy.base.imageloader.g.K(r2, r11, R.drawable.icon_default_photo);
        return;
    L5:
        if (r1 != 2) goto L7;
        this.d.b.setVisibility(8);
        com.yy.base.imageloader.g.K(this.d.c, r9.get(0) + r0, R.drawable.icon_default_photo);
        r2 = this.d.d;
        r11 = r9.get(1) + r0;
        goto L13
    L7:
        if (r1 == 3) goto L9;
        this.d.b.setVisibility(8);
        this.d.c.setVisibility(8);
        this.d.d.setVisibility(8);
        return;
    L9:
        com.yy.base.imageloader.g.K(this.d.b, r9.get(0) + r0, R.drawable.icon_default_photo);
        com.yy.base.imageloader.g.K(this.d.c, r9.get(1) + r0, R.drawable.icon_default_photo);
        r2 = this.d.d;
        r3 = new StringBuilder();
        r10 = r9.get(2);
        goto L12
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.c) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.c r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        boolean r1 = false;
        if (r9.getBackgroundColor().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.d.f.setFillColor(Color.parseColor(r9.getBackgroundColor()));
        this.d.f.d();
        this.d.i.setBackground(com.yy.appbase.recommend.data.a.a.a(r9.getBackgroundColor()));
    L8:
        YYTextView r2 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.channelNameTv");
        com.yy.weight.extensions.k.D(r2, FontUtils.FontType.HagoNumber);
        String r3 = com.yy.base.utils.x1.v(com.yy.base.utils.w0.d(60.0f), com.yy.base.utils.w0.d(60.0f), true);
        Intrinsics.checkNotNullExpressionValue(r3, "getThumbnailPostfixPx(\n …nUtils.dip2Px(60f), true)");
        if (r9.getChannelAvatar().length() != 0) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L13;
        StringBuilder r4 = new StringBuilder();
    L14:
        r4.append(r9.getOwnerAvatar());
        r4.append(r3);
        String r5 = r4.toString();
        com.yy.base.imageloader.g.K(this.d.g, r5, R.drawable.icon_default_photo);
        this.d.h.setText(r9.getName());
        if ((r9 instanceof com.yy.appbase.recommend.bean.g) == false) goto L20;
        YYTextView r6 = this.d.j;
        if (r9.getPlayerNum() <= 1000) goto L19;
        StringBuilder r7 = new StringBuilder();
        long r8 = r9.getPlayerNum();
    L23:
        r7.append((int) (r8 / ((long) 1000)));
        r7.append('k');
        String r10 = r7.toString();
    L26:
        r6.setText(r10);
        z(r9.getFriendAvatarList());
        return;
    L19:
        long r11 = r9.getPlayerNum();
    L25:
        r10 = String.valueOf(r11);
        goto L26
    L20:
        r6 = this.d.j;
        if (r9.getChannelOnlineCount() <= 1000) goto L24;
        r7 = new StringBuilder();
        r8 = r9.getChannelOnlineCount();
        goto L23
    L24:
        r11 = r9.getChannelOnlineCount();
        goto L25
    L13:
        r4 = new StringBuilder();
        goto L14
    L5:
        r0 = false;
        goto L6
    }
}
