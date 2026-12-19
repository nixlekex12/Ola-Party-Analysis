package com.yy.hiyo.screenlive.base;

import com.yy.appbase.unifyconfig.config.q2;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.Status;
import com.yy.mediaservice.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ScreenLiveStreamManager {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private x0 d;

    @NotNull
    private final b e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements x0 {
        final /* synthetic */ ScreenLiveStreamManager a;

        b(ScreenLiveStreamManager r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
            x0 r0 = ScreenLiveStreamManager.a(this.a);
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "added");
            Intrinsics.checkNotNullParameter(r3, "type");
            x0 r0 = ScreenLiveStreamManager.a(this.a);
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
            x0 r0 = ScreenLiveStreamManager.a(this.a);
            if (r0 == null) goto L6;
            r0.c(r2, r3);
            return;
        }
    }

    static {
        f = new a(null);
    }

    public ScreenLiveStreamManager(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.b = kotlin.k.b(new ScreenLiveStreamManager$cdnStreamManager$2(this));
        this.c = kotlin.k.b(new ScreenLiveStreamManager$rtcStreamManager$2(this));
        this.e = new b(this);
    }

    public static final /* synthetic */ x0 a(ScreenLiveStreamManager r0) {
        return r0.d;
    }

    private final com.yy.hiyo.voice.base.mediav1.bean.c b() {
        com.yy.mediaservice.c r0 = c();
        Object r1 = null;
        if (r0 == null) goto L5;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r2 = r0.a();
    L7:
        if (r2 == null) goto L24;
        Iterator<T> r4 = r2.iterator();
    L10:
        if (r4.hasNext() == false) goto L19;
        Object r5 = r4.next();
        com.yy.hiyo.voice.base.mediav1.bean.c r6 = (com.yy.hiyo.voice.base.mediav1.bean.c) r5;
        if (Intrinsics.c(r6.a(), "hd") == true) goto L14;
    L16:
        boolean r7 = false;
    L17:
        if (r7 == false) goto L10;
    L20:
        com.yy.hiyo.voice.base.mediav1.bean.c r8 = (com.yy.hiyo.voice.base.mediav1.bean.c) r5;
        if (r8 == null) goto L24;
        return r8;
    L14:
        if (r6.c() != StreamSubType.STREAM_SUBTYPE_CDN_FLV) goto L16;
        r7 = true;
        goto L17
    L19:
        r5 = null;
    L24:
        if (r2 == null) goto L49;
        Iterator<T> r3 = r2.iterator();
    L27:
        if (r3.hasNext() == false) goto L37;
        Object r9 = r3.next();
        com.yy.hiyo.voice.base.mediav1.bean.c r10 = (com.yy.hiyo.voice.base.mediav1.bean.c) r9;
        if (Intrinsics.c(r10.a(), "sd") == true) goto L31;
    L33:
        boolean r11 = false;
    L34:
        if (r11 == false) goto L27;
        r1 = r9;
        goto L37
    L31:
        if (r10.c() != StreamSubType.STREAM_SUBTYPE_CDN_FLV) goto L33;
        r11 = true;
    L37:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) r1;
    L49:
        return null;
    L5:
        r2 = null;
        goto L7
    }

    private final com.yy.mediaservice.c c() {
        return (com.yy.mediaservice.c) this.b.getValue();
    }

    private final com.yy.mediaservice.f e() {
        return (com.yy.mediaservice.f) this.c.getValue();
    }

    public static /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c g(ScreenLiveStreamManager r0, StreamType r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return r0.f(r1);
    }

    private final StreamType h() {
        h1 r0 = this.a.T2();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.W8());
    L6:
        boolean r2 = i();
        com.yy.base.logger.m.l("ScreenCaptureStreamManager", "getStreamType meInSeat:" + r1 + ", enableCdn:" + r2, new Object[0]);
        if (Intrinsics.c(r1, Boolean.TRUE) == true) goto L12;
        if (r2 == false) goto L12;
        return StreamType.STREAM_TYPE_CDN;
    L12:
        return StreamType.STREAM_TYPE_RTC;
    L5:
        r1 = null;
        goto L6
    }

    private final boolean i() {
        return q2.b();
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j d() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.voice.base.mediav1.bean.c f(@Nullable StreamType r4) {
        if (r4 != null) goto L5;
        r4 = h();
    L5:
        if (r4 != StreamType.STREAM_TYPE_RTC) goto L12;
        com.yy.mediaservice.f r5 = e();
        if (r5 == null) goto L25;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r6 = r5.a();
        if (r6 != null) goto L11;
        return null;
    L11:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) r.k0(r6, 0);
    L25:
        return null;
    L12:
        com.yy.mediaservice.c r7 = c();
        if (r7 == null) goto L15;
        Status r8 = r7.d();
    L17:
        if (r8 != Status.STATUS_END) goto L24;
        com.yy.mediaservice.f r9 = e();
        if (r9 == null) goto L27;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r10 = r9.a();
        if (r10 != null) goto L29;
        return null;
    L29:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) r.k0(r10, 0);
    L27:
        return null;
    L24:
        return b();
    L15:
        r8 = null;
        goto L17
    }

    public final void j(@NotNull x0 r2) {
        Intrinsics.checkNotNullParameter(r2, "streamListener");
        this.d = r2;
        com.yy.mediaservice.c r3 = c();
        if (r3 == null) goto L5;
        r3.start("");
    L5:
        com.yy.mediaservice.c r4 = c();
        if (r4 == null) goto L8;
        r4.b(this.e);
    L8:
        com.yy.mediaservice.f r5 = e();
        if (r5 == null) goto L12;
        r5.b(this.e);
        return;
    }

    public final void k() {
        com.yy.base.logger.m.l("ScreenCaptureStreamManager", "stop", new Object[0]);
        this.d = null;
        com.yy.mediaservice.c r0 = c();
        if (r0 == null) goto L5;
        r0.i(this.e);
    L5:
        com.yy.mediaservice.f r1 = e();
        if (r1 == null) goto L8;
        r1.i(this.e);
    L8:
        com.yy.mediaservice.f r2 = e();
        if (r2 == null) goto L11;
        r2.l();
    L11:
        com.yy.mediaservice.c r3 = c();
        if (r3 == null) goto L15;
        r3.k();
        return;
    }
}
