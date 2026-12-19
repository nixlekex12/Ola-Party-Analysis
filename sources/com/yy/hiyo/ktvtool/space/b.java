package com.yy.hiyo.ktvtool.space;

import android.os.Message;
import android.view.View;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.module.ktv.base.j;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.ktvtool.base.common.h;
import com.yy.hiyo.ktvtool.base.common.i;
import com.yy.hiyo.ktvtool.list.songlist.g;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements com.yy.hiyo.ktvtool.base.inter.controller.a, com.yy.hiyo.ktvtool.base.common.b {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final com.yy.hiyo.ktvtool.model.c b;

    @NotNull
    private final com.yy.hiyo.ktvtool.base.common.f c;

    @NotNull
    private final i d;
    private com.yy.hiyo.ktvtool.list.musiclibrary.e e;
    private g f;
    private com.yy.hiyo.ktvtool.space.c g;

    @NotNull
    private final LinkedHashSet<j<?>> h;

    @NotNull
    private final KTV3dService i;

    @NotNull
    private final c j;

    @NotNull
    private final com.yy.hiyo.ktvtool.list.musiclibrary.a k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.space.b$b, reason: collision with other inner class name */
    public static final class C2010b implements com.yy.hiyo.ktvtool.base.inter.operator.e.a {
        final /* synthetic */ b a;

        C2010b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.e.a
        public boolean a(@Nullable com.yy.base.callback.a<?> r3) {
            ((SeatPresenter) b.j(this.a).getPresenter(SeatPresenter.class)).a9(-1, null);
            return true;
        }
    }

    @SourceDebugExtension
    public static final class c extends h {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void b(@Nullable com.yy.hiyo.ktvtool.base.common.f r4) {
            m.l("KTV3dController", "onViewCreate", new Object[0]);
            b.l(this.a).onCreate(r4);
            b.k(this.a).s();
            Iterator r5 = b.m(this.a).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((j) r5.next()).D3();
            goto L4
        }

        public void e(@Nullable com.yy.hiyo.ktvtool.base.common.f r3) {
            m.l("KTV3dController", "onDestroy", new Object[0]);
            b.l(this.a).onDestroy();
            Iterator r4 = b.m(this.a).iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((j) r4.next()).D6();
            goto L4
        L6:
            b.k(this.a).t();
        }
    }

    static {
        l = new a(null);
    }

    public b(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "channelContext");
        this.a = r3;
        this.b = new com.yy.hiyo.ktvtool.model.c();
        com.yy.hiyo.ktvtool.base.common.f r0 = new com.yy.hiyo.ktvtool.base.common.f();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.context.ChannelPageContext<com.yy.hiyo.channel.cbase.AbsPage>");
        r0.c((ChannelPageContext) r3);
        this.c = r0;
        this.d = new i();
        this.h = new LinkedHashSet();
        this.i = new KTV3dService(this);
        this.j = new c(this);
        this.k = new com.yy.hiyo.ktvtool.space.a(this);
    }

    public static /* synthetic */ void i(b r0) {
        n(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.context.c j(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ KTV3dService k(b r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.ktvtool.model.c l(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ LinkedHashSet m(b r0) {
        return r0.h;
    }

    private static final void n(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p();
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.channel.cbase.d.P;
        v.r().v(r2);
    }

    private final void o(e0 r4) {
        com.yy.hiyo.ktvtool.list.musiclibrary.e r0 = new com.yy.hiyo.ktvtool.list.musiclibrary.e(r4, this);
        this.d.d(r0.I());
        this.h.add(r0);
        this.e = r0;
        g r1 = new g(r4, this);
        this.d.e(r1.m());
        this.h.add(r1);
        this.f = r1;
        i r2 = this.d;
        com.yy.hiyo.ktvtool.room.a r3 = new com.yy.hiyo.ktvtool.room.a();
        r3.e(new C2010b(this));
        r2.g(r3);
        com.yy.hiyo.ktvtool.space.c r5 = new com.yy.hiyo.ktvtool.space.c(r4, this.i);
        this.g = r5;
        this.h.add(r5);
    }

    private final void p() {
        com.yy.hiyo.ktvtool.list.musiclibrary.e r0 = this.e;
        if (r0 != null) goto L5;
        Intrinsics.x("libraryPresenter");
        r0 = null;
    L5:
        r0.J(this.k);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ int B() {
        return com.yy.hiyo.ktvtool.base.common.a.a(this);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ void C() {
        com.yy.hiyo.ktvtool.base.common.a.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ void D(long r1) {
        com.yy.hiyo.ktvtool.base.common.a.d(this, r1);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.a
    @NotNull
    public View a(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "panelLayer");
        o(r2);
        this.j.b(this.c);
        com.yy.hiyo.ktvtool.space.c r3 = this.g;
        if (r3 != null) goto L6;
        Intrinsics.x("panelPresenter");
        r3 = null;
    L6:
        return r3.P();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b, com.yy.hiyo.ktvtool.base.inter.controller.b
    @NotNull
    public com.yy.hiyo.ktvtool.base.common.d b() {
        return this.b;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.a
    public void c(@Nullable Function0<Unit> r3) {
        com.yy.hiyo.ktvtool.space.c r0 = this.g;
        com.yy.hiyo.ktvtool.list.musiclibrary.e r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("panelPresenter");
        r0 = null;
    L5:
        r0.U(r3);
        com.yy.hiyo.ktvtool.list.musiclibrary.e r4 = this.e;
        if (r4 != null) goto L8;
        Intrinsics.x("libraryPresenter");
    L9:
        r1.C(this.k);
        return;
    L8:
        r1 = r4;
        goto L9
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ void d(long r1) {
        com.yy.hiyo.ktvtool.base.common.a.c(this, r1);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.a
    public void e() {
        com.yy.hiyo.ktvtool.space.c r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("panelPresenter");
        r0 = null;
    L5:
        r0.Q();
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.a
    @NotNull
    public com.yy.hiyo.ktvtool.base.service.b f() {
        return this.i;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    @NotNull
    public RoomData g() {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.a;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.context.ChannelPageContext<com.yy.hiyo.channel.cbase.AbsPage>");
        RoomData r1 = ((ChannelPageContext) r0).h();
        Intrinsics.checkNotNullExpressionValue(r1, "channelContext as ChannelPageContext).roomData");
        return r1;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    @NotNull
    public i h() {
        return this.d;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.a
    public void onDestroy() {
        this.j.e(this.c);
    }
}
