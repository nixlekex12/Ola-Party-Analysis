package com.yy.hiyo.channel.component.theme.handler;

import android.content.Context;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.hiyo.video.base.player.f;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class c extends YYConstraintLayout {
    private final boolean d;

    @Nullable
    private com.yy.hiyo.video.base.player.b f;

    public c(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.d = r3;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        com.yy.hiyo.video.base.player.b r0 = this.f;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L10;
        s3();
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        com.yy.hiyo.video.base.player.b r0 = this.f;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PAUSE) goto L10;
        t3();
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void r3() {
        m.l("ChannelVideoBgPresenter", "destroyPlayer", new Object[0]);
        com.yy.hiyo.video.base.player.b r0 = this.f;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L11;
        com.yy.hiyo.video.base.player.b r2 = this.f;
        if (r2 == null) goto L11;
        r2.a();
    L11:
        com.yy.hiyo.video.base.player.b r3 = this.f;
        if (r3 == null) goto L14;
        r3.destroy();
    L14:
        this.f = null;
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void s3() {
        com.yy.hiyo.video.base.player.b r0 = this.f;
        if (r0 == null) goto L6;
        m.l("ChannelVideoBgPresenter", "pausePlay", new Object[0]);
        r0.b();
        return;
    }

    public final void t3() {
        com.yy.hiyo.video.base.player.b r0 = this.f;
        if (r0 == null) goto L6;
        m.l("ChannelVideoBgPresenter", "restartPlay", new Object[0]);
        r0.c();
        return;
    }

    public final void u3(@NotNull a r6, @Nullable com.yy.hiyo.video.base.player.a r7) {
        Intrinsics.checkNotNullParameter(r6, "info");
        StringBuilder r0 = new StringBuilder();
        r0.append("start play: ");
        r0.append(r6);
        r0.append(", ");
        if (this.f == null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.l("ChannelVideoBgPresenter", r0.toString(), new Object[0]);
        com.yy.hiyo.video.base.player.b r2 = this.f;
        if (r2 == null) goto L9;
        Intrinsics.e(r2);
        r2.d(r6.a(), VideoPlayerParam.c.a.a());
        return;
    L9:
        if (this.d == false) goto L11;
        AlphaVideoPlayer r3 = new AlphaVideoPlayer(ResPersistUtils.h(ResPersistUtils.Dir.CHAT_THEME_VIDEO));
        this.f = r3;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer");
        r3.Q(false);
        com.yy.hiyo.video.base.player.b r4 = this.f;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer");
        ((AlphaVideoPlayer) r4).G(this, r6.b(), true, r7);
        return;
    L11:
        VideoPlayerParam r5 = new VideoPlayerParam(r6.a(), VideoPlayerParam.c.a.a());
        com.yy.hiyo.video.base.player.b r8 = ((com.yy.hiyo.video.base.a) ServiceManagerProxy.getService(com.yy.hiyo.video.base.a.class)).Nr(r5);
        this.f = r8;
        Intrinsics.e(r8);
        r8.f(-1);
        f r9 = new f();
        r9.l(true);
        Unit r10 = Unit.a;
        r8.e(this, r9, r7);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void v3() {
        m.l("ChannelVideoBgPresenter", "stopPlay", new Object[0]);
        com.yy.hiyo.video.base.player.b r0 = this.f;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L12;
        com.yy.hiyo.video.base.player.b r2 = this.f;
        if (r2 == null) goto L13;
        r2.a();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }
}
