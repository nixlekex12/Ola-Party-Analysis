package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.m> {

    @NotNull
    public static final a f = null;
    private final int d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.o1$a$a, reason: collision with other inner class name */
        public static final class C1163a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.m, o1> {

            @Nullable
            private YYTextView b;
            final /* synthetic */ int c;
            final /* synthetic */ com.yy.appbase.common.event.c d;

            C1163a(int r1, com.yy.appbase.common.event.c r2) {
                this.c = r1;
                this.d = r2;
            }

            public static /* synthetic */ void q(C1163a r0, com.yy.appbase.common.event.c r1, View r2) {
                t(r0, r1, r2);
            }

            private static final void t(C1163a r0, com.yy.appbase.common.event.c r1, View r2) {
                Intrinsics.checkNotNullParameter(r0, "this$0");
                Intrinsics.checkNotNullParameter(r1, "$eventHandlerProvider");
                r0.u(r1);
            }

            private final void u(com.yy.appbase.common.event.c r4) {
                com.yy.appbase.common.event.b r5 = r4.getEventHandler();
                if (r5 == null) goto L5;
                com.yy.appbase.common.event.b.a.a(r5, com.yy.hiyo.bbs.bussiness.tag.event.n.a, null, 2, null);
            L5:
                int r6 = this.c;
                if (r6 != 2) goto L8;
                com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60086380");
                String r0 = "bottom_discoverpeople_jump_button_click";
            L12:
                com.yy.yylite.commonbase.hiido.i.O(r7.p("function_id", r0));
                return;
            L8:
                if (r6 != 3) goto L14;
                r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
                r0 = "followtab_discovermore_btn_click";
                goto L12
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((o1) r1, (com.yy.hiyo.bbs.bussiness.tag.bean.m) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.tag.bean.m r2) {
                r((o1) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            protected void r(@NotNull o1 r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.m r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "item");
                super.l(r2, r3);
                if (r3.c() <= 0) goto L8;
                YYTextView r4 = this.b;
                if (r4 == null) goto L8;
                r4.setText(r3.c());
            L8:
                if (r3.b() <= 0) goto L13;
                YYTextView r5 = this.b;
                if (r5 == null) goto L13;
                r5.setTextColor(com.yy.base.utils.x0.b(r3.b()));
            L13:
                if (r3.a() <= 0) goto L18;
                YYTextView r6 = this.b;
                if (r6 == null) goto L19;
                r6.setBackgroundResource(r3.a());
                return;
            L19:
                return;
            }

            @NotNull
            protected o1 s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.bbs_layout_discover_more, r4, false);
                YYTextView r6 = (YYTextView) r5.findViewById(R.id.tipsTv);
                this.b = r6;
                if (r6 == null) goto L5;
                final com.yy.appbase.common.event.c r0 = this.d;
                r6.setOnClickListener(new n1(this, r0));
            L5:
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                o1 r7 = new o1(r5, this.c);
                r7.v(this.d);
                return r7;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.m, o1> a(@NotNull com.yy.appbase.common.event.c r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1163a(r3, r2);
        }
    }

    static {
        f = new a(null);
    }

    public o1(@NotNull View r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.bbs.bussiness.tag.bean.m) r1);
    }

    public void w(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.m r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        int r4 = this.d;
        if (r4 != 2) goto L5;
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60086380");
        String r0 = "bottom_discoverpeople_jump_button_show";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("function_id", r0));
        return;
    L5:
        if (r4 != 3) goto L11;
        r5 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        r0 = "followtab_discovermore_btn_show";
        goto L9
    }
}
