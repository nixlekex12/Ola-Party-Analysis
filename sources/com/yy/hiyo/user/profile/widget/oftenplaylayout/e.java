package com.yy.hiyo.user.profile.widget.oftenplaylayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends BaseItemBinder.ViewHolder<GameHistoryBean> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final RoundConerImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.widget.oftenplaylayout.e$a$a, reason: collision with other inner class name */
        public static final class C2427a extends BaseItemBinder<GameHistoryBean, e> {
            C2427a() {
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
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = k(r3, r4, R.layout.item_game_history_v2);
                Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
                return new e(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GameHistoryBean, e> a() {
            return new C2427a();
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.rciv_game_cover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.rciv_game_cover)");
        this.b = (RoundConerImageView) r0;
        View r1 = r3.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_game_name)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_win_count);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_win_count)");
        this.d = (YYTextView) r2;
        r3.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void s(e r0, View r1) {
        t(r0, r1);
    }

    private static final void t(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GameHistoryBean r3 = r1.getData();
        if (r3 == null) goto L6;
        ((i0) ServiceManagerProxy.c().U(i0.class)).nO(com.yy.base.env.a.a() + "game/jumpGame?scrollTo=true&gameId=" + r3.gameId + "&jumpHome=false&first_ent_type=9&second_ent_type=1&third_ent_type=1");
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GameHistoryBean r1) {
        u(r1);
    }

    public void u(@NotNull GameHistoryBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.S(this.b, r4.iconUrl + x1.r(), R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
        this.c.setText(r4.gameName);
        this.d.setText(x0.k(R.string.profile_person_win) + ' ' + r4.winCount);
    }
}
