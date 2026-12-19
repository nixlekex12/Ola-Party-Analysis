package com.yy.hiyo.pk.video.business.media;

import androidx.annotation.Keep;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.callback.b;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.d;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.IHandlerCallback;
import com.yy.hiyo.pk.video.business.e;
import com.yy.hiyo.pk.video.business.pkgift.GiftPKPresenter;
import com.yy.hiyo.pk.video.business.presenter.PkBasePresenter;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.f;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.MediaStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class MediaPresenter extends PkBasePresenter {

    @NotNull
    private final j mMediaDataObserver$delegate;

    public static final class a implements b<Boolean> {
        a() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            e.a.f(r1);
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    public MediaPresenter(@NotNull PkDataManager r2, @NotNull VideoPkCreateParam r3, @NotNull IHandlerCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "dataManager");
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.mMediaDataObserver$delegate = k.b(new MediaPresenter$mMediaDataObserver$2(this, r3));
    }

    public static final /* synthetic */ void access$showOtherTips(MediaPresenter r0, boolean r1, boolean r2) {
        r0.showOtherTips(r1, r2);
    }

    public static final /* synthetic */ void access$showOwnerTips(MediaPresenter r0, boolean r1, boolean r2) {
        r0.showOwnerTips(r1, r2);
    }

    private final void bindMediaDataObserver(String r2) {
        getDataManager().p(r2).b().y(getMMediaDataObserver());
    }

    private final u<f> getMMediaDataObserver() {
        return (u) this.mMediaDataObserver$delegate.getValue();
    }

    private final void hideMuteAudioView() {
        if (isAnchor() == false) goto L6;
        ((GiftPKPresenter) getPresenter(GiftPKPresenter.class)).getView().setAudioMuteVisible(false);
        return;
    }

    private final boolean isAnchor() {
        if (getCreateParam().getBehavior().K() != com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    private final void showMuteAudioView() {
        if (isAnchor() == false) goto L6;
        ((GiftPKPresenter) getPresenter(GiftPKPresenter.class)).getView().setAudioMuteVisible(true);
        return;
    }

    private final void showOtherTips(boolean r1, boolean r2) {
        if (r1 == false) goto L10;
        if (r2 == false) goto L6;
        return;
    L6:
        if (isAnchor() == false) goto L8;
        int r3 = R.string.pk_open_other_room_audio;
    L15:
        showToast(r3);
        return;
    L8:
        r3 = R.string.pk_open_other_room_audio_audience;
        goto L15
    L10:
        if (isAnchor() == true) goto L14;
        if (r2 == true) goto L14;
        r3 = R.string.pk_mute_other_room_audio_audience;
    L14:
        r3 = R.string.pk_mute_other_room_audio;
        goto L15
    }

    private final void showOwnerTips(boolean r1, boolean r2) {
        if (r1 == false) goto L10;
        if (r2 == false) goto L6;
        return;
    L6:
        if (isAnchor() == false) goto L8;
        int r3 = R.string.pk_open_owner_room_audio;
    L15:
        showToast(r3);
        return;
    L8:
        r3 = R.string.pk_open_owner_room_audio_audience;
        goto L15
    L10:
        if (isAnchor() == true) goto L14;
        if (r2 == true) goto L14;
        r3 = R.string.pk_mute_owner_room_audio_audience;
    L14:
        r3 = R.string.pk_mute_owner_room_audio;
        goto L15
    }

    private final void showToast(int r3) {
        ToastUtils.m(g.b, r3, 0);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* bridge */ /* synthetic */ i mo770getLifeCycleOwner() {
        return d.a(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1) {
        return d.b(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    public /* bridge */ /* synthetic */ h getPresenterContext() {
        return d.c(this);
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter, com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1) {
        return d.d(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L8;
        com.yy.hiyo.pk.video.data.model.h r1 = r0.b();
        if (r1 == null) goto L9;
        r1.H(getMMediaDataObserver());
        return;
    L9:
        return;
    }

    public final void onMuteAudioClick(boolean r4) {
        if (r4 == false) goto L4;
        MediaStatus r5 = MediaStatus.MS_All;
    L5:
        com.yy.hiyo.pk.video.data.a r0 = getDataManager().o();
        if (r0 == null) goto L11;
        com.yy.hiyo.pk.video.data.model.h r1 = r0.b();
        if (r1 == null) goto L12;
        r1.j(getCreateParam().getRoomId(), r5, new a());
        return;
    L12:
        return;
    L11:
        return;
    L4:
        r5 = MediaStatus.MS_Video;
        goto L5
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkEnd(r2);
        hideMuteAudioView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkShowResult(r2);
        hideMuteAudioView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPking(r2);
        bindMediaDataObserver(r2);
        showMuteAudioView();
    }

    @Override // com.yy.hiyo.pk.video.business.presenter.PkBasePresenter
    public void onResume(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onResume(r2, r3);
        if (r3 != EPhase.EPHASE_PKING.getValue()) goto L5;
        bindMediaDataObserver(r2);
        showMuteAudioView();
        return;
    L5:
        hideMuteAudioView();
    }

    public final void startLinkMic(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        m.l("FTPK_MediaPresenter", "startLinkMic  %s", new Object[]{r4});
        getCreateParam().getMedia().g(r4);
    }

    public final void stopLinkMic(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        m.l("FTPK_MediaPresenter", "stopLinkMic  %s", new Object[]{r4});
        getCreateParam().getMedia().c(r4, r5);
    }
}
