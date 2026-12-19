package com.yy.hiyo.pk.video.business.search;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.lifecycle.u;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.invite.BasePkInvitePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class PkSearchPresenter extends BasePkInvitePresenter implements com.yy.hiyo.pk.video.business.search.b {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String TAG = "FTPKInvitePresenter";

    @NotNull
    private final kotlin.j configObserver$delegate;
    private long mPkDuring;

    @NotNull
    private String mPkText;

    @NotNull
    private String mSearchKeyWord;
    private int page;

    @Nullable
    private PkSearchPanel searchPanel;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ PkSearchPresenter a;

        b(PkSearchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
            super.Yd(r1, r2);
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            PkSearchPresenter.access$onPanelHidden(this.a);
        }
    }

    static {
        Companion = new a(null);
    }

    public PkSearchPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.mSearchKeyWord = "";
        this.mPkText = "";
        this.configObserver$delegate = k.b(new PkSearchPresenter$configObserver$2(this));
    }

    public static final /* synthetic */ void access$onPanelHidden(PkSearchPresenter r0) {
        r0.onPanelHidden();
    }

    public static final /* synthetic */ void access$setConfig(PkSearchPresenter r0, com.yy.hiyo.pk.video.data.entity.h r1) {
        r0.setConfig(r1);
    }

    private final u<com.yy.hiyo.pk.video.data.entity.h> getConfigObserver() {
        return (u) this.configObserver$delegate.getValue();
    }

    private final void onPanelHidden() {
        this.mSearchKeyWord = "";
        getDataManager().q().v().q(null);
        getDataManager().q().B(getConfigObserver());
    }

    private final void reqBatchGetStageInfo(final List<PkUserData> r5) {
        ArrayList r0 = new ArrayList(r.w(r5, 10));
        Iterator<T> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((PkUserData) r1.next()).getUid()));
        goto L4
    L6:
        getDataManager().q().G(com.yy.appbase.extensions.a.a(), r0, new AnonymousClass1(r5));
    }

    private final void setConfig(com.yy.hiyo.pk.video.data.entity.h r5) {
        m.l(TAG, "setConfig config: %s", new Object[]{r5});
        List<PkUserData> r1 = r5.f();
        if (r1 != null) goto L5;
    L7:
        PkSearchPanel r0 = this.searchPanel;
        if (r0 == null) goto L11;
        r0.setConfig(r5);
        return;
    L11:
        return;
    L5:
        if (r1.size() <= 0) goto L7;
        this.page++;
        reqBatchGetStageInfo(r1);
        goto L7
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

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    public final void hidePKSearchPanel() {
        m.l(TAG, "hidePKSearchPanel", new Object[0]);
        PkSearchPanel r0 = this.searchPanel;
        if (r0 == null) goto L6;
        getCreateParam().getBehavior().a().jc(r0, true);
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.search.b
    public void invite(@NotNull PkUserData r11) {
        Intrinsics.checkNotNullParameter(r11, "user");
        invitePk(r11, this.mPkText, this.mPkDuring);
        PkReportTrack.a.t(getCreateParam().getRoomId(), com.yy.appbase.account.b.n(), r11.getUid(), r11.getCountryCode());
    }

    @Override // com.yy.hiyo.pk.video.business.search.b
    public void loadMore() {
        com.yy.hiyo.pk.video.data.model.i.a.a(getDataManager().q(), this.mSearchKeyWord, this.page * 10, true, false, 8, null);
    }

    @Override // com.yy.hiyo.pk.video.business.search.b
    @NotNull
    public VideoPkMvpContext mvpContext() {
        return getMvpContext();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.BasePkInvitePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.BasePkInvitePresenter
    public void onInvitedSuccess() {
        super.onInvitedSuccess();
        hidePKSearchPanel();
    }

    @Override // com.yy.hiyo.pk.video.business.search.b
    public void search(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "keyword");
        this.page = 0;
        this.mSearchKeyWord = r9;
        com.yy.hiyo.pk.video.data.model.i.a.a(getDataManager().q(), r9, 0, false, false, 8, null);
        PkReportTrack.a.s(getCreateParam().getRoomId(), com.yy.appbase.account.b.n());
    }

    public final void showPkSearchPanel(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "pkText");
        PkSearchPanel r0 = this.searchPanel;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L10;
        return;
    L10:
        if (this.searchPanel != null) goto L12;
        Context r2 = getCreateParam().getBehavior().a().getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "createParam.behavior.getPanelLayer().context");
        PkSearchPanel r3 = new PkSearchPanel(r2, this, Boolean.FALSE);
        this.searchPanel = r3;
        Intrinsics.e(r3);
        r3.setListener(new b(this));
    L12:
        this.mPkText = r5;
        this.mPkDuring = r6;
        getDataManager().q().v().q(null);
        getDataManager().q().I(getConfigObserver());
        getCreateParam().getBehavior().a().xc(this.searchPanel, true);
        return;
    L5:
        if (r0.isShowing() != true) goto L7;
        r1 = true;
        goto L7
    }

    public void showUserCard(long r2) {
        getCreateParam().getBehavior().f(r2);
    }
}
