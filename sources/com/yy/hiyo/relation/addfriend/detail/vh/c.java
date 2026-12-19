package com.yy.hiyo.relation.addfriend.detail.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.user.base.e;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends BaseVH<com.yy.hiyo.relation.addfriend.detail.bean.a> {

    @NotNull
    public static final b j = null;
    private final int d;

    @NotNull
    private CircleImageView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private FollowView i;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r5) {
            Intrinsics.checkNotNullParameter(r5, "followStatus");
            c r0 = this.a;
            int r1 = c.A(r0, c.B(r0));
            m.l(com.yy.appbase.extensions.b.a(this), "FriendDetailVH enterType is " + r1, new Object[0]);
            if (r1 == (-1)) goto L6;
            com.yy.hiyo.relation.addfriend.hiido.a.a.f(this.a.getData().d(), r1);
        L6:
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r5);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.relation.addfriend.detail.bean.a, c> {
            final /* synthetic */ int b;

            a(int r1) {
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
                View r5 = r3.inflate(R.layout.im_item_friend_detail, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new c(r5, this.b);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.addfriend.detail.bean.a, c> a(int r2) {
            return new a(r2);
        }
    }

    static {
        j = new b(null);
    }

    public c(@NotNull View r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = r4;
        View r5 = r3.findViewById(R.id.mAvatar);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.mAvatar)");
        this.f = (CircleImageView) r5;
        View r6 = r3.findViewById(R.id.mThirdName);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.mThirdName)");
        this.g = (YYTextView) r6;
        View r7 = r3.findViewById(R.id.mNickname);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.mNickname)");
        this.h = (YYTextView) r7;
        View r8 = r3.findViewById(R.id.mFollowView);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.mFollowView)");
        this.i = (FollowView) r8;
        r3.setOnClickListener(new com.yy.hiyo.relation.addfriend.detail.vh.a(this));
        this.f.setOnClickListener(new com.yy.hiyo.relation.addfriend.detail.vh.b(this));
        this.i.setClickInterceptor(new a(this));
    }

    public static final /* synthetic */ int A(c r0, int r1) {
        return r0.C(r1);
    }

    public static final /* synthetic */ int B(c r0) {
        return r0.d;
    }

    private final int C(int r2) {
        if (r2 != 1) goto L5;
        return 38;
    L5:
        if (r2 != 2) goto L7;
        return 37;
    L7:
        if (r2 == 3) goto L10;
        return -1;
    L10:
        return 39;
    }

    private final void E() {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(getData().d()));
        int r1 = this.d;
        if (r1 != 1) goto L5;
        int r2 = ProfileReportBean.ShowSource.l();
    L12:
        r0.setShowSource(Integer.valueOf(r2));
    L13:
        r0.setSource(0);
        v.r().d(e.z, -1, -1, r0);
        return;
    L5:
        if (r1 != 2) goto L7;
        r2 = ProfileReportBean.ShowSource.s();
        goto L12
    L7:
        if (r1 != 3) goto L13;
        r2 = ProfileReportBean.ShowSource.D();
        goto L12
    }

    public static /* synthetic */ void w(c r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(c r0, View r1) {
        z(r0, r1);
    }

    private static final void y(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.E();
    }

    private static final void z(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.E();
        int r2 = r0.d;
        if (r2 != 1) goto L5;
        com.yy.hiyo.relation.addfriend.hiido.a.a.g();
        return;
    L5:
        if (r2 != 2) goto L7;
        com.yy.hiyo.relation.addfriend.hiido.a.a.c();
        return;
    L7:
        if (r2 != 3) goto L15;
        com.yy.hiyo.relation.addfriend.hiido.a.a.j();
        return;
    }

    public void D(@NotNull com.yy.hiyo.relation.addfriend.detail.bean.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        long r0 = com.yy.appbase.account.b.n();
        long r2 = r6.d();
        FollowView r1 = this.i;
        if (r0 != r2) goto L5;
        k.E(r1);
    L6:
        g.R(this.f, r6.a() + x1.s(75), R.drawable.icon_avatar_default_male);
        this.h.setText(x0.l(R.string.title_friends_name, new Object[]{r6.b()}));
        this.g.setText(r6.c());
        if (r6.e() == true) goto L9;
        this.itemView.setBackgroundColor(i.e("#FFF9E5"));
        return;
    L9:
        this.itemView.setBackgroundColor(0);
        return;
    L5:
        k.Y(r1);
        this.i.lc(r6.d(), com.yy.hiyo.relation.base.follow.c.a.b(String.valueOf(C(this.d))));
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        if (com.yy.appbase.account.b.n() == getData().d()) goto L6;
        this.i.uc();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.relation.addfriend.detail.bean.a) r1);
    }
}
