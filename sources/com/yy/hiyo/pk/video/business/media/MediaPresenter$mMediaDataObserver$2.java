package com.yy.hiyo.pk.video.business.media;

import androidx.lifecycle.u;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.pk.video.business.pkgift.GiftPKPresenter;
import com.yy.hiyo.pk.video.data.entity.f;
import com.yy.hiyo.pk.video.data.entity.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class MediaPresenter$mMediaDataObserver$2 extends Lambda implements Function0<u<f>> {
    final /* synthetic */ VideoPkCreateParam $createParam;
    final /* synthetic */ MediaPresenter this$0;

    MediaPresenter$mMediaDataObserver$2(MediaPresenter r1, VideoPkCreateParam r2) {
        this.this$0 = r1;
        this.$createParam = r2;
        super(0);
    }

    public static /* synthetic */ void a(MediaPresenter r0, VideoPkCreateParam r1, f r2) {
        invoke$lambda$3(r0, r1, r2);
    }

    private static final void invoke$lambda$3(MediaPresenter r4, VideoPkCreateParam r5, f r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$createParam");
        if (r6 == null) goto L11;
        m.l("FTPK_MediaPresenter", "onUpdateMediaData: " + r6, new Object[0]);
        if (r4.isDestroyed() == false) goto L7;
        return;
    L7:
        if (r6.d() == false) goto L9;
        ((GiftPKPresenter) r4.getPresenter(GiftPKPresenter.class)).getView().setAudioMuteUi(r6.a().c());
        g r0 = r6.a();
        r5.getMedia().h(r0.a(), r0.b(), r0.c());
        MediaPresenter.access$showOtherTips(r4, r6.a().c(), r6.c());
        return;
    L9:
        MediaPresenter.access$showOwnerTips(r4, r6.b().c(), r6.c());
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<f> invoke() {
        final MediaPresenter r0 = this.this$0;
        final VideoPkCreateParam r1 = this.$createParam;
        return new a(r0, r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u<f> invoke() {
        return invoke();
    }
}
