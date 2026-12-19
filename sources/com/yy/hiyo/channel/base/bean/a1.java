package com.yy.hiyo.channel.base.bean;

import java.util.List;
import net.ihago.channel.srv.mgr.MemberWithStatus;

/* JADX INFO: loaded from: classes6.dex */
public class a1 {
    private long a;
    private List<MemberWithStatus> b;
    private List<MemberWithStatus> c;
    private List<MemberWithStatus> d;

    public a1() {
    }

    public List<MemberWithStatus> a() {
        return this.d;
    }

    public List<MemberWithStatus> b() {
        return this.c;
    }

    public long c() {
        return this.a;
    }

    public List<MemberWithStatus> d() {
        return this.b;
    }

    public void e(List<MemberWithStatus> r1) {
        this.d = r1;
    }

    public void f(List<MemberWithStatus> r1) {
        this.c = r1;
    }

    public void g(long r1) {
        this.a = r1;
    }

    public void h(List<MemberWithStatus> r1) {
        this.b = r1;
    }
}
