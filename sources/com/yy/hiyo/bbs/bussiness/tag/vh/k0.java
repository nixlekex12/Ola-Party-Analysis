package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.widget.BbsFollowView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends BaseVH<com.yy.hiyo.bbs.base.bean.q0> {

    @NotNull
    public static final a k = null;

    @NotNull
    private CircleImageView d;

    @NotNull
    private YYTextView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private RecycleImageView h;

    @NotNull
    private BbsFollowView i;
    private int j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.k0$a$a, reason: collision with other inner class name */
        public static final class C1155a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.q0, k0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1155a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((k0) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((k0) r1);
            }

            @NotNull
            protected k0 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_bbs_recommend_user, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                k0 r6 = new k0(r5);
                r6.v(this.b);
                return r6;
            }

            protected void r(@NotNull k0 r8) {
                Intrinsics.checkNotNullParameter(r8, "holder");
                super.p(r8);
                com.yy.hiyo.bbs.bussiness.tag.square.g1.a.e(r8.getData().d(), r8.getData().a(), r8.getAdapterPosition() + 1, r8.getData().h());
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.q0, k0> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1155a(r2);
        }
    }

    public static final class b implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ com.yy.hiyo.bbs.base.bean.q0 a;
        final /* synthetic */ String b;

        b(com.yy.hiyo.bbs.base.bean.q0 r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "followStatus");
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("module_name", this.a.d()).p("token", this.a.a()).p("follow_uid", String.valueOf(this.a.h())).p("follow_enter_type", this.b));
            return false;
        }
    }

    public static final class c implements com.yy.hiyo.relation.base.follow.view.c {
        final /* synthetic */ k0 a;

        c(k0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.c
        public void a(@NotNull RelationInfo r1, @Nullable Relation r2) {
            Intrinsics.checkNotNullParameter(r1, "followStatus");
            if (k0.A(this.a).getMeasuredWidth() <= k0.B(this.a)) goto L6;
            k0 r3 = this.a;
            k0.C(r3, k0.A(r3).getMeasuredWidth());
        L6:
            if (k0.B(this.a) <= k0.A(this.a).getLayoutParams().width) goto L9;
            ViewGroup.LayoutParams r4 = k0.A(this.a).getLayoutParams();
            r4.width = k0.B(this.a);
            k0.A(this.a).setLayoutParams(r4);
            return;
        }
    }

    static {
        k = new a(null);
    }

    public k0(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.mHeader);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mHeader)");
        this.d = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.mNick);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.mNick)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.reason);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.reason)");
        this.g = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.deleteIv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.deleteIv)");
        this.h = (RecycleImageView) r4;
        View r5 = r3.findViewById(R.id.follow_view);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.follow_view)");
        this.i = (BbsFollowView) r5;
        this.j = CommonExtensionsKt.d(74).intValue();
    }

    public static final /* synthetic */ BbsFollowView A(k0 r0) {
        return r0.i;
    }

    public static final /* synthetic */ int B(k0 r0) {
        return r0.j;
    }

    public static final /* synthetic */ void C(k0 r0, int r1) {
        r0.j = r1;
    }

    private static final void E(k0 r3, com.yy.hiyo.bbs.base.bean.q0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        com.yy.appbase.common.event.b r6 = r3.t();
        if (r6 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.bbs.bussiness.tag.event.c(r4), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.f(r4.d(), r4.a(), r4.h());
    }

    private static final void F(k0 r3, com.yy.hiyo.bbs.base.bean.q0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        com.yy.appbase.common.event.b r6 = r3.t();
        if (r6 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.bbs.bussiness.tag.event.s(r4.h()), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.h(r4.d(), r4.a(), r4.h());
    }

    private static final void G(k0 r3, com.yy.hiyo.bbs.base.bean.q0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        com.yy.appbase.common.event.b r6 = r3.t();
        if (r6 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.bbs.bussiness.tag.event.s(r4.h()), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.h(r4.d(), r4.a(), r4.h());
    }

    private static final void H(k0 r3, com.yy.hiyo.bbs.base.bean.q0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        com.yy.appbase.common.event.b r6 = r3.t();
        if (r6 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.bbs.bussiness.tag.event.s(r4.h()), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.h(r4.d(), r4.a(), r4.h());
    }

    public static /* synthetic */ void w(k0 r0, com.yy.hiyo.bbs.base.bean.q0 r1, View r2) {
        F(r0, r1, r2);
    }

    public static /* synthetic */ void x(k0 r0, com.yy.hiyo.bbs.base.bean.q0 r1, View r2) {
        G(r0, r1, r2);
    }

    public static /* synthetic */ void y(k0 r0, com.yy.hiyo.bbs.base.bean.q0 r1, View r2) {
        E(r0, r1, r2);
    }

    public static /* synthetic */ void z(k0 r0, com.yy.hiyo.bbs.base.bean.q0 r1, View r2) {
        H(r0, r1, r2);
    }

    public void D(@NotNull final com.yy.hiyo.bbs.base.bean.q0 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.base.imageloader.g.R(this.d, r6.c() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
        this.f.setText(r6.e());
        this.g.setText(r6.f());
        this.h.setOnClickListener(new g0(this, r6));
        this.i.lc(r6.h(), com.yy.hiyo.relation.base.follow.c.a.b("35"));
        this.i.setClickInterceptor(new b(r6, "35"));
        this.d.setOnClickListener(new h0(this, r6));
        this.f.setOnClickListener(new i0(this, r6));
        this.g.setOnClickListener(new j0(this, r6));
        this.i.setFollowStatusListener(new c(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.i.uc();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.bbs.base.bean.q0) r1);
    }
}
