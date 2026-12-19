package com.yy.hiyo.pk.video.business.presenter;

import androidx.annotation.Keep;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.d;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.data.PkDataManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class PkBasePresenter extends BasePresenter<VideoPkMvpContext> {

    @NotNull
    private final IHandlerCallback callback;

    @NotNull
    private final VideoPkCreateParam createParam;

    @NotNull
    private final PkDataManager dataManager;

    public PkBasePresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.dataManager = r2;
        this.createParam = r3;
        this.callback = r4;
    }

    @NotNull
    protected final IHandlerCallback getCallback() {
        return this.callback;
    }

    @NotNull
    protected final VideoPkCreateParam getCreateParam() {
        return this.createParam;
    }

    @NotNull
    protected final PkDataManager getDataManager() {
        return this.dataManager;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return d.a(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return d.b(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ h getPresenterContext() {
        return d.c(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return d.d(this, r1);
    }

    protected final boolean isAudienceUser() {
        return getMvpContext().g();
    }

    public void onPhaseChanged(@NotNull String r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "pkId");
    }

    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
    }

    public void onPkPunish(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
    }

    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
    }

    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
    }

    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
    }

    public void onResume(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "pkId");
    }
}
