package com.yy.hiyo.channel.plugins.micup.bean;

import android.util.SparseArray;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.service.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    private int a;
    private int b;
    private e c;
    private final List<f> d;
    private final SparseArray<e> e;
    private final Map<Long, PlayerInfo> f;
    private Map<String, g> g;
    private Map<String, a> h;
    private j i;

    public c() {
        this.c = new e();
        this.d = new ArrayList();
        this.e = new SparseArray();
        this.f = new LinkedHashMap();
        this.g = new HashMap(10);
        this.h = new HashMap();
    }

    private void a(e r4, int r5) {
        if (r4.e() == null) goto L6;
        return;
    L6:
        if (this.d.isEmpty() == true) goto L14;
        if (r5 < 0) goto L14;
        if (r5 > 0) goto L10;
    L12:
        r4.l(this.d.get(r5 - 1));
        return;
    L10:
        if (this.d.size() >= r5) goto L12;
    L14:
        m.d("FTMicUpMicupDataContext", "song list empty or round is error,song list size:%d, round:%d", new Object[]{Integer.valueOf(this.d.size()), Integer.valueOf(r5)});
    }

    private e f(int r3) {
        if (this.c.b() != r3) goto L5;
        e r0 = this.c;
    L9:
        r0.i(r3);
        a(r0, r3);
        return r0;
    L5:
        r0 = this.e.get(r3);
        if (r0 != null) goto L8;
        r0 = new e();
        this.e.append(r3, r0);
    L8:
        this.c = r0;
        goto L9
    }

    public synchronized e b() {
        monitor-enter(this);
        e r0 = this.c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public PlayerInfo c(long r4) {
        Map<Long, PlayerInfo> r0 = this.f;
        monitor-enter(r0);
        PlayerInfo r1 = this.f.get(Long.valueOf(r4));     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new PlayerInfo();     // Catch: Throwable -> L9
        r1.setUid(r4);     // Catch: Throwable -> L9
        this.f.put(Long.valueOf(r4), r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    public List<PlayerInfo> d() {
        return new ArrayList(this.f.values());
    }

    public Map<String, g> e() {
        return this.g;
    }

    public Map<String, a> g() {
        return this.h;
    }

    public long h() {
        return this.c.g();
    }

    public List<f> i() {
        return this.d;
    }

    public int j() {
        return this.a;
    }

    public int k() {
        return this.b;
    }

    public j l() {
        return this.i;
    }

    public boolean m(long r2) {
        return !this.f.containsKey(Long.valueOf(r2));
    }

    public boolean n() {
        if (com.yy.appbase.account.b.n() != this.c.g()) goto L5;
        return true;
    L5:
        return false;
    }

    public synchronized void o(long r6, int r8) {
        monitor-enter(this);
        e r0 = f(r8);     // Catch: Throwable -> L6
        r0.h(c(r6));     // Catch: Throwable -> L6
        r0.n(r6);     // Catch: Throwable -> L6
        m.l("FTMicUpMicupDataContext", "setCurrentRoundUid uid:%d, round:%d, info:%s", new Object[]{Long.valueOf(r6), Integer.valueOf(r8), r0});     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void p(List<PlayerInfo> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isEmpty() == true) goto L26;
        Map<Long, PlayerInfo> r0 = this.f;
        monitor-enter(r0);
        HashMap r1 = new HashMap(this.f);     // Catch: Throwable -> L17
        this.f.clear();     // Catch: Throwable -> L17
        Iterator<PlayerInfo> r9 = r8.iterator();     // Catch: Throwable -> L17
    L9:
        if (r9.hasNext() == false) goto L15;
        PlayerInfo r2 = r9.next();     // Catch: Throwable -> L17
        PlayerInfo r3 = (PlayerInfo) r1.get(Long.valueOf(r2.getUid()));     // Catch: Throwable -> L17
        if (r3 != null) goto L13;
        r3 = c(r2.getUid());     // Catch: Throwable -> L17
    L14:
        r3.setLife(r2.getLife());     // Catch: Throwable -> L17
        r3.setIndex(r2.getIndex());     // Catch: Throwable -> L17
        r3.setSuccess(r2.getSuccess());     // Catch: Throwable -> L17
        r3.setTotal(r2.getTotal());     // Catch: Throwable -> L17
        r3.setScore(r2.getScore());     // Catch: Throwable -> L17
        r3.setNick(r2.getNick());     // Catch: Throwable -> L17
        r3.setAvatar(r2.getAvatar());     // Catch: Throwable -> L17
        goto L9
    L13:
        this.f.put(Long.valueOf(r2.getUid()), r3);     // Catch: Throwable -> L17
        goto L14
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public synchronized void q(List<f> r6) {
        monitor-enter(this);
        m.l("FTMicUpMicupDataContext", "set song list,info:%s", new Object[]{r6});     // Catch: Throwable -> L15
        this.d.clear();     // Catch: Throwable -> L15
        if (r6 == null) goto L7;
        this.d.addAll(r6);     // Catch: Throwable -> L15
    L7:
        if (this.c.e() == null) goto L9;
    L13:
        monitor-exit(this);
        return;
    L9:
        if (this.c.b() <= 0) goto L13;
        if (this.c.b() > this.d.size()) goto L13;
        m.l("FTMicUpMicupDataContext", "update current song info when list back!!!,songlist:%d, current round:%d", new Object[]{Integer.valueOf(this.d.size()), Integer.valueOf(this.c.b())});     // Catch: Throwable -> L15
        e r7 = this.c;     // Catch: Throwable -> L15
        r7.l(this.d.get(r7.b() - 1));     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public void r(int r1) {
        this.a = r1;
    }

    public void s(int r1) {
        this.b = r1;
    }

    public void t(j r1) {
        this.i = r1;
    }

    public String toString() {
        return "MicupDataContext{state=" + this.a + ", term=" + this.b + ", currentRoundInfo=" + this.c + ", songInfoList=" + this.d + ", cacheRoundInfo=" + this.e + '}';
    }

    public synchronized void u(int r6) {
        monitor-enter(this);
        m.l("FTMicUpMicupDataContext", "update new round, round:%d", new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L6
        e r7 = f(r6);     // Catch: Throwable -> L6
        this.c = r7;     // Catch: Throwable -> L6
        r7.k(0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void v(long r3, int r5, int r6, int r7, int r8, int r9) {
        Map<Long, PlayerInfo> r0 = this.f;
        monitor-enter(r0);
        PlayerInfo r1 = c(r3);     // Catch: Throwable -> L7
        r1.setUid(r3);     // Catch: Throwable -> L7
        r1.setLife(r5);     // Catch: Throwable -> L7
        r1.setScore(r6);     // Catch: Throwable -> L7
        r1.setSuccess(r7);     // Catch: Throwable -> L7
        r1.setIndex(r8);     // Catch: Throwable -> L7
        r1.setTotal(r9);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void w(int r11, int r12, long r13) {
        monitor-enter(this);
        e r0 = f(r12);     // Catch: Throwable -> L14
        if (r0.g() > 0) goto L6;
    L11:
        r0.n(r13);     // Catch: Throwable -> L14
        r0.h(c(r13));     // Catch: Throwable -> L14
        r0.k(r11);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L6:
        if (r0.g() == r13) goto L11;
        if (com.yy.base.g.f == false) goto L10;
        ToastUtils.q(com.yy.base.g.b, p1.p("这一局识别结果的uid和抢到这局的用户uid不一致！！！round:%d,pUid:%d, cUid:%d, state:%d", new Object[]{Integer.valueOf(r12), Long.valueOf(r0.g()), Long.valueOf(r13), Integer.valueOf(r11)}), 1);     // Catch: Throwable -> L14
        goto L11
    L10:
        m.d("FTMicUpMicupDataContext", "这一局识别结果的uid和抢到这局的用户uid不一致！！！round:%d,pUid:%d, cUid:%d, state:%d", new Object[]{Integer.valueOf(r12), Long.valueOf(r0.g()), Long.valueOf(r13), Integer.valueOf(r11)});     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }
}
