package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class k0 extends d<com.yy.appbase.recommend.bean.l> {

    @NotNull
    public static final a g = null;
    private static final int h = 0;

    @NotNull
    private static final String i = null;

    @NotNull
    private static final String j = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.f f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.k0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1468a extends BaseItemBinder<com.yy.appbase.recommend.bean.l, k0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1468a(com.yy.appbase.common.event.c r1) {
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
            protected k0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.f r8 = com.yy.hiyo.channel.module.recommend.databinding.f.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                k0 r9 = new k0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.f.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.l, k0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1468a(r2);
        }
    }

    static {
        g = new a(null);
        int r0 = com.yy.base.utils.w0.j(com.yy.base.g.b) / 2;
        h = r0;
        String r1 = com.yy.base.utils.x1.v(r0, (int) ((r0 * 15.0f) / 13.0f), true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(\n …15f / 13f).toInt(), true)");
        i = r1;
        String r2 = com.yy.base.utils.x1.v(r0, (int) ((r0 * 15.0f) / 26.0f), true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(\n …15f / 26f).toInt(), true)");
        j = r2;
    }

    public k0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.f r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
        this.itemView.setOnClickListener(new j0(this));
    }

    public static /* synthetic */ void x(k0 r0, View r1) {
        y(r0, r1);
    }

    private static final void y(k0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.l r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    public final void A(@NotNull List<String> r8) {
        Intrinsics.checkNotNullParameter(r8, "mList");
        int r0 = r8.size();
        if (1 > r0) goto L6;
        if (r0 >= 3) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        com.yy.base.imageloader.g.Q(this.f.c, r8.get(0) + j);
    L10:
        if (r8.size() != 2) goto L13;
        com.yy.base.imageloader.g.Q(this.f.d, r8.get(1) + j);
    L13:
        if (r8.size() <= 2) goto L16;
        com.yy.base.imageloader.g.Q(this.f.g, r8.get(0) + i);
    L16:
        if (r8.size() != 3) goto L19;
        com.yy.base.imageloader.g.Q(this.f.h, r8.get(1) + i);
        com.yy.base.imageloader.g.Q(this.f.d, r8.get(2) + j);
    L19:
        if (r8.size() < 4) goto L22;
        RoundImageView r2 = this.f.i;
        StringBuilder r3 = new StringBuilder();
        r3.append(r8.get(1));
        String r4 = i;
        r3.append(r4);
        com.yy.base.imageloader.g.Q(r2, r3.toString());
        com.yy.base.imageloader.g.Q(this.f.h, r8.get(2) + r4);
        com.yy.base.imageloader.g.Q(this.f.f, r8.get(3) + r4);
        return;
    L22:
        return;
    L6:
        r1 = false;
        goto L7
    }

    public void B(@NotNull com.yy.appbase.recommend.bean.l r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.u.setText(r3.getName());
        ArrayList r0 = new ArrayList();
        r0.addAll(r3.getGirlsOnSeatAvatar());
        r0.addAll(r3.getBoysOnSeatAvatar());
        if (r0.size() == 0) goto L5;
    L7:
        z(r0.size());
        A(r0);
        return;
    L5:
        if (TextUtils.isEmpty(r3.getOwnerAvatar()) == true) goto L7;
        r0.add(r3.getOwnerAvatar());
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.appbase.recommend.bean.l) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
    }

    public final void z(int r7) {
        RoundImageView r0 = this.f.g;
        int r2 = 8;
        if (r7 <= 2) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        RoundImageView r1 = this.f.i;
        if (r7 <= 2) goto L9;
        int r5 = 0;
    L10:
        r1.setVisibility(r5);
        RoundImageView r3 = this.f.h;
        if (r7 < 3) goto L13;
        int r6 = 0;
    L14:
        r3.setVisibility(r6);
        RoundImageView r8 = this.f.f;
        if (r7 <= 3) goto L17;
        int r9 = 0;
    L18:
        r8.setVisibility(r9);
        RoundImageView r10 = this.f.c;
        if (r7 > 2) goto L21;
        int r11 = 0;
    L22:
        r10.setVisibility(r11);
        RoundImageView r12 = this.f.d;
        if (2 <= r7) goto L25;
    L27:
        boolean r13 = false;
    L28:
        if (r13 == false) goto L30;
        int r14 = 0;
    L31:
        r12.setVisibility(r14);
        YYView r15 = this.f.r;
        if (r7 <= 1) goto L34;
        int r16 = 0;
    L35:
        r15.setVisibility(r16);
        com.yy.hiyo.channel.module.recommend.databinding.f r17 = this.f;
        r17.o.setVisibility(r17.g.getVisibility());
        com.yy.hiyo.channel.module.recommend.databinding.f r18 = this.f;
        r18.p.setVisibility(r18.f.getVisibility());
        YYImageView r19 = this.f.k;
        if (r7 != 1) goto L38;
        int r20 = 0;
    L39:
        r19.setVisibility(r20);
        YYTextView r21 = this.f.s;
        if (r7 != 1) goto L42;
        int r22 = 0;
    L43:
        r21.setVisibility(r22);
        YYImageView r23 = this.f.m;
        if (r7 <= 1) goto L46;
        int r24 = 0;
    L47:
        r23.setVisibility(r24);
        YYImageView r25 = this.f.l;
        if (r7 <= 1) goto L50;
        r2 = 0;
    L50:
        r25.setVisibility(r2);
        return;
    L46:
        r24 = 8;
        goto L47
    L42:
        r22 = 8;
        goto L43
    L38:
        r20 = 8;
        goto L39
    L34:
        r16 = 8;
        goto L35
    L30:
        r14 = 8;
        goto L31
    L25:
        if (r7 >= 4) goto L27;
        r13 = true;
        goto L28
    L21:
        r11 = 8;
        goto L22
    L17:
        r9 = 8;
        goto L18
    L13:
        r6 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }
}
