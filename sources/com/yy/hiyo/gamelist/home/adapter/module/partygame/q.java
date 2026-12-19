package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class q {

    @NotNull
    private static final a c = null;

    @Nullable
    private com.yy.hiyo.video.base.player.b a;

    @Nullable
    private ViewGroup b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public q() {
    }

    public final void a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("destroyVideoPlayer, curr state=");
        com.yy.hiyo.video.base.player.b r1 = this.a;
        if (r1 == null) goto L5;
        PlayState r2 = r1.getState();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.b("TopVideoPlayerHandler", r0.toString(), new Object[0]);
        ViewGroup r3 = this.b;
        if (r3 == null) goto L9;
        r3.removeAllViews();
    L9:
        com.yy.hiyo.video.base.player.b r4 = this.a;
        if (r4 == null) goto L12;
        PlayState r5 = r4.getState();
    L14:
        if (r5 != PlayState.PLAYING) goto L18;
        com.yy.hiyo.video.base.player.b r6 = this.a;
        if (r6 == null) goto L18;
        r6.a();
    L18:
        com.yy.hiyo.video.base.player.b r7 = this.a;
        if (r7 == null) goto L21;
        r7.destroy();
    L21:
        this.b = null;
        this.a = null;
        return;
    L12:
        r5 = null;
        goto L14
    L5:
        r2 = null;
        goto L6
    }

    public final void b() {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L12;
        com.yy.hiyo.video.base.player.b r2 = this.a;
        if (r2 == null) goto L13;
        r2.b();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void c() {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PAUSE) goto L12;
        com.yy.hiyo.video.base.player.b r2 = this.a;
        if (r2 == null) goto L13;
        r2.c();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void d(@NotNull ViewGroup r5, @NotNull String r6, @NotNull com.yy.hiyo.video.base.player.g r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "containerLayout");
        Intrinsics.checkNotNullParameter(r6, "videoUrl");
        Intrinsics.checkNotNullParameter(r7, "listener");
        StringBuilder r0 = new StringBuilder();
        r0.append("startPlay is container isVisible=");
        if (r5.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        r0.append(' ');
        com.yy.base.logger.m.l("TopVideoPlayerHandler", r0.toString(), new Object[0]);
        if (this.b != null) goto L9;
        this.b = r5;
    L9:
        com.yy.hiyo.video.base.player.b r2 = this.a;
        if (r2 != null) goto L14;
        VideoPlayerParam r3 = new VideoPlayerParam(r6, VideoPlayerParam.c.a.b());
        this.a = ((com.yy.hiyo.video.base.a) ServiceManagerProxy.getService(com.yy.hiyo.video.base.a.class)).Nr(r3);
        com.yy.hiyo.video.base.player.f r9 = new com.yy.hiyo.video.base.player.f();
        r9.l(true);
        r9.m(r8);
        com.yy.hiyo.video.base.player.b r10 = this.a;
        if (r10 == null) goto L23;
        r10.e(r5, r9, r7);
        return;
    L23:
        return;
    L14:
        if (r2 == null) goto L16;
        PlayState r11 = r2.getState();
    L18:
        if (r11 != PlayState.PAUSE) goto L25;
        com.yy.hiyo.video.base.player.b r12 = this.a;
        if (r12 == null) goto L26;
        r12.c();
        return;
    L26:
        return;
    L25:
        return;
    L16:
        r11 = null;
        goto L18
    L5:
        r1 = false;
        goto L6
    }
}
