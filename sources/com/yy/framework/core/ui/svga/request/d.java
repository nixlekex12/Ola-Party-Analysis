package com.yy.framework.core.ui.svga.request;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.svga.SvgaLoaderConfig;
import com.yy.framework.core.ui.svga.k;
import java.io.File;
import java.io.FileInputStream;
import java.net.URL;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final a p = null;

    @NotNull
    private final String a;

    @NotNull
    private final SVGAParser b;

    @NotNull
    private final CopyOnWriteArraySet<b> c;
    private long d;
    private boolean e;
    private long f;

    @NotNull
    private final AtomicInteger g;

    @Nullable
    private z h;
    private int i;

    @NotNull
    private final AtomicBoolean j;
    private int k;

    @Nullable
    private k l;

    @Nullable
    private b m;

    @Nullable
    private Runnable n;
    private int o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b r0, @NotNull String r1, int r2, int r3, long r4, boolean r6) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
            }
        }

        void a(@NotNull z r1, @NotNull String r2, int r3, int r4, long r5, boolean r7);

        void b(@NotNull String r1, int r2, int r3, long r4, boolean r6);
    }

    @SourceDebugExtension
    public static final class c implements SVGAParser.b {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "alias");
            StringBuilder r0 = new StringBuilder();
            r0.append("url:");
            r0.append(r4);
            r0.append('_');
            if (r3 == null) goto L5;
            String r5 = r3.getMessage();
        L6:
            r0.append(r5);
            m.b("SvgaRequestTask", r0.toString(), new Object[0]);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r18) {
            Intrinsics.checkNotNullParameter(r18, "videoItem");
            long r10 = System.currentTimeMillis() - d.h(this.a);
            d.i(this.a).set(2);
            d.l(this.a, r18);
            if (d.f(this.a) == null) goto L6;
            u.Z(d.f(this.a));
        L6:
            if (d.c(this.a).compareAndSet(false, true) == false) goto L26;
            CopyOnWriteArraySet r1 = d.d(this.a);
            d r14 = this.a;
            Iterator r15 = r1.iterator();
            int r2 = 0;
        L9:
            if (r15.hasNext() == false) goto L18;
            Object r3 = r15.next();
            int r16 = r2 + 1;
            if (r2 >= 0) goto L13;
            r.v();
        L13:
            b r4 = (b) r3;
            String r5 = r14.v();
            int r6 = d.e(r14);
            int r7 = d.g(r14);
            if (r2 == 0) goto L16;
            boolean r8 = true;
        L17:
            r4.a(r18, r5, r6, r7, r10, r8);
            r2 = r16;
            goto L9
        L16:
            r8 = false;
            goto L17
        L18:
            b r9 = d.j(this.a);
            if (r9 == null) goto L21;
            r9.a(r18, this.a.v(), d.e(this.a), d.g(this.a), r10, false);
        L21:
            d.k(this.a);
            return;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            d.b(this.a);
        }
    }

    static {
        p = new a(null);
    }

    public d(@NotNull String r2, @NotNull SVGAParser r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "parse");
        this.a = r2;
        this.b = r3;
        this.c = new CopyOnWriteArraySet();
        this.g = new AtomicInteger(0);
        this.i = 1;
        this.j = new AtomicBoolean(false);
        this.k = 1;
    }

    private final void D(final SvgaLoaderConfig r4) {
        if (r4.d() == false) goto L6;
        long r0 = r4.g();
        Runnable r2 = new com.yy.framework.core.ui.svga.request.c(this, r4);
        this.n = r2;
        u.r(r2, r0);
        return;
    }

    private static final void E(d r2, SvgaLoaderConfig r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$config");
        if (r2.j.get() == false) goto L5;
        return;
    L5:
        if (r2.o <= 1) goto L10;
        k r4 = r2.l;
        if (r4 == null) goto L9;
        r4.a(r2.a, r2.c.size());
    L9:
        r2.r();
        return;
    L10:
        r2.p(r3);
        r2.o++;
    }

    public static /* synthetic */ void a(d r0, SvgaLoaderConfig r1) {
        E(r0, r1);
    }

    public static final /* synthetic */ void b(d r0) {
        r0.r();
    }

    public static final /* synthetic */ AtomicBoolean c(d r0) {
        return r0.j;
    }

    public static final /* synthetic */ CopyOnWriteArraySet d(d r0) {
        return r0.c;
    }

    public static final /* synthetic */ int e(d r0) {
        return r0.i;
    }

    public static final /* synthetic */ Runnable f(d r0) {
        return r0.n;
    }

    public static final /* synthetic */ int g(d r0) {
        return r0.k;
    }

    public static final /* synthetic */ long h(d r2) {
        return r2.f;
    }

    public static final /* synthetic */ AtomicInteger i(d r0) {
        return r0.g;
    }

    public static final /* synthetic */ b j(d r0) {
        return r0.m;
    }

    public static final /* synthetic */ void k(d r0) {
        r0.y();
    }

    public static final /* synthetic */ void l(d r0, z r1) {
        r0.h = r1;
    }

    private final void o(File r8, SVGAParser.b r9, SvgaLoaderConfig r10) {
        D(r10);
        SVGAParser r0 = this.b;
        FileInputStream r1 = new FileInputStream(r8);
        String r6 = this.a;
        r0.q(r1, r6, r9, true, null, r6);
    }

    private final void p(SvgaLoaderConfig r4) {
        c r0 = new c(this);
        if (w1.l0(this.a) == false) goto L6;
        this.k = 1;
        o(new File(this.a), r0, r4);
        return;
    L6:
        if (x(this.a) == false) goto L8;
        this.k = 2;
        t(r0, r4);
        return;
    L8:
        this.k = 3;
        this.b.m(this.a, r0, null);
    }

    private final void r() {
        this.g.set(3);
        Runnable r0 = this.n;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        long r1 = System.currentTimeMillis() - this.f;
        if (this.j.compareAndSet(false, true) == false) goto L26;
        Iterator<T> r2 = this.c.iterator();
        int r4 = 0;
    L9:
        if (r2.hasNext() == false) goto L18;
        Object r5 = r2.next();
        int r12 = r4 + 1;
        if (r4 >= 0) goto L13;
        r.v();
    L13:
        b r6 = (b) r5;
        String r7 = this.a;
        int r8 = this.i;
        int r9 = this.k;
        if (r4 == 0) goto L16;
        boolean r10 = true;
    L17:
        r6.b(r7, r8, r9, r1, r10);
        r4 = r12;
        goto L9
    L16:
        r10 = false;
        goto L17
    L18:
        b r11 = this.m;
        if (r11 == null) goto L21;
        r11.b(this.a, this.i, this.k, r1, false);
    L21:
        y();
        return;
    }

    private final void t(SVGAParser.b r3, SvgaLoaderConfig r4) {
        File r0 = com.yy.framework.core.ui.svga.d.a.b(this.a);
        if (this.e == true) goto L6;
        if (r0 == null) goto L6;
        o(r0, r3, r4);
        return;
    L6:
        this.i = 2;
        this.b.v(new URL(this.a), r3, null);
    }

    private final boolean w() {
        if (this.g.get() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean x(String r5) {
        if (h.P(r5, "http", false, 2, null) == true) goto L5;
        return false;
    L5:
        if (h.y(r5, ".svga", false, 2, null) == false) goto L9;
        return true;
    L9:
        return false;
    }

    private final void y() {
        this.c.clear();
        com.yy.framework.core.ui.svga.request.b.a.d(this);
    }

    public final void A(long r1) {
        this.d = r1;
    }

    public final void B(@Nullable k r1) {
        this.l = r1;
    }

    public final void C(boolean r1) {
        this.e = r1;
    }

    public final void m(@NotNull b r9) {
        Intrinsics.checkNotNullParameter(r9, "watcher");
        int r1 = this.g.get();
        if (r1 != 2) goto L5;
        z r2 = this.h;
        if (r2 == null) goto L14;
        r9.a(r2, this.a, 3, this.k, 0, true);
        return;
    L14:
        return;
    L5:
        if (r1 == 3) goto L8;
        this.c.add(r9);
        return;
    L8:
        r9.b(this.a, 3, this.k, 0, true);
    }

    public final boolean n() {
        if (this.g.get() != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public final void q(@NotNull SvgaLoaderConfig r4) {
        Intrinsics.checkNotNullParameter(r4, "svgaConfig");
        if (this.g.compareAndSet(0, 1) == false) goto L6;
        this.f = System.currentTimeMillis();
        p(r4);
        return;
    }

    @NotNull
    public final SVGAParser s() {
        return this.b;
    }

    public final long u() {
        if (w() == true) goto L7;
        return 0;
    L7:
        return this.d;
    }

    @NotNull
    public final String v() {
        return this.a;
    }

    public final void z(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "watcher");
        this.m = r2;
    }
}
