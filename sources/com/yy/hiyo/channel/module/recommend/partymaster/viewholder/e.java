package com.yy.hiyo.channel.module.recommend.partymaster.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.databinding.f2;
import com.yy.hiyo.channel.module.recommend.v2.common.f0;
import com.yy.hiyo.channel.module.recommend.v2.common.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends BaseVH<t0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final f2 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.partymaster.viewholder.e$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1444a extends BaseItemBinder<t0, e> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1444a(com.yy.appbase.common.event.c r1) {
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
            protected e q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                f2 r8 = f2.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                e r9 = new e(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = f2.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<t0, e> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1444a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull f2 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b.setOnClickListener(new c(this));
        r4.d.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void w(e r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(e r0, View r1) {
        y(r0, r1);
    }

    private static final void y(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new f0(), null, 2, null);
        return;
    }

    private static final void z(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r4, new v(), null, 2, null);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "loading_more_but_click"));
    }

    public void A(@NotNull t0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.d.d.setEnabled(r3.q());
        if (r3.q() == false) goto L5;
        int r4 = R.string.tips_click_load_more;
    L6:
        String r5 = x0.k(r4);
        this.d.d.setText(r5);
        return;
    L5:
        r4 = R.string.short_tips_all_load_finish;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "loading_more_but_show"));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((t0) r1);
    }
}
