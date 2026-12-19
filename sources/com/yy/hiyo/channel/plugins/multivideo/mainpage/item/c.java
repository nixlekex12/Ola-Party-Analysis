package com.yy.hiyo.channel.plugins.multivideo.mainpage.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends BaseVH<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.d> {

    @NotNull
    public static final a g = null;

    @NotNull
    private static final String h = null;
    private static final int i = 0;

    @NotNull
    private static final String j = null;

    @NotNull
    private static final String k = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.a d;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.mainpage.item.c$a$a, reason: collision with other inner class name */
        public static final class C1602a extends BaseItemBinder<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.d, c> {
            final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a b;

            C1602a(com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r1) {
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
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.channel.plugins.multivideo.databinding.a r5 = com.yy.hiyo.channel.plugins.multivideo.databinding.a.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new c(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.d, c> a(@Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r2) {
            return new C1602a(r2);
        }
    }

    static {
        g = new a(null);
        h = "LessPlayerVH";
        int r0 = w0.j(g.b) / 2;
        i = r0;
        String r1 = x1.v(r0, (int) ((r0 * 15.0f) / 13.0f), true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(\n …15f / 13f).toInt(), true)");
        j = r1;
        String r2 = x1.v(r0, (int) ((r0 * 15.0f) / 26.0f), true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(\n …15f / 26f).toInt(), true)");
        k = r2;
    }

    public c(@NotNull com.yy.hiyo.channel.plugins.multivideo.databinding.a r4, @Nullable final com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        com.yy.weight.press.d.c(this.itemView);
        this.itemView.setOnClickListener(new b(r5, this));
    }

    public static /* synthetic */ void w(com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r0, c r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r0, c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0 == null) goto L6;
        r0.k(r1.f);
        return;
    }

    public void A(@NotNull com.yy.hiyo.channel.plugins.multivideo.mainpage.data.d r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r.t(r5.c()) <= 4) goto L5;
        m.d(h, "出现人数大于4用 LessPlayerVH 的情况", new Object[0]);
    L5:
        this.f = r5;
        this.d.r.setText(String.valueOf(Math.max(r5.e(), r5.c().size())));
        YYTextView r0 = this.d.r;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvPlayerNum");
        k.D(r0, FontUtils.FontType.HagoNumber);
        this.d.s.setText(r5.d());
        y(r5.c().size());
        z(r5.c());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.channel.plugins.multivideo.mainpage.data.d) r1);
    }

    public final void y(int r7) {
        RoundImageView r0 = this.d.g;
        int r2 = 8;
        if (r7 <= 2) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        RoundImageView r1 = this.d.i;
        if (r7 <= 2) goto L9;
        int r5 = 0;
    L10:
        r1.setVisibility(r5);
        RoundImageView r3 = this.d.h;
        if (r7 < 3) goto L13;
        int r6 = 0;
    L14:
        r3.setVisibility(r6);
        RoundImageView r8 = this.d.f;
        if (r7 <= 3) goto L17;
        int r9 = 0;
    L18:
        r8.setVisibility(r9);
        RoundImageView r10 = this.d.c;
        if (r7 > 2) goto L21;
        int r11 = 0;
    L22:
        r10.setVisibility(r11);
        RoundImageView r12 = this.d.d;
        if (2 <= r7) goto L25;
    L27:
        boolean r13 = false;
    L28:
        if (r13 == false) goto L30;
        int r14 = 0;
    L31:
        r12.setVisibility(r14);
        YYView r15 = this.d.p;
        if (r7 <= 1) goto L34;
        int r16 = 0;
    L35:
        r15.setVisibility(r16);
        com.yy.hiyo.channel.plugins.multivideo.databinding.a r17 = this.d;
        r17.m.setVisibility(r17.g.getVisibility());
        com.yy.hiyo.channel.plugins.multivideo.databinding.a r18 = this.d;
        r18.n.setVisibility(r18.f.getVisibility());
        YYImageView r19 = this.d.k;
        if (r7 != 1) goto L38;
        int r20 = 0;
    L39:
        r19.setVisibility(r20);
        YYTextView r21 = this.d.q;
        if (r7 != 1) goto L42;
        r2 = 0;
    L42:
        r21.setVisibility(r2);
        return;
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

    public final void z(@NotNull List<String> r8) {
        Intrinsics.checkNotNullParameter(r8, "mList");
        int r0 = r8.size();
        if (1 > r0) goto L6;
        if (r0 >= 3) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        com.yy.base.imageloader.g.Q(this.d.c, r8.get(0) + k);
    L10:
        if (r8.size() != 2) goto L13;
        com.yy.base.imageloader.g.Q(this.d.d, r8.get(1) + k);
    L13:
        if (r8.size() <= 2) goto L16;
        com.yy.base.imageloader.g.Q(this.d.g, r8.get(0) + j);
    L16:
        if (r8.size() != 3) goto L19;
        com.yy.base.imageloader.g.Q(this.d.h, r8.get(1) + j);
        com.yy.base.imageloader.g.Q(this.d.d, r8.get(2) + k);
    L19:
        if (r8.size() != 4) goto L22;
        RoundImageView r2 = this.d.i;
        StringBuilder r3 = new StringBuilder();
        r3.append(r8.get(1));
        String r4 = j;
        r3.append(r4);
        com.yy.base.imageloader.g.Q(r2, r3.toString());
        com.yy.base.imageloader.g.Q(this.d.h, r8.get(2) + r4);
        com.yy.base.imageloader.g.Q(this.d.f, r8.get(3) + r4);
        return;
    L22:
        return;
    L6:
        r1 = false;
        goto L7
    }
}
