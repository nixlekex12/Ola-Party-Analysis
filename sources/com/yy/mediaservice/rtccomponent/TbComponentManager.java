package com.yy.mediaservice.rtccomponent;

import com.yy.mediaservice.AbsRtcComponentManager;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.base.manager.LiveRoomComponentManager;

/* JADX INFO: loaded from: classes10.dex */
public final class TbComponentManager extends AbsRtcComponentManager {

    @NotNull
    private final j e;

    public TbComponentManager() {
        this.e = k.b(TbComponentManager$mComponentManager$2.INSTANCE);
    }

    private final LiveRoomComponentManager m() {
        return (LiveRoomComponentManager) this.e.getValue();
    }

    @Override // com.yy.mediaservice.room.c
    @NotNull
    public b a() {
        return new a(m());
    }

    @Override // com.yy.mediaservice.room.c
    @NotNull
    public c e() {
        return new f(m());
    }

    @Override // com.yy.mediaservice.room.c
    @NotNull
    public e f() {
        return new TbVideoComponent(m());
    }

    @Override // com.yy.mediaservice.room.c
    @NotNull
    public d g() {
        return new h(m());
    }
}
