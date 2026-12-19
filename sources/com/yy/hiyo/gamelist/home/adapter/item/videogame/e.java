package com.yy.hiyo.gamelist.home.adapter.item.videogame;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.hiyo.video.base.player.f;
import com.yy.hiyo.video.base.player.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private static final a d = null;

    @Nullable
    private com.yy.hiyo.video.base.player.b a;

    @Nullable
    private ViewGroup b;

    @Nullable
    private VideoGameItemData c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public e() {
    }

    public final void a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("destroyVideoPlayer, curr state=");
        com.yy.hiyo.video.base.player.b r1 = this.a;
        if (r1 == null) goto L5;
        PlayState r2 = r1.getState();
    L6:
        r0.append(r2);
        r0.append(", title=");
        VideoGameItemData r3 = this.c;
        if (r3 == null) goto L9;
        String r4 = r3.title;
    L10:
        r0.append(r4);
        m.b("VideoGameVideoPlayerHandler", r0.toString(), new Object[0]);
        ViewGroup r5 = this.b;
        if (r5 == null) goto L13;
        r5.removeAllViews();
    L13:
        com.yy.hiyo.video.base.player.b r6 = this.a;
        if (r6 == null) goto L16;
        r6.destroy();
    L16:
        this.b = null;
        this.a = null;
        this.c = null;
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public final boolean b() {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L9;
        return true;
    L9:
        return false;
    L5:
        r1 = null;
        goto L7
    }

    public final void c(long r2) {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.seekTo(r2);
        return;
    }

    public final void d(@NotNull ViewGroup r5, @NotNull VideoGameItemData r6, int r7, @NotNull g r8) {
        Intrinsics.checkNotNullParameter(r5, "containerLayout");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r8, "listener");
        StringBuilder r0 = new StringBuilder();
        r0.append("startPlay, title=");
        r0.append(r6.title);
        r0.append(", is container null=");
        if (this.b != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.b("VideoGameVideoPlayerHandler", r0.toString(), new Object[0]);
        if (Intrinsics.c(this.c, r6) == false) goto L12;
        if (b() == false) goto L12;
        return;
    L12:
        if (this.b == null) goto L15;
        a();
    L15:
        if (this.a != null) goto L21;
        VideoEntConf r2 = r6.getVideoEntConf();
        Intrinsics.e(r2);
        String r3 = r2.videoUrl;
        Intrinsics.checkNotNullExpressionValue(r3, "data.videoEntConf!!.videoUrl");
        VideoPlayerParam r4 = new VideoPlayerParam(r3, VideoPlayerParam.c.a.b());
        com.yy.hiyo.video.base.a r9 = (com.yy.hiyo.video.base.a) ServiceManagerProxy.getService(com.yy.hiyo.video.base.a.class);
        if (r9 == null) goto L19;
        com.yy.hiyo.video.base.player.b r10 = r9.Nr(r4);
    L20:
        this.a = r10;
        goto L21
    L19:
        r10 = null;
    L21:
        this.b = r5;
        this.c = r6;
        f r11 = new f();
        r11.l(true);
        r11.m(r7);
        com.yy.hiyo.video.base.player.b r12 = this.a;
        if (r12 == null) goto L25;
        r12.e(r5, r11, r8);
        return;
    L25:
        return;
    L5:
        r1 = false;
        goto L6
    }
}
