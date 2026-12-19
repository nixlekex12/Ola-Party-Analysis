package com.yy.hiyo.channel.component.invite.base;

import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.g;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public long a;
    public long b;
    public UserInfoKS c;
    public boolean d;
    public int e;

    @InviteStatus
    public int f;
    public int g;
    public boolean h;
    public List<h0> i;
    public List<e2> j;
    public int k;
    public boolean l;
    public int m;

    @Nullable
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public long t;
    public int u;

    @Nullable
    public String v;
    public int w;
    public boolean x;

    public b() {
    }

    public b(long r1, int r3, boolean r4) {
        this.a = r1;
        this.m = r3;
        this.l = r4;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L37:
        return false;
    L8:
        if (getClass() != r8.getClass()) goto L37;
        b r9 = (b) r8;
        if (this.a == r9.a) goto L13;
    L35:
        return false;
    L13:
        if (this.b != r9.b) goto L35;
        if (this.d != r9.d) goto L35;
        if (this.e != r9.e) goto L35;
        if (this.f != r9.f) goto L35;
        if (this.g != r9.g) goto L35;
        if (this.h != r9.h) goto L35;
        if (this.k != r9.k) goto L35;
        if (this.o != r9.o) goto L35;
        if (this.p != r9.p) goto L35;
        if (this.q != r9.q) goto L35;
        if (this.r != r9.r) goto L35;
        return true;
    }

    public String toString() {
        if (g.e() == true) goto L7;
        return String.valueOf(this.a);
    L7:
        return "OnlineBean{uid=" + this.a + ", ownerId=" + this.b + ", userInfo=" + this.c + ", isVipSeat=" + this.d + ", nickColor=" + this.e + ", inivteStatus=" + this.f + ", roleType=" + this.g + ", isMember=" + this.h + ", wearingInfos=" + this.i + ", pluginMode=" + this.k + ", isShowInvite=" + this.o + ", isSeated=" + this.p + ", isInvited=" + this.q + ", isAnchor=" + this.r + '}';
    }
}
