package com.yy.mediaservice;

import com.thunder.livesdk.ThunderRtcVideoTransParam;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class t0 extends f {

    @NotNull
    private final String f;

    @NotNull
    private final com.yy.mediaservice.rtc.callback.f g;

    @NotNull
    private final CopyOnWriteArraySet<com.yy.hiyo.voice.base.mediav1.bean.b> h;

    @SourceDebugExtension
    public static final class a extends com.yy.mediaservice.rtc.callback.f {
        final /* synthetic */ t0 a;

        a(t0 r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void J(@Nullable String r6, @Nullable String r7, @Nullable ArrayList<ThunderRtcVideoTransParam> r8) {
            if (r8 != null) goto L4;
            return;
        L4:
            if ((!r8.isEmpty()) == true) goto L7;
            r8 = null;
        L7:
            if (r8 == null) goto L18;
            t0 r9 = this.a;
            if (r7 == null) goto L19;
            ArrayList r0 = new ArrayList();
            Iterator<T> r10 = r8.iterator();
        L12:
            if (r10.hasNext() == false) goto L14;
            ThunderRtcVideoTransParam r1 = (ThunderRtcVideoTransParam) r10.next();
            r0.add(com.yy.voice.mediav1impl.room.a.a.b(r7, r1.rtcVideoTransId, r1.width, r1.height));
            goto L12
        L14:
            t0.n(r9, r7, r0);
            return;
        L19:
            return;
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void R0(@Nullable String r1, @NotNull com.yy.hiyo.voice.base.bean.e r2) {
            Intrinsics.checkNotNullParameter(r2, "stats");
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void onRemoteVideoStopped(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "uid");
            super.onRemoteVideoStopped(r2, r3);
            t0 r0 = this.a;
            if (r3 == false) goto L6;
            t0.o(r0, r2);
            return;
        }
    }

    public t0(@NotNull MediaRoom r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "mediaRoom");
        Intrinsics.checkNotNullParameter(r5, "cid");
        super(r2, r3, r5);
        this.f = "RtcStreamManager_" + r5;
        this.g = new a(this);
        this.h = new CopyOnWriteArraySet();
    }

    public static final /* synthetic */ void n(t0 r0, String r1, List r2) {
        r0.p(r1, r2);
    }

    public static final /* synthetic */ void o(t0 r0, String r1) {
        r0.q(r1);
    }

    private final void p(String r6, List<com.yy.hiyo.voice.base.mediav1.bean.b> r7) {
        com.yy.base.logger.m.l(this.f, "onThunderStreamAdd:" + r6, new Object[0]);
        CopyOnWriteArraySet<com.yy.hiyo.voice.base.mediav1.bean.b> r0 = this.h;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.b) r3).e(), r6) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Set r8 = kotlin.collections.r.K0(r7, r1);
        Set r9 = kotlin.collections.r.K0(r1, r7);
        if ((!r8.isEmpty()) == false) goto L15;
        com.yy.base.logger.m.l(this.f, "onThunderStreamAdd added:" + r8, new Object[0]);
        this.h.addAll(r8);
        Status r4 = c();
        Status r5 = Status.STATUS_AVAILABLE;
        if (r4 == r5) goto L13;
        j(r5);
        f();
    L13:
        g(kotlin.collections.r.U0(r8));
    L15:
        if ((!r9.isEmpty()) == false) goto L23;
        this.h.removeAll(r9);
        this.h.removeAll(r9);
        h(kotlin.collections.r.U0(r9));
        return;
    }

    private final void q(String r5) {
        CopyOnWriteArraySet<com.yy.hiyo.voice.base.mediav1.bean.b> r0 = this.h;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.b) r3).e(), r5) == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if ((!r1.isEmpty()) == true) goto L12;
        r1 = null;
    L12:
        if (r1 == null) goto L20;
        com.yy.base.logger.m.l(this.f, "onThunderStreamRemoved " + r1, new Object[0]);
        this.h.removeAll(r1);
        h(r1);
        return;
    }

    @Override // com.yy.mediaservice.v
    @NotNull
    public List<com.yy.hiyo.voice.base.mediav1.bean.c> a() {
        return kotlin.collections.r.U0(this.h);
    }

    @Override // com.yy.mediaservice.h
    @NotNull
    public StreamType e() {
        return StreamType.STREAM_TYPE_RTC;
    }

    @Override // com.yy.mediaservice.h
    public void k() {
        com.yy.base.logger.m.l(this.f, "stop", new Object[0]);
        super.k();
        this.h.clear();
        m().k0(this.g);
    }

    @Override // com.yy.mediaservice.f
    public void l() {
        com.yy.base.logger.m.l(this.f, "clearStreams", new Object[0]);
        this.h.clear();
    }

    @Override // com.yy.mediaservice.v
    public void start(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "extra");
        if (c() != Status.STATUS_NONE) goto L5;
    L6:
        m().S(this.g);
        com.yy.base.logger.m.l(this.f, "start", new Object[0]);
        j(Status.STATUS_REFRESHING);
        f();
        return;
    L5:
        if (c() == Status.STATUS_STOP) goto L6;
    }
}
