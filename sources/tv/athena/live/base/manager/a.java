package tv.athena.live.base.manager;

import androidx.lifecycle.t;
import androidx.lifecycle.u;
import tv.athena.live.utils.r;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    private t<Long> a;
    private t<Long> b;
    private t<Long> c;
    private String d;
    private t<String> e;
    private t<Boolean> f;

    public a() {
        this.a = new r();
        this.b = new r();
        this.c = new r();
        this.d = null;
        this.e = new r();
        this.f = new r();
    }

    public Boolean a() {
        return this.f.f();
    }

    public Long b() {
        if (this.c.f() != null) goto L7;
        return 0L;
    L7:
        return this.c.f();
    }

    public long c() {
        if (this.b.f() != null) goto L7;
        return 0;
    L7:
        return this.b.f().longValue();
    }

    public Long d() {
        return this.a.f();
    }

    public String e() {
        return this.e.f();
    }

    public void f(u<Boolean> r2) {
        this.f.k(r2);
    }

    public void g(u<Long> r2) {
        this.a.k(r2);
    }

    public void h(u<String> r2) {
        this.e.k(r2);
    }

    public void i(u<Boolean> r2) {
        this.f.o(r2);
    }

    public void j(u<String> r2) {
        this.e.o(r2);
    }

    public void k(u<Long> r2) {
        this.a.o(r2);
    }

    public void l() {
        this.a.n(-1L);
        this.b.n(-1L);
        this.c.n(-1L);
        this.d = null;
        this.e.n("");
        this.f.n(Boolean.FALSE);
    }

    public void m(Boolean r3) {
        tv.athena.live.utils.a.f("CommonViewModel", "setHasRegisterBroadcastByStreamRoomId " + r3);
        this.f.q(r3);
    }

    public a n(long r3) {
        tv.athena.live.utils.a.f("CommonViewModel", "setMyUid " + r3);
        this.c.q(Long.valueOf(r3));
        return this;
    }

    public a o(Long r3) {
        tv.athena.live.utils.a.f("CommonViewModel", "setRoomOwnerUid " + r3);
        this.b.q(r3);
        return this;
    }

    public a p(long r3) {
        tv.athena.live.utils.a.f("CommonViewModel", "setSid " + r3);
        this.a.q(Long.valueOf(r3));
        return this;
    }

    public void q(String r2) {
        this.e.q(r2);
    }
}
