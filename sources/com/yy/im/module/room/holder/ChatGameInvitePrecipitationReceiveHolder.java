package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatGameInvitePrecipitationReceiveHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final GameDownloadingView gameDownloadView;
    private boolean hasReport;

    @NotNull
    private final View item;

    @NotNull
    private final kotlin.j ivAvatar$delegate;

    @NotNull
    private final RecycleImageView ivGameIcon;

    @NotNull
    private final YYTextView tvBottomDesc;

    @NotNull
    private final YYTextView tvDesc;

    @NotNull
    private final kotlin.j tvTime$delegate;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGameInvitePrecipitationReceiveHolder$a$a, reason: collision with other inner class name */
        public static final class C2583a extends BaseItemBinder<com.yy.im.model.a, ChatGameInvitePrecipitationReceiveHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2583a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatGameInvitePrecipitationReceiveHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_overdue_pk_game_invite, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
                return new ChatGameInvitePrecipitationReceiveHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatGameInvitePrecipitationReceiveHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2583a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGameInvitePrecipitationReceiveHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2, r3);
        this.item = r2;
        View r4 = r2.findViewById(R.id.tvDesc);
        Intrinsics.checkNotNullExpressionValue(r4, "item.findViewById(R.id.tvDesc)");
        this.tvDesc = (YYTextView) r4;
        View r5 = r2.findViewById(R.id.tvBottomDesc);
        Intrinsics.checkNotNullExpressionValue(r5, "item.findViewById(R.id.tvBottomDesc)");
        this.tvBottomDesc = (YYTextView) r5;
        View r6 = r2.findViewById(R.id.ivGameIcon);
        Intrinsics.checkNotNullExpressionValue(r6, "item.findViewById(R.id.ivGameIcon)");
        this.ivGameIcon = (RecycleImageView) r6;
        View r7 = r2.findViewById(R.id.gameDownloadView);
        Intrinsics.checkNotNullExpressionValue(r7, "item.findViewById(R.id.gameDownloadView)");
        this.gameDownloadView = (GameDownloadingView) r7;
        this.tvTime$delegate = kotlin.k.b(new ChatGameInvitePrecipitationReceiveHolder$tvTime$2(this));
        this.ivAvatar$delegate = kotlin.k.b(new ChatGameInvitePrecipitationReceiveHolder$ivAvatar$2(this));
    }

    private final HeadFrameImageView getIvAvatar() {
        return (HeadFrameImageView) this.ivAvatar$delegate.getValue();
    }

    private final YYTextView getTvTime() {
        return (YYTextView) this.tvTime$delegate.getValue();
    }

    public static /* synthetic */ void s(ChatGameInvitePrecipitationReceiveHolder r0, com.yy.im.model.a r1, View r2) {
        setData$lambda$2(r0, r1, r2);
    }

    private static final void setData$lambda$1$lambda$0(ChatGameInvitePrecipitationReceiveHolder r1, ImMessageDBBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        com.yy.im.module.room.refactor.a r4 = r1.getEventCallback();
        if (r4 == null) goto L6;
        r4.D(r2.getUid(), 8);
        return;
    }

    private static final void setData$lambda$2(ChatGameInvitePrecipitationReceiveHolder r0, com.yy.im.model.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.im.module.room.refactor.a r3 = r0.getEventCallback();
        if (r3 == null) goto L14;
        ImMessageDBBean r4 = r1.a;
        if (r4 == null) goto L7;
        String r5 = r4.getGameId();
    L8:
        ImMessageDBBean r6 = r1.a;
        if (r6 == null) goto L11;
        int r7 = r6.getReserveInt1();
    L12:
        r3.n(r5, r7);
        return;
    L11:
        r7 = 0;
        goto L12
    L7:
        r5 = null;
        goto L8
    }

    public static /* synthetic */ void t(ChatGameInvitePrecipitationReceiveHolder r0, ImMessageDBBean r1, View r2) {
        setData$lambda$1$lambda$0(r0, r1, r2);
    }

    @NotNull
    public final View getItem() {
        return this.item;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (getIvAvatar() == null) goto L6;
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        int r6 = (int) ((HeadFrameType) r5).headFrameType;
        getIvAvatar().setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r6));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull final com.yy.im.model.a r15) {
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.DATA);
        super.setData(r15);
        YYTextView r0 = this.tvDesc;
        ImMessageDBBean r1 = r15.a;
        Integer r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getContent();
    L6:
        r0.setText(r3);
        setFormatTimeInfo(getTvTime(), r15);
        com.yy.hiyo.game.service.i r4 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        ImMessageDBBean r5 = r15.a;
        if (r5 == null) goto L9;
        String r6 = r5.getGameId();
    L10:
        GameInfo r7 = r4.getGameInfoByGid(r6);
        if (r7 != null) goto L13;
        return;
    L13:
        com.yy.base.imageloader.g.Q(this.ivGameIcon, r7.getIconUrl());
        final ImMessageDBBean r8 = r15.a;
        if (r8 == null) goto L16;
        getIvAvatar().setOnClickListener(new k0(this, r8));
        showAvatar(getIvAvatar().getCircleImageView(), getUserInfo(r8.getUid()));
    L16:
        HeadFrameType r9 = getOtherHeadFrameType();
        if (r9 == null) goto L19;
        com.yy.base.event.kvo.a.a(r9, this, "onOtherHeadFrameTypeUpdate");
    L19:
        this.tvBottomDesc.setOnClickListener(new l0(this, r15));
        int r10 = com.yy.base.utils.w0.d(20.0f);
        this.gameDownloadView.setType(2);
        this.gameDownloadView.setProgressBarWidth(r10);
        this.gameDownloadView.setDefaultProgressBarWidth(r10);
        this.gameDownloadView.setProgressTextContainerMarginTop(com.yy.base.utils.w0.d(2.0f));
        this.gameDownloadView.setProgressSizeTextSize(5.0f);
        this.gameDownloadView.setProgressTextSize(5.0f);
        this.gameDownloadView.setDefaultLightWidth((int) (r10 * 1.5f));
        this.gameDownloadView.setMarkBackground(-1291845632);
        this.gameDownloadView.setSimpleProgressSize(true);
        this.gameDownloadView.setGameInfo(r7);
        this.gameDownloadView.setBorderRadius(180);
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_image_invite_show").p("gid", r7.gid);
        ImMessageDBBean r12 = r15.a;
        long r13 = 0;
        if (r12 == null) goto L22;
        long r14 = r12.getUid();
    L23:
        boolean r16 = SystemUtils.r(r14);
        String r17 = "2";
        String r18 = "1";
        if (r16 == false) goto L26;
        String r19 = "1";
    L27:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("is_ai", r19).p("invite_type", "1").p("is_self", "2"));
        boolean r20 = ((IGameService) getServiceManager().U(IGameService.class)).ry(r7);
        if (this.hasReport == true) goto L48;
        com.yy.yylite.commonbase.hiido.a r21 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_invite_precipitation_show").p("gid", r7.gid);
        ImMessageDBBean r22 = r15.a;
        if (r22 == null) goto L33;
        r13 = r22.getUid();
    L33:
        if (SystemUtils.r(r13) == false) goto L35;
        r17 = "1";
    L35:
        com.yy.yylite.commonbase.hiido.a r23 = r21.p("is_ai", r17).p("invite_type", "1");
        ImMessageDBBean r24 = r15.a;
        if (r24 == null) goto L38;
        Long r25 = Long.valueOf(r24.getUid());
    L39:
        com.yy.yylite.commonbase.hiido.a r26 = r23.p("act_uid", String.valueOf(r25));
        if (r20 == true) goto L43;
        r18 = "0";
    L43:
        com.yy.yylite.commonbase.hiido.a r27 = r26.p("if_download", r18);
        ImMessageDBBean r110 = r15.a;
        if (r110 == null) goto L46;
        r2 = Integer.valueOf(r110.getReserveInt1());
    L46:
        com.yy.yylite.commonbase.hiido.i.O(r27.p("precipitation_source", String.valueOf(r2)));
        this.hasReport = true;
        return;
    L38:
        r25 = null;
        goto L39
    L48:
        return;
    L26:
        r19 = "2";
        goto L27
    L22:
        r14 = 0;
        goto L23
    L9:
        r6 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
