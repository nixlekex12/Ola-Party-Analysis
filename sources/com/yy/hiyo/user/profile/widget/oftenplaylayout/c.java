package com.yy.hiyo.user.profile.widget.oftenplaylayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.base.service.m1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.user.profile.widget.oftenplaylayout.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final View b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.widget.oftenplaylayout.c$a$a, reason: collision with other inner class name */
        public static final class C2426a extends BaseItemBinder<com.yy.hiyo.user.profile.widget.oftenplaylayout.a, c> {
            C2426a() {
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
                View r5 = k(r3, r4, R.layout.item_add_team_up_game);
                Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
                return new c(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.user.profile.widget.oftenplaylayout.a, c> a() {
            return new C2426a();
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull final View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.btn_view);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.btn_view)");
        this.b = r0;
        r0.setOnClickListener(new b(r3));
    }

    public static /* synthetic */ void s(View r0, View r1) {
        t(r0, r1);
    }

    private static final void t(View r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$itemView");
        ((m1) ServiceManagerProxy.getService(m1.class)).iH(r0.getContext());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.user.profile.widget.oftenplaylayout.a r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.hiyo.user.profile.widget.oftenplaylayout.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }
}
