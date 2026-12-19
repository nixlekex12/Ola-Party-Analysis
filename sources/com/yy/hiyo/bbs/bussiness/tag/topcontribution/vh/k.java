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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> {

    @NotNull
    public static final b h = null;

    @NotNull
    private CircleImageView d;

    @NotNull
    private YYTextView f;

    @NotNull
    private FollowView g;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a a;
        final /* synthetic */ k b;

        a(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            this.a.b(this.b.getData().c());
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r4);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a, k> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a b;

            a(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1) {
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
            protected k q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_board_new_user, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new k(r5, this.b);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a, k> a(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new a(r2);
        }
    }

    static {
        h = new b(null);
    }

    public k(@NotNull View r3, @NotNull final com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.mAvatar);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mAvatar)");
        this.d = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.mNick);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.mNick)");
        this.f = (YYTextView) r1;
        View r5 = r3.findViewById(R.id.mFollowView);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.mFollowView)");
        this.g = (FollowView) r5;
        this.d.setOnClickListener(new j(r4, this));
        this.g.Cc();
        this.g.setClickInterceptor(new a(r4, this));
    }

    public static /* synthetic */ void w(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0, k r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0, k r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.d(r1.getData().c());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        if (com.yy.appbase.account.b.n() == getData().c()) goto L6;
        this.g.uc();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        long r0 = com.yy.appbase.account.b.n();
        long r2 = r6.c();
        FollowView r1 = this.g;
        if (r0 != r2) goto L5;
        com.yy.weight.extensions.k.E(r1);
    L6:
        com.yy.base.imageloader.g.R(this.d, r6.a() + x1.s(75), R.drawable.icon_avatar_default_male);
        this.f.setText(x.b(r6.b(), 15));
        return;
    L5:
        com.yy.weight.extensions.k.Y(r1);
        this.g.jc(r6.c());
        goto L6
    }
}
