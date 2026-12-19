package com.yy.hiyo.channel.base.db;

import com.yy.base.env.l;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public List<BaseImMsg> a;
    public int b;
    public String c;
    public String d;
    public String e;
    public long f;
    public boolean g;
    public v0.h h;

    public a() {
    }

    public static boolean c(long r2, int r4) {
        long r0 = r4;
        if (r2 != r0) goto L5;
    L8:
        return true;
    L5:
        if ((r2 & r0) > 0) goto L8;
        return false;
    }

    public void a(v0.h r9, List<BaseImMsg> r10, v0.h r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.size() <= 0) goto L72;
        if (r11 != null) goto L8;
        return;
    L8:
        if (this.a != null) goto L10;
        this.a = new ArrayList();
    L10:
        v0.h r0 = this.h;
        if (r0 != null) goto L13;
    L14:
        this.h = r11;
        ArrayList r12 = new ArrayList(1);
        ArrayList r1 = new ArrayList(1);
        Iterator<BaseImMsg> r2 = r10.iterator();
    L16:
        if (r2.hasNext() == false) goto L45;
        BaseImMsg r3 = r2.next();
        if (r9 == null) goto L33;
        if (r9.b() <= 0) goto L33;
        if (d(r3.getMsgId()) != null) goto L43;
        Iterator<BaseImMsg> r4 = r10.iterator();
    L27:
        if (r4.hasNext() == false) goto L16;
        BaseImMsg r5 = r4.next();
        if (r5 == r3) goto L27;
        if (p1.k(r5.getMsgId(), r3.getMsgId()) == false) goto L27;
    L43:
        r12.add(r3);
    L33:
        BaseImMsg r6 = d(r3.getMsgId());
        if (r6 == null) goto L36;
        r1.add(r6);
    L36:
        Iterator<BaseImMsg> r7 = r10.iterator();
    L38:
        if (r7.hasNext() == false) goto L16;
        BaseImMsg r8 = r7.next();
        if (r8 == r3) goto L38;
        if (p1.k(r8.getMsgId(), r3.getMsgId()) == false) goto L38;
    L45:
        if (r1.size() <= 0) goto L48;
        this.a.removeAll(r1);
    L48:
        if (r12.size() <= 0) goto L50;
        r10.removeAll(r12);
    L50:
        this.a.addAll(0, r10);
        return;
    L13:
        if (r0.b() > r11.b()) goto L14;
        return;
    }

    public void b(BaseImMsg r2) {
        if (this.a != null) goto L5;
        this.a = new ArrayList();
    L5:
        this.a.add(r2);
        if (this.a.size() <= 500) goto L9;
        this.a.remove(0);
        return;
    }

    public BaseImMsg d(String r5) {
        if (p1.E(r5) == false) goto L5;
        return null;
    L5:
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L8;
    L15:
        return null;
    L8:
        if (r0.size() <= 0) goto L15;
        Iterator<BaseImMsg> r1 = this.a.iterator();
    L11:
        if (r1.hasNext() == false) goto L15;
        BaseImMsg r2 = r1.next();
        if (p1.k(r2.getMsgId(), r5) == false) goto L11;
        return r2;
    }

    public BaseImMsg e(String r4, int r5) {
        if (p1.E(r4) == false) goto L5;
        return null;
    L5:
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L8;
    L18:
        return null;
    L8:
        if (r0.size() <= 0) goto L18;
        int r1 = this.a.size() - r5;
        if (r1 >= 0) goto L13;
        r1 = 0;
    L13:
        if (r1 >= this.a.size()) goto L18;
        BaseImMsg r6 = this.a.get(r1);
        if (p1.k(r6.getMsgId(), r4) == true) goto L16;
        r1 = r1 + 1;
        goto L13
    L16:
        return r6;
    }

    public BaseImMsg f(String r4, int r5) {
        if (p1.E(r4) == false) goto L5;
        return null;
    L5:
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L8;
    L18:
        return null;
    L8:
        if (r0.size() <= 0) goto L18;
        int r1 = this.a.size() - r5;
        if (r1 >= 0) goto L13;
        r1 = 0;
    L13:
        if (r1 >= this.a.size()) goto L18;
        BaseImMsg r6 = this.a.get(r1);
        if (p1.k(r6.getCseq(), r4) == true) goto L16;
        r1 = r1 + 1;
        goto L13
    L16:
        return r6;
    }

    public BaseImMsg g(BaseImMsg r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        List<BaseImMsg> r1 = this.a;
        if (r1 != null) goto L8;
    L14:
        return null;
    L8:
        if (r1.size() <= 0) goto L14;
        int r4 = this.a.indexOf(r3);
        if (r4 < 1) goto L14;
        return this.a.get(r4 - 1);
    }

    public List<BaseImMsg> h() {
        return this.a;
    }

    public BaseImMsg i() {
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() <= 0) goto L10;
        List<BaseImMsg> r1 = this.a;
        return r1.get(r1.size() - 1);
    L10:
        return null;
    }

    public String j() {
        BaseImMsg r0 = i();
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getMsgId();
    }

    public BaseImMsg k() {
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() <= 0) goto L20;
        int r1 = this.a.size() - 1;
    L7:
        if (r1 < 0) goto L21;
        BaseImMsg r2 = this.a.get(r1);
        if (r2 == null) goto L13;
        if (c(r2.getFlags(), 2) == true) goto L13;
        return r2;
    L13:
        r1 = r1 - 1;
        goto L7
    L21:
        return null;
    L20:
        return null;
    }

    public boolean l(String r9, String r10) {
        if (p1.E(r9) == false) goto L5;
        return false;
    L5:
        if (p1.E(r10) == true) goto L50;
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L10;
        return false;
    L10:
        if (r0.size() <= 0) goto L51;
        List<BaseImMsg> r1 = this.a;
        int r2 = Integer.MAX_VALUE;
        int r3 = -1;
        if (r1 != null) goto L15;
    L37:
        if (r3 >= r2) goto L49;
        return true;
    L49:
        return false;
    L15:
        if (r1.size() <= 0) goto L37;
        int r4 = 0;
        int r5 = -1;
        int r6 = Integer.MAX_VALUE;
    L18:
        if (r4 >= this.a.size()) goto L35;
        BaseImMsg r7 = this.a.get(r4);
        if (r5 != (-1)) goto L27;
        if (r7 == null) goto L27;
        if (p1.k(r7.getMsgId(), r9) == false) goto L27;
        if (r6 != Integer.MAX_VALUE) goto L25;
        r5 = r4;
        goto L27
    L25:
        r3 = r4;
    L36:
        r2 = r6;
    L27:
        if (r6 != Integer.MAX_VALUE) goto L34;
        if (r7 == null) goto L34;
        if (p1.k(r7.getMsgId(), r10) == false) goto L34;
        if (r5 != (-1)) goto L32;
        r6 = r4;
        goto L34
    L32:
        r2 = r4;
        r3 = r5;
    L34:
        r4 = r4 + 1;
        goto L18
    L35:
        r3 = r5;
        goto L36
    L51:
        return false;
    L50:
        return false;
    }

    public void m() {
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 500) goto L9;
        List<BaseImMsg> r1 = this.a;
        this.a = r1.subList(r1.size() - 500, this.a.size());
        return;
    }

    public void n(BaseImMsg r2) {
        List<BaseImMsg> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L9;
        this.a.remove(r2);
        return;
    }

    public String toString() {
        String r1 = "";
        if (l.E() == true) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("ChannelMsgData{lastReadMsgId='");
        r0.append(this.c);
        r0.append('\'');
        r0.append("unreadNum='");
        r0.append(this.f);
        r0.append('\'');
        r0.append("lastMsgId='");
        r0.append(this.d);
        r0.append('\'');
        r0.append("lastNotHiidenMsgId='");
        r0.append(this.e);
        r0.append('\'');
        r0.append("totalMsgNum='");
        r0.append(this.b);
        r0.append('\'');
        r0.append("inPage='");
        r0.append(this.g);
        r0.append('\'');
        r0.append("msgs='");
        List<BaseImMsg> r3 = this.a;
        if (r3 == null) goto L8;
        r1 = r3.toString();
    L8:
        r0.append(r1);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    }
}
