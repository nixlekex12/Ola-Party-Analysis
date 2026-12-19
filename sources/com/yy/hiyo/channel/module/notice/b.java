package com.yy.hiyo.channel.module.notice;

import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.featurelog.d;
import com.yy.base.utils.r;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.g;
import com.yy.hiyo.channel.base.callback.h;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private List<String> a;
    private h b;

    class a implements h {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
            g.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public void b(String r8, q r9) {
            int r10 = r9.b;
            if (r10 != q.b.E) goto L14;
            d.b("FTChannelNotice", "handleNotify:joinApply, time:%s, msgId:%s, cname:%s", new Object[]{Long.valueOf(r9.c.H.getTime()), r9.c.H.getMsgId(), r9.c.H.getCname()});
            NotifyDataDefine.JoinApply r11 = r9.c.H;
            ChannelNoticeMessage r12 = com.yy.hiyo.channel.module.notice.a.f(r11);
            if (r12 == null) goto L12;
            boolean r0 = b.a(this.a, r12);
            Object r13 = r11;
            ChannelNoticeMessage r14 = r12;
            if (r0 == false) goto L74;
        L9:
            r14.setExtObj(r13);
            z r15 = z.i();
            int r1 = com.yy.appbase.notify.a.f879J;
            Object r16 = r14;
        L10:
            y r17 = y.b(r1, r16);
        L11:
            r15.l(r17);
            return;
        L74:
            return;
        L12:
            return;
        L14:
            if (r10 != q.b.F) goto L23;
            d.b("FTChannelNotice", "handleNotify:joinApprove", new Object[0]);
            NotifyDataDefine.JoinApprove r18 = r9.c.I;
            ChannelNoticeMessage r19 = com.yy.hiyo.channel.module.notice.a.g(r18);
            if (r19 != null) goto L18;
            return;
        L18:
            if (b.a(this.a, r19) == false) goto L75;
            b.b(this.a, r19);
            r13 = r18;
            r14 = r19;
            goto L9
        L75:
            return;
        L23:
            if (r10 != q.b.H) goto L32;
            d.b("FTChannelNotice", "handleNotify:setRole:%s， %s", new Object[]{r9.c.f928J.toString(), r9.c.toString()});
            ChannelNoticeMessage r20 = com.yy.hiyo.channel.module.notice.a.i(r9.c.f928J);
            if (r20 != null) goto L27;
            return;
        L27:
            if (b.a(this.a, r20) == false) goto L76;
        L29:
            b.b(this.a, r20);
            z.i().l(y.b(com.yy.appbase.notify.a.f879J, r20));
            return;
        L76:
            return;
        L32:
            if (r10 != q.b.I) goto L45;
            d.b("FTChannelNotice", "handleNotify:userRoleChange:%s， %s", new Object[]{r9.c.L.toString(), r9.c.toString()});
            NotifyDataDefine.UserRoleChange r21 = r9.c.L;
            ChannelNoticeMessage r2 = com.yy.hiyo.channel.module.notice.a.j(r21);
            if (r21.roleType == 1) goto L36;
        L38:
            if (r2 != null) goto L40;
            return;
        L40:
            if (b.a(this.a, r2) == false) goto L77;
            b.b(this.a, r2);
            r15 = z.i();
            r17 = y.b(com.yy.appbase.notify.a.f879J, r2);
            goto L11
        L77:
            return;
        L36:
            if (r21.uid != com.yy.appbase.account.b.n()) goto L38;
            ((ImModule) e.i(ImModule.class)).w(r9.a);
            goto L38
        L45:
            if (r10 != q.b.G) goto L52;
            d.b("FTChannelNotice", "handleNotify:acceptRole:%s， %s", new Object[]{r9.c.K.toString(), r9.c.toString()});
            r20 = com.yy.hiyo.channel.module.notice.a.a(r9.c.K);
            if (r20 != null) goto L49;
            return;
        L49:
            if (b.a(this.a, r20) == true) goto L29;
            return;
        L52:
            if (r10 != q.b.N) goto L61;
            d.b("FTChannelNotice", "handleNotify:disband:%s， %s", new Object[]{r9.c.Q.toString(), r9.c.toString()});
            ChannelNoticeMessage r22 = com.yy.hiyo.channel.module.notice.a.c(r9.c.Q);
            if (r22 != null) goto L56;
            return;
        L56:
            if (b.a(this.a, r22) == false) goto L79;
            b.b(this.a, r22);
            z.i().l(y.b(com.yy.appbase.notify.a.f879J, r22));
            r15 = z.i();
            r1 = com.yy.appbase.notify.a.S;
            r16 = r9.a;
            goto L10
        L79:
            return;
        L61:
            if (r10 != q.b.c0) goto L68;
            d.b("FTChannelNotice", "handleNotify:inviteApprove:%s,  %s", new Object[]{r9.c.b0.toString(), r9.c.toString()});
            r20 = com.yy.hiyo.channel.module.notice.a.d(r9.c.b0);
            if (r20 != null) goto L65;
            return;
        L65:
            if (b.a(this.a, r20) == true) goto L29;
            return;
        L68:
            if (r10 != q.b.d0) goto L82;
            d.b("FTChannelNotice", "handleNotify:inviteApproveStatus:%s,  %s", new Object[]{r9.c.c0.toString(), r9.c.toString()});
            r20 = com.yy.hiyo.channel.module.notice.a.e(r9.c.c0);
            if (r20 != null) goto L72;
            return;
        L72:
            if (b.a(this.a, r20) == true) goto L29;
            return;
        }
    }

    public b() {
        this.a = new ArrayList();
        this.b = new a(this);
    }

    static /* synthetic */ boolean a(b r0, ChannelNoticeMessage r1) {
        return r0.c(r1);
    }

    static /* synthetic */ void b(b r0, ChannelNoticeMessage r1) {
        r0.d(r1);
    }

    private boolean c(ChannelNoticeMessage r2) {
        if (r.k("hago.game", r2.getChannelSource()) == false) goto L6;
        return false;
    L6:
        return true;
    }

    private void d(ChannelNoticeMessage r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.a.contains(r3.getMsgId()) == false) goto L7;
        r3.setExtCounts(-1);
        return;
    L7:
        r3.setExtCounts(0);
        this.a.add(r3.getMsgId());
    }

    public void e() {
        ((l) ServiceManagerProxy.d().U(l.class)).Cb(this.b);
    }
}
