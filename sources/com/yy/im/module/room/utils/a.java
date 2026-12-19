package com.yy.im.module.room.utils;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.utils.p1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.im.module.room.utils.a$a, reason: collision with other inner class name */
    class C2622a implements com.yy.appbase.data.j.l {
        final /* synthetic */ com.yy.appbase.data.j.l a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        C2622a(com.yy.appbase.data.j.l r1, boolean r2, int r3, String r4, long r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r11) {
            ArrayList r0 = new ArrayList();
            if (r11 != null) goto L5;
        L46:
            this.a.a(r0);
            return;
        L5:
            if (r11.size() <= 0) goto L46;
            int r1 = r11.size();
            boolean r2 = this.b;
            if (r2 == false) goto L10;
            int r4 = r1 - 1;
        L11:
            if (r2 == false) goto L13;
            int r3 = 0;
        L14:
            if (r1 <= 0) goto L46;
        L16:
            if (this.b == false) goto L19;
            if (r4 < r3) goto L46;
        L21:
            if (r0.size() > this.c) goto L46;
            ImMessageDBBean r5 = (ImMessageDBBean) r11.get(r4);
            if (r5 == null) goto L43;
            if (p1.k(r5.getSessionId(), this.d) == false) goto L43;
            if (r5.getStatus() != 2) goto L31;
            r5.setStatus(1);
        L31:
            if (com.yy.base.g.f == false) goto L33;
            com.yy.base.logger.m.l("ChatHistoryHelper", "sessionId:" + r5.getSessionId() + "， 查出来的数据:" + r5.getContent(), new Object[0]);
        L33:
            long r6 = this.e;
            if (r6 > 0) goto L36;
        L41:
            r0.add(r5);
            goto L43
        L36:
            if (r6 != r5.getUid()) goto L43;
            if (r5.getMsgType() == 0) goto L41;
            if (r5.getMsgType() == 41) goto L41;
        L43:
            if (this.b == true) goto L44;
            r4 = r4 + 1;
            goto L16
        L44:
            r4 = r4 - 1;
            goto L16
        L19:
            if (r4 > r3) goto L46;
        L13:
            r3 = r1 - 1;
            goto L14
        L10:
            r4 = 0;
            goto L11
        }
    }

    public static void a(c0 r7, long r8, String r10, int r11, com.yy.appbase.data.j.l r12) {
        b(r7, r8, r10, r11, true, r12);
    }

    public static void b(c0 r8, long r9, String r11, int r12, boolean r13, com.yy.appbase.data.j.l r14) {
        if (r14 == null) goto L11;
        if (r8 == null) goto L11;
        com.yy.appbase.data.j r10 = ((o) r8.U(o.class)).Pk(ImMessageDBBean.class);
        if (r10 != null) goto L9;
        r14.a(new ArrayList());
        return;
    L9:
        r10.F(new C2622a(r14, r13, r12, r11, r9));
        return;
    L11:
        if (r14 == null) goto L14;
        r14.a(new ArrayList());
        return;
    }

    public static void c(c0 r7, long r8, String r10, int r11, com.yy.appbase.data.j.l r12) {
        b(r7, r8, r10, r11, true, r12);
    }
}
