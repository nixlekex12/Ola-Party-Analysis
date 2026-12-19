package com.yy.im.cim;

import biz.IMSecType;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    private static CIMProxy.f0 a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ CInterregion b;
        final /* synthetic */ CIMProxy.n c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean f;
        final /* synthetic */ v0.d g;

        a(String r1, CInterregion r2, CIMProxy.n r3, int r4, boolean r5, v0.d r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        public static /* synthetic */ void a(String r0, CInterregion r1, long r2, CIMProxy.n r4, int r5, boolean r6, v0.d r7, CIMProxy.State r8, CIMProxy.State r9) {
            b(r0, r1, r2, r4, r5, r6, r7, r8, r9);
        }

        private static /* synthetic */ void b(String r0, CInterregion r1, long r2, CIMProxy.n r4, int r5, boolean r6, v0.d r7, CIMProxy.State r8, CIMProxy.State r9) {
            if (r9 != CIMProxy.State.Opened) goto L8;
            h.a(r0, r1, r2, r4, r5, r6, r7);
            if (h.b() == null) goto L9;
            CIMProxy.j(h.b());
            h.c(null);
            return;
        L9:
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            CRC32 r0 = new CRC32();
            r0.update(this.a.getBytes());
            final long r5 = r0.getValue();
            if (CIMProxy.e() != CIMProxy.State.Opened) goto L5;
            com.yy.base.logger.m.l("CIMMsgRequest", "HMR state opened", new Object[0]);
            h.a(this.a, this.b, r5, this.c, this.d, this.f, this.g);
            return;
        L5:
            com.yy.base.logger.m.l("CIMMsgRequest", "HMR state not opened, listener", new Object[0]);
            if (h.b() == null) goto L8;
            CIMProxy.j(h.b());
            h.c(null);
        L8:
            final String r3 = this.a;
            final CInterregion r4 = this.b;
            final CIMProxy.n r7 = this.c;
            final int r8 = this.d;
            final boolean r9 = this.f;
            final v0.d r10 = this.g;
            h.c(new g(r3, r4, r5, r7, r8, r9, r10));
            CIMProxy.a(h.b());
        }
    }

    class b implements CIMProxy.f<CIMProxy.b0> {
        final /* synthetic */ String a;
        final /* synthetic */ CInterregion b;
        final /* synthetic */ long c;
        final /* synthetic */ CIMProxy.n d;
        final /* synthetic */ int e;
        final /* synthetic */ v0.d f;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ CIMProxy.n b;
            final /* synthetic */ CIMProxy.b0 c;
            final /* synthetic */ b d;

            /* JADX INFO: renamed from: com.yy.im.cim.h$b$a$a, reason: collision with other inner class name */
            class RunnableC2559a implements Runnable {
                final /* synthetic */ ArrayList a;
                final /* synthetic */ a b;

                RunnableC2559a(a r1, ArrayList r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.b;
                    if (r0.d.f == null) goto L9;
                    v0.h r1 = null;
                    CIMProxy.n r2 = r0.b;
                    if (r2 == null) goto L7;
                    r1 = new v0.h(r2.n(), this.b.b.o(), this.b.b);
                L7:
                    v0.h r9 = r1;
                    a r3 = this.b;
                    b r4 = r3.d;
                    r4.f.a(r4.a, r3.c.a(), this.b.c.c(), r9, this.a);
                L9:
                    if (this.a.size() != 1) goto L20;
                    CIMProxy.b0 r5 = this.b.c;
                    if (r5 != null) goto L13;
                    return;
                L13:
                    if (r5.a() == false) goto L15;
                    return;
                L15:
                    if (this.b.c.c() == true) goto L17;
                    return;
                L17:
                    if (((BaseImMsg) this.a.get(0)).isValid() == true) goto L24;
                    a r6 = this.b;
                    b r7 = r6.d;
                    h.a(r7.a, r7.b, r7.c, r6.b, r7.e, r6.c.c(), this.b.d.f);
                    return;
                L24:
                    return;
                }
            }

            a(b r1, List r2, CIMProxy.n r3, CIMProxy.b0 r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                ArrayList r0 = new ArrayList(this.a.size());
                Iterator r1 = this.a.iterator();
            L4:
                if (r1.hasNext() == false) goto L32;
                CIMProxy.n r2 = (CIMProxy.n) r1.next();
                if ((r2.b() instanceof t) == false) goto L4;
                t r3 = (t) r2.b();
                if (r3.f() == null) goto L4;
                v0.d r4 = this.d.f;
                if (r4 == null) goto L4;
                if (r4.c(r3.f()) == true) goto L4;
                ChannelPushContent r5 = h.g(r2.e());
                BaseImMsg r6 = this.d.f.b(r3.f().msgid, r3.f(), r5);
                if (r6 == null) goto L4;
                r6.setGroupPushContent(r5);
                r6.setMsgState(1);
                r0.add(r6);
                if ((r2.l() instanceof CIMProxy.n.f) == false) goto L22;
                r6.getSections().get(0).setType(IMSecType.IST_REVOKE_MSG.getValue());
            L22:
                if (r2.p() == false) goto L27;
                if (r2.g().c() == false) goto L27;
                r6.setReplyCount(r2.g().a());
            L27:
                if (r2.p() == false) goto L4;
                if (r2.g().b() == false) goto L4;
                r6.setQuoteRevoked(true);
                goto L4
            L32:
                if (com.yy.base.g.f == false) goto L34;
                new ArrayList(r0);
            L34:
                u.W(new RunnableC2559a(this, r0));
            }
        }

        b(String r1, CInterregion r2, long r3, CIMProxy.n r5, int r6, v0.d r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.im.cim.CIMProxy.f
        public void a(CIMProxy.i r4) {
            if (r4 == null) goto L6;
            com.yy.base.logger.m.d("CIMMsgRequest", "getHistoryMsgList error channelId:%s,code:%d,tips:%s!", new Object[]{this.a, Integer.valueOf(r4.b), r4.c});
            v0.d r0 = this.f;
            if (r0 == null) goto L10;
            r0.onError(this.a, r4.b, r4.c);
            return;
        L10:
            return;
        L6:
            v0.d r5 = this.f;
            if (r5 == null) goto L12;
            r5.onError(this.a, -1, "");
            return;
        }

        public void b(CIMProxy.b0 r12) {
            v0.h r0 = null;
            if (r12 == null) goto L5;
            List<CIMProxy.n> r1 = r12.b();
        L6:
            boolean r2 = false;
            if (r1 == null) goto L9;
            int r3 = r1.size();
        L10:
            if (r1 != null) goto L12;
        L14:
            CIMProxy.n r4 = null;
        L15:
            Object[] r5 = new Object[5];
            r5[0] = this.a;
            r5[1] = Integer.valueOf(r3);
            if (r4 == null) goto L18;
            long r8 = r4.n();
        L19:
            r5[2] = Long.valueOf(r8);
            if (r12 != null) goto L22;
        L24:
            boolean r9 = false;
        L25:
            r5[3] = Boolean.valueOf(r9);
            if (r12 != null) goto L28;
        L30:
            r5[4] = Boolean.valueOf(r2);
            com.yy.base.logger.m.l("CIMMsgRequest", "getHistoryMsgList success,channelId:%s,msgNum:%d, ts:%d!,  hasMore: %b, nextColdData: %b", r5);
            if (r3 != 0) goto L45;
            if (r12 == null) goto L39;
            if (r12.a() == true) goto L39;
            if (r12.c() == false) goto L39;
            h.a(this.a, this.b, this.c, this.d, this.e, r12.c(), this.f);
            return;
        L39:
            if (this.f == null) goto L48;
            CIMProxy.n r6 = this.d;
            if (r6 == null) goto L43;
            r0 = new v0.h(r6.n(), this.d.o(), this.d);
        L43:
            this.f.a(this.a, r12.a(), r12.c(), r0, new ArrayList());
            return;
        L48:
            return;
        L45:
            u.q(new a(this, r1, r4, r12));
            return;
        L28:
            if (r12.c() == false) goto L30;
            r2 = true;
            goto L30
        L22:
            if (r12.a() == false) goto L24;
            r9 = true;
            goto L25
        L18:
            r8 = 0;
            goto L19
        L12:
            if (r1.size() <= 0) goto L14;
            r4 = r1.get(0);
            goto L15
        L9:
            r3 = 0;
            goto L10
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.im.cim.CIMProxy.f
        public /* bridge */ /* synthetic */ void onSuccess(CIMProxy.b0 r1) {
            b(r1);
        }
    }

    class c implements CIMProxy.e {
        final /* synthetic */ com.yy.hiyo.im.j a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ BaseImMsg d;

        c(com.yy.hiyo.im.j r1, String r2, String r3, BaseImMsg r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void a(CIMProxy.i r6) {
            com.yy.hiyo.im.j r0 = this.a;
            if (r0 == null) goto L10;
            String r1 = this.b;
            String r2 = this.c;
            BaseImMsg r3 = this.d;
            if (r6 == null) goto L7;
            String r7 = r6.c;
        L8:
            r0.b(r1, r2, r3, new Error(r7));
            return;
        L7:
            r7 = "";
            goto L8
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void onSuccess() {
            com.yy.base.logger.m.l("CIMMsgRequest", "deleteMessage onSuccess", new Object[0]);
            com.yy.hiyo.im.j r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b, this.c, this.d);
            return;
        }
    }

    static /* synthetic */ void a(String r0, CInterregion r1, long r2, CIMProxy.n r4, int r5, boolean r6, v0.d r7) {
        f(r0, r1, r2, r4, r5, r6, r7);
    }

    static /* synthetic */ CIMProxy.f0 b() {
        return a;
    }

    static /* synthetic */ CIMProxy.f0 c(CIMProxy.f0 r0) {
        a = r0;
        return r0;
    }

    public static void d(String r4, String r5, BaseImMsg r6, com.yy.hiyo.im.j r7) {
        CIMProxy.n r0 = new CIMProxy.n();
        r0.z(r6.getMsgId());
        r0.y(System.currentTimeMillis());
        r0.v(new CIMProxy.g0(r6.getFrom()));
        CRC32 r1 = new CRC32();
        r1.update(r4.getBytes());
        r0.u(new CIMProxy.b(r4, r1.getValue(), r5));
        ((com.yy.im.cim.service.f) CIMProxy.d(com.yy.im.cim.service.f.class)).o(r0, new c(r7, r4, r5, r6));
    }

    public static void e(String r8, CInterregion r9, v0.h r10, int r11, boolean r12, v0.d r13) {
        if (r10 != null) goto L4;
    L8:
        CIMProxy.n r0 = null;
    L9:
        u.q(new a(r8, r9, r0, r11, r12, r13));
        return;
    L4:
        if ((r10.a() instanceof CIMProxy.n) == false) goto L8;
        r0 = (CIMProxy.n) r10.a();
        if (r0.n() == r10.b()) goto L9;
        r0.y(r10.b());
        goto L9
    }

    private static void f(String r16, CInterregion r17, long r18, CIMProxy.n r20, int r21, boolean r22, v0.d r23) {
        Object[] r0 = new Object[6];
        if (CIMProxy.e() != CIMProxy.State.Opened) goto L5;
        String r1 = "true";
    L6:
        r0[0] = r1;
        r0[1] = r16;
        r0[2] = String.valueOf(r18);
        r0[3] = CIMProxy.e();
        if (CIMProxy.c() == null) goto L9;
        Object r2 = Boolean.valueOf(CIMProxy.c().c());
    L10:
        r0[4] = r2;
        if (r20 == null) goto L13;
        long r3 = r20.n();
    L14:
        r0[5] = Long.valueOf(r3);
        com.yy.base.logger.m.l("CIMMsgRequest", "getHistoryMsgList start HMR statu:%s, channelId:%s,channelIdInt:%s, state:%s, anmouse:%b, beforeTime:%d", r0);
        b r15 = new b(r16, r17, r18, r20, r21, r23);
        String r4 = "";
        if (r17 == null) goto L20;
        String r5 = r17.region;
        if (r5 == null) goto L19;
        r4 = r5.toLowerCase(Locale.US);
    L19:
        CIMProxy.b r6 = new CIMProxy.b(r16, r18, r4);
    L21:
        CIMProxy.a0 r7 = new CIMProxy.a0().c(r21);
        r7.b(r20);
        com.yy.base.logger.m.l("CIMMsgRequest", r6.toString(), new Object[0]);
        ((com.yy.im.cim.service.f) CIMProxy.d(com.yy.im.cim.service.f.class)).m(r6, r7, r22, r15);
        return;
    L20:
        r6 = new CIMProxy.b(r16, r18, "");
        goto L21
    L13:
        r3 = 0;
        goto L14
    L9:
        r2 = "null";
        goto L10
    L5:
        r1 = "false";
        goto L6
    }

    public static ChannelPushContent g(CIMProxy.s r2) {
        if (r2 == null) goto L5;
        ChannelPushContent r0 = new ChannelPushContent();
        r0.setTitle(r2.d());
        r0.setPayload(r2.c());
        r0.setContent(r2.a());
        r0.setAvatar(r2.b());
        r0.setPayloadString(new String(r2.c()));
        return r0;
    L5:
        return null;
    }
}
