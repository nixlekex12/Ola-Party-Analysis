package com.yy.hiyo.channel.module.recommend.base.covermedia;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends BaseVH<com.yy.appbase.nation.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.databinding.b d;

    @Nullable
    private final d f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.base.covermedia.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1431a extends BaseItemBinder<com.yy.appbase.nation.a, c> {
            final /* synthetic */ d b;
            final /* synthetic */ int c;

            C1431a(d r1, int r2) {
                this.b = r1;
                this.c = r2;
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
            protected c q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.base.databinding.b r8 = com.yy.hiyo.channel.module.recommend.base.databinding.b.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new c(r8, this.b, this.c);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.base.databinding.b.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.nation.a, c> a(@Nullable d r2, int r3) {
            return new C1431a(r2, r3);
        }
    }

    static {
        g = new a(null);
    }

    public c(@NotNull com.yy.hiyo.channel.module.recommend.base.databinding.b r4, @Nullable d r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.itemView.setOnClickListener(new b(this));
        r4.c.getLayoutParams().width = r6;
        r4.c.getLayoutParams().height = r6;
        r4.b.getLayoutParams().width = r6;
        r4.b.getLayoutParams().height = r6;
    }

    static /* synthetic */ void A(c r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.z(r1);
    }

    public static /* synthetic */ void w(c r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d r3 = r1.f;
        if (r3 == null) goto L6;
        com.yy.appbase.nation.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    }

    private final void z(boolean r3) {
        if (r3 == false) goto L5;
        RecycleImageView r4 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.staticImg");
        k.Y(r4);
        RecycleImageView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivFlag");
        k.E(r5);
        return;
    L5:
        RecycleImageView r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.staticImg");
        k.E(r6);
        RecycleImageView r7 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivFlag");
        k.Y(r7);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.nation.a) r1);
    }

    public void y(@NotNull com.yy.appbase.nation.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (Intrinsics.c(r5.a(), "more_btn") == false) goto L5;
        this.d.d.setText(x0.k(R.string.show_more));
        this.d.c.setImageResource(R.drawable.icon_more_yellow);
        z(true);
        return;
    L5:
        this.d.d.setText(r5.c());
        String r6 = r5.b();
        if (r6 != null) goto L8;
    L11:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        z(true);
        this.d.c.setImageResource(R.drawable.icon_global);
        return;
    L15:
        A(this, false, 1, null);
        g.S(this.d.b, r6 + x1.s(75), R.drawable.bg_circle_eaeaea, R.drawable.icon_global);
        return;
    L8:
        if (r6.length() == 0) goto L11;
        r2 = false;
        goto L13
    }
}
