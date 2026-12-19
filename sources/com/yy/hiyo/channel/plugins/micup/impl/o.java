package com.yy.hiyo.channel.plugins.micup.impl;

import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo;
import com.yy.hiyo.channel.plugins.micup.bean.SeatUser;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class o extends com.yy.hiyo.channel.plugins.micup.base.a implements com.yy.hiyo.channel.plugins.micup.interfaces.n, ViewTreeObserver.OnGlobalLayoutListener {
    private final androidx.collection.e<SeatUser> j;
    private RecyclerView k;
    private com.yy.hiyo.channel.plugins.micup.l l;
    private e m;
    private com.yy.hiyo.channel.plugins.micup.interfaces.h n;
    private d o;

    class a implements com.yy.hiyo.channel.plugins.micup.interfaces.h {
        final /* synthetic */ o a;

        a(o r1) {
            this.a = r1;
        }

        private void g() {
            SeatUser r1 = null;
            SeatUser r2 = null;
            int r3 = 0;
        L4:
            if (r3 >= o.t(this.a).q()) goto L18;
            SeatUser r4 = (SeatUser) o.t(this.a).r(r3);
            if (r4.isFirst() == false) goto L9;
            r1 = r4;
        L16:
            r3 = r3 + 1;
            goto L4
        L9:
            if (r4.playerInfo.getScore() <= 0) goto L16;
            if (r2 != null) goto L14;
        L15:
            r2 = r4;
            goto L16
        L14:
            if (r4.playerInfo.getScore() <= r2.playerInfo.getScore()) goto L16;
        L18:
            if (r1 != null) goto L21;
            if (r2 == null) goto L21;
        L20:
            r2.setFirst(true);
            return;
        L21:
            if (r1 == null) goto L32;
            if (r2 != null) goto L24;
            return;
        L24:
            if (r2.playerInfo.getScore() <= r1.playerInfo.getScore()) goto L34;
            r1.setFirst(false);
            goto L20
        L34:
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void a(com.yy.hiyo.channel.plugins.micup.bean.e r5) {
            this.a.w();
            int r1 = 2;
            if (r5.d() != 2) goto L5;
        L4:
            this.a.z(r5.g(), r1);
        L12:
            g();
            return;
        L5:
            r1 = 3;
            if (r5.d() != 3) goto L12;
            long r2 = r5.g();
            PlayerInfo r0 = this.a.p().c(r2);
            if (r0 == null) goto L4;
            if (r0.getLife() > 0) goto L4;
            this.a.z(r5.g(), 4);
            goto L12
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void b(int r1) {
            this.a.w();
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void c(List<PlayerInfo> r1, int r2, String r3) {
            o r4 = this.a;
            r4.y(r4.p().d());
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void d(int r1, int r2) {
            this.a.w();
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.plugins.micup.interfaces.g.a(this);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void f(long r1, int r3, String r4, String r5) {
            this.a.w();
            this.a.z(r1, 1);
        }
    }

    class b implements Comparator<PlayerInfo> {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        public int a(PlayerInfo r1, PlayerInfo r2) {
            return Integer.compare(r1.getIndex(), r2.getIndex());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(PlayerInfo r1, PlayerInfo r2) {
            return a(r1, r2);
        }
    }

    class c implements Runnable {
        final /* synthetic */ o a;

        c(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.u(this.a);
        }
    }

    private static class d implements ViewTreeObserver.OnGlobalLayoutListener {
        private WeakReference<ViewTreeObserver.OnGlobalLayoutListener> a;

        public d(ViewTreeObserver.OnGlobalLayoutListener r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            WeakReference<ViewTreeObserver.OnGlobalLayoutListener> r0 = this.a;
            if (r0 == null) goto L8;
            ViewTreeObserver.OnGlobalLayoutListener r1 = r0.get();
            if (r1 == null) goto L9;
            r1.onGlobalLayout();
            return;
        L9:
            return;
        }
    }

    public interface e {
        void a(SeatUser r1);
    }

    public o(RoomData r1, com.yy.hiyo.channel.plugins.micup.bean.c r2) {
        super(r1, r2);
        this.j = new androidx.collection.e();
        this.n = new a(this);
        this.o = new d(this);
    }

    static /* synthetic */ androidx.collection.e t(o r0) {
        return r0.j;
    }

    static /* synthetic */ void u(o r0) {
        r0.x();
    }

    private void v() {
        RecyclerView r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getViewTreeObserver() != null) goto L7;
        return;
    L7:
        if (this.o == null) goto L12;
        this.k.getViewTreeObserver().removeOnGlobalLayoutListener(this.o);
        return;
    }

    private void x() {
        RecyclerView r0 = this.k;
        if (r0 == null) goto L20;
        RecyclerView.m r1 = r0.getLayoutManager();
        HashMap r2 = new HashMap();
        int r3 = r1.getChildCount();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L12;
        int[] r6 = new int[2];
        View r7 = r1.getChildAt(r4);
        RecyclerView.a0 r8 = this.k.getChildViewHolder(r7);
        if ((r8 instanceof com.yy.hiyo.channel.plugins.micup.m) == false) goto L10;
        com.yy.hiyo.channel.plugins.micup.m r9 = (com.yy.hiyo.channel.plugins.micup.m) r8;
        RecycleImageView r10 = r9.v();
        r10.getLocationOnScreen(r6);
        int r11 = r10.getWidth();
        int r12 = r10.getHeight();
        com.yy.weight.f.a.b(r6);
        r6[0] = r6[0] + (r11 / 2);
        r6[1] = r6[1] + (r12 / 2);
        r2.put(Long.valueOf(r9.w().playerInfo.getUid()), new Point(r6[0], r6[1]));
    L10:
        r4 = r4 + 1;
        goto L6
    L12:
        if (r2.isEmpty() == false) goto L14;
        return;
    L14:
        if (this.g == null) goto L22;
        HashMap r5 = new HashMap();
        r5.put("seat", r2);
        this.g.X5(2, r5);
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.base.a, com.yy.hiyo.channel.plugins.micup.interfaces.c
    public void a(int r2) {
        super.a(r2);
        if (r2 != 0) goto L7;
        this.j.c();
        com.yy.hiyo.channel.plugins.micup.interfaces.j r3 = this.g;
        if (r3 == null) goto L7;
        r3.i6(this.n);
    L7:
        com.yy.hiyo.channel.plugins.micup.l r4 = this.l;
        if (r4 == null) goto L10;
        r4.destroy();
        this.l = null;
    L10:
        v();
        this.o = null;
        this.k = null;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.n
    public void d(e r2) {
        this.m = r2;
        com.yy.hiyo.channel.plugins.micup.l r0 = this.l;
        if (r0 == null) goto L6;
        r0.w(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.base.a, com.yy.hiyo.channel.plugins.micup.interfaces.c
    public void e(com.yy.hiyo.channel.plugins.micup.interfaces.j r3, com.yy.hiyo.mvp.base.h r4) {
        super.e(r3, r4);
        com.yy.base.logger.m.l("FTMicUpSeatManager", "oncreate", new Object[0]);
        r3.T4(this.n);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.n
    public void l(YYFrameLayout r4) {
        RecyclerView r5 = (RecyclerView) LayoutInflater.from(o()).inflate(R.layout.layout_micup_seat_channel, r4).findViewById(R.id.rv_seat);
        this.k = r5;
        r5.setLayoutManager(new LinearLayoutManager(o(), 0, false));
        com.yy.hiyo.channel.plugins.micup.l r6 = new com.yy.hiyo.channel.plugins.micup.l();
        this.l = r6;
        this.k.setAdapter(r6);
        d(this.m);
        if (p().d() == null) goto L6;
        y(p().d());
        return;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        x();
    }

    public void w() {
        int r1 = 0;
    L4:
        if (r1 >= this.j.q()) goto L11;
        SeatUser r2 = this.j.r(r1);
        if (r2 == null) goto L10;
        if (r2.getState() == 4) goto L10;
        r2.setState(0);
    L10:
        r1 = r1 + 1;
        goto L4
    }

    public void y(List<PlayerInfo> r13) {
        if (r13 != null) goto L5;
    L45:
        com.yy.base.logger.m.d("FTMicUpSeatManager", "seat user empty!!!", new Object[0]);
        return;
    L5:
        if (r13.isEmpty() == true) goto L45;
        ArrayList r1 = new ArrayList(r13);
        long r2 = ((PlayerInfo) r1.get(0)).getUid();
        Collections.sort(r1, new b(this));
        ArrayList r14 = new ArrayList();
        ArrayList r4 = new ArrayList();
        Iterator r3 = r1.iterator();
        int r5 = 0;
    L9:
        if (r3.hasNext() == false) goto L35;
        PlayerInfo r6 = (PlayerInfo) r3.next();
        if (r6 == null) goto L33;
        if (r6.getUid() <= 0) goto L33;
        long r7 = r6.getUid();
        androidx.collection.e<SeatUser> r9 = this.j;
        monitor-enter(r9);
        SeatUser r10 = this.j.i(r7);     // Catch: Throwable -> L30
        if (r10 != null) goto L19;
        r10 = new SeatUser(r6);     // Catch: Throwable -> L30
        r10.setIndex(r5);     // Catch: Throwable -> L30
        r10.userInfoKS = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r7);     // Catch: Throwable -> L30
        this.j.m(r7, r10);     // Catch: Throwable -> L30
        r4.add(Long.valueOf(r7));     // Catch: Throwable -> L30
    L19:
        monitor-exit(r9);     // Catch: Throwable -> L30
        r5 = r5 + 1;
        if (r6.getLife() != 0) goto L24;
        r10.setState(4);
    L24:
        if (r2 == r7) goto L26;
    L28:
        r10.setFirst(false);
    L29:
        r14.add(r10);
        goto L9
    L26:
        if (r10.playerInfo.getScore() <= 0) goto L28;
        r10.setFirst(true);
    L30:
        th = move-exception;
        throw th;
    L33:
        com.yy.base.logger.m.d("FTMicUpSeatManager", "error input!!!play info null or uid error", new Object[0]);
        goto L9
    L35:
        if (r4.isEmpty() == true) goto L37;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r4, null);
    L37:
        com.yy.hiyo.channel.plugins.micup.l r0 = this.l;
        if (r0 == null) goto L41;
        r0.x(r14);
    L41:
        if (this.k != null) goto L43;
        return;
    L43:
        v();
        this.k.getViewTreeObserver().addOnGlobalLayoutListener(this.o);
        this.k.post(new c(this));
    }

    public void z(long r2, int r4) {
        SeatUser r0 = this.j.i(r2);
        if (r0 == null) goto L5;
        r0.setState(r4);
        return;
    L5:
        com.yy.base.logger.m.d("FTMicUpSeatManager", "user not in list !!! uid:%d", new Object[]{Long.valueOf(r2)});
    }
}
