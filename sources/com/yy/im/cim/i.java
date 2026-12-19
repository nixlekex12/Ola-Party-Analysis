package com.yy.im.cim;

import androidx.annotation.NonNull;
import biz.IMMsgItem;
import biz.IMMsgSection;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.service.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class i extends com.yy.framework.core.k implements x0 {
    private com.yy.base.taskexecutor.j a;
    private com.yy.hiyo.channel.base.callback.j b;
    private CIMProxy.o c;

    class a implements CIMProxy.o {
        final /* synthetic */ i a;

        /* JADX INFO: renamed from: com.yy.im.cim.i$a$a, reason: collision with other inner class name */
        class RunnableC2560a implements Runnable {
            final /* synthetic */ CIMProxy.s a;
            final /* synthetic */ CIMProxy.n b;
            final /* synthetic */ IMMsgItem c;
            final /* synthetic */ a d;

            /* JADX INFO: renamed from: com.yy.im.cim.i$a$a$a, reason: collision with other inner class name */
            class RunnableC2561a implements Runnable {
                final /* synthetic */ BaseImMsg a;
                final /* synthetic */ RunnableC2560a b;

                RunnableC2561a(RunnableC2560a r1, BaseImMsg r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    BaseImMsg r0 = this.a;
                    if (r0 == null) goto L9;
                    if (ChannelDefine.a == true) goto L7;
                    com.yy.base.logger.m.l("CIMMsgSource", "onReceiveChatMessage: %s", new Object[]{r0.toString()});
                L7:
                    i.tO(this.b.d.a).d(this.b.d.a.vO(), this.a);
                    return;
                L9:
                    if (ChannelDefine.a == true) goto L13;
                    com.yy.base.logger.m.l("CIMMsgSource", "onReceiveChatMessage unknown Msg: %s", new Object[]{this.b.b.toString()});
                    return;
                }
            }

            RunnableC2560a(a r1, CIMProxy.s r2, CIMProxy.n r3, IMMsgItem r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                ChannelPushContent r0 = h.g(this.a);
                BaseImMsg r1 = i.tO(this.d.a).b(this.b.o(), this.c, r0);
                if (r1 == null) goto L5;
                r1.setGroupPushContent(r0);
            L5:
                u.W(new RunnableC2561a(this, r1));
            }
        }

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void a(@NonNull CIMProxy.n r1) {
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void b(@NonNull CIMProxy.n r1) {
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void c(@NonNull CIMProxy.n r6) {
            if (i.tO(this.a) == null) goto L22;
            if ((r6.b() instanceof t) == false) goto L22;
            IMMsgItem r0 = ((t) r6.b()).f();
            if (r0 == null) goto L22;
            CIMProxy.s r3 = r6.e();
            if (p1.E(r6.o()) == true) goto L20;
            List<IMMsgSection> r4 = r0.sections;
            if (r4 != null) goto L13;
            return;
        L13:
            if (r4.size() > 0) goto L16;
            return;
        L16:
            if (i.tO(this.a).c(r0) == false) goto L19;
            com.yy.base.logger.m.l("CIMMsgSource", "3.3 之后的版本，公屏不需要显示不兼容玩法消息", new Object[0]);
            return;
        L19:
            i.uO(this.a).execute(new RunnableC2560a(this, r3, r6, r0), 0);
            return;
        L20:
            return;
        L22:
            if (ChannelDefine.a == true) goto L28;
            com.yy.base.logger.m.l("CIMMsgSource", "onReceiveChatMessage unknown Msg: %s", new Object[]{r6.toString()});
            return;
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void d(@NonNull CIMProxy.n r1) {
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void e(@NonNull CIMProxy.n r1) {
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void f(@NonNull CIMProxy.n r1) {
        }
    }

    public i(com.yy.framework.core.m r1) {
        super(r1);
        this.a = u.k();
        this.c = new a(this);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.callback.j tO(i r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.base.taskexecutor.j uO(i r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.base.service.x0
    public void g6(com.yy.hiyo.channel.base.callback.j r6) {
        this.b = r6;
        CIMProxy.d0[] r0 = {new CIMProxy.d0(new CIMProxy.d0.b("hago_channel")), new CIMProxy.d0(new CIMProxy.d0.b("hago_channel_sig"))};
        int r1 = 0;
    L3:
        if (r1 >= 2) goto L5;
        ((com.yy.im.cim.service.d) CIMProxy.d(com.yy.im.cim.service.d.class)).b(r0[r1]);
        r1 = r1 + 1;
        goto L3
    L5:
        t.g();
        ((com.yy.im.cim.service.c) CIMProxy.d(com.yy.im.cim.service.c.class)).j(null, this.c);
        if (ChannelDefine.a == true) goto L10;
        com.yy.base.logger.m.l("CIMMsgSource", "init!", new Object[0]);
        return;
    }

    public String vO() {
        return "cim_source";
    }
}
