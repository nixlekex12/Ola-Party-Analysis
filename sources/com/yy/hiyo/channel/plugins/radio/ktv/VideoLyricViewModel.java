package com.yy.hiyo.channel.plugins.radio.ktv;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.b;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoLyricViewModel extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements b {
    public VideoLyricViewModel() {
    }

    public static /* synthetic */ void jf(VideoLyricViewModel r0, boolean r1) {
        lf(r0, r1);
    }

    private final void kf() {
        z.i().l(y.b(com.yy.appbase.notify.a.N0, j0.k(new Pair[]{o.a("is_link_mic", Boolean.TRUE), o.a("cid", e())})));
    }

    private static final void lf(VideoLyricViewModel r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.pf(r2);
    }

    private final void mf(boolean r6) {
        m.l("VideoLyricViewModel", "onLinkMicChanged isLinkMic " + r6 + ", owner " + getChannel().getOwnerUid() + ", me " + com.yy.appbase.account.b.n(), new Object[0]);
        if (((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).Df() == com.yy.appbase.account.b.n()) goto L8;
        if (r6 == false) goto L6;
        kf();
        return;
    L6:
        nf();
        return;
    }

    private final void nf() {
        z.i().l(y.b(com.yy.appbase.notify.a.N0, j0.k(new Pair[]{o.a("is_link_mic", Boolean.FALSE), o.a("cid", e())})));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Da(boolean r1, int r2, final boolean r3) {
        u.X(n.f(this, new a(this, r3)), 100);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).l5(this, true);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Q5(boolean r1, int r2, boolean r3) {
        b.a.a(this, r1, r2, r3);
    }

    public final void pf(boolean r7) {
        boolean r3 = false;
        m.l("VideoLyricViewModel", "updateLyricState isVideo " + r7, new Object[0]);
        if (r7 == true) goto L5;
    L13:
        mf(r3);
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IVideoLinkMicPresenter.class) == false) goto L9;
        if (((IVideoLinkMicPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(IVideoLinkMicPresenter.class)).mf() == false) goto L9;
    L12:
        r3 = true;
    L9:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(UserLinkMicPresenter.class) == false) goto L13;
        if (((UserLinkMicPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(UserLinkMicPresenter.class)).mf() == false) goto L13;
        goto L12
    }
}
