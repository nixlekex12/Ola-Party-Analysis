package com.yy.hiyo.game.service.bean;

import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class l extends a {
    private GameInfo a;
    private int b;
    private String c;
    private String d;
    private int e;
    private long f;
    private String g;
    private String h;
    private List<TeamUserInfo> i;
    private String j;
    private boolean k;
    private boolean l;
    private boolean m;
    private int n;
    private boolean o;
    private Object p;

    public l(GameContextDef$JoinFrom r1) {
        super(r1);
        this.b = -1;
        this.l = true;
    }

    public void A(String r1) {
        this.c = r1;
    }

    public void B(List<TeamUserInfo> r1) {
        this.i = r1;
    }

    public void C(String r1) {
        this.j = r1;
    }

    public void D(boolean r1) {
        this.l = r1;
    }

    public String a() {
        return this.g;
    }

    public String b() {
        return this.h;
    }

    public Object c() {
        return this.p;
    }

    public int d() {
        return this.n;
    }

    public long e() {
        return this.f;
    }

    public int f() {
        return this.b;
    }

    public String g() {
        return this.d;
    }

    public GameInfo getGameInfo() {
        return this.a;
    }

    public int h() {
        return this.e;
    }

    public String i() {
        return this.c;
    }

    public List<TeamUserInfo> j() {
        return this.i;
    }

    public String k() {
        return this.j;
    }

    public boolean l() {
        return this.m;
    }

    public boolean m() {
        return this.k;
    }

    public boolean n() {
        return this.o;
    }

    public boolean o() {
        return this.l;
    }

    public void p(boolean r1) {
        this.m = r1;
    }

    public void q(boolean r1) {
        this.k = r1;
    }

    public void r(String r1) {
        this.g = r1;
    }

    public void s(String r1) {
        this.h = r1;
    }

    public void setGameInfo(GameInfo r1) {
        this.a = r1;
    }

    public void t(Object r1) {
        this.p = r1;
    }

    public String toString() {
        return "GameTeamMatchContext {teamId = " + this.c + "roomId = " + this.d + "seatNumber = " + this.e + "channelId = " + this.g + "channelName = " + this.h + "}";
    }

    public void u(int r1) {
        this.n = r1;
    }

    public void v(boolean r1) {
        this.o = r1;
    }

    public void w(long r1) {
        this.f = r1;
    }

    public void x(int r1) {
        this.b = r1;
    }

    public void y(String r1) {
        this.d = r1;
    }

    public void z(int r1) {
        this.e = r1;
    }
}
