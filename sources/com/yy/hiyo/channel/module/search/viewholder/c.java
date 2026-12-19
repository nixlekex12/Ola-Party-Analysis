package com.yy.hiyo.channel.module.search.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.s0;
import com.yy.hiyo.channel.module.search.i;
import com.yy.weight.extensions.k;
import com.yy.weight.press.d;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends BaseVH<com.yy.hiyo.channel.module.search.data.a> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final s0 d;

    @Nullable
    private i f;

    @NotNull
    private final Drawable g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.search.viewholder.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1533a extends BaseItemBinder<com.yy.hiyo.channel.module.search.data.a, c> {
            final /* synthetic */ i b;

            C1533a(i r1) {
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
            protected c q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                s0 r8 = s0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                c r9 = new c(r8);
                c.A(r9, this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = s0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.search.data.a, c> a(@Nullable i r2) {
            return new C1533a(r2);
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public static final a a = null;

            static {
                a = new a();
            }

            private a() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public c(@NotNull s0 r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        Drawable r1 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.bg_ffc102_corner_no_alpha)).mutate();
        Intrinsics.checkNotNullExpressionValue(r1, "wrap(\n        ResourceUt…_no_alpha)\n    ).mutate()");
        this.g = r1;
        Drawable r2 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.icon_group_total_people)).mutate();
        Intrinsics.checkNotNullExpressionValue(r2, "wrap(ResourceUtils.getDr…e))\n            .mutate()");
        androidx.core.graphics.drawable.a.n(r2, com.yy.base.utils.i.e("#FFC102"));
        r2.setBounds(0, 0, CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue());
        r5.l.setImageDrawable(r2);
        YYTextView r3 = r5.m;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.searchTotalPeopleTv");
        k.H(r3);
        YYTextView r4 = r5.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.searchDistanceTv");
        k.H(r4);
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.module.search.viewholder.a(this));
        r5.i.setOnClickListener(new com.yy.hiyo.channel.module.search.viewholder.b(this));
        d.d(this.itemView, true);
        YYTextView r6 = r5.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.searchHotActiveTv");
        k.D(r6, FontUtils.FontType.HagoNumber);
    }

    public static final /* synthetic */ void A(c r0, i r1) {
        r0.f = r1;
    }

    private final void D(com.yy.hiyo.channel.module.search.data.a r4) {
        GroupChatClassificationData r5 = r4.d();
        if (r5 == null) goto L5;
        YYTextView r0 = this.d.b;
        androidx.core.graphics.drawable.a.n(this.g, com.yy.base.utils.i.e(r5.getBgColor()));
        r0.setBackground(this.g);
        r0.setTextColor(com.yy.base.utils.i.e(r5.getTextColor()));
        r0.setText(r5.getName());
        r0.setVisibility(0);
        return;
    L5:
        this.d.b.setVisibility(8);
    }

    private final void E(com.yy.hiyo.channel.module.search.data.a r3) {
        YYTextView r0 = this.d.i;
        if (r3.f() == false) goto L5;
        int r1 = R.string.channel_more_list_page_joined;
    L6:
        r0.setText(r1);
        this.d.i.setSelected(r3.f());
        return;
    L5:
        r1 = R.string.channel_more_list_page_join;
        goto L6
    }

    public static /* synthetic */ void w(c r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(c r0, View r1) {
        y(r0, r1);
    }

    private static final void y(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        i r3 = r1.f;
        if (r3 == null) goto L6;
        com.yy.hiyo.channel.module.search.data.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.M2(r4, false);
        return;
    }

    private static final void z(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        i r4 = r2.f;
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.search.data.a r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.M2(r0, !r2.getData().f());
        return;
    }

    public void B(@Nullable com.yy.hiyo.channel.module.search.data.a r3, @Nullable List<Object> r4) {
        super.onPartialUpdate(r3, r4);
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L16;
        if (r3 != null) goto L13;
        return;
    L13:
        if (Intrinsics.c(r4.get(0), b.a.a) == false) goto L17;
        E(r3);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public void C(@NotNull com.yy.hiyo.channel.module.search.data.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.hiyo.channel.base.utils.a.a.c(r6.c(), r6.a(), r6.a(), this.d.c);
        this.d.d.setText(r6.g());
        if (r6.e() <= 0) goto L5;
        this.d.m.setText(String.valueOf(r6.e()));
        YYLinearLayout r0 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.searchTotalPeople");
        k.Y(r0);
    L6:
        E(r6);
        D(r6);
        return;
    L5:
        YYLinearLayout r1 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.searchTotalPeople");
        k.E(r1);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        B((com.yy.hiyo.channel.module.search.data.a) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((com.yy.hiyo.channel.module.search.data.a) r1);
    }
}
