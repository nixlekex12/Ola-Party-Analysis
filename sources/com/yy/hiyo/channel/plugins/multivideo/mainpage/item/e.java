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
public final class e extends BaseVH<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.e> {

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
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.b d;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.mainpage.item.e$a$a, reason: collision with other inner class name */
        public static final class C1603a extends BaseItemBinder<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.e, e> {
            final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a b;

            C1603a(com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r1) {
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
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.channel.plugins.multivideo.databinding.b r5 = com.yy.hiyo.channel.plugins.multivideo.databinding.b.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new e(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.e, e> a(@Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r2) {
            return new C1603a(r2);
        }
    }

    static {
        g = new a(null);
        h = "MorePlayerVH";
        int r0 = w0.j(g.b) / 2;
        i = r0;
        String r1 = x1.v(r0, (int) ((r0 * 15.0f) / 13.0f), true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(\n …15f / 13f).toInt(), true)");
        j = r1;
        String r2 = x1.v(r0, (int) ((r0 * 15.0f) / 26.0f), true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(\n …15f / 26f).toInt(), true)");
        k = r2;
    }

    public e(@NotNull com.yy.hiyo.channel.plugins.multivideo.databinding.b r4, @Nullable final com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        com.yy.weight.press.d.c(this.itemView);
        this.itemView.setOnClickListener(new d(r5, this));
    }

    public static /* synthetic */ void w(com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r0, e r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a r0, e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0 == null) goto L6;
        r0.k(r1.f);
        return;
    }

    public void A(@NotNull com.yy.hiyo.channel.plugins.multivideo.mainpage.data.e r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        if (r.t(r6.c()) >= 5) goto L5;
        m.d(h, "出现人数小于5用 MorePlayerVH 的情况", new Object[0]);
    L5:
        this.f = r6;
        if (r6.b() != 0) goto L8;
        long r0 = 1;
    L9:
        this.d.s.setText(String.valueOf(r0));
        YYTextView r1 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvPlayerNum");
        k.D(r1, FontUtils.FontType.HagoNumber);
        this.d.t.setText(r6.d());
        y(r6.c().size());
        z(r6.c());
        return;
    L8:
        r0 = r6.b();
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.channel.plugins.multivideo.mainpage.data.e) r1);
    }

    public final void y(int r6) {
        RoundImageView r0 = this.d.i;
        int r2 = 0;
        if (r6 != 6) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        RoundImageView r1 = this.d.k;
        if (r6 != 6) goto L9;
        int r5 = 0;
    L10:
        r1.setVisibility(r5);
        RoundImageView r3 = this.d.g;
        if (r6 != 5) goto L13;
        int r7 = 0;
    L14:
        r3.setVisibility(r7);
        YYView r8 = this.d.d;
        if (r6 == 6) goto L18;
        r2 = 8;
    L18:
        r8.setVisibility(r2);
        return;
    L13:
        r7 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }

    public final void z(@NotNull List<String> r7) {
        Intrinsics.checkNotNullParameter(r7, "mList");
        if (r7.size() < 5) goto L6;
        RoundImageView r0 = this.d.j;
        StringBuilder r2 = new StringBuilder();
        r2.append(r7.get(0));
        String r3 = j;
        r2.append(r3);
        com.yy.base.imageloader.g.Q(r0, r2.toString());
        com.yy.base.imageloader.g.Q(this.d.m, r7.get(1) + r3);
        com.yy.base.imageloader.g.Q(this.d.l, r7.get(2) + r3);
    L6:
        if (r7.size() != 5) goto L9;
        com.yy.base.imageloader.g.Q(this.d.h, r7.get(3) + j);
        com.yy.base.imageloader.g.Q(this.d.g, r7.get(4) + k);
    L9:
        if (r7.size() != 6) goto L12;
        RoundImageView r1 = this.d.i;
        StringBuilder r4 = new StringBuilder();
        r4.append(r7.get(3));
        String r5 = j;
        r4.append(r5);
        com.yy.base.imageloader.g.Q(r1, r4.toString());
        com.yy.base.imageloader.g.Q(this.d.h, r7.get(4) + r5);
        com.yy.base.imageloader.g.Q(this.d.k, r7.get(5) + r5);
        return;
    }
}
