package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class RandomMatchCardViewHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final RoundedImageView gameCoverIv;

    @NotNull
    private final TextView gameTitle;

    @NotNull
    private final View randomMatchBtn;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.RandomMatchCardViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2614a extends BaseItemBinder<com.yy.im.model.a, RandomMatchCardViewHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2614a(com.yy.hiyo.mvp.base.h r1) {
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
            protected RandomMatchCardViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_game_random_match_card, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …                        )");
                return new RandomMatchCardViewHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, RandomMatchCardViewHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2614a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public RandomMatchCardViewHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.rciv_game_cover);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.rciv_game_cover)");
        this.gameCoverIv = (RoundedImageView) r4;
        View r5 = r2.findViewById(R.id.game_name);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.game_name)");
        this.gameTitle = (TextView) r5;
        View r6 = r2.findViewById(R.id.random_match_btn);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.random_match_btn)");
        this.randomMatchBtn = r6;
        r6.setOnClickListener(new d2(this));
    }

    private static final void lambda$1$lambda$0(RandomMatchCardViewHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.im.model.a r2 = r0.getData();
        if (r2 == null) goto L7;
        ImMessageDBBean r3 = r2.a;
        if (r3 == null) goto L7;
        String r4 = r3.getGameId();
    L8:
        if (r4 != null) goto L10;
        return;
    L10:
        com.yy.im.module.room.refactor.a r5 = r0.getEventCallback();
        if (r5 == null) goto L14;
        r5.K(r4);
        return;
    L14:
        return;
    L7:
        r4 = null;
        goto L8
    }

    public static /* synthetic */ void s(RandomMatchCardViewHolder r0, View r1) {
        lambda$1$lambda$0(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L8;
        GameInfo r4 = r0.getGameInfoByGid(r3.a.getGameId());
        if (r4 == null) goto L9;
        com.yy.base.imageloader.g.Q(this.gameCoverIv, r4.getImIconUrl());
        this.gameTitle.setText(r4.getGname());
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
