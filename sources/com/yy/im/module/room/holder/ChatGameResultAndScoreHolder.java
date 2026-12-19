package com.yy.im.module.room.holder;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.rclayout.RCRelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatGameResultAndScoreHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.y binding;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGameResultAndScoreHolder$a$a, reason: collision with other inner class name */
        public static final class C2587a extends BaseItemBinder<com.yy.im.model.a, ChatGameResultAndScoreHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2587a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatGameResultAndScoreHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_game_result_and_score_card, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …                        )");
                return new ChatGameResultAndScoreHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatGameResultAndScoreHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2587a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGameResultAndScoreHolder(@NotNull View r4, @NotNull com.yy.hiyo.mvp.base.h r5) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r4, r5);
        com.yy.im.databinding.y r6 = com.yy.im.databinding.y.a(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "bind(itemView)");
        this.binding = r6;
        RCRelativeLayout r7 = r6.d;
        if (com.yy.base.utils.e0.i() == false) goto L5;
        float r0 = 3;
    L6:
        r7.setTopLeftRadius(com.yy.base.utils.w0.d(r0));
        if (com.yy.base.utils.e0.i() == false) goto L9;
        float r1 = 10;
    L10:
        r7.setTopRightRadius(com.yy.base.utils.w0.d(r1));
        float r2 = 10;
        r7.setBottomLeftRadius(com.yy.base.utils.w0.d(r2));
        r7.setBottomRightRadius(com.yy.base.utils.w0.d(r2));
        YYTextView r8 = r6.j;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.myselfScore");
        com.yy.weight.extensions.k.H(r8);
        YYTextView r9 = r6.m;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.themselfScore");
        com.yy.weight.extensions.k.H(r9);
        YYTextView r10 = r6.k;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.scoreSplit");
        com.yy.weight.extensions.k.H(r10);
        YYTextView r11 = r6.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.gameState");
        com.yy.weight.extensions.k.I(r11);
        r6.g.setOnClickListener(new r0(this));
        return;
    L9:
        r1 = 3;
        goto L10
    L5:
        r0 = 10;
        goto L6
    }

    private static final void _init_$lambda$1(ChatGameResultAndScoreHolder r0, View r1) {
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
        r5.h(r4);
        return;
    L14:
        return;
    L7:
        r4 = null;
        goto L8
    }

    public static /* synthetic */ void s(ChatGameResultAndScoreHolder r0, View r1) {
        _init_$lambda$1(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        ImMessageDBBean r9 = r8.a;
        if (r9 != null) goto L5;
        return;
    L5:
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r9.getGameId());
        if (r1 != null) goto L8;
        return;
    L8:
        com.yy.base.imageloader.g.D(this.binding.b, r1.getImIconUrl(), 160, LocationRequest.PRIORITY_LOW_POWER, R.drawable.bg_game_default);
        com.yy.base.imageloader.g.C(this.binding.h, ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r9.getUid()).avatar, 30, 30);
        com.yy.base.imageloader.g.C(this.binding.l, ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r9.getToUserId()).avatar, 30, 30);
        this.binding.c.setText(r1.getGname());
        this.binding.j.setText(String.valueOf(r9.getFromGameWinCount()));
        this.binding.m.setText(String.valueOf(r9.getTargetGameWinCount()));
        int r10 = r9.getGameState();
        if (r10 != 3) goto L11;
        YYTextView r11 = this.binding.f;
        r11.setBackground(com.yy.base.utils.x0.e(R.drawable.im_game_result_win_mask));
        r11.setText(com.yy.base.utils.x0.k(R.string.im_game_win));
        YYTextView r12 = this.binding.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.gameState");
        r12.setVisibility(0);
        YYImageView r13 = this.binding.i;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.myselfCrown");
        r13.setVisibility(0);
        this.binding.h.setBorderColor(Color.parseColor("#FFBC33"));
        return;
    L11:
        if (r10 != 4) goto L13;
        YYTextView r14 = this.binding.f;
        r14.setBackground(com.yy.base.utils.x0.e(R.drawable.im_game_result_lost_mask));
        int r0 = R.string.im_game_lost;
    L17:
        r14.setText(com.yy.base.utils.x0.k(r0));
        YYTextView r15 = this.binding.f;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.gameState");
        r15.setVisibility(0);
    L18:
        YYImageView r16 = this.binding.i;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.myselfCrown");
        r16.setVisibility(8);
        this.binding.h.setBorderColor(-1);
        return;
    L13:
        if (r10 == 5) goto L15;
        YYTextView r17 = this.binding.f;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.gameState");
        r17.setVisibility(8);
        goto L18
    L15:
        r14 = this.binding.f;
        r14.setBackground(com.yy.base.utils.x0.e(R.drawable.im_game_result_tie_mask));
        r0 = R.string.im_game_tie;
        goto L17
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
