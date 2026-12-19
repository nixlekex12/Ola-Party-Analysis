package com.yy.hiyo.screenlive.base;

import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.Status;
import com.yy.mediaservice.w;
import com.yy.mediaservice.x;
import com.yy.mediaservice.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ScreenLivePlayHandler {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @Nullable
    private g b;

    @Nullable
    private ViewGroup c;

    @Nullable
    private com.yy.hiyo.voice.base.mediav1.bean.c d;

    @Nullable
    private ScreenLiveStreamManager e;

    @Nullable
    private w f;
    private boolean g;

    @NotNull
    private final ScreenLivePlayHandler$playerListener$1 h;

    @NotNull
    private final b i;

    @NotNull
    private final j1 j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements x0 {
        final /* synthetic */ ScreenLivePlayHandler a;

        b(ScreenLivePlayHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "added");
            Intrinsics.checkNotNullParameter(r3, "type");
            ScreenLiveStreamManager r4 = ScreenLivePlayHandler.d(this.a);
            com.yy.hiyo.voice.base.mediav1.bean.c r5 = null;
            if (r4 == null) goto L5;
            r5 = ScreenLiveStreamManager.g(r4, null, 1, null);
        L5:
            if (r5 == null) goto L8;
            ScreenLivePlayHandler.h(this.a, r5);
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
        }
    }

    static {
        k = new a(null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.yy.hiyo.screenlive.base.ScreenLivePlayHandler$playerListener$1] */
    public ScreenLivePlayHandler(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.h = new ScreenLivePlayHandler$playerListener$1(this);
        this.i = new b(this);
        this.j = new h(this);
    }

    public static /* synthetic */ void a(ScreenLivePlayHandler r0, List r1) {
        k(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c b(ScreenLivePlayHandler r0) {
        return r0.d;
    }

    public static final /* synthetic */ ViewGroup c(ScreenLivePlayHandler r0) {
        return r0.c;
    }

    public static final /* synthetic */ ScreenLiveStreamManager d(ScreenLivePlayHandler r0) {
        return r0.e;
    }

    public static final /* synthetic */ w e(ScreenLivePlayHandler r0) {
        return r0.f;
    }

    public static final /* synthetic */ void f(ScreenLivePlayHandler r0, boolean r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void g(ScreenLivePlayHandler r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void h(ScreenLivePlayHandler r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        r0.q(r1);
    }

    private static final void k(ScreenLivePlayHandler r9, List r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        StreamType r1 = null;
        if (r10 == null) goto L15;
        Iterator r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L13;
        Object r3 = r11.next();
        if (((m1) r3).b != com.yy.appbase.account.b.n()) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L6;
    L14:
        m1 r5 = (m1) r3;
    L16:
        com.yy.hiyo.voice.base.mediav1.bean.c r12 = r9.d;
        if (r12 == null) goto L20;
        r1 = r12.d();
    L20:
        if (r1 != StreamType.STREAM_TYPE_CDN) goto L22;
        boolean r13 = true;
    L23:
        com.yy.base.logger.m.l("ScreenLivePlayHandler", "onSeatUpdate find:" + r5 + ", mIsCdn:" + r13, new Object[0]);
        if (r5 == null) goto L27;
        if (r13 == false) goto L35;
        r9.s(true);
        return;
    L35:
        return;
    L27:
        if (r13 == false) goto L37;
        r9.s(false);
        return;
    L37:
        return;
    L22:
        r13 = false;
        goto L23
    L10:
        r4 = false;
        goto L11
    L13:
        r3 = null;
        goto L14
    L15:
        r5 = null;
        goto L16
    }

    private final void q(com.yy.hiyo.voice.base.mediav1.bean.c r9) {
        com.yy.base.logger.m.l("ScreenLivePlayHandler", "start watch " + r9, new Object[0]);
        if (this.g == false) goto L6;
        com.yy.base.logger.m.l("ScreenLivePlayHandler", "already started watch", new Object[0]);
        return;
    L6:
        this.d = r9;
        com.yy.hiyo.channel.base.service.j r0 = this.a;
        if (r0 == null) goto L39;
        Intrinsics.e(r0);
        if (r0.e() == null) goto L41;
        this.g = true;
        g r1 = this.b;
        if (r1 == null) goto L15;
        r1.v();
    L15:
        if (this.c != null) goto L17;
        com.yy.hiyo.channel.base.service.j r2 = this.a;
        Intrinsics.e(r2);
        this.c = new YYFrameLayout(r2.getContext());
    L17:
        g r3 = this.b;
        if (r3 == null) goto L21;
        ViewGroup r4 = this.c;
        Intrinsics.e(r4);
        r3.setPlayContainer(r4);
    L21:
        if (r9.d() != StreamType.STREAM_TYPE_CDN) goto L23;
        w r5 = this.a.D3().t();
    L25:
        if (Intrinsics.c(r5, this.f) == true) goto L35;
        w r6 = this.f;
        if (r6 == null) goto L29;
        r6.b(this.h);
    L29:
        w r7 = this.f;
        if (r7 == null) goto L32;
        r7.stop();
    L32:
        this.f = r5;
        if (r5 == null) goto L35;
        r5.a(this.h);
    L35:
        w r8 = this.f;
        if (r8 == null) goto L40;
        ViewGroup r10 = this.c;
        Intrinsics.e(r10);
        w.a.a(r8, r10, r9, null, 4, null);
        return;
    L40:
        return;
    L23:
        r5 = this.a.D3().h();
        goto L25
    L41:
        return;
    }

    @Nullable
    public final g i() {
        return this.b;
    }

    public final void j() {
        this.e = new ScreenLiveStreamManager(this.a);
        h1 r0 = this.a.T2();
        if (r0 == null) goto L6;
        r0.o2(this.j);
        return;
    }

    public final void l() {
        final w r0 = this.f;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.w(this, new ScreenLivePlayHandler$onOrientationChange$1$1(r0, this));
        return;
    }

    public final void m() {
        w r0 = this.f;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        s(true);
        if (this.g == false) goto L14;
        this.g = false;
        ScreenLiveStreamManager r1 = this.e;
        if (r1 == null) goto L10;
        r1.k();
    L10:
        g r2 = this.b;
        if (r2 == null) goto L15;
        r2.onPause();
        return;
    L15:
        return;
    }

    public final void n() {
        r();
        h1 r0 = this.a.T2();
        if (r0 == null) goto L6;
        r0.Q6(this.j);
        return;
    }

    public final void o(@Nullable g r1) {
        this.b = r1;
    }

    public final void p() {
        ScreenLiveStreamManager r0 = this.e;
        if (r0 == null) goto L5;
        r0.j(this.i);
    L5:
        ScreenLiveStreamManager r1 = this.e;
        if (r1 == null) goto L11;
        com.yy.hiyo.voice.base.mediav1.bean.c r2 = ScreenLiveStreamManager.g(r1, null, 1, null);
        if (r2 == null) goto L12;
        q(r2);
        return;
    L12:
        return;
    }

    public final void r() {
        w r0 = this.f;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        s(true);
        if (this.g == false) goto L14;
        this.g = false;
        ScreenLiveStreamManager r1 = this.e;
        if (r1 == null) goto L10;
        r1.k();
    L10:
        g r2 = this.b;
        if (r2 == null) goto L15;
        r2.onStop();
        return;
    L15:
        return;
    }

    public final void s(boolean r6) {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        com.yy.mediaservice.room.a r2 = x.a.a((x) r0, r1, false, 2, null);
        if (r2 == null) goto L8;
        if (r6 == false) goto L6;
        r2.L();
        return;
    L6:
        r2.i0();
        return;
    }
}
