package com.yy.hiyo.match_game.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x1;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends BaseVH<MatchGameItemBean> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.match_game.databinding.b d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.match_game.vh.c$a$a, reason: collision with other inner class name */
        public static final class C2076a extends BaseItemBinder<MatchGameItemBean, c> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C2076a(com.yy.appbase.common.event.c r1) {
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
            protected c q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.match_game.databinding.b r4 = com.yy.hiyo.match_game.databinding.b.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                c r5 = new c(r4);
                r5.v(this.b);
                return r5;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<MatchGameItemBean, c> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C2076a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull com.yy.hiyo.match_game.databinding.b r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new com.yy.hiyo.match_game.vh.a(this));
    }

    private static final void A() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("page", g.u).p("function_id", "secret_call_show"));
    }

    public static /* synthetic */ void w() {
        A();
    }

    public static /* synthetic */ void x(c r0, View r1) {
        y(r0, r1);
    }

    private static final void y(c r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.appbase.common.event.b r7 = r5.t();
        String r0 = null;
        if (r7 == null) goto L5;
        int r2 = r5.getAdapterPosition();
        MatchGameItemBean r3 = r5.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r7, new com.yy.hiyo.match_game.base.bean.b(r2, r3), null, 2, null);
    L5:
        MatchGameItemBean r8 = r5.getData();
        if (r8 == null) goto L8;
        r0 = r8.getGid();
    L8:
        String r9 = CommonExtensionsKt.h(r0);
        if (r9 != null) goto L11;
        return;
    L11:
        if (Intrinsics.c("secretcall", r9) == false) goto L15;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("page", g.u).p("function_id", "secret_call_click"));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((MatchGameItemBean) r1);
    }

    public void z(@NotNull MatchGameItemBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.S(this.d.b, r4.getCoverUrl() + x1.s(75), R.drawable.icon_img1_default, R.drawable.icon_img1_default);
        this.d.d.setText(r4.getName());
        RecycleImageView r0 = this.d.c;
        if (r4.getSelected() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        String r5 = CommonExtensionsKt.h(r4.getGid());
        if (r5 != null) goto L9;
        return;
    L9:
        if (Intrinsics.c("secretcall", r5) == false) goto L13;
        u.r(new b(), 500);
        return;
    L13:
        return;
    L5:
        r1 = 8;
        goto L6
    }
}
