package com.yy.im.protocol;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.base.o;
import com.yy.hiyo.im.v;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.hiyo.wallet.base.ai.data.ChatStat;
import com.yy.im.MsgProtocolHelper;
import com.yy.im.cim.CIMProxy;
import common.Header;
import ikxd.msg.ERet;
import ikxd.msg.IM;
import ikxd.msg.MsgInnerType;
import ikxd.msg.MsgItem;
import ikxd.msg.MsgTag;
import ikxd.msg.MsgType;
import ikxd.msg.PullMsgRes;
import ikxd.msg.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final enum MsgProtocolProxy extends Enum<MsgProtocolProxy> {
    private static final /* synthetic */ MsgProtocolProxy[] $VALUES = null;
    public static final MsgProtocolProxy INSTANCE = null;
    private g cimMsgListener;

    class a implements com.yy.hiyo.im.base.d<IM> {
        final /* synthetic */ h a;
        final /* synthetic */ MsgProtocolProxy b;

        /* JADX INFO: renamed from: com.yy.im.protocol.MsgProtocolProxy$a$a, reason: collision with other inner class name */
        class C2626a implements h.a {
            final /* synthetic */ IM a;
            final /* synthetic */ a b;

            C2626a(a r1, IM r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.im.protocol.MsgProtocolProxy.h.a
            public void a(List<String> r3) {
                if (r3 != null) goto L4;
                return;
            L4:
                if (r3.size() == 0) goto L9;
                MsgProtocolProxy.access$100(this.b.b, r3, this.a.header);
                return;
            }
        }

        a(MsgProtocolProxy r1, h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.im.base.d
        public void a(long r2, String r4) {
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r4);
            return;
        }

        @Override // com.yy.hiyo.im.base.d
        public /* bridge */ /* synthetic */ void b(IM r1) {
            c(r1);
        }

        public void c(IM r5) {
            if (r5 == null) goto L18;
            PullMsgRes r0 = r5.pull_msg_res;
            if (r0 == null) goto L20;
            List<MsgItem> r1 = r0.msgs;
            if (r1 != null) goto L9;
            return;
        L9:
            ArrayList r2 = new ArrayList();
            Iterator<MsgItem> r3 = r1.iterator();
        L11:
            if (r3.hasNext() == false) goto L13;
            MsgItem r4 = r3.next();
            r2.add(MsgProtocolProxy.access$000(this.b, r4));
            goto L11
        L13:
            h r6 = this.a;
            if (r6 == null) goto L19;
            r6.b(r2, new C2626a(this, r5));
            return;
        L19:
            return;
        L20:
            return;
        }
    }

    class b implements com.yy.hiyo.im.base.d<IM> {
        final /* synthetic */ i a;
        final /* synthetic */ m b;
        final /* synthetic */ long c;
        final /* synthetic */ MsgProtocolProxy d;

        b(MsgProtocolProxy r1, i r2, m r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.im.base.d
        public void a(long r2, String r4) {
            i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r4);
            return;
        }

        @Override // com.yy.hiyo.im.base.d
        public /* bridge */ /* synthetic */ void b(IM r1) {
            c(r1);
        }

        public void c(IM r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.send_msg_res != null) goto L7;
            return;
        L7:
            if (this.a == null) goto L13;
            com.yy.im.protocol.a r0 = new com.yy.im.protocol.a();
            r0.f(r5.send_msg_res.send_time.longValue());
            r0.g(r5.send_msg_res.seq);
            r0.i(r5.uri);
            r0.h(r5.send_msg_res.server_seq);
            this.a.b(r0);
            if (this.b.c() >= MsgInnerType.kMsgInnerPlaceholdMin.getValue()) goto L14;
            MsgProtocolProxy.access$200(this.d, this.c);
            return;
        L14:
            return;
        }
    }

    class c implements CIMProxy.e {
        final /* synthetic */ i a;
        final /* synthetic */ CIMProxy.n b;
        final /* synthetic */ m c;
        final /* synthetic */ long d;
        final /* synthetic */ MsgProtocolProxy e;

        c(MsgProtocolProxy r1, i r2, CIMProxy.n r3, m r4, long r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void a(CIMProxy.i r4) {
            com.yy.base.featurelog.d.b("FTMessage", "CIM消息发送失败, error: " + r4, new Object[0]);
            if (this.a != null) goto L6;
            return;
        L6:
            if (r4.b != ERet.kRetAIIllegalImage.getValue()) goto L8;
            com.yy.im.protocol.a r5 = new com.yy.im.protocol.a();
            r5.f(this.b.k());
            r5.g(String.valueOf(System.currentTimeMillis()));
            r5.i(Uri.kUriSendMsgRes);
            this.a.b(r5);
            return;
        L8:
            this.a.a(r4.b, r4.c);
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void onSuccess() {
            com.yy.base.featurelog.d.b("FTMessage", "CIM消息发送成功", new Object[0]);
            if (this.a != null) goto L5;
            return;
        L5:
            com.yy.im.protocol.a r0 = new com.yy.im.protocol.a();
            r0.f(this.b.k());
            r0.g(String.valueOf(System.currentTimeMillis()));
            r0.i(Uri.kUriSendMsgRes);
            r0.j(this.b.o());
            this.a.b(r0);
            if (this.c.c() >= MsgInnerType.kMsgInnerPlaceholdMin.getValue()) goto L9;
            MsgProtocolProxy.access$200(this.e, this.d);
            return;
        }
    }

    class d implements CIMProxy.e {
        final /* synthetic */ com.yy.hiyo.im.base.d a;
        final /* synthetic */ CIMProxy.n b;
        final /* synthetic */ MsgProtocolProxy c;

        d(MsgProtocolProxy r1, com.yy.hiyo.im.base.d r2, CIMProxy.n r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void a(CIMProxy.i r4) {
            com.yy.hiyo.im.base.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r4.b, r4.c);
            return;
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void onSuccess() {
            com.yy.hiyo.im.base.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.b);
            return;
        }
    }

    class e extends com.google.gson.reflect.a<Map<String, Integer>> {
        final /* synthetic */ MsgProtocolProxy a;

        e(MsgProtocolProxy r1) {
            this.a = r1;
        }
    }

    public interface f {
        void a(CIMProxy.n r1);

        void b(List<o> r1);
    }

    private class g implements CIMProxy.o {
        private f a;
        final /* synthetic */ MsgProtocolProxy b;

        g(MsgProtocolProxy r1, f r2) {
            this.b = r1;
            this.a = r2;
            ((com.yy.im.cim.service.c) CIMProxy.d(com.yy.im.cim.service.c.class)).j(null, this);
        }

        private void g(CIMProxy.n r23) {
            com.yy.base.featurelog.d.b("FTMessage", "recv notification msg", new Object[0]);
            ArrayList r3 = new ArrayList();
            com.yy.im.cim.f r10 = new com.yy.im.cim.f(com.yy.base.utils.json.a.f(new String(((CIMProxy.q) r23.b()).c())));     // Catch: Throwable -> L29
            if (com.yy.appbase.account.b.n() != r23.j().a()) goto L8;
            com.yy.base.logger.m.w("[Hago-CIM]", "send by myself uuid:" + r23.o(), new Object[0]);     // Catch: Throwable -> L29
            return;
        L8:
            CIMProxy.s r11 = r23.e();     // Catch: Throwable -> L29
            if (r23.q() == true) goto L11;
        L16:
            int r15 = -1;
        L17:
            long r17 = r23.j().a();     // Catch: Throwable -> L29
            long r4 = r23.f().a();     // Catch: Throwable -> L29
            if (r4 > 0) goto L21;
            com.yy.base.logger.m.d("[Hago-CIM]", "cim 没有传 toUid", new Object[0]);     // Catch: Throwable -> L29
            r4 = com.yy.appbase.account.b.n();     // Catch: Throwable -> L29
        L21:
            if (MsgProtocolProxy.access$300(this.b, r17, r10.d(), r23.m()) == false) goto L24;
            com.yy.base.logger.m.w("[Hago-CIM]", "send by myself uuid:" + r23.o(), new Object[0]);     // Catch: Throwable -> L29
            return;
        L24:
            r3.add(MsgProtocolProxy.access$400(this.b, Long.valueOf(r23.j().a()), Long.valueOf(r4), Long.valueOf(r23.k()), Integer.valueOf(r23.o().hashCode()), r10, r11, r23.o(), r23.d(), r23.l() instanceof CIMProxy.n.f, r15, r23.m()));     // Catch: Throwable -> L29
            f r5 = this.a;     // Catch: Throwable -> L29
            if (r5 == null) goto L27;
            r5.b(r3);     // Catch: Throwable -> L29
            return;
        L27:
            com.yy.base.logger.m.w("[Hago-CIM]", "no msg item handler for MsgProtocolProxy", new Object[0]);     // Catch: Throwable -> L29
            return;
        L11:
            if (r23.h() != CIMProxy.RevokeType.UserRevoke) goto L14;
            r15 = 1;
            goto L17
        L14:
            if (r23.h() != CIMProxy.RevokeType.ReportRevoke) goto L16;
            r15 = 2;
        L29:
            com.yy.base.logger.m.w("[Hago-CIM]", "parse notify content to msgitem null:" + r23.b(), new Object[0]);
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void a(@NonNull CIMProxy.n r4) {
            com.yy.base.logger.m.l("[Hago-CIM]", "onRevokeMessage = " + r4 + ", revokeType = " + r4.h(), new Object[0]);
            f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r4);
            return;
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void b(@NonNull CIMProxy.n r1) {
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void c(@NonNull CIMProxy.n r24) {
            if ((r24.b() instanceof com.yy.im.cim.f) == false) goto L5;
        L7:
            boolean r1 = MsgProtocolSwitch.INSTANCE.isSwitch();
            com.yy.base.featurelog.d.b("FTMessage", "recv cim msg, isSwitch:%s, message:%s", new Object[]{Boolean.valueOf(r1), r24});
            if (r1 == true) goto L10;
            return;
        L10:
            if ((r24.b() instanceof CIMProxy.q) == false) goto L13;
            g(r24);
            return;
        L13:
            ArrayList r2 = new ArrayList();
            com.yy.im.cim.f r11 = (com.yy.im.cim.f) r24.b();
            CIMProxy.s r12 = r24.e();
            if (r24.q() == true) goto L16;
        L21:
            int r16 = -1;
        L22:
            long r3 = r24.j().a();
            long r6 = r24.f().a();
            if (r6 > 0) goto L26;
            com.yy.base.logger.m.d("[Hago-CIM]", "cim 没有传 toUid", new Object[0]);
            r6 = com.yy.appbase.account.b.n();
        L26:
            if (MsgProtocolProxy.access$300(this.b, r3, r11.d(), r24.m()) == false) goto L29;
            com.yy.base.logger.m.w("[Hago-CIM]", "send by myself uuid:" + r24.o(), new Object[0]);
            return;
        L29:
            r2.add(MsgProtocolProxy.access$400(this.b, Long.valueOf(r3), Long.valueOf(r6), Long.valueOf(r24.k()), Integer.valueOf(r24.o().hashCode()), r11, r12, r24.o(), r24.d(), r24.l() instanceof CIMProxy.n.f, r16, r24.m()));
            f r4 = this.a;
            if (r4 == null) goto L32;
            r4.b(r2);
            return;
        L32:
            com.yy.base.logger.m.w("[Hago-CIM]", "no msg item handler for MsgProtocolProxy", new Object[0]);
            return;
        L16:
            if (r24.h() != CIMProxy.RevokeType.UserRevoke) goto L19;
            r16 = 1;
            goto L22
        L19:
            if (r24.h() != CIMProxy.RevokeType.ReportRevoke) goto L21;
            r16 = 2;
            goto L22
        L5:
            if ((r24.b() instanceof CIMProxy.q) == true) goto L7;
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void d(@NonNull CIMProxy.n r6) {
            Map<String, String> r7 = r6.i();
            if (r7 != null) goto L5;
            return;
        L5:
            String r8 = r7.get("ai_chat_today_remaining_count");
            if (r8 != null) goto L8;
            return;
        L8:
            if (TextUtils.isEmpty(r8) == true) goto L14;
            long r0 = p1.P(r8);
            ChatStat r9 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getChatStat();
            if (r0 >= r9.getRemain()) goto L15;
            r9.setRemain(r0);
            return;
        L15:
            return;
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void e(@NonNull CIMProxy.n r1) {
        }

        @Override // com.yy.im.cim.CIMProxy.o
        public void f(@NonNull CIMProxy.n r1) {
        }
    }

    public interface h {

        public interface a {
            void a(List<String> r1);
        }

        void a(long r1, String r3);

        void b(List<o> r1, a r2);
    }

    public interface i {
        void a(long r1, String r3);

        void b(com.yy.im.protocol.a r1);
    }

    static {
        MsgProtocolProxy r0 = new MsgProtocolProxy("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new MsgProtocolProxy[]{r0};
    }

    private MsgProtocolProxy(String r1, int r2) {
        super(r1, r2);
    }

    static /* synthetic */ o access$000(MsgProtocolProxy r0, MsgItem r1) {
        return r0.createMsgData(r1);
    }

    static /* synthetic */ void access$100(MsgProtocolProxy r0, List r1, Header r2) {
        r0.ackMsg(r1, r2);
    }

    static /* synthetic */ void access$200(MsgProtocolProxy r0, long r1) {
        r0.notifySendMsgSuccess(r1);
    }

    static /* synthetic */ boolean access$300(MsgProtocolProxy r0, long r1, long r3, List r5) {
        return r0.filterMsgFromMe(r1, r3, r5);
    }

    static /* synthetic */ o access$400(MsgProtocolProxy r0, Long r1, Long r2, Long r3, Integer r4, com.yy.im.cim.f r5, CIMProxy.s r6, String r7, Map r8, boolean r9, int r10, List r11) {
        return r0.createMsgData(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    private void ackMsg(List<String> r6, Header r7) {
        boolean r0 = MsgProtocolSwitch.INSTANCE.isSwitch();
        com.yy.base.featurelog.d.b("FTMessage", "ackMsg, isSwitch:%s", new Object[]{Boolean.valueOf(r0)});
        if (r0 == true) goto L5;
        MsgProtocolHelper r1 = MsgProtocolHelper.Instance;
        r1.sendRequest(r1.initAckMsgReq(r6, r7), null, false);
        return;
    L5:
        com.yy.base.featurelog.d.b("FTMessage", "CIM Not Impl,ToDo", new Object[0]);
    }

    private o createMsgData(MsgItem r4) {
        o r0 = new o();
        r0.u(r4.avatar);
        r0.v(r4.from_uid.longValue());
        r0.x(r4.msg);
        r0.y(r4.msg_innertype.longValue());
        r0.z(r4.msg_type.longValue());
        r0.A(r4.push_content);
        r0.D(r4.pushid.longValue());
        r0.A(r4.push_content);
        r0.B(r4.push_payload);
        r0.C(r4.push_title);
        r0.G(r4.send_time.longValue());
        r0.H(r4.seq);
        r0.I(r4.session_id);
        return r0;
    }

    private o createMsgData(Long r5, Long r6, Long r7, Integer r8, com.yy.im.cim.f r9, CIMProxy.s r10, String r11, Map<String, String> r12, boolean r13, int r14, List<Integer> r15) {
        o r0 = new o();
        String r1 = "";
        if (r10 != null) goto L5;
        String r2 = "";
    L6:
        r0.u(r2);
        r0.v(r5.longValue());
        r0.K(r6.longValue());
        r0.x(r9.e());
        r0.y(r9.d());
        r0.z(MsgType.kMsgTypeUser.getValue());
        if (r10 != null) goto L9;
        String r3 = "";
    L10:
        r0.A(r3);
        r0.D(r9.f());
        if (r10 != null) goto L13;
        String r16 = "";
    L14:
        r0.B(r16);
        if (r10 == null) goto L18;
        r1 = r10.d();
    L18:
        r0.C(r1);
        r0.G(r7.longValue());
        r0.M(r11);
        r0.H(String.valueOf(((r7.longValue() / 1000) * 65536) + ((long) (r8.intValue() % 65536))));
        r0.I(v.e(r5.longValue(), r6.longValue()));
        r0.F(r13);
        r0.E(r14);
        r0.J(r15);
        if (r12 == null) goto L31;
        String r17 = r12.get("links");
        String r18 = r12.get("toastType");
        if (TextUtils.isEmpty(r17) == true) goto L29;
        Map<String, Integer> r19 = (Map) com.yy.base.utils.json.a.l(r17, new e(this).getType());     // Catch: Exception -> L26
        if (r19 == null) goto L29;
        r0.w(r19);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        e.printStackTrace();
    L29:
        if ("1".equals(r18) == false) goto L31;
        r0.L(r12.get("toast"));
    L31:
        return r0;
    L13:
        r16 = new String(r10.c());
        goto L14
    L9:
        r3 = r10.a();
        goto L10
    L5:
        r2 = r10.b();
        goto L6
    }

    private boolean filterMsgFromMe(long r5, long r7, List<Integer> r9) {
        if (r5 == com.yy.appbase.account.b.n()) goto L6;
        return false;
    L6:
        if (r7 != MsgInnerType.kMsgInnerRechargeGift.getValue()) goto L8;
        return false;
    L8:
        if (r7 != MsgInnerType.kMsgInnerGift.getValue()) goto L11;
        return false;
    L11:
        if (r.f(r9) == false) goto L13;
    L14:
        return true;
    L13:
        if (r9.contains(Integer.valueOf(MsgTag.kMsgTagMessageBottleServer.getValue())) == false) goto L14;
        return false;
    }

    private boolean isNeedPush(long r5) {
        if (r5 < MsgInnerType.kMsgInnerPlaceholdMin.getValue()) goto L8;
        if (r5 > MsgInnerType.kMsgInnerPlaceholdMax.getValue()) goto L8;
        return false;
    L8:
        if (r5 != MsgInnerType.kMsgInnerAcceptPk.getValue()) goto L10;
        return false;
    L10:
        if (r5 != MsgInnerType.kMsgInnerRejectPk.getValue()) goto L12;
        return false;
    L12:
        if (r5 != MsgInnerType.kMsgInnerCancelPk.getValue()) goto L14;
        return false;
    L14:
        if (r5 != MsgInnerType.kMsgInnerGLike.getValue()) goto L16;
        return false;
    L16:
        if (r5 == MsgInnerType.kMsgInnerBBSLike.getValue()) goto L23;
        return true;
    L23:
        return false;
    }

    private boolean isRemoteHistory(long r4) {
        if (r4 != 15) goto L5;
        return true;
    L5:
        return false;
    }

    private void notifySendMsgSuccess(long r2) {
        y r0 = y.a(com.yy.appbase.notify.a.C0);
        r0.b = Long.valueOf(r2);
        z.i().l(r0);
    }

    public static MsgProtocolProxy valueOf(String r1) {
        return (MsgProtocolProxy) Enum.valueOf(MsgProtocolProxy.class, r1);
    }

    public static MsgProtocolProxy[] values() {
        return (MsgProtocolProxy[]) $VALUES.clone();
    }

    public void pullMsg(int r7, h r8) {
        boolean r0 = MsgProtocolSwitch.INSTANCE.isSwitch();
        com.yy.base.featurelog.d.b("FTMessage", "pullMsg, isSwitch:%s", new Object[]{Boolean.valueOf(r0)});
        if (r0 == false) goto L5;
    L7:
        com.yy.base.featurelog.d.b("FTMessage", "CIM拉取消息", new Object[0]);
        return;
    L5:
        if (com.yy.hiyo.proto.r.o().v() == false) goto L7;
        MsgProtocolHelper r1 = MsgProtocolHelper.Instance;
        r1.sendRequest(r1.initPullMsgReq(r7), new a(this, r8), true);
    }

    public void registerCIMListener(f r2) {
        if (this.cimMsgListener != null) goto L6;
        this.cimMsgListener = new g(this, r2);
        return;
    }

    public void revokeMsg(m r6, com.yy.hiyo.im.base.d r7) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 == null) goto L5;
        boolean r1 = com.yy.appbase.extensions.f.d(r0.u3(r6.l()));
    L6:
        ArrayList r2 = new ArrayList();
        r2.addAll(r6.k());
        if (r1 == false) goto L9;
        r2.add(Integer.valueOf(MsgTag.kMsgTagToMT.getValue()));
    L9:
        CIMProxy.n r3 = new CIMProxy.n();
        r3.z(r6.m());
        r3.v(new CIMProxy.g0(r6.b()));
        r3.u(new CIMProxy.g0(r6.l()));
        r3.y(System.currentTimeMillis());
        r3.x(r2);
        ((com.yy.im.cim.service.c) CIMProxy.d(com.yy.im.cim.service.c.class)).f(r3, new d(this, r7, r3));
        return;
    L5:
        r1 = false;
        goto L6
    }

    public void sendMsg(String r11, long r12, m r14, i r15) {
        boolean r0 = MsgProtocolSwitch.INSTANCE.isSwitch();
        com.yy.base.featurelog.d.b("FTMessage", "sendMsg, isSwitch:%s", new Object[]{Boolean.valueOf(r0)});
        GlobalBanInterface r1 = GlobalBanInterface.f;
        if (r1.l() == false) goto L27;
        if (r14 == null) goto L27;
        long r4 = r14.c();
        if (MsgInnerType.kMsgInnerBigEmoji.getValue() != r4) goto L8;
    L23:
        r1.o();
        String r13 = "ban action error: " + r4;
        com.yy.base.logger.m.d("[Hago-CIM]", r13, new Object[0]);
        if (r15 == null) goto L46;
        r15.a(-1, r13);
        return;
    L46:
        return;
    L8:
        if (MsgInnerType.kMsgInnerEm.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerTxt.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerPic.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerGif.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerIMTxtPic.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerVoice.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerIndependentGameInvite.getValue() == r4) goto L23;
        if (MsgInnerType.kMsgInnerPK.getValue() == r4) goto L23;
    L27:
        if (r0 == true) goto L29;
        MsgProtocolHelper r16 = MsgProtocolHelper.Instance;
        r16.sendRequest(r16.initMsgReq(r14), new b(this, r15, r14, r12), false);
        return;
    L29:
        j r2 = (j) ServiceManagerProxy.d().U(j.class);
        if (r2 != null) goto L32;
        return;
    L32:
        if (r2.tK() == false) goto L49;
        CIMProxy.n r3 = new CIMProxy.n();
        com.yy.im.cim.f r7 = new com.yy.im.cim.f(0, r14.c(), r14.d());
        if (isNeedPush(r14.c()) == true) goto L37;
    L44:
        CIMProxy.p r17 = new CIMProxy.p();
        r17.b(isRemoteHistory(r12));
        r3.w(r17);
        r3.u(new CIMProxy.g0(r12));
        r3.r(r7);
        r3.s(r14.i());
        r3.x(r14.k());
        ((com.yy.im.cim.service.c) CIMProxy.d(com.yy.im.cim.service.c.class)).g(r3, new c(this, r15, r3, r14, r12));
        return;
    L37:
        if (r14.f() != null) goto L39;
        String r5 = "";
    L40:
        String r6 = r14.h();
        byte[] r8 = r14.g().getBytes();
        if (r11 != null) goto L43;
        r11 = "";
    L43:
        r3.t(new CIMProxy.s(r6, r5, r8, r11));
        goto L44
    L39:
        r5 = r14.f();
        goto L40
    }
}
