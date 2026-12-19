package com.yy.hiyo.pk.video.business.pkgift;

import android.os.SystemClock;
import android.view.View;
import androidx.annotation.Keep;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.callback.m;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.media.MediaPresenter;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.business.progress.PkProgressPresenter;
import com.yy.hiyo.pk.video.business.region.PkRegionPresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.GetAnchorEntranceRes;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.PropAction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class GiftPKPresenter extends PkBasePresenter implements d {

    @Nullable
    private com.yy.hiyo.pk.base.gift.a mCurrentOtherPropAction;

    @Nullable
    private com.yy.hiyo.pk.base.gift.a mCurrentOwnerPropAction;

    @NotNull
    private final Queue<com.yy.hiyo.pk.base.gift.a> mOtherPropActionQueue;

    @NotNull
    private final Runnable mOtherRoomRunnable;

    @NotNull
    private final Queue<com.yy.hiyo.pk.base.gift.a> mOwnerPropActionQueue;

    @NotNull
    private final Runnable mOwnerRoomRunnable;

    @NotNull
    private final u<PKAnchorEntranceNotify> observer;

    @Nullable
    private f pkContainer;

    @NotNull
    private final j pkGiftModel$delegate;

    public static final class a implements m<GetAnchorEntranceRes> {
        final /* synthetic */ GiftPKPresenter a;

        a(GiftPKPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable GetAnchorEntranceRes r2) {
            if (r2 == null) goto L7;
            f r0 = GiftPKPresenter.access$getPkContainer$p(this.a);
            if (r0 == null) goto L8;
            r0.setData(r2);
            return;
        L8:
            return;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(GetAnchorEntranceRes r1) {
            b(r1);
        }
    }

    public GiftPKPresenter(@NotNull PkDataManager r2, @NotNull final VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.pkGiftModel$delegate = k.b(GiftPKPresenter$pkGiftModel$2.INSTANCE);
        this.mOwnerPropActionQueue = new LinkedList();
        this.mOtherPropActionQueue = new LinkedList();
        this.observer = new com.yy.hiyo.pk.video.business.pkgift.a(r3, this);
        this.mOwnerRoomRunnable = new b(this);
        this.mOtherRoomRunnable = new c(this);
    }

    public static /* synthetic */ void Xe(VideoPkCreateParam r0, GiftPKPresenter r1, PKAnchorEntranceNotify r2) {
        observer$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ void Ye(GiftPKPresenter r0) {
        mOwnerRoomRunnable$lambda$2(r0);
    }

    public static /* synthetic */ void Ze(GiftPKPresenter r0) {
        mOtherRoomRunnable$lambda$3(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.gift.a access$getMCurrentOtherPropAction$p(GiftPKPresenter r0) {
        return r0.mCurrentOtherPropAction;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.gift.a access$getMCurrentOwnerPropAction$p(GiftPKPresenter r0) {
        return r0.mCurrentOwnerPropAction;
    }

    public static final /* synthetic */ f access$getPkContainer$p(GiftPKPresenter r0) {
        return r0.pkContainer;
    }

    public static final /* synthetic */ void access$updateOtherProgressAnim(GiftPKPresenter r0, com.yy.hiyo.pk.base.gift.a r1) {
        r0.updateOtherProgressAnim(r1);
    }

    public static final /* synthetic */ void access$updateOwnerProgressAnim(GiftPKPresenter r0, com.yy.hiyo.pk.base.gift.a r1) {
        r0.updateOwnerProgressAnim(r1);
    }

    private final void addView() {
        f r0 = getView();
        com.yy.hiyo.pk.video.business.d r1 = getCallback().getPage();
        if (r1 == null) goto L5;
        View r2 = r1.getPkGiftPlaceHolder();
    L7:
        if ((r2 instanceof YYPlaceHolderView) == false) goto L11;
        YYPlaceHolderView r3 = (YYPlaceHolderView) r2;
        if (r3.f() == true) goto L11;
        r3.c(r0);
    L11:
        r0.setVisibility(0);
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void clearPropActionQueue(boolean r2) {
        com.yy.base.taskexecutor.u.Z(this.mOwnerRoomRunnable);
        com.yy.base.taskexecutor.u.Z(this.mOtherRoomRunnable);
        if (r2 == true) goto L6;
        hiddenLeftAllAnim();
        hiddenRightAllAnim();
        this.mOwnerPropActionQueue.clear();
        this.mOtherPropActionQueue.clear();
        return;
    }

    private final com.yy.hiyo.pk.base.gift.a createGiftPropAction(boolean r17, PropAction r18, PkPhaseInfo r19) {
        Long r2 = r18.seconds;
        Integer r3 = r18.type;
        int r4 = PkGiftActionType.ACTION_TYPE_THAW.getValue();
        if (r3 != null) goto L6;
    L10:
        Integer r5 = r18.type;
        int r6 = PkGiftActionType.ACTION_TYPE_REDUCTION.getValue();
        if (r5 != null) goto L14;
    L18:
        PropAction r7 = r18;
    L19:
        long r13 = SystemClock.elapsedRealtime() + (r2.longValue() * ((long) 1000));
        Integer r8 = r7.type;
        int r9 = PkGiftActionType.ACTION_TYPE_REDUCTION.getValue();
        if (r8 != null) goto L23;
    L31:
        int r15 = 50;
    L32:
        Integer r1 = r7.type;
        Intrinsics.checkNotNullExpressionValue(r1, "item.type");
        int r10 = r1.intValue();
        Long r11 = r7.seconds;
        Intrinsics.checkNotNullExpressionValue(r11, "item.seconds");
        long r12 = r11.longValue();
        Float r14 = r7.value;
        Intrinsics.checkNotNullExpressionValue(r14, "item.value");
        com.yy.hiyo.pk.base.gift.a r0 = new com.yy.hiyo.pk.base.gift.a(r10, r12, r14.floatValue(), r13, r15);
        com.yy.base.logger.m.l("GiftPKPresenter", "isOwnerRoom: " + r17 + ", type: " + r7.type + ", giftAction: " + r0, new Object[0]);
        return r0;
    L23:
        if (r8.intValue() != r9) goto L31;
        int r16 = r19.pk_info.charm.intValue();
        Integer r20 = r19.other_pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r20, "info.other_pk_info.charm");
        int r21 = r16 + r20.intValue();
        if (r21 <= 0) goto L31;
        Integer r22 = r19.pk_info.charm;
        Intrinsics.checkNotNullExpressionValue(r22, "info.pk_info.charm");
        if (r22.intValue() <= 0) goto L29;
        int r23 = (r19.pk_info.charm.intValue() * 100) / r21;
    L30:
        r15 = r23;
        goto L32
    L29:
        r23 = 100 - ((r19.other_pk_info.charm.intValue() * 100) / r21);
        goto L30
    L14:
        if (r5.intValue() != r6) goto L18;
        Intrinsics.checkNotNullExpressionValue(r2, "second");
        if (r2.longValue() >= 3) goto L18;
        r2 = 3L;
        r7 = new PropAction(r18.type, r2, r18.value);
        goto L19
    L6:
        if (r3.intValue() != r4) goto L10;
        Intrinsics.checkNotNullExpressionValue(r2, "second");
        if (r2.longValue() >= 2) goto L10;
        r2 = 2L;
        r7 = new PropAction(r18.type, r2, r18.value);
        goto L19
    }

    private final i getPkGiftModel() {
        return (i) this.pkGiftModel$delegate.getValue();
    }

    private final com.yy.hiyo.pk.base.gift.a getValidPropAction(Queue<com.yy.hiyo.pk.base.gift.a> r8) {
        com.yy.hiyo.pk.base.gift.a r0 = r8.poll();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (SystemClock.elapsedRealtime() > r0.a()) goto L8;
        return r0;
    L8:
        if (r8.size() <= 0) goto L11;
        return getValidPropAction(r8);
    L11:
        return null;
    }

    private final void hiddenLeftAllAnim() {
        f r0 = this.pkContainer;
        if (r0 == null) goto L5;
        r0.J3();
    L5:
        this.mCurrentOwnerPropAction = null;
        updateOwnerProgressAnim(null);
    }

    private final void hiddenRightAllAnim() {
        f r0 = this.pkContainer;
        if (r0 == null) goto L5;
        r0.K3();
    L5:
        this.mCurrentOtherPropAction = null;
        updateOtherProgressAnim(null);
    }

    private final void initAnchorEntrance() {
        getDataManager().q().W().j(PkDataManager.f.c(), this.observer);
        getPkGiftModel().a(new a(this));
    }

    private final boolean isThawOrReductionAnimPlaying(com.yy.hiyo.pk.base.gift.a r6) {
        if (SystemClock.elapsedRealtime() < r6.a()) goto L5;
        return false;
    L5:
        if (r6.d() != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L7;
        return true;
    L7:
        if (r6.d() != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L13;
        return true;
    L13:
        return false;
    }

    private static final void mOtherRoomRunnable$lambda$3(GiftPKPresenter r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.hiddenRightAllAnim();
        com.yy.hiyo.pk.base.gift.a r0 = r8.mCurrentOtherPropAction;
        if (r0 == null) goto L5;
        int r1 = r0.d();
    L6:
        int r4 = r1;
        boolean r2 = true;
        if (r4 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L10;
    L13:
        if (r2 == true) goto L15;
    L17:
        r8.updateOtherCurrentPropAction();
        return;
    L15:
        if (r8.isDestroyed() == true) goto L17;
        BasePresenter r3 = r8.getPresenter(PkProgressPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getPresenter(PkProgressPresenter::class.java)");
        PkProgressPresenter.updateOtherPkGiftAnimAreaVisibility$default((PkProgressPresenter) r3, 0, r4, 0, 4, null);
        goto L17
    L10:
        if (r4 == PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L13;
        r2 = false;
        goto L13
    L5:
        r1 = PkGiftActionType.ACTION_TYPE_NONE.getValue();
        goto L6
    }

    private static final void mOwnerRoomRunnable$lambda$2(GiftPKPresenter r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.hiddenLeftAllAnim();
        com.yy.hiyo.pk.base.gift.a r0 = r8.mCurrentOwnerPropAction;
        if (r0 == null) goto L5;
        int r1 = r0.d();
    L6:
        int r4 = r1;
        boolean r2 = true;
        if (r4 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L10;
    L13:
        if (r2 == true) goto L15;
    L17:
        r8.updateOwnerCurrentPropAction();
        return;
    L15:
        if (r8.isDestroyed() == true) goto L17;
        BasePresenter r3 = r8.getPresenter(PkProgressPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getPresenter(PkProgressPresenter::class.java)");
        PkProgressPresenter.updateOwnerPkGiftAnimAreaVisibility$default((PkProgressPresenter) r3, 0, r4, 0, 4, null);
        goto L17
    L10:
        if (r4 == PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L13;
        r2 = false;
        goto L13
    L5:
        r1 = PkGiftActionType.ACTION_TYPE_NONE.getValue();
        goto L6
    }

    private static final void observer$lambda$1(VideoPkCreateParam r2, GiftPKPresenter r3, PKAnchorEntranceNotify r4) {
        Intrinsics.checkNotNullParameter(r2, "$createParam");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != null) goto L5;
        return;
    L5:
        if (r2.getBehavior().O(com.yy.appbase.account.b.n()) == false) goto L11;
        f r5 = r3.pkContainer;
        if (r5 == null) goto L12;
        r5.X3(r4);
        return;
    L12:
        return;
    }

    private final void onInitView() {
        addView();
        initAnchorEntrance();
    }

    private final void showGiftGuide(com.yy.hiyo.pk.base.gift.a r9, com.yy.hiyo.pk.base.gift.a r10) {
        if (r9 != null) goto L6;
        if (r10 != null) goto L6;
        return;
    L6:
        int r1 = PkGiftActionType.ACTION_TYPE_NONE.getValue();
        boolean r2 = true;
        boolean r3 = false;
        if (r9 != null) goto L9;
    L11:
        boolean r4 = false;
    L13:
        if (r4 == false) goto L15;
        long r11 = r9.c();
        r1 = PkGiftActionType.ACTION_TYPE_BONUS.getValue();
    L45:
        if (r2 == true) goto L47;
        return;
    L47:
        if (r11 > 0) goto L49;
    L52:
        ((PkRegionPresenter) getPresenter(PkRegionPresenter.class)).hiddenGiftGuide();
        return;
    L49:
        if (getCreateParam().getBehavior().O(com.yy.appbase.account.b.n()) == false) goto L51;
        if (r3 == false) goto L52;
    L51:
        ((PkRegionPresenter) getPresenter(PkRegionPresenter.class)).showGiftGuide(r11, r1);
        return;
    L15:
        if (r9 != null) goto L17;
    L19:
        boolean r5 = false;
    L20:
        if (r5 == false) goto L22;
        r11 = r9.c();
        r1 = PkGiftActionType.ACTION_TYPE_FREEZE.getValue();
        r3 = true;
        goto L45
    L22:
        if (r10 != null) goto L24;
    L26:
        boolean r6 = false;
    L27:
        if (r6 == false) goto L29;
        r11 = r10.c();
        goto L45
    L29:
        if (r9 != null) goto L31;
    L33:
        boolean r12 = false;
    L34:
        if (r12 == false) goto L37;
    L35:
        ((PkRegionPresenter) getPresenter(PkRegionPresenter.class)).hiddenGiftGuide();
        return;
    L37:
        if (r10 != null) goto L39;
    L41:
        r2 = false;
    L42:
        if (r2 == true) goto L35;
        r11 = 0;
        r2 = false;
        goto L45
    L39:
        if (r10.d() != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L41;
    L31:
        if (r9.d() != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L33;
        r12 = true;
        goto L34
    L24:
        if (r10.d() != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L26;
        r6 = true;
        goto L27
    L17:
        if (r9.d() != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L19;
        r5 = true;
        goto L20
    L9:
        if (r9.d() != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L11;
        r4 = true;
        goto L13
    }

    private final void updateCurrentPropAction() {
        updateOwnerCurrentPropAction();
        updateOtherCurrentPropAction();
        showGiftGuide(this.mCurrentOwnerPropAction, this.mCurrentOtherPropAction);
    }

    private final void updateOtherCurrentPropAction() {
        com.yy.hiyo.pk.base.gift.a r0 = this.mCurrentOtherPropAction;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (isThawOrReductionAnimPlaying(r0) == false) goto L8;
        return;
    L8:
        if (this.mOtherPropActionQueue.isEmpty() == true) goto L10;
        com.yy.base.taskexecutor.u.Z(this.mOtherRoomRunnable);
        com.yy.hiyo.pk.base.gift.a r1 = getValidPropAction(this.mOtherPropActionQueue);
        this.mCurrentOtherPropAction = r1;
        if (r1 == null) goto L30;
        f r2 = this.pkContainer;
        if (r2 == null) goto L18;
        r2.Y3(r1, new GiftPKPresenter$updateOtherCurrentPropAction$1$1(this));
    L18:
        long r3 = r1.c() * ((long) 1000);
        if (r3 <= 0) goto L22;
        com.yy.base.taskexecutor.u.X(this.mOtherRoomRunnable, r3);
    L22:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L24;
        return;
    L24:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L26;
        return;
    L26:
        if (r1.d() == PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L33;
        updateOtherProgressAnim(this.mCurrentOtherPropAction);
        return;
    L33:
        return;
    L30:
        return;
    L10:
        if (this.mCurrentOtherPropAction == null) goto L29;
        hiddenRightAllAnim();
        return;
    }

    private final void updateOtherProgressAnim(com.yy.hiyo.pk.base.gift.a r9) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r9 == null) goto L7;
        ((PkProgressPresenter) getPresenter(PkProgressPresenter.class)).updateOtherPkGiftAnimAreaVisibility(r9.c() * ((long) 1000), r9.d(), r9.b());
        return;
    L7:
        BasePresenter r10 = getPresenter(PkProgressPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r10, "getPresenter(PkProgressPresenter::class.java)");
        PkProgressPresenter.updateOtherPkGiftAnimAreaVisibility$default((PkProgressPresenter) r10, 0, PkGiftActionType.ACTION_TYPE_NONE.getValue(), 0, 4, null);
    }

    private final void updateOwnerCurrentPropAction() {
        com.yy.hiyo.pk.base.gift.a r0 = this.mCurrentOwnerPropAction;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (isThawOrReductionAnimPlaying(r0) == false) goto L8;
        return;
    L8:
        if (this.mOwnerPropActionQueue.isEmpty() == true) goto L10;
        com.yy.base.taskexecutor.u.Z(this.mOwnerRoomRunnable);
        com.yy.hiyo.pk.base.gift.a r1 = getValidPropAction(this.mOwnerPropActionQueue);
        this.mCurrentOwnerPropAction = r1;
        if (r1 == null) goto L30;
        f r2 = this.pkContainer;
        if (r2 == null) goto L18;
        r2.a4(r1, new GiftPKPresenter$updateOwnerCurrentPropAction$1$1(this));
    L18:
        long r3 = r1.c() * ((long) 1000);
        if (r3 <= 0) goto L22;
        com.yy.base.taskexecutor.u.X(this.mOwnerRoomRunnable, r3);
    L22:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L24;
        return;
    L24:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L26;
        return;
    L26:
        if (r1.d() == PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L33;
        updateOwnerProgressAnim(this.mCurrentOwnerPropAction);
        return;
    L33:
        return;
    L30:
        return;
    L10:
        if (this.mCurrentOwnerPropAction == null) goto L29;
        hiddenLeftAllAnim();
        return;
    }

    private final void updateOwnerProgressAnim(com.yy.hiyo.pk.base.gift.a r9) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r9 == null) goto L7;
        ((PkProgressPresenter) getPresenter(PkProgressPresenter.class)).updateOwnerPkGiftAnimAreaVisibility(r9.c() * ((long) 1000), r9.d(), r9.b());
        return;
    L7:
        BasePresenter r10 = getPresenter(PkProgressPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r10, "getPresenter(PkProgressPresenter::class.java)");
        PkProgressPresenter.updateOwnerPkGiftAnimAreaVisibility$default((PkProgressPresenter) r10, 0, PkGiftActionType.ACTION_TYPE_NONE.getValue(), 0, 4, null);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.i mo770getLifeCycleOwner() {
        return com.yy.hiyo.mvp.base.d.a(this);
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
    public final f getView() {
        if (this.pkContainer != null) goto L5;
        this.pkContainer = new f(getMvpContext().getContext(), this);
    L5:
        f r0 = this.pkContainer;
        Intrinsics.e(r0);
        if (getCreateParam().getBehavior().K() != com.yy.appbase.account.b.n()) goto L8;
        boolean r1 = true;
    L9:
        r0.c4(r1);
        f r2 = this.pkContainer;
        Intrinsics.e(r2);
        return r2;
    L8:
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    public final void notifyPkPhaseInfoChanged(@NotNull PkPhaseInfo r17) {
        Intrinsics.checkNotNullParameter(r17, "info");
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.g.e() == false) goto L20;
        List<PropAction> r2 = r17.pk_info.prop_action_v2;
        Intrinsics.checkNotNullExpressionValue(r2, "info.pk_info.prop_action_v2");
        if ((!r2.isEmpty()) == true) goto L11;
        List<PropAction> r3 = r17.other_pk_info.prop_action_v2;
        Intrinsics.checkNotNullExpressionValue(r3, "info.other_pk_info.prop_action_v2");
        if ((!r3.isEmpty()) == false) goto L20;
    L11:
        StringBuilder r4 = new StringBuilder();
        List<PropAction> r7 = r17.pk_info.prop_action_v2;
        Intrinsics.checkNotNullExpressionValue(r7, "info.pk_info.prop_action_v2");
        Iterator<T> r8 = r7.iterator();
    L13:
        if (r8.hasNext() == false) goto L15;
        PropAction r9 = (PropAction) r8.next();
        r4.append("type: " + r9.type + ", value: " + r9.type + ", seconds: " + r9.seconds + ", \n");
        goto L13
    L15:
        com.yy.base.logger.m.l("GiftPKPresenter", "PkPhaseInfo Notify, pk_info cid: " + r17.pk_info.room_id + ", prop_action_v2: " + r4, new Object[0]);
        StringBuilder r5 = new StringBuilder();
        List<PropAction> r10 = r17.other_pk_info.prop_action_v2;
        Intrinsics.checkNotNullExpressionValue(r10, "info.other_pk_info.prop_action_v2");
        Iterator<T> r11 = r10.iterator();
    L17:
        if (r11.hasNext() == false) goto L19;
        PropAction r14 = (PropAction) r11.next();
        r5.append("type: " + r14.type + ", value: " + r14.type + ", seconds: " + r14.seconds + ", \n");
        goto L17
    L19:
        com.yy.base.logger.m.l("GiftPKPresenter", "PkPhaseInfo Notify, other_pk_info cid: " + r17.other_pk_info.room_id + ", prop_action_v2: " + r5, new Object[0]);
    L20:
        this.mOwnerPropActionQueue.clear();
        this.mOtherPropActionQueue.clear();
        List<PropAction> r6 = r17.pk_info.prop_action_v2;
        Intrinsics.checkNotNullExpressionValue(r6, "info.pk_info.prop_action_v2");
        Iterator<T> r12 = r6.iterator();
    L22:
        if (r12.hasNext() == false) goto L24;
        PropAction r13 = (PropAction) r12.next();
        Queue<com.yy.hiyo.pk.base.gift.a> r15 = this.mOwnerPropActionQueue;
        Intrinsics.checkNotNullExpressionValue(r13, "item");
        r15.offer(createGiftPropAction(true, r13, r17));
        goto L22
    L24:
        List<PropAction> r16 = r17.other_pk_info.prop_action_v2;
        Intrinsics.checkNotNullExpressionValue(r16, "info.other_pk_info.prop_action_v2");
        Iterator<T> r18 = r16.iterator();
    L26:
        if (r18.hasNext() == false) goto L28;
        PropAction r19 = (PropAction) r18.next();
        Queue<com.yy.hiyo.pk.base.gift.a> r20 = this.mOtherPropActionQueue;
        Intrinsics.checkNotNullExpressionValue(r19, "item");
        r20.offer(createGiftPropAction(false, r19, r17));
        goto L26
    L28:
        updateCurrentPropAction();
    }

    @Override // androidx.lifecycle.d0
    protected void onCleared() {
        super.onCleared();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        clearPropActionQueue(true);
        f r0 = this.pkContainer;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        getDataManager().q().W().o(this.observer);
    }

    @Override // com.yy.hiyo.pk.video.business.pkgift.d
    public void onDoubleTimeShow() {
        String r0 = getDataManager().l();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        PkReportTrack.a.U(r0, getCreateParam().getRoomId(), getCreateParam().getBehavior().K());
    }

    @Override // com.yy.hiyo.pk.video.business.pkgift.d
    public void onMuteAudioClick(boolean r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((MediaPresenter) getPresenter(MediaPresenter.class)).onMuteAudioClick(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.pkgift.d
    public void onPkEntranceClick() {
        PkReportTrack r0 = PkReportTrack.a;
        String r1 = getDataManager().l();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.E(r1, getCreateParam().getRoomId(), getCreateParam().getBehavior().K());
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkShowResult(r2);
        clearPropActionQueue(false);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkStart(r2);
        onInitView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        if (r3 != EPhase.EPHASE_PKING.getValue()) goto L6;
        onInitView();
        return;
    }
}
