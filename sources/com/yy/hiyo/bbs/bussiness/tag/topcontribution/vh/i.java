package com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b> {

    @NotNull
    public static final b p = null;
    private int d;

    @NotNull
    private CircleImageView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private YYLinearLayout i;

    @NotNull
    private RecycleImageView j;

    @NotNull
    private RecycleImageView k;

    @NotNull
    private RecycleImageView l;

    @NotNull
    private FollowView m;

    @NotNull
    private YYTextView n;

    @NotNull
    private RecycleImageView o;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a a;
        final /* synthetic */ i b;

        a(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            this.a.b(this.b.getData().f());
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r4);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b, i> {
            final /* synthetic */ int b;
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a c;

            a(int r1, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2) {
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
            protected i q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_influence_board, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new i(r5, this.b, this.c);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b, i> a(int r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            return new a(r2, r3);
        }
    }

    static {
        p = new b(null);
    }

    public i(@NotNull View r3, int r4, @NotNull final com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r5) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r3, null, 2, null);
        this.d = r4;
        View r6 = r3.findViewById(R.id.mAvatar);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.mAvatar)");
        this.f = (CircleImageView) r6;
        View r7 = r3.findViewById(R.id.mNick);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.mNick)");
        this.g = (YYTextView) r7;
        View r8 = r3.findViewById(R.id.mContent);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.mContent)");
        this.h = (YYTextView) r8;
        View r9 = r3.findViewById(R.id.mAlbumLayout);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.mAlbumLayout)");
        this.i = (YYLinearLayout) r9;
        View r10 = r3.findViewById(R.id.mImageFirst);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.mImageFirst)");
        this.j = (RecycleImageView) r10;
        View r11 = r3.findViewById(R.id.mImageSecond);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.mImageSecond)");
        this.k = (RecycleImageView) r11;
        View r12 = r3.findViewById(R.id.mImageThird);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.mImageThird)");
        this.l = (RecycleImageView) r12;
        View r13 = r3.findViewById(R.id.mFollowView);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.mFollowView)");
        this.m = (FollowView) r13;
        View r14 = r3.findViewById(R.id.rankTv);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.rankTv)");
        this.n = (YYTextView) r14;
        View r15 = r3.findViewById(R.id.rankIv);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.rankIv)");
        this.o = (RecycleImageView) r15;
        this.f.setOnClickListener(new e(r5, this));
        this.j.setOnClickListener(new f(this, r5));
        this.k.setOnClickListener(new g(this, r5));
        this.l.setOnClickListener(new h(this, r5));
        this.m.Cc();
        this.m.setClickInterceptor(new a(r5, this));
    }

    private static final void A(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0, i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.d(r1.getData().f());
    }

    private static final void B(i r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$callback");
        if (r0.getData().a().size() <= 0) goto L10;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.d r3 = r0.getData().a().get(0);
        if (r3 == null) goto L11;
        String r4 = r3.b();
        if (r4 == null) goto L12;
        r1.c(r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void C(i r1, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        if (r1.getData().a().size() <= 1) goto L10;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.d r4 = r1.getData().a().get(1);
        if (r4 == null) goto L11;
        String r5 = r4.b();
        if (r5 == null) goto L12;
        r2.c(r5);
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void D(i r1, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        if (r1.getData().a().size() <= 2) goto L10;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.d r4 = r1.getData().a().get(2);
        if (r4 == null) goto L11;
        String r5 = r4.b();
        if (r5 == null) goto L12;
        r2.c(r5);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void w(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0, i r1, View r2) {
        A(r0, r1, r2);
    }

    public static /* synthetic */ void x(i r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1, View r2) {
        B(r0, r1, r2);
    }

    public static /* synthetic */ void y(i r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1, View r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void z(i r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1, View r2) {
        D(r0, r1, r2);
    }

    public void E(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        long r0 = com.yy.appbase.account.b.n();
        long r2 = r10.f();
        FollowView r1 = this.m;
        if (r0 != r2) goto L5;
        com.yy.weight.extensions.k.E(r1);
    L6:
        com.yy.base.imageloader.g.R(this.f, r10.b() + x1.s(75), R.drawable.icon_avatar_default_male);
        this.g.setText(x.b(r10.c(), 15));
        if (r10.a() != null) goto L9;
    L21:
        this.i.setVisibility(8);
    L22:
        com.yy.weight.extensions.k.E(this.o);
        com.yy.weight.extensions.k.E(this.n);
        int r3 = r10.d();
        if (r3 == 1) goto L29;
        if (r3 == 2) goto L28;
        if (r3 == 3) goto L27;
        com.yy.weight.extensions.k.Y(this.n);
        this.n.setText(String.valueOf(r10.d()));
    L32:
        if (this.d != 1) goto L34;
        YYTextView r4 = this.h;
        String r11 = x0.l(R.string.title_get_like, new Object[]{Integer.valueOf(r10.e())});
    L35:
        r4.setText(r11);
        return;
    L34:
        r4 = this.h;
        r11 = x0.l(R.string.title_active_rate, new Object[]{Integer.valueOf(r10.e())});
        goto L35
    L27:
        com.yy.weight.extensions.k.Y(this.o);
        RecycleImageView r5 = this.o;
        int r6 = R.drawable.icon_rank_third;
    L30:
        r5.setImageResource(r6);
        goto L32
    L28:
        com.yy.weight.extensions.k.Y(this.o);
        r5 = this.o;
        r6 = R.drawable.icon_rank_second;
        goto L30
    L29:
        com.yy.weight.extensions.k.Y(this.o);
        r5 = this.o;
        r6 = R.drawable.icon_rank_first;
        goto L30
    L9:
        if (r10.a().size() == 0) goto L21;
        this.i.setVisibility(0);
        if (r10.a().size() != 1) goto L16;
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        RecycleImageView r7 = this.j;
        StringBuilder r8 = new StringBuilder();
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.d r9 = r10.a().get(0);
    L14:
        r8.append(r9.a());
        r8.append(x1.s(75));
        com.yy.base.imageloader.g.R(r7, r8.toString(), R.drawable.icon_default_photo);
        goto L22
    L16:
        if (r10.a().size() != 2) goto L19;
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.l.setVisibility(8);
        com.yy.base.imageloader.g.R(this.j, r10.a().get(0).a() + x1.s(75), R.drawable.icon_default_photo);
        r7 = this.k;
        r8 = new StringBuilder();
        r9 = r10.a().get(1);
        goto L14
    L19:
        if (r10.a().size() < 3) goto L22;
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        com.yy.base.imageloader.g.R(this.j, r10.a().get(0).a() + x1.s(75), R.drawable.icon_default_photo);
        com.yy.base.imageloader.g.R(this.k, r10.a().get(1).a() + x1.s(75), R.drawable.icon_default_photo);
        r7 = this.l;
        r8 = new StringBuilder();
        r9 = r10.a().get(2);
        goto L14
    L5:
        com.yy.weight.extensions.k.Y(r1);
        this.m.jc(r10.f());
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        if (com.yy.appbase.account.b.n() == getData().f()) goto L6;
        this.m.uc();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b) r1);
    }
}
