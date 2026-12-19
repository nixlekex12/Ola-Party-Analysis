package com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.config.opt.net.prevent.NetPreventDuplicateConfigItem;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.proto.preventduplicater.e;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import net.ihago.channel.srv.mgr.GetBannedStatusReq;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: Add missing generic type declarations: [REQ] */
    class a<REQ> implements com.yy.hiyo.proto.preventduplicater.c.f<REQ> {
        final /* synthetic */ com.yy.hiyo.proto.rpc.a a;

        a(com.yy.hiyo.proto.rpc.a r1) {
            this.a = r1;
        }

        /* JADX WARN: Incorrect types in method signature: (TREQ;TREQ;)Z */
        @Override // com.yy.hiyo.proto.preventduplicater.c.f
        public boolean a(AndroidMessage r9, AndroidMessage r10) {
            if (r9 == null) goto L8;
            if (r10 == null) goto L8;
            if (r9.equals(r10) == false) goto L8;
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
        L28:
            return r2;
        L11:
            if (g.f == false) goto L28;
            String r11 = r9.toString();
            String r12 = r10.toString();
            if (r11.length() > 0) goto L15;
            return false;
        L15:
            String[] r13 = r11.split(",");
            String[] r3 = r12.split(",");
            if (r13.length == r3.length) goto L18;
            return false;
        L18:
            int r4 = 0;
        L20:
            if (r4 >= r13.length) goto L27;
            if (p1.k(r13[r4], r3[r4]) == true) goto L26;
            if (r13[r4].replaceAll(" ", "").startsWith("seqid=") == true) goto L26;
            return false;
        L26:
            r4 = r4 + 1;
            goto L20
        L27:
            m.d("ProtoPreventDuplicater", "httpRpc find request just because seqid no equal:%s", new Object[]{r12});
        L8:
            r2 = false;
            goto L9
        }

        @Override // com.yy.hiyo.proto.preventduplicater.c.f
        public String h1() {
            com.yy.hiyo.proto.rpc.a r0 = this.a;
            if (r0 != null) goto L7;
            return "";
        L7:
            return r0.a;
        }

        @Override // com.yy.hiyo.proto.preventduplicater.c.f
        public String methodName() {
            com.yy.hiyo.proto.rpc.a r0 = this.a;
            if (r0 != null) goto L7;
            return "";
        L7:
            return r0.b();
        }
    }

    class b implements com.yy.hiyo.proto.preventduplicater.c.e {
        b() {
        }

        @Override // com.yy.hiyo.proto.preventduplicater.c.e
        public long a(@Nullable com.yy.hiyo.proto.callback.d r6, com.yy.hiyo.proto.preventduplicater.c.f r7) {
            NetPreventDuplicateConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.net.prevent.a.c(2, "", r7.h1(), r7.methodName());
            long r3 = 0;
            if (r0 != null) goto L5;
            if (r6 == null) goto L10;
            r3 = r6.j();
        L10:
            if (com.yy.base.utils.g.e() == false) goto L12;
            m.l("ProtoPreventDuplicateSender", "getCacheEffectiveTime:%s, method:%s, result:%d", new Object[]{r7.h1(), r7.methodName(), Long.valueOf(r3)});
        L12:
            return r3;
        L5:
            if (r0.swtichOn == false) goto L10;
            r3 = r0.cacheEffectiveTime;
            goto L10
        }

        @Override // com.yy.hiyo.proto.preventduplicater.c.e
        public void b(com.yy.hiyo.proto.preventduplicater.c r7, long r8, com.yy.hiyo.proto.preventduplicater.c.f r10, AndroidMessage r11, AndroidMessage r12) {
            if (r10 != null) goto L4;
            return;
        L4:
            if (p1.E(r10.h1()) == false) goto L7;
            return;
        L7:
            if (com.yy.base.utils.g.e() == false) goto L9;
        L11:
            boolean r9 = com.yy.appbase.unifyconfig.config.opt.net.prevent.a.e();
            if (r9 == false) goto L14;
            long r2 = SystemClock.uptimeMillis();
        L15:
            boolean r13 = r10.a(r11, r12);
            if (r9 == false) goto L18;
            long r4 = SystemClock.uptimeMillis();
        L19:
            if (r13 == true) goto L21;
            return;
        L21:
            if (r4 != 0) goto L23;
            r4 = SystemClock.uptimeMillis();
        L23:
            StatisContent r14 = new StatisContent();
            r14.h("act", "hagoperf");
            int r15 = (int) (r4 - r8);
            r14.f("ifield", r15);
            if (r9 == false) goto L26;
            r14.f("ifieldtwo", (int) (r4 - r2));
        L26:
            r14.h("sfield", "proto");
            r14.h("sfieldtwo", "maybeCanPrevent");
            r14.h("sfieldthree", r10.h1() + "_" + r10.methodName());
            r14.h("sfieldfour", String.valueOf(com.yy.appbase.account.b.n()));
            r14.h("perftype", "net_prevent_duplicate");
            i.M(r14);
            if (com.yy.base.utils.g.e() == false) goto L32;
            m.l("ProtoPreventDuplicateSender", "hit cache:0, uri:%s, cache is expired, cached timeLength:%d", new Object[]{r10.h1() + "_" + r10.methodName(), Integer.valueOf(r15)});
            return;
        L32:
            return;
        L18:
            r4 = 0;
            goto L19
        L14:
            r2 = 0;
            goto L15
        L9:
            if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.g() == true) goto L11;
        }

        @Override // com.yy.hiyo.proto.preventduplicater.c.e
        public void c(boolean r3, com.yy.hiyo.proto.preventduplicater.c.f r4, int r5, int r6, int r7) {
            if (r4 != null) goto L4;
        L36:
            Object[] r8 = new Object[0];
            if (r4 == null) goto L39;
            m.l("ProtoPreventDuplicateSender", "compare serviceName is null!", r8);
            return;
        L39:
            m.l("ProtoPreventDuplicateSender", "compare is null!", r8);
            return;
        L4:
            if (p1.E(r4.h1()) == true) goto L36;
            com.yy.appbase.util.i.a("ProtoRequestPrevent");
            if (r7 <= 80) goto L20;
            if (l.T == true) goto L20;
            if (com.yy.base.env.m.d == true) goto L20;
            if (com.yy.base.env.m.a == true) goto L20;
            if (com.yy.base.utils.g.e() == false) goto L20;
            throw new RuntimeException("maybe happen 死循环请求，短时间发送了80次同样的请求:" + r4.h1() + ", method:" + r4.methodName());
        L20:
            if (r7 <= 80) goto L27;
            if (com.yy.base.utils.g.e() == true) goto L27;
            if (com.yy.base.utils.network.g.E() == null) goto L27;
            com.yy.base.utils.network.g.E().b("Proto", r4.h1() + "_" + r4.methodName());
        L27:
            if (com.yy.base.utils.g.e() == false) goto L29;
        L31:
            StatisContent r9 = new StatisContent();
            r9.h("act", "hagoperf");
            r9.f("ifield", r3 ? 1 : 0);
            if (r7 <= 5) goto L34;
            r9.f("ifieldtwo", r7);
        L34:
            r9.h("sfield", "proto");
            r9.h("sfieldtwo", "prevent");
            r9.h("sfieldthree", r4.h1() + "_" + r4.methodName());
            r9.h("sfieldfour", String.valueOf(com.yy.appbase.account.b.n()));
            r9.h("sfieldfive", l.l());
            r9.h("perftype", "net_prevent_duplicate");
            i.M(r9);
            return;
        L29:
            if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.g() == true) goto L31;
        }
    }

    private static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> com.yy.hiyo.proto.preventduplicater.c.f<REQ> a(REQ r0, com.yy.hiyo.proto.rpc.a<REQ, RES> r1) {
        return new a(r1);
    }

    public static void b() {
        com.yy.hiyo.proto.preventduplicater.g.i(new b());
        com.yy.hiyo.proto.preventduplicater.g.h();
        e();
    }

    public static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> boolean c(String r3, REQ r4, com.yy.hiyo.proto.rpc.a<REQ, RES> r5, @Nullable com.yy.hiyo.proto.callback.d<RES> r6, boolean r7) {
        if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.d(2) == false) goto L5;
        NetPreventDuplicateConfigItem r8 = com.yy.appbase.unifyconfig.config.opt.net.prevent.a.c(2, "", r5.a, r5.b());
        if (r6 == null) goto L14;
        if (r6.j() != Long.MIN_VALUE) goto L14;
        return false;
    L14:
        if (r8 != null) goto L16;
        if (r6 != null) goto L20;
    L18:
        long r0 = 0;
    L22:
        if (r0 > 0) goto L24;
        return false;
    L24:
        return true;
    L20:
        r0 = r6.j();
        goto L22
    L16:
        if (r8.swtichOn == false) goto L18;
        r0 = r8.cacheEffectiveTime;
        goto L22
    L5:
        if (com.yy.base.utils.g.e() == false) goto L7;
        m.l("ProtoPreventDuplicateSender", "PreventDuplicate switch is false!", new Object[0]);
    L7:
        return false;
    }

    public static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void d(String r7, REQ r8, com.yy.hiyo.proto.rpc.a<REQ, RES> r9, @Nullable com.yy.hiyo.proto.callback.d<RES> r10, boolean r11, e r12) {
        if (r11 == false) goto L4;
        com.yy.hiyo.proto.preventduplicater.c r0 = com.yy.hiyo.proto.preventduplicater.g.d(r8.getClass());
    L5:
        r0.N(r7, r8, r9, r10, a(r8, r9), r12);
        return;
    L4:
        r0 = com.yy.hiyo.proto.preventduplicater.g.c(r8.getClass());
        goto L5
    }

    static void e() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        r0.add(808080);
        GetBannedStatusReq r2 = new GetBannedStatusReq.Builder().cid("1111").uids(r0).build();
        GetBannedStatusReq r1 = new GetBannedStatusReq.Builder().cid("2222").uids(r0).build();
        ArrayList r3 = new ArrayList();
        r3.add(808080);
        r3.add(808080);
        GetBannedStatusReq r4 = new GetBannedStatusReq.Builder().cid("2222").uids(r3).build();
        if (r2.equals(r1) == true) goto L13;
        if (r4.equals(r1) == true) goto L11;
        return;
    L11:
        throw new RuntimeException("happen error!");
    L13:
        throw new RuntimeException("happen error!");
    }
}
