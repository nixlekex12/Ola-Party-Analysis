package com.yy.hiyo.ktvtool;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.module.ktv.base.j;
import com.yy.hiyo.ktvtool.base.bean.k;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class b implements com.yy.hiyo.ktvtool.base.common.b, com.yy.hiyo.ktvtool.base.inter.controller.b {
    private com.yy.hiyo.ktvtool.base.common.d a;
    private com.yy.hiyo.ktvtool.base.common.i b;
    private com.yy.hiyo.ktvtool.panel.c c;
    private com.yy.hiyo.ktvtool.list.musiclibrary.c d;
    private com.yy.hiyo.ktvtool.list.songlist.a e;
    private com.yy.hiyo.ktvtool.base.inter.operator.e f;
    private ChannelPageContext<com.yy.hiyo.channel.cbase.c> g;
    private Set<com.yy.hiyo.ktvtool.base.common.c> h;
    private Set<j> i;
    private Queue<k> j;
    private com.yy.hiyo.ktvtool.model.d k;
    private boolean l;
    private k m;
    private com.yy.hiyo.ktvtool.base.common.c n;
    private com.yy.hiyo.ktvtool.base.callback.a o;
    private com.yy.hiyo.ktvtool.panel.b p;

    class a extends com.yy.hiyo.ktvtool.base.common.h {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void a(boolean r4) {
            com.yy.base.featurelog.d.b("FTKTVBase", "onVideoModeChange isVideoMode = " + r4, new Object[0]);
            Iterator r0 = b.c(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.ktvtool.base.common.c) r0.next()).a(r4);
            goto L4
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void b(com.yy.hiyo.ktvtool.base.common.f r4) {
            com.yy.base.featurelog.d.b("FTKTVBase", "onViewCreate", new Object[0]);
            Iterator r0 = b.i(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((j) r0.next()).D3();
            goto L4
        L6:
            Iterator r1 = b.c(this.a).iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            ((com.yy.hiyo.ktvtool.base.common.c) r1.next()).b(r4);
            goto L8
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void c(com.yy.hiyo.ktvtool.base.common.f r4) {
            com.yy.base.featurelog.d.b("FTKTVBase", "onQuited", new Object[0]);
            Iterator r0 = b.c(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.ktvtool.base.common.c) r0.next()).c(r4);
            goto L4
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void d(com.yy.hiyo.ktvtool.base.common.f r4) {
            com.yy.base.featurelog.d.b("FTKTVBase", "onViewDestory", new Object[0]);
            Iterator r0 = b.i(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((j) r0.next()).D6();
            goto L4
        L6:
            Iterator r1 = b.c(this.a).iterator();
        L8:
            if (r1.hasNext() == false) goto L11;
            ((com.yy.hiyo.ktvtool.base.common.c) r1.next()).d(r4);
            goto L8
        L11:
            if (b.j(this.a) == null) goto L13;
            b.j(this.a).b();
        L13:
            b.i(this.a).clear();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.b$b, reason: collision with other inner class name */
    class C1981b implements com.yy.hiyo.ktvtool.base.callback.a {
        final /* synthetic */ b a;

        C1981b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.a
        public void a(boolean r2) {
            b.k(this.a).a(r2);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.a
        public void b() {
            b.k(this.a).c(b.l(this.a).getContext());
            b.m(this.a);
        }
    }

    class c implements com.yy.hiyo.ktvtool.panel.b {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.b
        public void a() {
            b.n(this.a, true);
            if (b.o(this.a) == null) goto L6;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.p2(Integer.valueOf(b.o(this.a).a()), Long.valueOf(b.o(this.a).c()));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.b
        public void b() {
            b.n(this.a, false);
            if (b.q(this.a).isEmpty() == true) goto L10;
            b r0 = this.a;
            b.p(r0, (k) b.q(r0).poll());
            if (b.o(this.a) != null) goto L7;
            return;
        L7:
            if (TextUtils.isEmpty(b.o(this.a).b()) == true) goto L12;
            b r1 = this.a;
            b.r(r1, b.o(r1).b());
            return;
        L12:
            return;
        }
    }

    public b(ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2) {
        this.a = new com.yy.hiyo.ktvtool.model.c();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = new LinkedList();
        this.l = false;
        this.n = new a(this);
        this.o = new C1981b(this);
        this.p = new c(this);
        this.g = r2;
        this.b = new com.yy.hiyo.ktvtool.base.common.i();
    }

    static /* synthetic */ Set c(b r0) {
        return r0.h;
    }

    static /* synthetic */ Set i(b r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.model.d j(b r0) {
        return r0.k;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.common.c k(b r0) {
        return r0.n;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.common.d l(b r0) {
        return r0.a;
    }

    static /* synthetic */ void m(b r0) {
        r0.t();
    }

    static /* synthetic */ boolean n(b r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ k o(b r0) {
        return r0.m;
    }

    static /* synthetic */ k p(b r0, k r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ Queue q(b r0) {
        return r0.j;
    }

    static /* synthetic */ void r(b r0, String r1) {
        r0.z(r1);
    }

    private void s(String r3, int r4, long r5) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (this.j.isEmpty() == true) goto L8;
    L10:
        this.j.offer(new k(r5, r3, r4));
        return;
    L8:
        if (this.l == true) goto L10;
        z(r3);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.p2(Integer.valueOf(r4), Long.valueOf(r5));
    }

    private void t() {
        com.yy.hiyo.ktvtool.panel.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.Rc().b();
    L6:
        if (this.a.getContext() == null) goto L9;
        this.n.d(this.a.getContext());
        this.a.onDestroy();
        this.a = new com.yy.hiyo.ktvtool.model.c();
        return;
    }

    private void u(e0 r2) {
        com.yy.hiyo.ktvtool.list.musiclibrary.e r0 = new com.yy.hiyo.ktvtool.list.musiclibrary.e(r2, this);
        this.d = r0;
        this.b.d(r0.Rc());
        this.i.add(this.d);
    }

    private void v(YYFrameLayout r2, e0 r3) {
        com.yy.hiyo.ktvtool.panel.j r0 = new com.yy.hiyo.ktvtool.panel.j(r2, this, r3);
        this.c = r0;
        this.b.f(r0.Rc());
        if (this.c.Rc() == null) goto L5;
        this.c.Rc().o(this.o);
    L5:
        this.i.add(this.c);
    }

    private void w(com.yy.hiyo.ktvtool.base.common.f r2) {
        this.a.onCreate(r2);
    }

    private void x(e0 r2) {
        com.yy.hiyo.ktvtool.list.songlist.g r0 = new com.yy.hiyo.ktvtool.list.songlist.g(r2, this);
        this.e = r0;
        this.b.e(r0.Rc());
        this.i.add(this.e);
    }

    private void y() {
        com.yy.hiyo.ktvtool.room.a r0 = new com.yy.hiyo.ktvtool.room.a();
        this.f = r0;
        this.b.g(r0);
    }

    private void z(String r3) {
        com.yy.hiyo.ktvtool.panel.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.i5(r3, this.p);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public int B() {
        return 11;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ void C() {
        com.yy.hiyo.ktvtool.base.common.a.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ void D(long r1) {
        com.yy.hiyo.ktvtool.base.common.a.d(this, r1);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public boolean Q0(String r2, com.yy.hiyo.channel.cbase.module.ktv.a r3) {
        com.yy.hiyo.ktvtool.list.musiclibrary.c r0 = this.d;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.Q0(r2, r3);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void R0(@NonNull com.yy.hiyo.ktvtool.base.common.c r2) {
        this.h.add(r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void S0(com.yy.hiyo.ktvtool.base.callback.f r2) {
        com.yy.hiyo.ktvtool.panel.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.W6(r2);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    @NonNull
    public com.yy.hiyo.channel.cbase.module.ktv.room.b T0() {
        return b().a();
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void U0(String r1, int r2, long r3) {
        s(r1, r2, r3);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void V0(YYFrameLayout r4, e0 r5) {
        com.yy.base.featurelog.d.b("FTKTVBase", "打开ktv", new Object[0]);
        com.yy.hiyo.ktvtool.base.common.f r0 = new com.yy.hiyo.ktvtool.base.common.f();
        r0.c(this.g);
        w(r0);
        v(r4, r5);
        u(r5);
        x(r5);
        y();
        this.k = new com.yy.hiyo.ktvtool.model.d(this);
        this.n.b(r0);
        this.c.J0();
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void a() {
        com.yy.base.featurelog.d.b("FTKTVBase", "关闭ktv", new Object[0]);
        t();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b, com.yy.hiyo.ktvtool.base.inter.controller.b
    @NonNull
    public com.yy.hiyo.ktvtool.base.common.d b() {
        return this.a;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public /* synthetic */ void d(long r1) {
        com.yy.hiyo.ktvtool.base.common.a.c(this, r1);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void e(com.yy.hiyo.ktvtool.base.inter.operator.e.a r2) {
        com.yy.hiyo.ktvtool.base.inter.operator.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.e(r2);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public void f() {
        this.l = false;
        this.j.clear();
        com.yy.hiyo.ktvtool.model.d r0 = this.k;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    public RoomData g() {
        return this.g.h();
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    public List<View> getScrollViews() {
        com.yy.hiyo.ktvtool.panel.c r0 = this.c;
        if (r0 == null) goto L7;
        return r0.getScrollViews();
    L7:
        return Collections.EMPTY_LIST;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.controller.b
    @Nullable
    public View getSongLibView() {
        com.yy.hiyo.ktvtool.panel.c r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getSongLibView();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.b
    @NonNull
    public com.yy.hiyo.ktvtool.base.common.i h() {
        return this.b;
    }
}
