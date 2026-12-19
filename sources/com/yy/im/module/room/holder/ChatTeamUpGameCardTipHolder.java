package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.im.chatim.IMContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatTeamUpGameCardTipHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a binder;

    @NotNull
    private final YYTextView contentTv;
    private boolean mSend;

    @NotNull
    private final IMContext mvpContext;

    @NotNull
    private final YYTextView sendBtn;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatTeamUpGameCardTipHolder$a$a, reason: collision with other inner class name */
        public static final class C2606a extends BaseItemBinder<com.yy.im.model.a, ChatTeamUpGameCardTipHolder> {
            final /* synthetic */ IMContext b;

            C2606a(IMContext r1) {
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
            protected ChatTeamUpGameCardTipHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_im_team_up_game_card_tip, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…_card_tip, parent, false)");
                return new ChatTeamUpGameCardTipHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatTeamUpGameCardTipHolder> a(@NotNull IMContext r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2606a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatTeamUpGameCardTipHolder(@NotNull View r2, @NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
        this.mvpContext = r3;
        View r4 = r2.findViewById(R.id.btn_send);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.btn_send)");
        this.sendBtn = (YYTextView) r4;
        View r5 = r2.findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_content)");
        this.contentTv = (YYTextView) r5;
        this.binder = new com.yy.base.event.kvo.helper.a(this);
        r2.setOnClickListener(new y1(this));
    }

    private static final void _init_$lambda$0(ChatTeamUpGameCardTipHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((!((com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class)).a().getGameInfoList().isEmpty()) == false) goto L7;
        com.yy.im.module.room.refactor.a r4 = r2.getEventCallback();
        if (r4 == null) goto L10;
        r4.B();
    L10:
        r2.mvpContext.r().Sf(String.valueOf(r2.mvpContext.r().Ye()));
        return;
    L7:
        com.yy.im.module.room.refactor.a r5 = r2.getEventCallback();
        if (r5 == null) goto L10;
        r5.A();
        goto L10
    }

    private final void bindObserver() {
        com.yy.base.logger.m.l("ChatTeamUpGameCardTipHolder", "bindObserver", new Object[0]);
        this.binder.d(((com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class)).a());
    }

    private final void resetBtn() {
        boolean r0 = !((com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class)).a().getGameInfoList().isEmpty();
        if (r0 == false) goto L5;
        int r1 = R.string.im_team_up_send_tips;
    L6:
        this.contentTv.setText(com.yy.base.utils.x0.k(r1));
        if (r0 == false) goto L9;
        int r2 = R.string.im_team_up_send_btn;
    L10:
        this.sendBtn.setText(com.yy.base.utils.x0.k(r2));
        return;
    L9:
        r2 = R.string.im_team_up_fill_in_btn;
        goto L10
    L5:
        r1 = R.string.im_team_up_fill_in_tips;
        goto L6
    }

    public static /* synthetic */ void s(ChatTeamUpGameCardTipHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    private final void unBindObserver() {
        com.yy.base.logger.m.l("ChatTeamUpGameCardTipHolder", "unBindObserver", new Object[0]);
        this.binder.a();
    }

    public final boolean getMSend() {
        return this.mSend;
    }

    @NotNull
    public final IMContext getMvpContext() {
        return this.mvpContext;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        com.yy.base.logger.m.l("ChatTeamUpGameCardTipHolder", "onViewHide", new Object[0]);
        super.onViewHide();
        unBindObserver();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        com.yy.base.logger.m.l("ChatTeamUpGameCardTipHolder", "onViewShow", new Object[0]);
        bindObserver();
        ((com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class)).qg(com.yy.appbase.account.b.n(), null);
        this.mvpContext.r().Tf(String.valueOf(this.mvpContext.r().Ye()));
    }

    public void setData(@NotNull com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        Object r4 = r3.a.getExtObj();
        if ((r4 instanceof Boolean) == false) goto L13;
        Boolean r5 = (Boolean) r4;
        this.mSend = r5.booleanValue();
        if (r5.booleanValue() == false) goto L7;
        int r0 = R.string.im_team_up_send_tips;
    L8:
        String r1 = com.yy.base.utils.x0.k(r0);
        this.contentTv.setText(r1);
        if (r5.booleanValue() == false) goto L11;
        int r6 = R.string.im_team_up_send_btn;
    L12:
        String r7 = com.yy.base.utils.x0.k(r6);
        this.sendBtn.setText(r7);
        FontUtils.d(this.sendBtn, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        goto L13
    L11:
        r6 = R.string.im_team_up_fill_in_btn;
        goto L12
    L7:
        r0 = R.string.im_team_up_fill_in_tips;
    L13:
        resetBtn();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }

    public final void setMSend(boolean r1) {
        this.mSend = r1;
    }

    @KvoMethodAnnotation(name = "kvo_team_up_game_card_list", sourceClass = TeamUpGameData.class)
    public final void updateBtnStatus(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("ChatTeamUpGameCardTipHolder", "updateBtnStatus", new Object[0]);
        resetBtn();
    }
}
