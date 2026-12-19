package com.yy.mediaservice;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class t implements u {

    @NotNull
    public static final a h = null;

    @Nullable
    private o0 a;

    @Nullable
    private ViewGroup b;
    private volatile boolean c;
    private volatile boolean d;

    @Nullable
    private volatile b0 e;

    @NotNull
    private final c f;

    @NotNull
    private final b g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements b0 {
        final /* synthetic */ t a;

        b(t r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlaybackStatus r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "status");
            b0 r0 = t.e(this.a);
            if (r0 == null) goto L6;
            r0.Ie(r2, r3);
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            b0 r0 = t.e(this.a);
            if (r0 == null) goto L6;
            r0.J3(r2, r3, r4);
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            b0 r0 = t.e(this.a);
            if (r0 == null) goto L6;
            r0.W2(r2, r3, r4);
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r2, @NotNull MediaEntity r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            b0 r0 = t.e(this.a);
            if (r0 == null) goto L6;
            r0.Xd(r2, r3);
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            b0 r0 = t.e(this.a);
            if (r0 == null) goto L6;
            r0.fe(r2);
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "reason");
            b0 r0 = t.e(this.a);
            if (r0 == null) goto L6;
            r0.l9(r2, r3);
            return;
        }
    }

    public static final class c implements x0 {
        final /* synthetic */ t a;

        c(t r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r3, @NotNull StreamType r4) {
            Intrinsics.checkNotNullParameter(r3, "added");
            Intrinsics.checkNotNullParameter(r4, "type");
            o0 r5 = t.d(this.a);
            if (r5 == null) goto L14;
            String r6 = r5.f();
            if (r6 == null) goto L15;
            t r7 = this.a;
            com.yy.mediaservice.room.a r8 = ((x) ServiceManagerProxy.getService(x.class)).SE(r6, true);
            if (r8 == null) goto L16;
            com.yy.mediaservice.c r9 = r8.s();
            if (r9 == null) goto L17;
            com.yy.hiyo.voice.base.mediav1.bean.c r10 = t.f(r7, r9);
            if (r10 == null) goto L18;
            t.g(r7, r10);
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        L15:
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
        }
    }

    static {
        h = new a(null);
    }

    public t() {
        this.f = new c(this);
        this.g = new b(this);
    }

    public static final /* synthetic */ o0 d(t r0) {
        return r0.a;
    }

    public static final /* synthetic */ b0 e(t r0) {
        return r0.e;
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c f(t r0, com.yy.mediaservice.c r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ void g(t r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        r0.j(r1);
    }

    private final com.yy.hiyo.voice.base.mediav1.bean.c h(com.yy.mediaservice.c r8) {
        o0 r0 = this.a;
        Object r1 = null;
        if (r0 == null) goto L50;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r9 = r8.a();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r9.iterator();
    L6:
        if (r3.hasNext() == false) goto L11;
        Object r4 = r3.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r4).a(), r0.i().getDes()) == false) goto L6;
        r2.add(r4);
        goto L6
    L11:
        if (Intrinsics.c(r0.g(), "unknown") == false) goto L16;
        com.yy.hiyo.voice.base.mediav1.bean.c r5 = (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r2);
        if (r5 != null) goto L52;
    L51:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r9);
    L52:
        return r5;
    L16:
        Iterator r6 = r2.iterator();
    L18:
        if (r6.hasNext() == false) goto L22;
        Object r7 = r6.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r7).f(), r0.g()) == false) goto L18;
    L23:
        com.yy.hiyo.voice.base.mediav1.bean.c r10 = (com.yy.hiyo.voice.base.mediav1.bean.c) r7;
        if (r10 != null) goto L38;
        com.yy.hiyo.voice.base.mediav1.bean.c r11 = (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r2);
        if (r11 != null) goto L54;
        Iterator<T> r12 = r9.iterator();
    L29:
        if (r12.hasNext() == false) goto L33;
        Object r13 = r12.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r13).f(), r0.g()) == false) goto L29;
        r1 = r13;
    L33:
        com.yy.hiyo.voice.base.mediav1.bean.c r14 = (com.yy.hiyo.voice.base.mediav1.bean.c) r1;
        if (r14 == null) goto L51;
        return r14;
    L54:
        return r11;
    L38:
        return r10;
    L22:
        r7 = null;
        goto L23
    L50:
        return null;
    }

    private final void j(com.yy.hiyo.voice.base.mediav1.bean.c r11) {
        o0 r0 = this.a;
        if (r0 == null) goto L29;
        String r1 = r0.f();
        if (r1 != null) goto L7;
        return;
    L7:
        if (i() == false) goto L9;
        return;
    L9:
        if (this.c == false) goto L32;
        x r2 = (x) ServiceManagerProxy.getService(x.class);
        if (r2 == null) goto L33;
        boolean r3 = true;
        com.yy.mediaservice.room.a r4 = r2.SE(r1, true);
        if (r4 == null) goto L34;
        d r5 = r4.t();
        if (r5 == null) goto L35;
        ViewGroup r6 = this.b;
        if (r6 == null) goto L36;
        this.d = true;
        r5.a(this.g);
        o0 r7 = this.a;
        if (r7 != null) goto L21;
    L23:
        r3 = false;
    L24:
        if (r3 == false) goto L26;
        r5.s(0);
    L27:
        o0 r8 = this.a;
        Intrinsics.e(r8);
        boolean r9 = r8.m();
        o0 r10 = this.a;
        Intrinsics.e(r10);
        From r12 = r10.j();
        o0 r13 = this.a;
        Intrinsics.e(r13);
        r5.c(r6, r11, new m0(r9, r12, r13.k(), null, 8, null));
        return;
    L26:
        r5.s(1000);
        goto L27
    L21:
        if (r7.h() != true) goto L23;
    L36:
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L32:
        return;
    }

    @Override // com.yy.mediaservice.u
    public boolean a() {
        return this.d;
    }

    @Override // com.yy.mediaservice.u
    public void b(@NotNull o0 r3, @NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r3, "options");
        Intrinsics.checkNotNullParameter(r4, "container");
        o0 r0 = this.a;
        if (r0 == null) goto L8;
        if (Intrinsics.c(r0, r3) == true) goto L8;
        return;
    L8:
        if (i() == false) goto L10;
        return;
    L10:
        this.a = r3;
        this.b = r4;
        String r5 = r3.f();
        com.yy.mediaservice.room.a r6 = ((x) ServiceManagerProxy.getService(x.class)).SE(r5, true);
        if (r6 == null) goto L19;
        com.yy.mediaservice.c r7 = r6.s();
        if (r7 == null) goto L20;
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = h(r7);
        this.c = true;
        if (r1 == null) goto L17;
        j(r1);
        return;
    L17:
        r7.b(this.f);
        r7.start(r3.l());
        return;
    L20:
        return;
    }

    @Override // com.yy.mediaservice.u
    public void c(@Nullable b0 r1) {
        this.e = r1;
    }

    public final boolean i() {
        o0 r0 = this.a;
        if (r0 == null) goto L21;
        String r1 = r0.f();
        if (r1 == null) goto L21;
        x r2 = (x) ServiceManagerProxy.getService(x.class);
        if (r2 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IMediaComponent::class.java)");
        PlayerStatus r4 = null;
        com.yy.mediaservice.room.a r3 = x.a.a(r2, r1, false, 2, null);
        if (r3 == null) goto L21;
        PlayerStatus r5 = r3.t().k();
        PlayerStatus r6 = PlayerStatus.STARTED;
        if (r5 == r6) goto L20;
        PlayerStatus r7 = PlayerStatus.PLAYED;
        if (r5 == r7) goto L20;
        g r8 = r3.h();
        if (r8 == null) goto L18;
        r4 = r8.k();
    L18:
        if (r4 == r6) goto L20;
        if (r4 != r7) goto L21;
    L20:
        return true;
    L21:
        return false;
    }

    @Override // com.yy.mediaservice.u
    public void stop() {
        com.yy.base.logger.m.l("CdnStreamPreviewer", "stop", new Object[0]);
        this.c = false;
        o0 r2 = this.a;
        if (r2 == null) goto L27;
        String r3 = r2.f();
        if (r3 == null) goto L27;
        if (this.d == false) goto L17;
        this.d = false;
        x r5 = (x) ServiceManagerProxy.getService(x.class);
        if (r5 == null) goto L17;
        com.yy.mediaservice.room.a r6 = x.a.a(r5, r3, false, 2, null);
        if (r6 == null) goto L17;
        d r7 = r6.t();
        if (r7 == null) goto L17;
        r7.b(this.g);
        if (Intrinsics.c(r7.e(), this.b) == false) goto L17;
        r7.stop();
    L17:
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r1 = x.a.a(r0, r3, false, 2, null);
        if (r1 == null) goto L27;
        com.yy.mediaservice.c r4 = r1.s();
        if (r4 == null) goto L25;
        r4.i(this.f);
    L25:
        if (r1.g0() == true) goto L27;
        com.yy.base.logger.m.l("CdnStreamPreviewer", "destroy room", new Object[0]);
        r1.exit();
    L27:
        this.a = null;
    }
}
