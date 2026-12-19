package com.yy.im.module.room.holder;

import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.im.module.room.data.ImGameCardInfo;
import com.yy.im.ui.widget.ComplexGameInviteCardLayout;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseGameCardViewHolder extends ChatBaseHolder {

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @Nullable
    private ImGameCardInfo mGameCardInfo;
    private boolean mStartCountDown;

    public BaseGameCardViewHolder(@Nullable View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2, r3);
    }

    private final void handleInviteOperate(int r1, boolean r2) {
        if (r1 != 0) goto L4;
    L6:
        stopCountDown();
        return;
    L4:
        if (r1 == 1) goto L6;
    }

    private final void parseGameCardInfo(com.yy.im.model.a r2) {
        if (r2 == null) goto L15;
        String r3 = r2.a.getExtra();
        Intrinsics.checkNotNullExpressionValue(r3, "infoStr");
        if (r3.length() <= 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L16;
        this.mGameCardInfo = (ImGameCardInfo) parseObject(r3, ImGameCardInfo.class);     // Catch: Exception -> L10
        showGameInviteLayout();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L16:
        return;
    L6:
        r0 = false;
        goto L7
    }

    private final <T> T parseObject(String r2, Class<T> r3) {
        return (T) new com.google.gson.e().l(r2, r3);
    }

    public static /* synthetic */ void s(BaseGameCardViewHolder r0, int r1, boolean r2, GameInfo r3, String r4, ComplexGameInviteCardLayout r5, Map r6) {
        showGameInviteLayout$lambda$3$lambda$2$lambda$1(r0, r1, r2, r3, r4, r5, r6);
    }

    private final void showGameInviteLayout() {
        Pair[] r0 = new Pair[6];
        com.yy.im.model.a r1 = this.chatMessageData;
        Boolean r2 = null;
        if (r1 == null) goto L7;
        ImMessageDBBean r3 = r1.a;
        if (r3 == null) goto L7;
        String r4 = r3.getRoomeId();
    L8:
        boolean r5 = false;
        r0[0] = kotlin.o.a("roomId", r4);
        com.yy.im.model.a r6 = this.chatMessageData;
        if (r6 == null) goto L13;
        ImMessageDBBean r7 = r6.a;
        if (r7 == null) goto L13;
        String r8 = r7.getReserve1();
    L14:
        r0[1] = kotlin.o.a("infoPayload", r8);
        com.yy.im.model.a r9 = this.chatMessageData;
        if (r9 == null) goto L19;
        ImMessageDBBean r10 = r9.a;
        if (r10 == null) goto L19;
        String r11 = r10.getReserve2();
    L20:
        r0[2] = kotlin.o.a("coinGradeType", r11);
        com.yy.im.model.a r12 = this.chatMessageData;
        if (r12 == null) goto L25;
        ImMessageDBBean r13 = r12.a;
        if (r13 == null) goto L25;
        String r14 = r13.getReserve3();
    L26:
        r0[3] = kotlin.o.a("isGold", r14);
        com.yy.im.model.a r15 = this.chatMessageData;
        if (r15 == null) goto L33;
        ImMessageDBBean r16 = r15.a;
        if (r16 == null) goto L33;
        String r17 = r16.getReserve4();
        if (r17 == null) goto L33;
        r2 = Boolean.valueOf(Boolean.parseBoolean(r17));
    L33:
        r0[4] = kotlin.o.a("is_send_from_other_platform_share_landing_page", r2);
        com.yy.im.model.a r18 = this.chatMessageData;
        if (r18 == null) goto L40;
        ImMessageDBBean r19 = r18.a;
        if (r19 == null) goto L40;
        if (r19.getFromType() != 3) goto L40;
        r5 = true;
    L40:
        r0[5] = kotlin.o.a("key_is_from_pk_recommend", Boolean.valueOf(r5));
        Map<String, Object> r20 = kotlin.collections.j0.k(r0);
        ImGameCardInfo r21 = this.mGameCardInfo;
        if (r21 == null) goto L46;
        ComplexGameInviteCardLayout r22 = (ComplexGameInviteCardLayout) this.itemView.findViewById(R.id.mGameCard);
        if (r22 == null) goto L47;
        Intrinsics.checkNotNullExpressionValue(r22, "gameCard");
        r22.d0(r21.mGameInfo, r21.mPkId, r21.mGameModeName, r20);
        r22.setStartTime(r21.mStartTime);
        r22.setWinCount(r21.winCount);
        r22.setOperateListener(new k(this));
        int r23 = r21.mGameState;
        ImGameCardInfo r24 = this.mGameCardInfo;
        Intrinsics.e(r24);
        updateGameCardState(r22, r23, r24);
        return;
    L47:
        return;
    L46:
        return;
    L25:
        r14 = null;
    L19:
        r11 = null;
    L13:
        r8 = null;
    L7:
        r4 = null;
        goto L8
    }

    private static final void showGameInviteLayout$lambda$3$lambda$2$lambda$1(BaseGameCardViewHolder r7, int r8, boolean r9, GameInfo r10, String r11, ComplexGameInviteCardLayout r12, Map r13) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        r7.handleInviteOperate(r8, r9);
        Intrinsics.checkNotNullExpressionValue(r13, "ext");
        ImGameCardInfo r14 = r7.mGameCardInfo;
        if (r14 == null) goto L5;
        Boolean r15 = Boolean.valueOf(r14.isInviteByMe);
    L6:
        r13.put("isSelf", r15);
        com.yy.im.module.room.refactor.a r1 = r7.getEventCallback();
        if (r1 == null) goto L10;
        r1.g(r8, r9, r10, r11, r13);
        return;
    L10:
        return;
    L5:
        r15 = null;
        goto L6
    }

    private final void startCountDown(ComplexGameInviteCardLayout r2, long r3) {
        if (this.mStartCountDown == true) goto L6;
        r2.setJoinBtnStatus(true);
        r2.setStartTime(r3);
        r2.i0();
        this.mStartCountDown = true;
        return;
    }

    private final void stopCountDown() {
        ComplexGameInviteCardLayout r0 = (ComplexGameInviteCardLayout) this.itemView.findViewById(R.id.mGameCard);
        if (r0 == null) goto L5;
        r0.j0();
    L5:
        this.mStartCountDown = false;
    }

    public final void destroy() {
        stopCountDown();
    }

    @Nullable
    protected final ImGameCardInfo getMGameCardInfo() {
        return this.mGameCardInfo;
    }

    protected final boolean getMStartCountDown() {
        return this.mStartCountDown;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.chatMessageData = r2;
        parseGameCardInfo(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }

    protected final void setMGameCardInfo(@Nullable ImGameCardInfo r1) {
        this.mGameCardInfo = r1;
    }

    protected final void setMStartCountDown(boolean r1) {
        this.mStartCountDown = r1;
    }

    protected final void updateGameCardState(@NotNull ComplexGameInviteCardLayout r5, int r6, @NotNull ImGameCardInfo r7) {
        Intrinsics.checkNotNullParameter(r5, "gameCard");
        Intrinsics.checkNotNullParameter(r7, "gameCardInfo");
        String r0 = r7.mPortraitUrl;
        if (r6 != 1) goto L5;
        r5.setState(1);
    L27:
        startCountDown(r5, r7.mStartTime);
        return;
    L5:
        if (r6 != 2) goto L7;
        r5.setState(2);
        goto L27
    L7:
        if (r6 != 3) goto L9;
        r5.setState(r6);
        if (r7.friendAvatars.size() > 1) goto L24;
        r5.setWinState(r0);
        return;
    L24:
        r5.h0(r7.friendAvatars.get(0), r7.friendAvatars.get(1));
        return;
    L9:
        if (r6 != 4) goto L11;
        r5.setState(r6);
        if (r7.friendAvatars.size() > 1) goto L20;
        r5.setLostState(r0);
        return;
    L20:
        r5.f0(r7.friendAvatars.get(0), r7.friendAvatars.get(1));
        return;
    L11:
        if (r6 != 5) goto L35;
        r5.setState(r6);
        if (r7.friendAvatars.size() > 1) goto L16;
        r5.setTieState(r0);
        return;
    L16:
        r5.g0(r7.friendAvatars.get(0), r7.friendAvatars.get(1));
        return;
    }
}
