package com.yy.mediaservice;

import android.os.SystemClock;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class CdnStreamManager extends c {

    @NotNull
    public static final a m = null;

    @NotNull
    private final String e;

    @NotNull
    private final CopyOnWriteArraySet<com.yy.hiyo.voice.base.mediav1.bean.a> f;

    @NotNull
    private final Object g;

    @NotNull
    private final CopyOnWriteArraySet<LineStreamInfo> h;
    private long i;
    private long j;

    @NotNull
    private final Runnable k;

    @NotNull
    private final b l;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Collection a(a r0, Iterable r1, Iterable r2) {
            return r0.b(r1, r2);
        }

        private final Collection<LineStreamInfo> b(Iterable<LineStreamInfo> r10, Iterable<LineStreamInfo> r11) {
            ArrayList r0 = new ArrayList();
            Iterator<LineStreamInfo> r12 = r10.iterator();
        L4:
            if (r12.hasNext() == false) goto L22;
            LineStreamInfo r1 = r12.next();
            LineStreamInfo r2 = r1;
            Iterator<LineStreamInfo> r3 = r11.iterator();
        L6:
            boolean r5 = true;
            if (r3.hasNext() == false) goto L16;
            LineStreamInfo r4 = r3.next();
            LineStreamInfo r7 = r4;
            if (Intrinsics.c(r7, r2) == true) goto L11;
        L13:
            boolean r8 = false;
        L14:
            if (r8 == false) goto L6;
        L17:
            if (r4 == null) goto L20;
            r5 = false;
        L20:
            if (r5 == false) goto L4;
            r0.add(r1);
            goto L4
        L11:
            if (Intrinsics.c(r7.getJoinUids(), r2.getJoinUids()) == false) goto L13;
            r8 = true;
            goto L14
        L16:
            r4 = null;
            goto L17
        L22:
            return r0;
        }
    }

    public static final class b implements IDataCallback<Integer> {
        final /* synthetic */ CdnStreamManager a;
        final /* synthetic */ String b;

        b(CdnStreamManager r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(int r4) {
            com.yy.base.logger.m.l(CdnStreamManager.v(this.a), '[' + this.b + "]broadcastListener onDataLoaded " + r4, new Object[0]);
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1.intValue());
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "desc");
            com.yy.base.logger.m.l(CdnStreamManager.v(this.a), '[' + this.b + "]broadcastListener onDataNotAvailable errorCode:" + r4 + ", desc:" + r5, new Object[0]);
        }
    }

    static {
        m = new a(null);
    }

    public CdnStreamManager(@NotNull z r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "rtcComponent");
        Intrinsics.checkNotNullParameter(r3, "cid");
        super(r2, r3);
        this.e = "CdnStreamManager_" + r3;
        this.f = new CopyOnWriteArraySet();
        this.g = new Object();
        this.h = new CopyOnWriteArraySet();
        this.k = new k();
        this.l = new b(this, r3);
    }

    private final void A(String r5) {
        Status r0 = c();
        Status r1 = Status.STATUS_REFRESHING;
        if (r0 != r1) goto L5;
        return;
    L5:
        if (c() == Status.STATUS_AVAILABLE) goto L10;
        com.yy.base.logger.m.l(this.e, '[' + l() + "] start extra[" + r5.length() + ']', new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.k);
        com.yy.base.taskexecutor.u.r(this.k, 10000);
        j(r1);
        f();
        this.i = 0;
        this.j = SystemClock.elapsedRealtime();
        m().b().e(new CdnStreamManager$startInner$1(this));
        m().b().c(l(), r5, this.l);
        return;
    }

    private static final void B(CdnStreamManager r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.h.clear();
        r3.f.clear();
        r3.m().b().f(r3.l(), null);
        com.yy.base.taskexecutor.u.Z(r3.k);
    }

    public static /* synthetic */ void n(CdnStreamManager r0) {
        B(r0);
    }

    public static /* synthetic */ void o(CdnStreamManager r0, String r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void p() {
        y();
    }

    public static final /* synthetic */ long q(CdnStreamManager r2) {
        return r2.i;
    }

    public static final /* synthetic */ CopyOnWriteArraySet r(CdnStreamManager r0) {
        return r0.h;
    }

    public static final /* synthetic */ Object s(CdnStreamManager r0) {
        return r0.g;
    }

    public static final /* synthetic */ CopyOnWriteArraySet t(CdnStreamManager r0) {
        return r0.f;
    }

    public static final /* synthetic */ long u(CdnStreamManager r2) {
        return r2.j;
    }

    public static final /* synthetic */ String v(CdnStreamManager r0) {
        return r0.e;
    }

    public static final /* synthetic */ void w(CdnStreamManager r0, long r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void x(CdnStreamManager r0, long r1) {
        r0.j = r1;
    }

    private static final void y() {
        com.yy.yylite.commonbase.hiido.i.I("live/streamselect", 10000, "4");
    }

    private static final void z(CdnStreamManager r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$extra");
        r1.A(r2);
    }

    @Override // com.yy.mediaservice.v
    @NotNull
    public List<com.yy.hiyo.voice.base.mediav1.bean.c> a() {
        return kotlin.collections.r.U0(this.f);
    }

    @Override // com.yy.mediaservice.h
    @NotNull
    public StreamType e() {
        return StreamType.STREAM_TYPE_CDN;
    }

    @Override // com.yy.mediaservice.h
    public void k() {
        super.k();
        com.yy.base.logger.m.l(this.e, '[' + l() + "] stop", new Object[0]);
        com.yy.voice.yyvoicemanager.b.c(new j(this));
    }

    @Override // com.yy.mediaservice.v
    public void start(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "extra");
        com.yy.voice.yyvoicemanager.b.c(new i(this, r2));
    }
}
