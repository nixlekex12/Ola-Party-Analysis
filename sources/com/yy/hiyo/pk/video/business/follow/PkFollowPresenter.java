package com.yy.hiyo.pk.video.business.follow;

import android.view.View;
import androidx.annotation.Keep;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.srv.follow.EPath;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class PkFollowPresenter extends PkBasePresenter implements b, c {

    @NotNull
    private final String TAG;

    @NotNull
    private final j mObserver$delegate;

    @NotNull
    private String mOpponentRoomId;
    private long mOpponentUid;

    @Nullable
    private View.OnLayoutChangeListener mOwnerListener;
    private long mOwnerUid;

    @Nullable
    private d mView;

    public PkFollowPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.mOpponentRoomId = "";
        this.TAG = "PKFollow";
        this.mObserver$delegate = k.b(new PkFollowPresenter$mObserver$2(this));
    }

    public static final /* synthetic */ long access$getMOpponentUid$p(PkFollowPresenter r2) {
        return r2.mOpponentUid;
    }

    public static final /* synthetic */ long access$getMOwnerUid$p(PkFollowPresenter r2) {
        return r2.mOwnerUid;
    }

    public static final /* synthetic */ void access$trackFollowOpponent(PkFollowPresenter r0, RelationInfo r1) {
        r0.trackFollowOpponent(r1);
    }

    public static final /* synthetic */ void access$trackFollowOwner(PkFollowPresenter r0, RelationInfo r1) {
        r0.trackFollowOwner(r1);
    }

    public static final /* synthetic */ void access$updateOpponentInfo(PkFollowPresenter r0, long r1, String r3) {
        r0.updateOpponentInfo(r1, r3);
    }

    public static final /* synthetic */ void access$updateOwnerInfo(PkFollowPresenter r0, long r1) {
        r0.updateOwnerInfo(r1);
    }

    private final void addDataObserver() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L10;
        com.yy.hiyo.pk.video.data.model.h r1 = r0.b();
        if (r1 == null) goto L11;
        t<PkPhaseInfo> r2 = r1.r();
        if (r2 == null) goto L12;
        r2.j(mo770getLifeCycleOwner(), getMObserver());
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void bindOpponentData() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L7;
        RelationInfo r2 = r1.zE(this.mOpponentUid);
    L8:
        if (r2 == null) goto L10;
        com.yy.base.event.kvo.a.a(r2, this, "updateOpponentFollowStatus");
    L10:
        UserInfoKS r3 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.mOpponentUid, null);
        com.yy.base.event.kvo.a.a(r3, this, "updateOpponentNick");
        com.yy.base.event.kvo.a.a(r3, this, "updateOpponentAvatar");
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void bindOwnerData() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L7;
        RelationInfo r2 = r1.zE(this.mOwnerUid);
    L8:
        if (r2 == null) goto L10;
        com.yy.base.event.kvo.a.a(r2, this, "updateOwnerFollowStatus");
    L10:
        UserInfoKS r3 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.mOwnerUid, null);
        com.yy.base.event.kvo.a.a(r3, this, "updateOwnerNick");
        com.yy.base.event.kvo.a.a(r3, this, "updateOwnerAvatar");
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final u<PkPhaseInfo> getMObserver() {
        return (u) this.mObserver$delegate.getValue();
    }

    private final void initView() {
        if (this.mView != null) goto L26;
        VideoFollowView r0 = new VideoFollowView(getMvpContext().getContext());
        this.mView = r0;
        r0.setPresenter(this);
        View.OnLayoutChangeListener r1 = this.mOwnerListener;
        if (r1 == null) goto L9;
        d r2 = this.mView;
        if (r2 == null) goto L9;
        r2.setOwnerOnLayoutChangeListener(r1);
    L9:
        d r3 = this.mView;
        if (r3 == null) goto L12;
        r3.setViewCallback(this);
    L12:
        d r4 = this.mView;
        if (r4 == null) goto L27;
        View r5 = r4.getView();
        if (r5 == null) goto L28;
        com.yy.hiyo.pk.video.business.d r6 = getCallback().getPage();
        YYPlaceHolderView r7 = null;
        if (r6 == null) goto L19;
        View r8 = r6.getFollowPlaceHolder();
    L21:
        if ((r8 instanceof YYPlaceHolderView) == false) goto L23;
        r7 = (YYPlaceHolderView) r8;
    L23:
        if (r7 == null) goto L29;
        r7.c(r5);
        return;
    L29:
        return;
    L19:
        r8 = null;
        goto L21
    L28:
        return;
    L27:
        return;
    }

    private final void opponentAvatarClick() {
        getCreateParam().getBehavior().b(this.mOpponentUid, this.mOpponentRoomId);
    }

    private final void opponentFollowClick() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L9;
        com.yy.hiyo.relation.base.a.C2277a.b(r1, this.mOpponentUid, EPath.PATH_VIDEO.getValue(), new AnonymousClass1(this), null, 8, null);
        return;
    L9:
        return;
    }

    private final void ownerAvatarClick() {
        getCreateParam().getBehavior().f(this.mOwnerUid);
    }

    private final void ownerFollowClick() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L9;
        com.yy.hiyo.relation.base.a.C2277a.b(r1, this.mOwnerUid, EPath.PATH_VIDEO.getValue(), new C40361(this), null, 8, null);
        return;
    L9:
        return;
    }

    private final void trackFollowOpponent(RelationInfo r4) {
        if (r4.isFollow() == false) goto L6;
        PkReportTrack.a.b(this.mOpponentUid, "0");
        return;
    }

    private final void trackFollowOwner(RelationInfo r4) {
        if (r4.isFollow() == false) goto L6;
        PkReportTrack.a.b(this.mOwnerUid, "1");
        return;
    }

    private final void unBindOpponentData() {
        RelationInfo r3 = null;
        UserInfoKS r0 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.mOpponentUid, null);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L7;
        r3 = r2.zE(this.mOpponentUid);
    L7:
        if (r3 == null) goto L9;
        com.yy.base.event.kvo.a.h(r3, this, "updateOpponentFollowStatus");
    L9:
        com.yy.base.event.kvo.a.h(r0, this, "updateOpponentNick");
        com.yy.base.event.kvo.a.h(r0, this, "updateOpponentAvatar");
    }

    private final void unBindOwnerData() {
        RelationInfo r3 = null;
        UserInfoKS r0 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.mOwnerUid, null);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L7;
        r3 = r2.zE(this.mOwnerUid);
    L7:
        if (r3 == null) goto L9;
        com.yy.base.event.kvo.a.h(r3, this, "updateOwnerFollowStatus");
    L9:
        com.yy.base.event.kvo.a.h(r0, this, "updateOwnerNick");
        com.yy.base.event.kvo.a.h(r0, this, "updateOwnerAvatar");
    }

    private final void updateOpponentInfo(long r3, String r5) {
        this.mOpponentUid = r3;
        this.mOpponentRoomId = r5;
        if (r3 < 0) goto L6;
        unBindOpponentData();
        bindOpponentData();
        return;
    }

    private final void updateOwnerInfo(long r4) {
        this.mOwnerUid = r4;
        if (r4 < 0) goto L6;
        unBindOwnerData();
        bindOwnerData();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return com.yy.hiyo.mvp.base.d.a(this);
    }

    @NotNull
    public final int[] getOwnerPostion(boolean r2) {
        d r0 = this.mView;
        if (r0 == null) goto L7;
        int[] r3 = r0.M5(r2);
        if (r3 == null) goto L7;
        return r3;
    L7:
        return new int[2];
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return com.yy.hiyo.mvp.base.d.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.h getPresenterContext() {
        return com.yy.hiyo.mvp.base.d.c(this);
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.follow.c
    public void onOpponentAvatarClick() {
        if (this.mView == null) goto L6;
        opponentAvatarClick();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.c
    public void onOpponentFollowClick() {
        d r0 = this.mView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.W2() == false) goto L7;
        opponentAvatarClick();
        return;
    L7:
        opponentFollowClick();
    }

    @Override // com.yy.hiyo.pk.video.business.follow.c
    public void onOwnerAvatarClick() {
        if (this.mView == null) goto L6;
        ownerAvatarClick();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.follow.c
    public void onOwnerFollowClick() {
        d r0 = this.mView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.R6() == false) goto L7;
        ownerAvatarClick();
        return;
    L7:
        ownerFollowClick();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        initView();
        addDataObserver();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onResume(r3, r4);
        m.l(this.TAG, "onResume newPhase" + r4, new Object[0]);
        if (r4 <= EPhase.EPHASE_PK_READY.getValue()) goto L6;
        initView();
        addDataObserver();
        return;
    }

    public final void resumeStatus(long r2, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "opponentRoomId");
        initView();
        updateOwnerInfo(r2);
        updateOpponentInfo(r4, r6);
    }

    public final void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mOwnerListener = r2;
        d r0 = this.mView;
        if (r0 == null) goto L8;
        r0.setOwnerOnLayoutChangeListener(r2);
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class)
    public final void updateOpponentAvatar(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r6 = (UserInfoKS) r5;
        d r0 = this.mView;
        if (r0 == null) goto L6;
        String r1 = r6.avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "userInfoKS.avatar");
        r0.z9(r1, r6.sex);
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateOpponentFollowStatus(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<RelationInfo>()");
        RelationInfo r6 = (RelationInfo) r5;
        m.l(this.TAG, "updateOpponentFollowStatus status：" + r6, new Object[0]);
        d r0 = this.mView;
        if (r0 == null) goto L6;
        r0.z1(r6);
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public final void updateOpponentNick(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r5 = (UserInfoKS) r4;
        d r0 = this.mView;
        if (r0 == null) goto L6;
        String r6 = r5.nick;
        Intrinsics.checkNotNullExpressionValue(r6, "userInfoKS.nick");
        r0.Nb(r6);
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class)
    public final void updateOwnerAvatar(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r6 = (UserInfoKS) r5;
        d r0 = this.mView;
        if (r0 == null) goto L6;
        String r1 = r6.avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "userInfoKS.avatar");
        r0.s4(r1, r6.sex);
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateOwnerFollowStatus(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "event.source<RelationInfo>()");
        RelationInfo r10 = (RelationInfo) r9;
        boolean r2 = false;
        m.l(this.TAG, "updateOwnerFollowStatus status：" + r10, new Object[0]);
        d r0 = this.mView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mOwnerUid != com.yy.appbase.account.b.n()) goto L7;
        r2 = true;
    L7:
        r0.X5(r10, r2);
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public final void updateOwnerNick(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r5 = (UserInfoKS) r4;
        d r0 = this.mView;
        if (r0 == null) goto L6;
        String r6 = r5.nick;
        Intrinsics.checkNotNullExpressionValue(r6, "userInfoKS.nick");
        r0.D9(r6);
        return;
    }
}
