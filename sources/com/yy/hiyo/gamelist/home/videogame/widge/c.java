package com.yy.hiyo.gamelist.home.videogame.widge;

import com.yy.hiyo.gamelist.home.adapter.item.videogame.VideoGameItemData;
import com.yy.hiyo.video.base.player.g;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends g {
    final /* synthetic */ VideoPlayerWithProgressLayout a;

    c(VideoPlayerWithProgressLayout r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
    public void b(@NotNull com.yy.hiyo.video.base.player.b r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "player");
        VideoGameItemData r8 = this.a.getMData();
        if (r8 == null) goto L15;
        VideoEntConf r9 = r8.getVideoEntConf();
        if (r9 == null) goto L16;
        Long r10 = r9.duration;
        if (r10 == null) goto L17;
        VideoPlayerWithProgressLayout r0 = this.a;
        long r1 = r10.longValue();
        if (r1 <= 0) goto L18;
        long r2 = r1 * ((long) 1000);
        if (r7 <= r2) goto L13;
        VideoPlayerWithProgressLayout.v3(r0).f.setProgress(100);
        return;
    L13:
        VideoPlayerWithProgressLayout.v3(r0).f.setProgress((int) ((r7 * ((long) 100)) / r2));
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
    public void e(@NotNull com.yy.hiyo.video.base.player.b r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "player");
    }

    @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
    public void f(@NotNull com.yy.hiyo.video.base.player.b r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "player");
        VideoPlayerWithProgressLayout.y3(this.a);
    }

    @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
    public void j(@NotNull com.yy.hiyo.video.base.player.b r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "player");
        if (r2 != 1) goto L5;
    L15:
        VideoPlayerWithProgressLayout.y3(this.a);
        return;
    L5:
        if (r2 == 8) goto L15;
        if (r2 != 3) goto L9;
        VideoPlayerWithProgressLayout.w3(this.a);
        return;
    L9:
        if (r2 != 4) goto L11;
        VideoPlayerWithProgressLayout.z3(this.a);
        return;
    L11:
        if (r2 == 5) goto L15;
    }
}
