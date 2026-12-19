package com.yy.hiyo.channel.cbase.module.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hago.media.MediaEntity;
import com.yy.hago.media.MediaEntitySend;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.mediaservice.x;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaExtraInfoSendPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final Object h;

    @NotNull
    private HashMap<Integer, MediaEntity> i;
    private long j;
    private final int k;
    private boolean l;

    @NotNull
    private final Runnable m;

    public MediaExtraInfoSendPresenter() {
        this.h = new Object();
        this.i = new HashMap();
        this.k = 300;
        this.m = new f(this);
    }

    public static /* synthetic */ void jf(MediaExtraInfoSendPresenter r0) {
        kf(r0);
    }

    private static final void kf(MediaExtraInfoSendPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.lf();
    }

    private final void lf() {
        Object r0 = this.h;
        monitor-enter(r0);
        this.j = System.currentTimeMillis();     // Catch: Throwable -> L17
        if (this.l == true) goto L7;
    L15:
        monitor-exit(r0);
        return;
    L7:
        if (this.i.isEmpty() == true) goto L15;
        MediaEntitySend.Builder r1 = new MediaEntitySend.Builder();     // Catch: Throwable -> L17
        Collection<MediaEntity> r2 = this.i.values();     // Catch: Throwable -> L17
        Intrinsics.checkNotNullExpressionValue(r2, "mediaEntitys.values");     // Catch: Throwable -> L17
        byte[] r3 = MediaEntitySend.ADAPTER.encode(r1.sendInfo(r.U0(r2)).build());     // Catch: Throwable -> L17
        ByteBuffer r4 = ByteBuffer.wrap(r3);     // Catch: Throwable -> L17
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(x.class);     // Catch: Throwable -> L17
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IMediaComponent::class.java)");     // Catch: Throwable -> L17
        com.yy.mediaservice.room.a r6 = x.a.a((x) r5, e(), false, 2, null);     // Catch: Throwable -> L17
        if (r6 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r4, "wrap");     // Catch: Throwable -> L17
        r6.sendMediaExtraInfo(r4, r3.length);     // Catch: Throwable -> L17
    L12:
        u.r(this.m, this.k);     // Catch: Throwable -> L17
        Unit r7 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(r0);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public final void mf(@NotNull MediaEntity r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Object r0 = this.h;
        monitor-enter(r0);
        HashMap<Integer, MediaEntity> r1 = this.i;     // Catch: Throwable -> L19
        Integer r2 = r6.bizCode;     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r2, "data.bizCode");     // Catch: Throwable -> L19
        r1.put(r2, r6);     // Catch: Throwable -> L19
        if (this.l == false) goto L9;
        monitor-exit(r0);
        return;
    L9:
        this.l = true;     // Catch: Throwable -> L19
        long r3 = System.currentTimeMillis() - this.j;     // Catch: Throwable -> L19
        if (r3 <= this.k) goto L12;
    L15:
        lf();     // Catch: Throwable -> L19
    L16:
        Unit r7 = Unit.a;     // Catch: Throwable -> L19
        monitor-exit(r0);
        return;
    L12:
        if (r3 < 0) goto L15;
        u.r(this.m, r3);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public final void nf(int r3) {
        Object r0 = this.h;
        monitor-enter(r0);
        this.i.remove(Integer.valueOf(r3));     // Catch: Throwable -> L10
        if (this.i.isEmpty() == false) goto L7;
        this.l = false;     // Catch: Throwable -> L10
    L7:
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.l = false;
        u.Z(this.m);
    }
}
