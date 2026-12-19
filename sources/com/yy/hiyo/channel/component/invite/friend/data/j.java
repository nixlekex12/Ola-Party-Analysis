package com.yy.hiyo.channel.component.invite.friend.data;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class j {
    private com.yy.hiyo.channel.base.service.j a;
    public boolean b;

    class a implements u.a {
        final /* synthetic */ com.yy.appbase.common.e a;
        final /* synthetic */ int b;
        final /* synthetic */ j c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.data.j$a$a, reason: collision with other inner class name */
        class C1298a implements d1.o {
            final /* synthetic */ List a;
            final /* synthetic */ a b;

            C1298a(a r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.o
            public void a(String r1, int r2, String r3, Exception r4) {
                this.b.a.onResult(this.a);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.o
            public void b(String r5, HashMap<Long, Boolean> r6) {
                ArrayList r7 = new ArrayList();
                Iterator r0 = this.a.iterator();
            L4:
                if (r0.hasNext() == false) goto L11;
                com.yy.appbase.invite.a r1 = (com.yy.appbase.invite.a) r0.next();
                Boolean r2 = r6.get(Long.valueOf(r1.a.i()));
                if (this.b.c.b == false) goto L10;
                if (r2 == null) goto L10;
                if (r2.booleanValue() == true) goto L4;
            L10:
                r7.add(r1);
                goto L4
            L11:
                this.b.a.onResult(r7);
            }
        }

        a(j r1, com.yy.appbase.common.e r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.u.a
        public void a(List<com.yy.appbase.invite.a> r6) {
            if (r.f(r6) == false) goto L6;
            this.a.onResult(null);
            return;
        L6:
            LinkedList r0 = new LinkedList();
            String r1 = j.a(this.c, this.b);
            Iterator<com.yy.appbase.invite.a> r2 = r6.iterator();
        L8:
            if (r2.hasNext() == false) goto L10;
            com.yy.appbase.invite.a r3 = r2.next();
            r3.c = this.b;
            r3.d = r1;
            r0.add(Long.valueOf(r3.a.i()));
            goto L8
        L10:
            j.b(this.c).t3().vg(r0, new C1298a(this, r6));
        }

        @Override // com.yy.appbase.service.u.a
        public void b() {
            this.a.onResult(null);
        }
    }

    public j(com.yy.hiyo.channel.base.service.j r2) {
        this.b = true;
        this.a = r2;
    }

    static /* synthetic */ String a(j r0, int r1) {
        return r0.c(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j b(j r0) {
        return r0.a;
    }

    private String c(int r2) {
        if (r2 != 14) goto L8;
        int r3 = R.string.desc_join_live_room;
    L6:
        return x0.k(r3);
    L8:
        if (r2 != 1) goto L10;
        r3 = R.string.desc_group_chat_together;
        goto L6
    L10:
        r3 = R.string.desc_voice_chat_together;
        goto L6
    }

    public void d(int r4, com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r5) {
        com.yy.hiyo.channel.base.service.j r0 = this.a;
        if (r0 != null) goto L5;
    L9:
        String r1 = "";
    L10:
        ((u) ServiceManagerProxy.d().U(u.class)).c9(new a(this, r5, r4), r1);
        return;
    L5:
        if (r0.R2() == null) goto L9;
        if (this.a.R2().yf() == null) goto L9;
        r1 = this.a.R2().yf().getPluginId();
        goto L10
    }
}
