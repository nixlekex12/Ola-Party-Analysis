package com.yy.mediaservice.rtccomponent;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.mediaservice.a0;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.base.manager.LiveRoomComponentManager;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements d {

    @Nullable
    private LiveRoomComponentManager a;

    @NotNull
    private final g b;

    public h(@Nullable LiveRoomComponentManager r3) {
        this.a = r3;
        g r4 = new g();
        this.b = r4;
        LiveRoomComponentManager r1 = this.a;
        if (r1 == null) goto L7;
        IBroadcastComponentApi r2 = (IBroadcastComponentApi) r1.b(IBroadcastComponentApi.class);
        if (r2 == null) goto L7;
        r2.registerAbsThunderEventListener(r4);
    L7:
        LiveRoomComponentManager r5 = this.a;
        if (r5 == null) goto L13;
        IBroadcastComponentApi r0 = (IBroadcastComponentApi) r5.b(IBroadcastComponentApi.class);
        if (r0 == null) goto L14;
        r0.setMediaExtraInfoCallback(r4);
        return;
    L14:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    public void a(long r12, @NotNull String r14, @Nullable String r15) {
        Intrinsics.checkNotNullParameter(r14, "roomId");
        LiveRoomComponentManager r1 = this.a;
        if (r1 == null) goto L6;
        r1.q(r12, "", r14, "", r15, "", "", null);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    public void b(@Nullable a0 r2) {
        this.b.g(r2);
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    public void c(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L6;
        r0.s(r2, r4);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    public void release() {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L6;
        r0.r(com.yy.voice.yyvoicemanager.yyvoicesdk.b.a.c());
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    @Nullable
    public Integer sendMediaExtraInfo(@NotNull ByteBuffer r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return Integer.valueOf(r1.sendMediaExtraInfo(r3, r4));
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    @Nullable
    public Integer sendUserAppMsgData(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "msgData");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.sendUserAppMsgData(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    @Nullable
    public Integer setMediaMode(int r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setMediaMode(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    @Nullable
    public Integer setParameters(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "options");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.setParameters(r3);
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    public void setRoomMode(int r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.setRoomMode(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    public void setSceneId(long r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L9;
        r1.setSceneId(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.d
    @Nullable
    public Integer updateToken(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "token");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r0.b(IBroadcastComponentApi.class);
        if (r1 == null) goto L7;
        return r1.updateToken(r3);
    L7:
        return null;
    }
}
