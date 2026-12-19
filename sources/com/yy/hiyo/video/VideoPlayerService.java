package com.yy.hiyo.video;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.video.base.a;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.hiyo.video.base.player.b;
import com.yy.hiyo.video.player.VideoPlayer;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoPlayerService implements a, com.yy.hiyo.video.player.a {

    @NotNull
    private final j a;

    public VideoPlayerService() {
        this.a = k.b(VideoPlayerService$players$2.INSTANCE);
    }

    private final CopyOnWriteArrayList<b> c() {
        return (CopyOnWriteArrayList) this.a.getValue();
    }

    @Override // com.yy.hiyo.video.base.a
    @NotNull
    public b Nr(@NotNull VideoPlayerParam r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        VideoPlayer r0 = new VideoPlayer(r4, this);
        c().add(r0);
        m.l("VideoPlayerService", "createPlayer %s", new Object[]{r0});
        return r0;
    }

    @Override // com.yy.hiyo.video.player.a
    public void b(@NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, "player");
        m.l("VideoPlayerService", "onDestroy  %s", new Object[]{r4});
        c().remove(r4);
    }
}
