package com.yy.hiyo.channel.component.bottombar.fansbadge;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.databinding.y0;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.ViewHolder<FansBadgeBean> {

    @NotNull
    private final y0 b;

    @Nullable
    private final a c;

    public interface a {
        void a(@NotNull FansBadgeBean r1, int r2);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.fansbadge.b$b, reason: collision with other inner class name */
    public static final class C1263b implements t {
        final /* synthetic */ b a;

        C1263b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.a.t().b.setText("");
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            UserInfoKS r3 = (UserInfoKS) r.j0(r2);
            if (r3 == null) goto L6;
            this.a.t().b.setText(r3.nick);
            return;
        }
    }

    public b(@NotNull y0 r2, @Nullable a r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void s(b r0, FansBadgeBean r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void v(b r0, FansBadgeBean r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.c;
        if (r3 == null) goto L6;
        r3.a(r1, r0.getAdapterPosition());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(FansBadgeBean r1) {
        u(r1);
    }

    @NotNull
    public final y0 t() {
        return this.b;
    }

    public void u(@NotNull final FansBadgeBean r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.b.c.s3(r5);
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 == null) goto L6;
        r0.EB(r5.a(), new C1263b(this));
    L6:
        if (r5.e() == false) goto L8;
        this.itemView.setBackground(x0.e(R.drawable.bg_fans_badge_container_select));
        RecycleImageView r1 = this.b.d;
        int r2 = 0;
    L9:
        r1.setVisibility(r2);
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.component.bottombar.fansbadge.a(this, r5));
        return;
    L8:
        this.itemView.setBackground(x0.e(R.drawable.bg_fafafa_5dp));
        r1 = this.b.d;
        r2 = 8;
        goto L9
    }
}
