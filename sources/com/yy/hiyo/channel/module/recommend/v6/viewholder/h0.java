package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a f = null;
    private static final int g = 0;
    private static final int h = 0;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.m1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.h0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1517a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, h0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1517a(com.yy.appbase.common.event.c r1) {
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
            protected h0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.m1 r8 = com.yy.hiyo.channel.module.recommend.databinding.m1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                h0 r9 = new h0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.m1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, h0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1517a(r2);
        }
    }

    static {
        f = new a(null);
        g = com.yy.base.utils.i.e("#3da2ff");
        h = com.yy.base.utils.i.e("#ff7979");
    }

    public h0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.m1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new g0(this));
        YYTextView r1 = r4.j;
        if (r1 == null) goto L5;
        com.yy.weight.extensions.k.H(r1);
    L5:
        YYTextView r2 = r4.f;
        if (r2 == null) goto L8;
        com.yy.weight.extensions.k.H(r2);
    L8:
        YYTextView r5 = r4.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvDistance");
        com.yy.weight.extensions.k.H(r5);
    }

    public static /* synthetic */ void w(h0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(h0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.c) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.c r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        StringBuilder r0 = new StringBuilder();
        if (r9.getAnchorAvatar().length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        String r2 = r9.getOwnerAvatar();
    L9:
        r0.append(r2);
        r0.append(x1.s(75));
        String r3 = r0.toString();
        if (r3.length() != 0) goto L12;
        boolean r4 = true;
    L14:
        if (r4 == false) goto L16;
        this.d.b.setImageResource(R.drawable.icon_default_photo);
    L17:
        this.d.i.setText(r9.getOwnerNick());
        this.d.g.setText(r9.getName());
        int r5 = com.yy.base.utils.m.e(r9.getOwnerBirthday());
        YYTextView r6 = this.d.f;
        if (r5 <= 0) goto L20;
        String r7 = String.valueOf(r5);
    L21:
        r6.setText(r7);
        RecycleImageView r8 = this.d.c;
        if (r9.getOwnerGender() != 1) goto L24;
        int r10 = R.drawable.icon_boy;
    L25:
        r8.setImageResource(r10);
        YYTextView r11 = this.d.f;
        if (r9.getOwnerGender() != 1) goto L28;
        int r12 = g;
    L29:
        r11.setTextColor(r12);
        YYTextView r13 = this.d.f;
        if (r9.getOwnerGender() != 1) goto L32;
        int r14 = R.color.color_333B96FF;
    L33:
        r13.setBackgroundResource(r14);
        if (r9.getDistance() > 0) goto L37;
        YYTextView r15 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvDistance");
        com.yy.weight.extensions.k.E(r15);
    L44:
        this.d.j.setText(String.valueOf(r9.getPlayerNum()));
        return;
    L37:
        if (r9.getDistance() <= 10000) goto L40;
        YYTextView r16 = this.d.h;
        String r17 = ">10 km";
    L39:
        r16.setText(r17);
        YYTextView r18 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tvDistance");
        com.yy.weight.extensions.k.Y(r18);
        goto L44
    L40:
        long r19 = r9.getDistance();
        r16 = this.d.h;
        if (r19 >= 1000) goto L43;
        r17 = "<1 km";
        goto L39
    L43:
        r17 = String.format("%.2f km", Arrays.copyOf(new Object[]{Float.valueOf(r9.getDistance() / 1000)}, 1));
        Intrinsics.checkNotNullExpressionValue(r17, "format(this, *args)");
        goto L39
    L32:
        r14 = R.color.color_33ff7979;
        goto L33
    L28:
        r12 = h;
        goto L29
    L24:
        r10 = R.drawable.icon_girl;
        goto L25
    L20:
        r7 = "";
        goto L21
    L16:
        com.yy.base.imageloader.g.K(this.d.b, r3, R.drawable.icon_default_photo);
        goto L17
    L12:
        r4 = false;
        goto L14
    L8:
        r2 = r9.getAnchorAvatar();
        goto L9
    L5:
        r1 = false;
        goto L6
    }
}
