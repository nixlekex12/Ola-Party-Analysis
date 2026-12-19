package com.yy.hiyo.pk.video.business.ranking;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Keep;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.e;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.business.progress.IntegalView;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.q;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import me.drakeet.multitype.f;
import net.ihago.show.api.pk.PkInfo;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class PkRankingPresenter extends PkBasePresenter {
    private boolean isPkEnd;

    @Nullable
    private View mBgView;

    @NotNull
    private a mItemDecoration;

    @Nullable
    private View mLeftRankingBg;

    @NotNull
    private final j mOnResultAnimFinishListener$delegate;

    @NotNull
    private final j mOtherAdapter$delegate;

    @NotNull
    private final j mOtherRankingData$delegate;

    @Nullable
    private RecyclerView mOtherRecyclerView;

    @NotNull
    private final j mOwnerAdapter$delegate;

    @NotNull
    private final j mOwnerRankingData$delegate;

    @Nullable
    private RecyclerView mOwnerRecyclerView;

    @Nullable
    private View mPkCharmOtherBg;

    @Nullable
    private IntegalView mPkCharmOtherIntegalView;

    @Nullable
    private View mPkCharmOwnerBg;

    @Nullable
    private IntegalView mPkCharmOwnerIntegalView;

    @NotNull
    private final j mRankingDataObserver$delegate;

    @Nullable
    private View mRightRankingBg;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.set(w0.d(4.0f), 0, w0.d(4.0f), 0);
        }
    }

    public PkRankingPresenter(@NotNull final PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.mOwnerAdapter$delegate = k.b(PkRankingPresenter$mOwnerAdapter$2.INSTANCE);
        this.mOtherAdapter$delegate = k.b(PkRankingPresenter$mOtherAdapter$2.INSTANCE);
        this.mOwnerRankingData$delegate = k.b(PkRankingPresenter$mOwnerRankingData$2.INSTANCE);
        this.mOtherRankingData$delegate = k.b(PkRankingPresenter$mOtherRankingData$2.INSTANCE);
        this.mRankingDataObserver$delegate = k.b(new PkRankingPresenter$mRankingDataObserver$2(this));
        this.mOnResultAnimFinishListener$delegate = k.b(new PkRankingPresenter$mOnResultAnimFinishListener$2(this, r2));
        this.mItemDecoration = new a();
    }

    public static /* synthetic */ void Xe(PkRankingPresenter r0, View r1) {
        createView$lambda$7(r0, r1);
    }

    public static /* synthetic */ void Ye(PkRankingPresenter r0, View r1) {
        createView$lambda$5(r0, r1);
    }

    public static final /* synthetic */ boolean access$isPkEnd$p(PkRankingPresenter r0) {
        return r0.isPkEnd;
    }

    public static final /* synthetic */ void access$onUpdateRankingData(PkRankingPresenter r0, List r1, List r2) {
        r0.onUpdateRankingData(r1, r2);
    }

    public static final /* synthetic */ void access$setCharmViewVisible(PkRankingPresenter r0, boolean r1, String r2) {
        r0.setCharmViewVisible(r1, r2);
    }

    public static final /* synthetic */ void access$showView(PkRankingPresenter r0) {
        r0.showView();
    }

    private final void addVideoPkRankingDataObserver(String r2) {
        getDataManager().p(r2).b().o(getMRankingDataObserver());
    }

    private final void clearAllData() {
        onUpdateRankingData(null, null);
    }

    private final void createView(String r7) {
        if (this.mOtherRecyclerView == null) goto L5;
        return;
    L5:
        com.yy.hiyo.pk.video.business.d r0 = getCallback().getPage();
        Intrinsics.e(r0);
        this.mOwnerRecyclerView = (RecyclerView) r0.findViewById(R.id.leftRankingRV);
        this.mOtherRecyclerView = (RecyclerView) r0.findViewById(R.id.rightRankingRV);
        this.mLeftRankingBg = r0.findViewById(R.id.leftRankingBg);
        this.mRightRankingBg = r0.findViewById(R.id.rightRankingBg);
        this.mBgView = r0.findViewById(R.id.rankingBg);
        this.mPkCharmOwnerBg = r0.findViewById(R.id.pk_charm_owner_bg);
        IntegalView r1 = (IntegalView) r0.findViewById(R.id.pk_charm_owner_integal_v);
        this.mPkCharmOwnerIntegalView = r1;
        if (r1 == null) goto L8;
        r1.setSupportNumAnim(false);
        r1.D(false);
        r1.C(R.drawable.video_pk_icon_charm_blue);
        r1.E(R.color.color_0076ff);
        r1.F(12.0f);
    L8:
        this.mPkCharmOtherBg = r0.findViewById(R.id.pk_charm_other_bg);
        IntegalView r2 = (IntegalView) r0.findViewById(R.id.pk_charm_other_integal_v);
        this.mPkCharmOtherIntegalView = r2;
        if (r2 == null) goto L11;
        r2.setSupportNumAnim(false);
        r2.C(R.drawable.video_pk_icon_charm_red);
        r2.E(R.color.color_bb2216);
        r2.F(12.0f);
    L11:
        f r3 = getMOwnerAdapter();
        com.yy.hiyo.pk.video.business.ranking.a.C2225a r4 = com.yy.hiyo.pk.video.business.ranking.a.d;
        r3.w(PkUserData.class, r4.a(true));
        getMOwnerAdapter().y(getMOwnerRankingData());
        RecyclerView r5 = this.mOwnerRecyclerView;
        if (r5 == null) goto L14;
        r5.setLayoutManager(new LinearLayoutManager(r5.getContext(), 0, true));
        r5.addItemDecoration(this.mItemDecoration);
        r5.setAdapter(getMOwnerAdapter());
    L14:
        getMOtherAdapter().w(PkUserData.class, r4.a(false));
        getMOtherAdapter().y(getMOtherRankingData());
        RecyclerView r8 = this.mOtherRecyclerView;
        if (r8 == null) goto L17;
        r8.setLayoutManager(new LinearLayoutManager(r8.getContext(), 0, false));
        r8.addItemDecoration(this.mItemDecoration);
        r8.setAdapter(getMOtherAdapter());
    L17:
        View r9 = this.mLeftRankingBg;
        if (r9 == null) goto L20;
        r9.setOnClickListener(new b(this));
    L20:
        View r10 = this.mRightRankingBg;
        if (r10 == null) goto L24;
        r10.setOnClickListener(new c(this));
        return;
    }

    private static final void createView$lambda$5(PkRankingPresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r5 = r3.getDataManager().l();
        if (TextUtils.isEmpty(r5) == true) goto L8;
        PkDataManager r6 = r3.getDataManager();
        Intrinsics.e(r5);
        PkPhaseInfo r7 = r6.p(r5).b().r().f();
        if (r7 == null) goto L9;
        e r0 = e.a;
        Long r8 = r7.pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.pk_info.uid");
        r0.g(r5, r8.longValue());
        PkReportTrack.a.l("1");
        return;
    L9:
        return;
    }

    private static final void createView$lambda$7(PkRankingPresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r5 = r3.getDataManager().l();
        if (TextUtils.isEmpty(r5) == true) goto L8;
        PkDataManager r6 = r3.getDataManager();
        Intrinsics.e(r5);
        PkPhaseInfo r7 = r6.p(r5).b().r().f();
        if (r7 == null) goto L9;
        e r0 = e.a;
        Long r8 = r7.other_pk_info.uid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.other_pk_info.uid");
        r0.g(r5, r8.longValue());
        PkReportTrack.a.l("0");
        return;
    L9:
        return;
    }

    private final PkRankingPresenter$mOnResultAnimFinishListener$2.a getMOnResultAnimFinishListener() {
        return (PkRankingPresenter$mOnResultAnimFinishListener$2.a) this.mOnResultAnimFinishListener$delegate.getValue();
    }

    private final f getMOtherAdapter() {
        return (f) this.mOtherAdapter$delegate.getValue();
    }

    private final List<PkUserData> getMOtherRankingData() {
        return (List) this.mOtherRankingData$delegate.getValue();
    }

    private final f getMOwnerAdapter() {
        return (f) this.mOwnerAdapter$delegate.getValue();
    }

    private final List<PkUserData> getMOwnerRankingData() {
        return (List) this.mOwnerRankingData$delegate.getValue();
    }

    private final u<q> getMRankingDataObserver() {
        return (u) this.mRankingDataObserver$delegate.getValue();
    }

    private final void hideView() {
        View r0 = this.mBgView;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        RecyclerView r1 = this.mOwnerRecyclerView;
        if (r1 == null) goto L8;
        r1.setVisibility(8);
    L8:
        RecyclerView r2 = this.mOtherRecyclerView;
        if (r2 == null) goto L11;
        r2.setVisibility(8);
    L11:
        setCharmViewVisible$default(this, false, null, 2, null);
    }

    private final void onUpdateRankingData(List<PkUserData> r14, List<PkUserData> r15) {
        if (this.mOwnerRecyclerView != null) goto L5;
        return;
    L5:
        getMOwnerRankingData().clear();
        if (r14 == null) goto L9;
        getMOwnerRankingData().addAll(r14);
    L9:
        if (getMOwnerRankingData().size() >= 3) goto L13;
        int r16 = 3 - getMOwnerRankingData().size();
    L11:
        if (r16 <= 0) goto L13;
        getMOwnerRankingData().add(new PkUserData(0, "", "", -1, null, null, 48, null));
        r16 = r16 - 1;
    L13:
        m.l(com.yy.appbase.extensions.b.a(this), "onUpdateRankingData owner: " + getMOwnerRankingData(), new Object[0]);
        getMOwnerAdapter().notifyDataSetChanged();
        getMOtherRankingData().clear();
        if (r15 == null) goto L17;
        getMOtherRankingData().addAll(r15);
    L17:
        if (getMOtherRankingData().size() >= 3) goto L21;
        int r0 = 3 - getMOtherRankingData().size();
    L19:
        if (r0 <= 0) goto L21;
        getMOtherRankingData().add(new PkUserData(0, "", "", -1, null, null, 48, null));
        r0 = r0 - 1;
    L21:
        m.l(com.yy.appbase.extensions.b.a(this), "onUpdateRankingData other: " + getMOtherRankingData(), new Object[0]);
        getMOtherAdapter().notifyDataSetChanged();
    }

    private final void removeVideoPkRankingDataObserver(String r2) {
        getDataManager().p(r2).b().i(getMRankingDataObserver());
    }

    private final void setCharmViewVisible(boolean r4, String r5) {
        if (r4 == false) goto L30;
        PkPhaseInfo r6 = null;
        if (r5 == null) goto L6;
        r6 = getDataManager().p(r5).b().r().f();
    L6:
        View r7 = this.mPkCharmOwnerBg;
        if (r7 == null) goto L9;
        r7.setVisibility(0);
    L9:
        IntegalView r8 = this.mPkCharmOwnerIntegalView;
        if (r8 == null) goto L18;
        r8.setVisibility(0);
        PkPhaseInfo r2 = r6;
        if (r2 == null) goto L18;
        PkInfo r3 = r2.pk_info;
        if (r3 == null) goto L18;
        Integer r9 = r3.charm;
        if (r9 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r9, "charm");
        r8.B(r9.intValue());
    L18:
        View r10 = this.mPkCharmOtherBg;
        if (r10 == null) goto L21;
        r10.setVisibility(0);
    L21:
        IntegalView r11 = this.mPkCharmOtherIntegalView;
        if (r11 == null) goto L43;
        r11.setVisibility(0);
        PkPhaseInfo r12 = r6;
        if (r12 == null) goto L44;
        PkInfo r13 = r12.other_pk_info;
        if (r13 == null) goto L45;
        Integer r14 = r13.charm;
        if (r14 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue(r14, "charm");
        r11.B(r14.intValue());
        return;
    L46:
        return;
    L45:
        return;
    L44:
        return;
    L43:
        return;
    L30:
        View r15 = this.mPkCharmOwnerBg;
        if (r15 == null) goto L33;
        r15.setVisibility(8);
    L33:
        IntegalView r16 = this.mPkCharmOwnerIntegalView;
        if (r16 == null) goto L36;
        r16.setVisibility(8);
    L36:
        View r17 = this.mPkCharmOtherBg;
        if (r17 == null) goto L39;
        r17.setVisibility(8);
    L39:
        IntegalView r18 = this.mPkCharmOtherIntegalView;
        if (r18 == null) goto L48;
        r18.setVisibility(8);
        return;
    }

    static /* synthetic */ void setCharmViewVisible$default(PkRankingPresenter r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.setCharmViewVisible(r1, r2);
    }

    private final void showView() {
        View r0 = this.mBgView;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        RecyclerView r1 = this.mOwnerRecyclerView;
        if (r1 == null) goto L8;
        r1.setVisibility(0);
    L8:
        RecyclerView r2 = this.mOtherRecyclerView;
        if (r2 == null) goto L12;
        r2.setVisibility(0);
        return;
    }

    private final void updateUpdateRankingData(String r2, boolean r3) {
        q r4 = getDataManager().p(r2).b().v().f();
        if (r4 == null) goto L5;
        onUpdateRankingData(r4.b(), r4.a());
        return;
    L5:
        if (r3 == false) goto L9;
        clearAllData();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return com.yy.hiyo.mvp.base.d.a(this);
    }

    @NotNull
    public final com.yy.hiyo.pk.video.business.result.a getOnResultAnimFinishListener() {
        return getMOnResultAnimFinishListener();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return com.yy.hiyo.mvp.base.d.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ h getPresenterContext() {
        return com.yy.hiyo.mvp.base.d.c(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return com.yy.hiyo.mvp.base.d.d(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.mOwnerRecyclerView != null) goto L5;
        return;
    L5:
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L10;
        com.yy.hiyo.pk.video.data.model.h r1 = r0.b();
        if (r1 == null) goto L10;
        r1.i(getMRankingDataObserver());
    L10:
        getMOwnerRankingData().clear();
        getMOwnerAdapter().notifyDataSetChanged();
        getMOtherRankingData().clear();
        getMOtherAdapter().notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        this.isPkEnd = true;
        clearAllData();
        hideView();
        removeVideoPkRankingDataObserver(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkPunish(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        this.isPkEnd = false;
        showView();
        setCharmViewVisible(true, r3);
        updateUpdateRankingData(r3, false);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        this.isPkEnd = false;
        hideView();
        removeVideoPkRankingDataObserver(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        super.onPking(r4);
        this.isPkEnd = false;
        createView(r4);
        addVideoPkRankingDataObserver(r4);
        showView();
        setCharmViewVisible$default(this, false, null, 2, null);
        updateUpdateRankingData(r4, true);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        createView(r2);
        addVideoPkRankingDataObserver(r2);
    }
}
