package com.yy.hiyo.channel.plugins.teamup.push.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends RecyclerView.a0 {

    @NotNull
    public static final a d = null;

    @NotNull
    private final RoundImageView b;

    @NotNull
    private final RoundImageView c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            g.Q(e.u(this.a), r4.get(0).avatar);
            if (r4.get(0).sex != 1) goto L5;
            int r5 = R.drawable.icon_team_up_sex_man;
        L6:
            g.P(e.v(this.a), r5);
            return;
        L5:
            r5 = R.drawable.icon_team_up_sex_woman;
            goto L6
        }
    }

    static {
        d = new a(null);
    }

    public e(@NotNull View r3, @Nullable final com.yy.hiyo.channel.plugins.teamup.push.adapter.a r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iv_user);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_user)");
        this.b = (RoundImageView) r0;
        View r1 = r3.findViewById(R.id.sex_icon);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.sex_icon)");
        this.c = (RoundImageView) r1;
        r3.setOnClickListener(new d(r4));
    }

    public static /* synthetic */ void s(com.yy.hiyo.channel.plugins.teamup.push.adapter.a r0, View r1) {
        t(r0, r1);
    }

    private static final void t(com.yy.hiyo.channel.plugins.teamup.push.adapter.a r0, View r1) {
        if (r0 == null) goto L5;
        r0.onClick();
        return;
    }

    public static final /* synthetic */ RoundImageView u(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ RoundImageView v(e r0) {
        return r0.c;
    }

    public final void w(long r4) {
        if (r4 <= 0) goto L5;
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r4, new b(this));
        return;
    L5:
        this.b.setVisibility(8);
        this.c.setVisibility(8);
    }
}
