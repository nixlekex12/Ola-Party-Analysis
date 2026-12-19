package com.yy.hiyo.wallet.base.revenue.gift.param;

import com.yy.appbase.kvo.UserInfoKS;
import net.ihago.uinfo.api.uinfo.ESexType;

/* JADX INFO: loaded from: classes9.dex */
public class b implements Cloneable {
    private int a;
    private int b;
    private boolean c;
    private boolean d;
    private boolean f;
    private UserInfoKS g;
    private int h;

    public b() {
        this.h = ESexType.ESTUnknown.getValue();
    }

    public int b() {
        return this.h;
    }

    public UserInfoKS c() {
        return this.g;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public int e() {
        return this.b;
    }

    public boolean f() {
        return this.f;
    }

    public boolean g() {
        return this.c;
    }

    public int getIndex() {
        return this.a;
    }

    public boolean h() {
        return this.d;
    }

    public void i(boolean r1) {
        this.f = r1;
    }

    public void j(int r1) {
        this.a = r1;
    }

    public void k(boolean r1) {
        this.c = r1;
    }

    public void l(boolean r1) {
        this.d = r1;
    }

    public void m(int r1) {
        this.h = r1;
    }

    public void n(UserInfoKS r1) {
        this.g = r1;
    }

    public void o(int r1) {
        this.b = r1;
    }

    public long p() {
        UserInfoKS r0 = this.g;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.uid;
    }
}
