package com.yy.hiyo.pk.video.business.nation;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.d;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.model.h;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class PkNationPresenter extends PkBasePresenter {

    @NotNull
    public static final a Companion = null;
    public static final long MAX_OVER_TIME = 7000;

    @NotNull
    public static final String TAG = "PkNationPresenter";
    private boolean mIsShownSuccess;

    @NotNull
    private final j mObserver$delegate;
    private long mOpponentUid;
    private long mOwnerUid;

    @NotNull
    private final Runnable nationDismissTask;

    @Nullable
    private View pkNationView;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public PkNationPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.mObserver$delegate = k.b(new PkNationPresenter$mObserver$2(this));
        this.nationDismissTask = new com.yy.hiyo.pk.video.business.nation.a(this);
    }

    public static /* synthetic */ void Xe(PkNationPresenter r0) {
        nationDismissTask$lambda$0(r0);
    }

    public static final /* synthetic */ long access$getMOpponentUid$p(PkNationPresenter r2) {
        return r2.mOpponentUid;
    }

    public static final /* synthetic */ long access$getMOwnerUid$p(PkNationPresenter r2) {
        return r2.mOwnerUid;
    }

    public static final /* synthetic */ void access$showPkNationView(PkNationPresenter r0) {
        r0.showPkNationView();
    }

    private final void addDataObserver() {
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L10;
        h r1 = r0.b();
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

    private final u<PkPhaseInfo> getMObserver() {
        return (u) this.mObserver$delegate.getValue();
    }

    private final void hideNationView() {
        View r0 = this.pkNationView;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        com.yy.base.taskexecutor.u.Y(this.nationDismissTask);
    }

    private static final void nationDismissTask$lambda$0(PkNationPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.hideNationView();
        m.l(TAG, " Time Over to dismiss nation view", new Object[0]);
    }

    private final void showPkNationView() {
        com.yy.base.taskexecutor.u.Y(this.nationDismissTask);
        PkPhaseInfo r1 = null;
        if (this.pkNationView != null) goto L16;
        d r0 = getCallback().getPage();
        if (r0 == null) goto L7;
        View r2 = r0.getPkNationContainer();
    L9:
        if ((r2 instanceof YYPlaceHolderView) == false) goto L11;
        YYPlaceHolderView r3 = (YYPlaceHolderView) r2;
    L12:
        if (r3 == null) goto L16;
        if (r3.f() == true) goto L16;
        View r4 = LayoutInflater.from(r3.getContext()).inflate(R.layout.view_pk_nation_view, null);
        this.pkNationView = r4;
        Intrinsics.e(r4);
        r3.c(r4);
        goto L16
    L11:
        r3 = null;
        goto L12
    L7:
        r2 = null;
    L16:
        com.yy.hiyo.pk.video.data.a r5 = getDataManager().o();
        if (r5 == null) goto L23;
        h r6 = r5.b();
        if (r6 == null) goto L23;
        t<PkPhaseInfo> r7 = r6.r();
        if (r7 == null) goto L23;
        r1 = r7.f();
    L23:
        if (r1 != null) goto L25;
    L31:
        View r8 = this.pkNationView;
        if (r8 == null) goto L37;
        r8.setVisibility(8);
        return;
    L37:
        return;
    L25:
        if (updatePkDataInfo(r1) == false) goto L31;
        View r9 = this.pkNationView;
        if (r9 == null) goto L30;
        r9.setVisibility(0);
    L30:
        com.yy.base.taskexecutor.u.X(this.nationDismissTask, MAX_OVER_TIME);
    }

    private final boolean updateOpponentInfo(long r10) {
        UserInfoKS r11 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r10);
        Intrinsics.checkNotNullExpressionValue(r11, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        GlobalNationManager r12 = GlobalNationManager.a;
        String r0 = r11.country;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        YYTextView r1 = null;
        com.yy.appbase.nation.a r13 = r12.g(r0, null);
        String r14 = r11.country;
        if (r14 != null) goto L8;
    L11:
        boolean r15 = true;
    L12:
        if (r15 == true) goto L22;
        if (r13 == null) goto L22;
        View r16 = this.pkNationView;
        Intrinsics.e(r16);
        g.Q((ImageView) r16.findViewById(R.id.oppentFlag), CommonExtensionsKt.C(r13.b(), 16, 0, false, 6, null));
        View r17 = this.pkNationView;
        if (r17 == null) goto L18;
        r1 = (YYTextView) r17.findViewById(R.id.oppentNation);
    L18:
        if (r1 == null) goto L21;
        r1.setText(r13.c());
    L21:
        return true;
    L22:
        hideNationView();
        return false;
    L8:
        if (r14.length() == 0) goto L11;
        r15 = false;
        goto L12
    }

    private final boolean updateOwnerInfo(long r11) {
        UserInfoKS r12 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r11);
        Intrinsics.checkNotNullExpressionValue(r12, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        GlobalNationManager r13 = GlobalNationManager.a;
        String r0 = r12.country;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        YYTextView r1 = null;
        com.yy.appbase.nation.a r14 = r13.g(r0, null);
        if (r14 == null) goto L22;
        String r2 = r12.country;
        if (r2 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue(r2, "userInfo.country");
        if (r2.length() != 0) goto L12;
        boolean r3 = true;
    L13:
        if (r3 == true) goto L22;
        View r15 = this.pkNationView;
        Intrinsics.e(r15);
        g.Q((ImageView) r15.findViewById(R.id.ownerFlag), CommonExtensionsKt.C(r14.b(), 16, 0, false, 6, null));
        View r16 = this.pkNationView;
        if (r16 == null) goto L18;
        r1 = (YYTextView) r16.findViewById(R.id.ownerNation);
    L18:
        if (r1 == null) goto L21;
        r1.setText(r14.c());
    L21:
        return true;
    L12:
        r3 = false;
    L22:
        hideNationView();
        m.l(TAG, "UserInfo " + r12 + ' ' + r14, new Object[0]);
        return false;
    }

    private final boolean updatePkDataInfo(PkPhaseInfo r7) {
        long r0 = this.mOpponentUid;
        Long r2 = r7.other_pk_info.uid;
        if (r2 != null) goto L6;
    L7:
        Long r1 = r7.other_pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "it.other_pk_info.uid");
        if (updateOpponentInfo(r1.longValue()) == false) goto L10;
        Long r3 = r7.other_pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.other_pk_info.uid");
        this.mOpponentUid = r3.longValue();
    L10:
        long r4 = this.mOwnerUid;
        Long r5 = r7.pk_info.uid;
        if (r5 != null) goto L14;
    L15:
        Long r6 = r7.pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.pk_info.uid");
        if (updateOwnerInfo(r6.longValue()) == false) goto L18;
        Long r8 = r7.pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.pk_info.uid");
        this.mOwnerUid = r8.longValue();
    L18:
        long r9 = this.mOpponentUid;
        Long r10 = r7.other_pk_info.uid;
        if (r10 != null) goto L22;
    L29:
        boolean r11 = false;
    L30:
        m.l(TAG, "PkRoomDatachange mOwnerId：" + this.mOwnerUid + ' ' + r7.pk_info.uid + " ,mOpponentUid=" + this.mOpponentUid + ' ' + r7.other_pk_info.uid + " Result=" + r11, new Object[0]);
        return r11;
    L22:
        if (r9 != r10.longValue()) goto L29;
        long r12 = this.mOwnerUid;
        Long r13 = r7.pk_info.uid;
        if (r13 == null) goto L29;
        if (r12 != r13.longValue()) goto L29;
        r11 = true;
        goto L30
    L14:
        if (r4 == r5.longValue()) goto L18;
    L6:
        if (r0 == r2.longValue()) goto L10;
        goto L7
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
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

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    @Override // androidx.lifecycle.d0
    protected void onCleared() {
        super.onCleared();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        hideNationView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkShowResult(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkShowResult(r3);
        m.l(TAG, "onPkShowResult", new Object[0]);
        hideNationView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkStart(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkStart(r3);
        addDataObserver();
        showPkNationView();
        m.l(TAG, "onPkStart", new Object[0]);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkStart(r3);
        m.l(TAG, "onPking " + r3, new Object[0]);
        showPkNationView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onResume(r3, r4);
        m.l(TAG, "onPking " + r3 + ' ' + r4, new Object[0]);
        if (r4 <= EPhase.EPHASE_PK_READY.getValue()) goto L6;
        addDataObserver();
        showPkNationView();
        return;
    }
}
