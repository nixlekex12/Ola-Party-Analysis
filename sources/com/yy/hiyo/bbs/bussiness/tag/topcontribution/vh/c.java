package com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private CircleImageView d;

    @NotNull
    private YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.c$a$a, reason: collision with other inner class name */
        public static final class C1134a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a, c> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a b;

            C1134a(com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r1) {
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
                View r5 = r3.inflate(R.layout.item_top_contribution_admin, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new c(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a, c> a(@Nullable com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2) {
            return new C1134a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public c(@NotNull View r2, @Nullable com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, null, 2, null);
        View r4 = r2.findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.avatarIv)");
        this.d = (CircleImageView) r4;
        View r5 = r2.findViewById(R.id.nickTv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.nickTv)");
        this.f = (YYTextView) r5;
        this.d.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.a(this));
        this.f.setOnClickListener(new b(this));
    }

    private final void B(long r2) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r2));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(17);
        v.r().e(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, r0);
    }

    public static /* synthetic */ void w(c r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(c r0, View r1) {
        z(r0, r1);
    }

    private static final void y(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.B(r2.getData().c());
    }

    private static final void z(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.B(r2.getData().c());
    }

    public void A(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.R(this.d, r4.a() + x1.s(75), R.drawable.icon_avatar_default_male);
        this.f.setText(x.b(r4.b(), 15));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a) r1);
    }
}
