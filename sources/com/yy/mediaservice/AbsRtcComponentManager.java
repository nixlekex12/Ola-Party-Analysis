package com.yy.mediaservice;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbsRtcComponentManager implements z, com.yy.mediaservice.room.c {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    public AbsRtcComponentManager() {
        this.a = kotlin.k.b(new AbsRtcComponentManager$mRoomComponent$2(this));
        this.b = kotlin.k.b(new AbsRtcComponentManager$mAudioComponent$2(this));
        this.c = kotlin.k.b(new AbsRtcComponentManager$mVideoComponent$2(this));
        this.d = kotlin.k.b(new AbsRtcComponentManager$mCdnComponent$2(this));
    }

    private final com.yy.mediaservice.rtccomponent.c i() {
        return (com.yy.mediaservice.rtccomponent.c) this.b.getValue();
    }

    private final com.yy.mediaservice.rtccomponent.b j() {
        return (com.yy.mediaservice.rtccomponent.b) this.d.getValue();
    }

    private final com.yy.mediaservice.rtccomponent.d k() {
        return (com.yy.mediaservice.rtccomponent.d) this.a.getValue();
    }

    private final com.yy.mediaservice.rtccomponent.e l() {
        return (com.yy.mediaservice.rtccomponent.e) this.c.getValue();
    }

    @Override // com.yy.mediaservice.z
    @NotNull
    public com.yy.mediaservice.rtccomponent.b b() {
        return j();
    }

    @Override // com.yy.mediaservice.z
    @Nullable
    public com.yy.mediaservice.rtccomponent.e c() {
        return l();
    }

    @Override // com.yy.mediaservice.z
    @Nullable
    public com.yy.mediaservice.rtccomponent.c d() {
        return i();
    }

    @Override // com.yy.mediaservice.z
    @Nullable
    public com.yy.mediaservice.rtccomponent.d h() {
        return k();
    }
}
