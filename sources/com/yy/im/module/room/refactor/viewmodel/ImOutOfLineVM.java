package com.yy.im.module.room.refactor.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.OutOfLineBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.utils.p1;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.controller.ImOufOfLineManager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImOutOfLineVM extends IMViewModel {

    @NotNull
    public static final a i = null;
    private boolean f;
    private boolean g;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.im.chatim.d {
        final /* synthetic */ ImOutOfLineVM a;

        b(ImOutOfLineVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r6, @NotNull com.yy.hiyo.im.base.data.c r7) {
            Intrinsics.checkNotNullParameter(r6, "imList");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            ImOufOfLineManager r0 = ImOufOfLineManager.INSTANCE;
            boolean r1 = r0.isFriend(this.a.Ye());
            r0.resetAllTimes();
            if (r1 == true) goto L20;
            if (r7.a() == null) goto L20;
            ImMessageDBBean r2 = r7.a();
            Intrinsics.e(r2);
            if (r0.isShowOutOfLineUi(r2, this.a.Ye()) == false) goto L20;
            ImMessageDBBean r3 = r7.a();
            if (r3 == null) goto L11;
            Long r4 = Long.valueOf(r3.getMsgId());
        L12:
            OutOfLineBean r5 = r0.getOutOfLine(String.valueOf(r4));
            if (r5 == null) goto L20;
            ImMessageDBBean r8 = new ImMessageDBBean();
            r8.setMsgId(p1.P(r5.outOfLineSeq));
            r8.setMsgType(18);
            r8.setReserve1(r5.seq);
            r6.add(new com.yy.im.model.a(r8));
            if (r0.isSensitiveShow(r7.a()) == false) goto L20;
            if (this.a.lf() == false) goto L20;
            com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), this.a.Ye());
            ImOutOfLineVM.ef(this.a, r6);
            r0.setIsAddGoSettingMessage(false);
            goto L20
        L11:
            r4 = null;
        L20:
            if (r0.isRepeatSensitiveShow(r7.a()) == true) goto L22;
        L26:
            r0.resetRepeatTimes(r7.a());
            return;
        L22:
            if (this.a.lf() == false) goto L26;
            if (r0.getIsAddGoSettingMessage() == false) goto L28;
            ImOutOfLineVM.ef(this.a, r6);
            return;
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r1, boolean r2) {
            com.yy.im.chatim.d.a.b(this, r1, r2);
        }
    }

    static {
        i = new a(null);
    }

    public ImOutOfLineVM() {
        this.f = true;
        this.g = true;
        this.h = true;
    }

    public static /* synthetic */ void bf(ImOutOfLineVM r0, boolean r1) {
        sf(r0, r1);
    }

    public static /* synthetic */ void cf(ImOutOfLineVM r0, Boolean r1) {
        nf(r0, r1);
    }

    public static /* synthetic */ void df(ImOutOfLineVM r0, OutOfLineBean r1) {
        jf(r0, r1);
    }

    public static final /* synthetic */ void ef(ImOutOfLineVM r0, List r1) {
        r0.ff(r1);
    }

    private final void ff(List<com.yy.hiyo.im.base.data.c> r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setSessionId(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye()));
        r0.setMsgType(17);
        r6.add(new com.yy.im.model.a(r0));
        com.yy.base.logger.m.l("ImOutOfLineVM", "go setting prompt show", new Object[0]);
    }

    private final void gf(OutOfLineBean r4) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setMsgId(p1.P(r4.outOfLineSeq));
        r0.setMsgType(18);
        r0.setReserve1(r4.seq);
        getMvpContext().D().vf(r0);
    }

    private final void hf(OutOfLineBean r4) {
        if (ImOufOfLineManager.INSTANCE.isSensitiveShow(null) == true) goto L5;
        return;
    L5:
        if (this.h == false) goto L9;
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setMsgType(17);
        r0.setMsgId(p1.P(r4.outOfLineSeq));
        r0.setReserve1(r4.seq);
        getMvpContext().D().vf(r0);
        com.yy.base.logger.m.l("ImOutOfLineVM", "go setting prompt show", new Object[0]);
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m816if() {
        ImOufOfLineManager r0 = ImOufOfLineManager.INSTANCE;
        r0.onRoomEnter();
        r0.setOutOfLineListener(new e0(this));
    }

    private static final void jf(ImOutOfLineVM r6, OutOfLineBean r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        boolean r0 = false;
        if (r7 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        ImOufOfLineManager r1 = ImOufOfLineManager.INSTANCE;
        if (r1.isFriend(r6.Ye()) == false) goto L11;
        return;
    L11:
        if (r1.isClickedToday(r6.Ye()) == true) goto L16;
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.DATA);
        r6.gf(r7);
        r6.hf(r7);
        return;
    L16:
        return;
    L14:
        return;
    L5:
        if (r7.uid != r6.Ye()) goto L7;
        r0 = true;
        goto L7
    }

    private final boolean kf() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L8;
        r2 r1 = ((q2) r0).a();
        if (r1 != null) goto L7;
        return true;
    L7:
        return r1.f;
    L8:
        return true;
    }

    private static final void nf(ImOutOfLineVM r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L6;
        com.yy.im.chatim.ui.c.a.a(r2.getMvpContext().i(), false, 1, null);
        return;
    }

    private static final void sf(ImOutOfLineVM r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == false) goto L6;
        r1.tf();
        return;
    }

    private final void tf() {
        com.yy.base.logger.m.l("ImOutOfLineVM", "removeOutOfLineItem", new Object[0]);
        getMvpContext().D().qf(18);
        ImOufOfLineManager.INSTANCE.hideAll();
    }

    public final boolean lf() {
        return this.h;
    }

    public final void mf() {
        com.yy.base.logger.m.l("ImOutOfLineVM", "onBlock %s", new Object[]{Long.valueOf(Ye())});
        ImOufOfLineManager.INSTANCE.onBlock(Ye(), new g0(this));
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ImOufOfLineManager.INSTANCE.onRoomExit();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        pf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ImOufOfLineManager.INSTANCE.onRoomExit();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        ImOufOfLineManager.INSTANCE.initIsTodayDate();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        this.h = kf();
        m816if();
    }

    public void pf(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        r2.A().sf(new b(this));
    }

    public final void qf() {
        com.yy.base.logger.m.l("ImOutOfLineVM", "onNoMoreNoticeToday", new Object[0]);
        ImOufOfLineManager.INSTANCE.onNoMoreNoticeToday(Ye());
        tf();
    }

    public final void rf(@NotNull com.yy.im.model.a r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "messageData");
        com.yy.base.logger.m.l("ImOutOfLineVM", "onReportOutOfLine messageData: %s,  position: %d", new Object[]{r10.a, Integer.valueOf(r11)});
        ImOufOfLineManager.INSTANCE.onReportOutOfLine(getMvpContext().l(), Ye(), getMvpContext().D().lf(), r11, new f0(this));
    }

    public final void uf(@Nullable UserInfoKS r2, @Nullable UserInfoKS r3) {
        ImOufOfLineManager r0 = ImOufOfLineManager.INSTANCE;
        r0.updateUserInfo(r2, r3);
        r0.initIsTodayDate();
    }
}
