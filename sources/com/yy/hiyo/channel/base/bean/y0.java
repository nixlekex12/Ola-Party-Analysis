package com.yy.hiyo.channel.base.bean;

import biz.SimpleCardInfo;
import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.CardInfo;
import net.ihago.channel.srv.mgr.NewUserInfo;
import net.ihago.channel.srv.mgr.PotentialUser;
import net.ihago.channel.srv.mgr.WearingInfo;

/* JADX INFO: loaded from: classes6.dex */
public class y0 {
    private long a;
    private List<Long> b;
    private List<Long> c;
    private final androidx.collection.e<List<Integer>> d;
    private final androidx.collection.e<List<u1>> e;
    private final androidx.collection.e<Integer> f;
    private final androidx.collection.e<Long> g;

    public y0() {
        this.b = new ArrayList();
        this.d = new androidx.collection.e();
        this.e = new androidx.collection.e();
        this.f = new androidx.collection.e();
        this.g = new androidx.collection.e();
    }

    private List<u1> a(List<SimpleCardInfo> r10) {
        ArrayList r0 = new ArrayList();
        Iterator<SimpleCardInfo> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        SimpleCardInfo r1 = r11.next();
        r0.add(new u1(r1.card_type.intValue(), r1.level.intValue(), r1.name, r1.fid, r1.sub_type));
        goto L4
    L6:
        return r0;
    }

    public androidx.collection.e<Integer> b() {
        return this.f;
    }

    public List<Long> c() {
        return this.b;
    }

    public androidx.collection.e<Long> d() {
        return this.g;
    }

    public androidx.collection.e<List<u1>> e() {
        return this.e;
    }

    public List<Long> f() {
        List<Long> r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ArrayList(0);
    }

    public androidx.collection.e<List<Integer>> g() {
        return this.d;
    }

    public void h(List<NewUserInfo> r5) {
        Iterator<NewUserInfo> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        NewUserInfo r0 = r6.next();
        this.f.m(r0.uid.longValue(), r0.new_user_type);
        goto L4
    }

    public void i(long r1) {
        this.a = r1;
    }

    public void j(List<Long> r1) {
        this.b = r1;
    }

    public void k(List<PotentialUser> r5) {
        this.g.c();
        Iterator<PotentialUser> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        PotentialUser r0 = r6.next();
        this.g.m(r0.uid.longValue(), r0.contribution);
        goto L4
    }

    public void l(List<CardInfo> r5) {
        Iterator<CardInfo> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        CardInfo r0 = r6.next();
        this.e.m(r0.uid.longValue(), a(r0.cards));
        goto L4
    }

    public void m(List<Long> r1) {
        this.c = r1;
    }

    public void n(List<WearingInfo> r5) {
        Iterator<WearingInfo> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        WearingInfo r0 = r6.next();
        this.d.m(r0.uid.longValue(), r0.medal_ids);
        goto L4
    }

    public String toString() {
        String r1 = "";
        if (ChannelDefine.a == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("");
        r0.append(this.a);
    L6:
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("OnlineInfo{onlineTotalNum='");
        r0.append(this.a);
        r0.append('\'');
        r0.append(", onlineUids='");
        List<Long> r3 = this.b;
        if (r3 == null) goto L10;
        String r4 = r3.toString();
    L11:
        r0.append(r4);
        r0.append('\'');
        r0.append(", vipUids='");
        List<Long> r5 = this.c;
        if (r5 == null) goto L14;
        String r6 = r5.toString();
    L15:
        r0.append(r6);
        r0.append('\'');
        r0.append(", medalIds='");
        androidx.collection.e<List<Integer>> r7 = this.d;
        if (r7 == null) goto L18;
        r1 = r7.toString();
    L18:
        r0.append(r1);
        r0.append('\'');
        r0.append('}');
        goto L6
    L14:
        r6 = "";
        goto L15
    L10:
        r4 = "";
        goto L11
    }
}
