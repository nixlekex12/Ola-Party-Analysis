package com.yy.hiyo.channel.service.msg.localModel;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import biz.IMMsgItem;
import biz.IMMsgSection;
import biz.IMReplyInfo;
import biz.IMSecType;
import biz.SimpleCardInfo;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.MsgBizExt;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TextImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsgWrap;
import com.yy.hiyo.channel.publicscreen.HideMsg;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.SendMsgReq;
import net.ihago.im.srv.limited.GroupType;
import net.ihago.im.srv.limited.SendMsgRes;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class p implements com.yy.hiyo.channel.service.msg.a {
    private static final boolean i = false;
    private static int j;
    private com.yy.base.taskexecutor.j a;
    private boolean b;
    private com.yy.hiyo.channel.base.db.b c;
    private com.yy.hiyo.channel.service.msg.localModel.a d;
    private final HashMap<String, com.yy.hiyo.channel.base.db.a> e;
    private final HashMap<String, com.yy.hiyo.channel.base.db.a> f;
    private ArrayList<c0> g;
    private long h;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ int c;
        final /* synthetic */ v0.e d;
        final /* synthetic */ p f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.msg.localModel.p$a$a, reason: collision with other inner class name */
        class RunnableC1709a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ a b;

            RunnableC1709a(a r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.b;
                v0.e r1 = r0.d;
                if (r1 == null) goto L6;
                r1.a(r0.a, r0.b, r0.c, this.a);
                return;
            }
        }

        a(p r1, String r2, long r3, int r5, v0.e r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();
            List<BaseImMsg> r1 = p.x(this.f, this.a).a;
            List<BaseImMsg> r2 = p.C(this.f, this.a).a;
            r0.addAll(p.B(r1, this.b, this.c));
            r0.addAll(p.B(r2, this.b, this.c));
            Collections.sort(r0, new BaseImMsg.a());
            com.yy.base.taskexecutor.u.W(new RunnableC1709a(this, com.yy.base.utils.r.w(r0, r0.size() - this.c, r0.size())));
        }
    }

    class a0 implements com.yy.appbase.service.j.a {
        final /* synthetic */ String a;
        final /* synthetic */ CInterregion b;
        final /* synthetic */ v0.h c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;
        final /* synthetic */ v0.d f;
        final /* synthetic */ p g;

        class a implements Runnable {
            final /* synthetic */ a0 a;

            a(a0 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a0 r0 = this.a;
                v0.d r1 = r0.f;
                if (r1 == null) goto L6;
                r1.onError(r0.a, -1, "");
                return;
            }
        }

        a0(p r1, String r2, CInterregion r3, v0.h r4, int r5, boolean r6, v0.d r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.appbase.service.j.a
        public void a() {
            p.A(this.g, this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @Override // com.yy.appbase.service.j.a
        public void onError(int r1, String r2) {
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    class b implements Runnable {
        final /* synthetic */ v0.b a;
        final /* synthetic */ String b;
        final /* synthetic */ p c;

        b(p r1, v0.b r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.c) != null) goto L5;
            p.E(this.c, new ArrayList(2));
        L17:
            p.D(this.c).add(new c0(this.b, this.a));
            return;
        L5:
            Iterator r0 = p.D(this.c).iterator();
        L7:
            if (r0.hasNext() == false) goto L17;
            c0 r1 = (c0) r0.next();
            if (r1 == null) goto L7;
            WeakReference<v0.b> r2 = r1.b;
            if (r2 == null) goto L7;
            if (r2.get() != this.a) goto L7;
            if (p1.k(this.b, r1.a) == false) goto L7;
        }
    }

    class b0 implements v0.d {
        final /* synthetic */ v0.d a;
        final /* synthetic */ v0.h b;
        final /* synthetic */ p c;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ List b;
            final /* synthetic */ v0.h c;
            final /* synthetic */ boolean d;
            final /* synthetic */ boolean f;
            final /* synthetic */ b0 g;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.msg.localModel.p$b0$a$a, reason: collision with other inner class name */
            class RunnableC1710a implements Runnable {
                final /* synthetic */ a a;

                RunnableC1710a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.a;
                    v0.d r2 = r0.g.a;
                    if (r2 == null) goto L6;
                    r2.a(r0.a, r0.d, r0.f, r0.c, r0.b);
                    return;
                }
            }

            a(b0 r1, String r2, List r3, v0.h r4, boolean r5, boolean r6) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                p.x(this.g.c, this.a).a(this.g.b, this.b, this.c);
                com.yy.base.taskexecutor.u.W(new RunnableC1710a(this));
            }
        }

        b0(p r1, v0.d r2, v0.h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public void a(String r10, boolean r11, boolean r12, v0.h r13, List<BaseImMsg> r14) {
            if (r14 != null) goto L4;
        L8:
            v0.d r1 = this.a;
            if (r1 == null) goto L12;
            r1.a(r10, r11, r12, r13, r14);
            return;
        L12:
            return;
        L4:
            if (r14.size() <= 0) goto L8;
            p.n(this.c).execute(new a(this, r10, r14, r13, r11, r12), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public BaseImMsg b(String r2, IMMsgItem r3, ChannelPushContent r4) {
            v0.d r0 = this.a;
            if (r0 != null) goto L5;
            return null;
        L5:
            return r0.b(r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public boolean c(IMMsgItem r2) {
            v0.d r0 = this.a;
            if (r0 != null) goto L5;
            return false;
        L5:
            return r0.c(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public void onError(String r2, int r3, String r4) {
            v0.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r2, r3, r4);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ v0.b a;
        final /* synthetic */ String b;
        final /* synthetic */ p c;

        c(p r1, v0.b r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = p.D(this.c).iterator();
        L4:
            if (r0.hasNext() == false) goto L25;
            c0 r1 = (c0) r0.next();
            if (r1 == null) goto L4;
            WeakReference<v0.b> r2 = r1.b;
            if (r2 == null) goto L4;
            if (r2.get() != this.a) goto L4;
            if (p1.k(this.b, r1.a) == false) goto L4;
            p.D(this.c).remove(r1);
            return;
        }
    }

    private static class c0 {
        String a;
        WeakReference<v0.b> b;

        c0(String r1, v0.b r2) {
            this.a = r1;
            this.b = new WeakReference(r2);
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ p c;

        d(p r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.c) != null) goto L5;
            return;
        L5:
            if (p.D(this.c).size() == 0) goto L42;
            ArrayList r0 = null;
            Iterator r1 = p.D(this.c).iterator();
        L9:
            if (r1.hasNext() == false) goto L22;
            c0 r2 = (c0) r1.next();
            if (r2 == null) goto L9;
            WeakReference<v0.b> r3 = r2.b;
            if (r3 == null) goto L9;
            v0.b r4 = r3.get();
            if (r4 != null) goto L17;
            if (r0 != null) goto L21;
            r0 = new ArrayList(5);
        L21:
            r0.add(r2);
            goto L9
        L17:
            if (p1.k(r2.a, this.a) == false) goto L9;
            r4.lg(this.a, this.b);
            goto L9
        L22:
            if (r0 == null) goto L25;
            p.D(this.c).removeAll(r0);
        L25:
            if (ChannelDefine.a == true) goto L41;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyMsgDeleted cid:%s, msgId:%s", new Object[]{this.a, this.b});
            return;
        L41:
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ int c;
        final /* synthetic */ p d;

        e(p r1, String r2, BaseImMsg r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.d) != null) goto L5;
            return;
        L5:
            if (p.D(this.d).size() == 0) goto L46;
            ArrayList r0 = null;
            Iterator r1 = p.D(this.d).iterator();
        L9:
            if (r1.hasNext() == false) goto L22;
            c0 r2 = (c0) r1.next();
            if (r2 == null) goto L9;
            WeakReference<v0.b> r3 = r2.b;
            if (r3 == null) goto L9;
            v0.b r4 = r3.get();
            if (r4 != null) goto L17;
            if (r0 != null) goto L21;
            r0 = new ArrayList(5);
        L21:
            r0.add(r2);
            goto L9
        L17:
            if (p1.k(r2.a, this.a) == false) goto L9;
            r4.W(this.b, this.c);
            goto L9
        L22:
            if (r0 == null) goto L25;
            p.D(this.d).removeAll(r0);
        L25:
            if (ChannelDefine.a == true) goto L45;
            Object[] r5 = new Object[3];
            r5[0] = this.a;
            BaseImMsg r6 = this.b;
            if (r6 == null) goto L29;
            String r7 = r6.toString();
        L30:
            r5[1] = r7;
            r5[2] = Integer.valueOf(this.c);
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyMsgStatuChanged cid:%s, msg:%s state:%d", r5);
            return;
        L29:
            r7 = "";
            goto L30
        L45:
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ p f;

        f(p r1, String r2, BaseImMsg r3, long r4, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.f) != null) goto L5;
            return;
        L5:
            if (p.D(this.f).size() == 0) goto L46;
            ArrayList r0 = null;
            Iterator r1 = p.D(this.f).iterator();
        L9:
            if (r1.hasNext() == false) goto L22;
            c0 r2 = (c0) r1.next();
            if (r2 == null) goto L9;
            WeakReference<v0.b> r3 = r2.b;
            if (r3 == null) goto L9;
            v0.b r4 = r3.get();
            if (r4 != null) goto L17;
            if (r0 != null) goto L21;
            r0 = new ArrayList(5);
        L21:
            r0.add(r2);
            goto L9
        L17:
            if (p1.k(r2.a, this.a) == false) goto L9;
            r4.Hb(this.b, this.c, this.d);
            goto L9
        L22:
            if (r0 == null) goto L25;
            p.D(this.f).removeAll(r0);
        L25:
            if (ChannelDefine.a == true) goto L45;
            Object[] r5 = new Object[3];
            r5[0] = this.a;
            BaseImMsg r6 = this.b;
            if (r6 == null) goto L29;
            String r7 = r6.toString();
        L30:
            r5[1] = r7;
            r5[2] = Long.valueOf(this.c);
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyMsgSendErrored cid:%s, msg:%s errorCode:%d", r5);
            return;
        L29:
            r7 = "";
            goto L30
        L45:
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ BaseImMsg c;
        final /* synthetic */ int d;
        final /* synthetic */ p f;

        g(p r1, String r2, BaseImMsg r3, BaseImMsg r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.f) != null) goto L5;
            return;
        L5:
            if (p.D(this.f).size() == 0) goto L49;
            ArrayList r0 = null;
            Iterator r1 = p.D(this.f).iterator();
        L9:
            if (r1.hasNext() == false) goto L22;
            c0 r2 = (c0) r1.next();
            if (r2 == null) goto L9;
            WeakReference<v0.b> r3 = r2.b;
            if (r3 == null) goto L9;
            v0.b r4 = r3.get();
            if (r4 != null) goto L17;
            if (r0 != null) goto L21;
            r0 = new ArrayList(5);
        L21:
            r0.add(r2);
            goto L9
        L17:
            if (p1.k(r2.a, this.a) == false) goto L9;
            r4.He(this.b, this.c, this.d);
            goto L9
        L22:
            if (r0 == null) goto L25;
            p.D(this.f).removeAll(r0);
        L25:
            if (ChannelDefine.a == true) goto L48;
            Object[] r5 = new Object[3];
            r5[0] = this.a;
            BaseImMsg r6 = this.b;
            String r7 = "";
            if (r6 == null) goto L29;
            String r8 = r6.toString();
        L30:
            r5[1] = r8;
            BaseImMsg r9 = this.c;
            if (r9 == null) goto L33;
            r7 = r9.toString();
        L33:
            r5[2] = r7;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyMsgReplaced cid:%s, msg:%s createMsg:%s", r5);
            return;
        L29:
            r8 = "";
            goto L30
        L48:
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ p c;

        h(p r1, String r2, BaseImMsg r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.c) != null) goto L5;
            return;
        L5:
            if (p.D(this.c).size() != 0) goto L8;
            return;
        L8:
            if (ChannelDefine.a == true) goto L14;
            Object[] r0 = new Object[3];
            r0[0] = this.a;
            r0[1] = this.b;
            if (p.D(this.c) == null) goto L12;
            int r6 = p.D(this.c).size();
        L13:
            r0[2] = Integer.valueOf(r6);
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyReceiveMsg cid:%s, msg:%s, listener size:%d", r0);
            goto L14
        L12:
            r6 = 0;
        L14:
            ArrayList r1 = null;
            Iterator r7 = p.D(this.c).iterator();
        L16:
            if (r7.hasNext() == false) goto L35;
            c0 r8 = (c0) r7.next();
            if (r8 == null) goto L16;
            WeakReference<v0.b> r9 = r8.b;
            if (r9 == null) goto L16;
            v0.b r10 = r9.get();
            if (r10 != null) goto L24;
            if (r1 != null) goto L34;
            r1 = new ArrayList(5);
        L34:
            r1.add(r8);
            goto L16
        L24:
            if (p1.k(r8.a, this.a) == true) goto L31;
            if (r10.Ud(this.a, this.b) == true) goto L31;
            if (ChannelDefine.a == true) goto L16;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyReceiveMsg cid:%s, msg:%s, listener:%s, listengroup:%s", new Object[]{this.a, this.b, r10, r8.a});
        L31:
            r10.ye(this.b);
            goto L16
        L35:
            if (r1 == null) goto L38;
            p.D(this.c).removeAll(r1);
        L38:
            if (ChannelDefine.a == true) goto L62;
            Object[] r2 = new Object[2];
            r2[0] = this.a;
            BaseImMsg r3 = this.b;
            if (r3 == null) goto L42;
            String r4 = r3.toString();
        L43:
            r2[1] = r4;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyReceiveMsg cid:%s, msg:%s", r2);
            return;
        L42:
            r4 = "";
            goto L43
        }
    }

    class i implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ p c;

        i(p r1, String r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.D(this.c) != null) goto L5;
            return;
        L5:
            if (p.D(this.c).size() == 0) goto L42;
            ArrayList r0 = null;
            Iterator r1 = p.D(this.c).iterator();
        L9:
            if (r1.hasNext() == false) goto L22;
            c0 r2 = (c0) r1.next();
            if (r2 == null) goto L9;
            WeakReference<v0.b> r3 = r2.b;
            if (r3 == null) goto L9;
            v0.b r4 = r3.get();
            if (r4 != null) goto L17;
            if (r0 != null) goto L21;
            r0 = new ArrayList(5);
        L21:
            r0.add(r2);
            goto L9
        L17:
            if (p1.k(r2.a, this.a) == false) goto L9;
            r4.af(this.a, this.b);
            goto L9
        L22:
            if (r0 == null) goto L25;
            p.D(this.c).removeAll(r0);
        L25:
            if (ChannelDefine.a == true) goto L41;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "notifyReceiveMsg cid:%s, unreadNum:%s", new Object[]{this.a, String.valueOf(this.b)});
            return;
        L41:
            return;
        }
    }

    class j implements com.yy.hiyo.im.j {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ p b;

        j(p r1, BaseImMsg r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(j r0, String r1, BaseImMsg r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(String r3, BaseImMsg r4) {
            p.o(this.b, r3, r4.getMsgId(), r4.getCseq());
        }

        @Override // com.yy.hiyo.im.j
        public void a(final String r4, String r5, BaseImMsg r6) {
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "deleteMessage onSuccess", new Object[0]);
            com.yy.base.taskexecutor.j r7 = p.n(this.b);
            final BaseImMsg r8 = this.a;
            r7.execute(new com.yy.hiyo.channel.service.msg.localModel.o(this, r4, r8), 0);
            ToastUtils.l(com.yy.base.g.b, R.string.im_message_deleted);
        }

        @Override // com.yy.hiyo.im.j
        public void b(String r1, String r2, BaseImMsg r3, Error r4) {
        }
    }

    class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ int c;
        final /* synthetic */ p d;

        k(p r1, String r2, BaseImMsg r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.F(this.d) == null) goto L5;
            com.yy.hiyo.channel.base.db.b r1 = p.F(this.d);
            String r2 = this.a;
            BaseImMsg r3 = this.b;
            r1.I(r2, r3, r3.getCseq(), this.b.getFrom());
        L5:
            p.p(this.d, this.a, this.b, this.c);
        }
    }

    class l implements Runnable {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ p d;

        l(p r1, BaseImMsg r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setMsgState(this.b);
            if (p.F(this.d) == null) goto L5;
            com.yy.hiyo.channel.base.db.b r1 = p.F(this.d);
            String r2 = this.c;
            BaseImMsg r3 = this.a;
            r1.I(r2, r3, r3.getCseq(), this.a.getFrom());
        L5:
            p.p(this.d, this.c, this.a, this.b);
        }
    }

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ p c;

        m(p r1, String r2, BaseImMsg r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.q(this.c, this.a, this.b);
        }
    }

    class n implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ BaseImMsg b;
        final /* synthetic */ p c;

        n(p r1, String r2, BaseImMsg r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.q(this.c, this.a, this.b);
        }
    }

    class o implements Runnable {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ String b;
        final /* synthetic */ p c;

        o(p r1, BaseImMsg r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.s(p.r() + 1);
            BaseImMsgWrap r0 = new BaseImMsgWrap(this.a);
            r0.setMsgId("" + p.r());
            r0.setCseq("" + p.r());
            this.c.d2(this.b, r0);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.msg.localModel.p$p, reason: collision with other inner class name */
    class C1711p extends com.yy.hiyo.proto.callback.d<SendMsgRes> {
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ BaseImMsg h;
        final /* synthetic */ long i;
        final /* synthetic */ p j;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.msg.localModel.p$p$a */
        class a implements Runnable {
            final /* synthetic */ C1711p a;

            a(C1711p r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1711p r0 = this.a;
                p.t(r0.j, r0.d, r0.h, 2, "", -1);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.msg.localModel.p$p$b */
        class b implements Runnable {
            final /* synthetic */ C1711p a;

            b(C1711p r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1711p r0 = this.a;
                p.t(r0.j, r0.d, r0.h, 2, "", -1);
            }
        }

        C1711p(p r1, String r2, String r3, String r4, BaseImMsg r5, long r6) {
            this.j = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
            this.i = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, String r12, int r13) {
            com.yy.base.logger.m.d("FTRoomGroupMsgModel", "retryWhenError can retry:%b, reason:%s, code:%d", new Object[]{Boolean.valueOf(r11), r12, Integer.valueOf(r13)});
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, false, r13);
            com.yy.base.taskexecutor.u.X(new b(this), 5000);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, false, 99);
            com.yy.base.taskexecutor.u.X(new a(this), 5000);
            com.yy.base.logger.m.d("FTRoomGroupMsgModel", "retryWhenTimeout:%b", new Object[]{Boolean.valueOf(r11)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull SendMsgRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull SendMsgRes r26, long r27, String r29) {
            super.l(r26, r27, r29);
            IMMsgItem r3 = r26.msg;
            if (com.yy.hiyo.proto.r.u(r27) == false) goto L40;
            RoomTrack.INSTANCE.roomSpeakSuccess(this.d, this.f, this.g);
            if (r3 == null) goto L20;
            List<IMMsgSection> r4 = r3.sections;
            if (com.yy.base.utils.r.f(r4) == true) goto L20;
            List<MsgSection> r10 = this.h.getSections();
            if (com.yy.base.utils.r.f(r10) == true) goto L20;
            if (r4.size() < r10.size()) goto L13;
            int r11 = r10.size();
        L14:
            int r12 = 0;
        L15:
            if (r12 >= r11) goto L20;
            String r13 = r4.get(r12).extention;
            if (p1.G(r13) == false) goto L19;
            r10.get(r12).setExtention(r13);
        L19:
            r12 = r12 + 1;
            goto L15
        L13:
            r11 = r4.size();
        L20:
            if (r3 != null) goto L22;
        L39:
            p.t(this.j, this.d, this.h, 1, r3.msgid, r3.ts.longValue());
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "sendMsg success:%d, msg:%s, msgID:%s", new Object[]{Long.valueOf(r27), r26, r3.msgid});
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, true, 0);
            return;
        L22:
            if (r3.from_umark == null) goto L39;
            ArrayList r5 = new ArrayList(r3.from_umark.medal_id);
            this.h.setHonerIds(r5);
            if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class) == null) goto L27;
            ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).uH(r5);
        L27:
            if (r3.from_umark.cards == null) goto L34;
            ArrayList r6 = new ArrayList();
            Iterator<SimpleCardInfo> r14 = r3.from_umark.cards.iterator();
        L30:
            if (r14.hasNext() == false) goto L32;
            SimpleCardInfo r15 = r14.next();
            r6.add(new u1(r15.card_type.intValue(), r15.level.intValue(), r15.name, r15.fid, r15.sub_type));
            goto L30
        L32:
            this.h.updateUserCards(r6);
            ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).xy(r6);
        L34:
            if (r3.from_umark.ktv_popularity_level == null) goto L36;
            ArrayList r2 = new ArrayList();
            r2.add(r3.from_umark.ktv_popularity_level);
            this.h.getMedalList().n(r2);
        L36:
            UserInfo r7 = r3.from_uinfo;
            if (r7 == null) goto L39;
            PrivilegeHelper.a.h(r7.uid.longValue(), r3.from_umark.chat_bubble_id.intValue(), r3.from_umark.nick_color_id.intValue());
            goto L39
        L40:
            p.t(this.j, this.d, this.h, 2, r3.msgid, r3.ts.longValue());
            p.u(this.j, this.d, this.h, r27, r26.result.errmsg);
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, false, r27);
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "sendMsg fail:%d, msg:%s, msgID:%s", new Object[]{Long.valueOf(r27), r26, r3.msgid});
        }
    }

    class q extends com.yy.hiyo.proto.callback.d<net.ihago.channel.srv.mgr.SendMsgRes> {
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ BaseImMsg h;
        final /* synthetic */ long i;
        final /* synthetic */ p j;

        class a implements Runnable {
            final /* synthetic */ q a;

            a(q r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.a;
                p.t(r0.j, r0.d, r0.h, 2, "", -1);
            }
        }

        class b implements Runnable {
            final /* synthetic */ q a;

            b(q r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                q r0 = this.a;
                p.t(r0.j, r0.d, r0.h, 2, "", -1);
            }
        }

        q(p r1, String r2, String r3, String r4, BaseImMsg r5, long r6) {
            this.j = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
            this.i = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, String r12, int r13) {
            com.yy.base.logger.m.d("FTRoomGroupMsgModel", "retryWhenError can retry:%b, reason:%s, code:%d", new Object[]{Boolean.valueOf(r11), r12, Integer.valueOf(r13)});
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, false, r13);
            com.yy.base.taskexecutor.u.X(new b(this), 5000);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, false, 99);
            com.yy.base.taskexecutor.u.X(new a(this), 5000);
            com.yy.base.logger.m.d("FTRoomGroupMsgModel", "retryWhenTimeout:%b", new Object[]{Boolean.valueOf(r11)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull net.ihago.channel.srv.mgr.SendMsgRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull net.ihago.channel.srv.mgr.SendMsgRes r26, long r27, String r29) {
            super.l(r26, r27, r29);
            IMMsgItem r3 = r26.msg;
            if (com.yy.hiyo.proto.r.u(r27) == false) goto L41;
            RoomTrack.INSTANCE.roomSpeakSuccess(this.d, this.f, this.g);
            if (r3 == null) goto L20;
            List<IMMsgSection> r4 = r3.sections;
            if (com.yy.base.utils.r.f(r4) == true) goto L20;
            List<MsgSection> r10 = this.h.getSections();
            if (com.yy.base.utils.r.f(r10) == true) goto L20;
            if (r4.size() < r10.size()) goto L13;
            int r11 = r10.size();
        L14:
            int r12 = 0;
        L15:
            if (r12 >= r11) goto L20;
            String r13 = r4.get(r12).extention;
            if (p1.G(r13) == false) goto L19;
            r10.get(r12).setExtention(r13);
        L19:
            r12 = r12 + 1;
            goto L15
        L13:
            r11 = r4.size();
        L20:
            if (r3 != null) goto L22;
        L39:
            p.t(this.j, this.d, this.h, 1, r3.msgid, r3.ts.longValue());
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "sendMsg success:%d, msg:%s, msgID:%s", new Object[]{Long.valueOf(r27), r26, r3.msgid});
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, true, 0);
            return;
        L22:
            if (r3.from_umark == null) goto L39;
            ArrayList r5 = new ArrayList(r3.from_umark.medal_id);
            this.h.setHonerIds(r5);
            if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class) == null) goto L27;
            ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).uH(r5);
        L27:
            if (r3.from_umark.cards == null) goto L34;
            ArrayList r6 = new ArrayList();
            Iterator<SimpleCardInfo> r14 = r3.from_umark.cards.iterator();
        L30:
            if (r14.hasNext() == false) goto L32;
            SimpleCardInfo r15 = r14.next();
            r6.add(new u1(r15.card_type.intValue(), r15.level.intValue(), r15.name, r15.fid, r15.sub_type));
            goto L30
        L32:
            this.h.updateUserCards(r6);
            ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).xy(r6);
        L34:
            if (r3.from_umark.ktv_popularity_level == null) goto L36;
            ArrayList r2 = new ArrayList();
            r2.add(r3.from_umark.ktv_popularity_level);
            this.h.getMedalList().n(r2);
        L36:
            UserInfo r7 = r3.from_uinfo;
            if (r7 == null) goto L39;
            PrivilegeHelper.a.h(r7.uid.longValue(), r3.from_umark.chat_bubble_id.intValue(), r3.from_umark.nick_color_id.intValue());
            goto L39
        L41:
            if (r27 != 1968) goto L43;
            this.h.setSensitiveRevoked(true);
            p.t(this.j, this.d, this.h, 1, r3.msgid, System.currentTimeMillis());
        L44:
            p.u(this.j, this.d, this.h, r27, r26.result.errmsg);
            com.yy.hiyo.channel.base.a.o("channel/sendmsg", SystemClock.uptimeMillis() - this.i, false, r27);
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "sendMsg fail:%d, msg:%s, msgID:%s", new Object[]{Long.valueOf(r27), r26, r3.msgid});
            return;
        L43:
            p.t(this.j, this.d, this.h, 2, r3.msgid, r3.ts.longValue());
            goto L44
        }
    }

    class r implements Runnable {
        final /* synthetic */ p a;

        r(p r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.F(this.a) == null) goto L6;
            p.F(this.a).n();
            return;
        }
    }

    class s implements Runnable {
        final /* synthetic */ p a;

        s(p r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.v(this.a).clear();
            p.w(this.a).clear();
        }
    }

    class t implements Runnable {
        final /* synthetic */ p a;

        t(p r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = p.v(this.a).keySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L10;
            String r1 = (String) r0.next();
            if (p1.G(r1) == false) goto L4;
            com.yy.hiyo.channel.base.db.a r2 = (com.yy.hiyo.channel.base.db.a) p.v(this.a).get(r1);
            if (r2 == null) goto L4;
            r2.m();
            goto L4
        }
    }

    class u extends com.yy.hiyo.proto.callback.d<net.ihago.channel.srv.mgr.SendMsgRes> {
        final /* synthetic */ p d;

        u(p r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull net.ihago.channel.srv.mgr.SendMsgRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull net.ihago.channel.srv.mgr.SendMsgRes r1, long r2, String r4) {
            super.l(r1, r2, r4);
            if (com.yy.hiyo.proto.r.u(r2) == false) goto L6;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "RevokeMsgReq onSuccess", new Object[0]);
            return;
        }
    }

    class v implements Runnable {
        final /* synthetic */ v0.c a;
        final /* synthetic */ String b;
        final /* synthetic */ BaseImMsg c;
        final /* synthetic */ p d;

        v(p r1, v0.c r2, String r3, BaseImMsg r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            v0.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b, this.c);
            return;
        }
    }

    class w implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ p b;

        w(p r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.db.a r4 = p.x(this.b, this.a);
            p.y(this.b, this.a, r4, 0, r4.j());
            if (ChannelDefine.a == true) goto L6;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, setUnreadNumZero", new Object[]{this.a});
            return;
        }
    }

    class x implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ v0.c b;
        final /* synthetic */ p c;

        class a implements Runnable {
            final /* synthetic */ BaseImMsg a;
            final /* synthetic */ x b;

            a(x r1, BaseImMsg r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                x r0 = this.b;
                v0.c r1 = r0.b;
                if (r1 == null) goto L6;
                r1.a(r0.a, this.a);
                return;
            }
        }

        x(p r1, String r2, v0.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseImMsg r0 = p.x(this.c, this.a).i();
            if (ChannelDefine.a == true) goto L9;
            Object[] r1 = new Object[2];
            r1[0] = this.a;
            if (r0 == null) goto L7;
            Object r3 = r0;
        L8:
            r1[1] = r3;
            com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, getLastMsg:%s", r1);
            goto L9
        L7:
            r3 = "";
        L9:
            com.yy.base.taskexecutor.u.W(new a(this, r0));
        }
    }

    class y implements Runnable {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ com.yy.hiyo.channel.service.msg.a.InterfaceC1708a b;
        final /* synthetic */ String c;
        final /* synthetic */ p d;

        class a implements Runnable {
            final /* synthetic */ y a;

            a(y r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                y r0 = this.a;
                com.yy.hiyo.channel.service.msg.a.InterfaceC1708a r1 = r0.b;
                if (r1 == null) goto L6;
                r1.d(r0.c, r0.a);
                return;
            }
        }

        y(p r1, BaseImMsg r2, com.yy.hiyo.channel.service.msg.a.InterfaceC1708a r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.z(this.d, this.a) == true) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        }
    }

    class z implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.hiyo.channel.service.msg.a.InterfaceC1708a b;
        final /* synthetic */ p c;

        class a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ z b;

            a(z r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator r0 = this.a.iterator();
            L4:
                if (r0.hasNext() == false) goto L10;
                BaseImMsg r1 = (BaseImMsg) r0.next();
                if (r1 == null) goto L4;
                com.yy.hiyo.channel.service.msg.a.InterfaceC1708a r2 = this.b.b;
                if (r2 == null) goto L4;
                r2.d(r1.getCid(), r1);
                goto L4
            }
        }

        z(p r1, List r2, com.yy.hiyo.channel.service.msg.a.InterfaceC1708a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
            ArrayList r1 = null;
        L4:
            if (r0.hasNext() == false) goto L13;
            BaseImMsg r2 = (BaseImMsg) r0.next();
            if (r2 == null) goto L7;
            if (p.z(this.c, r2) == false) goto L4;
            if (r1 != null) goto L12;
            r1 = new ArrayList(this.a.size());
        L12:
            r1.add(r2);
            goto L4
        L7:
            return;
        L13:
            ArrayList r3 = new ArrayList(this.a.size());
            r3.addAll(this.a);
            if (r1 == null) goto L17;
            r3.removeAll(r1);
        L17:
            if (r3.size() != 0) goto L19;
            return;
        L19:
            com.yy.base.taskexecutor.u.W(new a(this, r3));
        }
    }

    static {
        boolean r0 = com.yy.base.g.a;
        i = false;
        j = 0;
    }

    public p(long r3, com.yy.hiyo.channel.service.msg.localModel.a r5) {
        this.a = com.yy.base.taskexecutor.u.m(false, false);
        this.b = false;
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = r3;
        this.d = r5;
    }

    static /* synthetic */ void A(p r0, String r1, CInterregion r2, v0.h r3, int r4, boolean r5, v0.d r6) {
        r0.O(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ List B(List r0, long r1, int r3) {
        return Q(r0, r1, r3);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.db.a C(p r0, String r1) {
        return r0.P(r1);
    }

    static /* synthetic */ ArrayList D(p r0) {
        return r0.g;
    }

    static /* synthetic */ ArrayList E(p r0, ArrayList r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.db.b F(p r0) {
        return r0.c;
    }

    private boolean G(String r13, BaseImMsg r14, boolean r15) {
        if (r14 != null) goto L6;
        return false;
    L6:
        if (ChannelDefine.a == true) goto L8;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, add msg:%s, cseqid:%s", new Object[]{r13, r14.toString(), r14.getCseq()});
    L8:
        com.yy.hiyo.channel.base.db.a r1 = N(r13);
        if (i == false) goto L17;
        List<BaseImMsg> r4 = r1.a;
        if (r4 != null) goto L13;
    L24:
        BaseImMsg r5 = r1.e(r14.getMsgId(), 100);
        if (r5 == null) goto L27;
    L29:
        if (r5 == null) goto L43;
        if (r15 == false) goto L33;
        return true;
    L33:
        if (r5.getMsgState() == 1) goto L38;
        r5.setMsgState(1);
        r5.setMsgId(r14.getMsgId());
        r5.setSeqid(r14.getSeqid());
        r5.setTs(r14.getTs());
        n0(r13, r5, 1);
        com.yy.hiyo.channel.base.db.b r6 = this.c;
        if (r6 == null) goto L38;
        r6.I(r13, r5, r14.getCseq(), r14.getFrom());
    L38:
        if (r14.isFirstCharge() == false) goto L42;
        r5.setFirstCharge(true);
        com.yy.hiyo.channel.base.db.b r7 = this.c;
        if (r7 == null) goto L42;
        r7.I(r13, r5, r14.getCseq(), r14.getFrom());
    L42:
        return true;
    L43:
        if (r15 == true) goto L46;
        r14.setMsgState(1);
    L46:
        if (r1.a != null) goto L48;
        r1.a = new ArrayList();
    L48:
        r1.a.add(r14);
        if (r1.g == false) goto L53;
        long r9 = 0;
    L51:
        z0(r13, r1, r9, r14.getMsgId());
    L63:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r14.getFlags(), 2) == true) goto L65;
        y0(r13, r1, r14.getMsgId());
    L65:
        x0(r13, r1, r14.getMsgId());
        com.yy.hiyo.channel.base.db.b r2 = this.c;
        if (r2 == null) goto L68;
        r2.v(r13, r14);
    L68:
        if (r15 == true) goto L70;
        o0(r13, r14);
    L70:
        return false;
    L53:
        if (r1.f >= 0) goto L56;
        r1.f = 0;
    L56:
        if ((r14 instanceof SysTextMsg) == true) goto L63;
        if ((r14 instanceof HideMsg) == true) goto L63;
        if (com.yy.hiyo.channel.component.textgroup.a.a(r14.getFlags(), 2) == true) goto L63;
        r9 = r1.f + 1;
        goto L51
    L27:
        if (p1.G(r14.getCseq()) == false) goto L29;
        r5 = r1.f(r14.getCseq(), 100);
        goto L29
    L13:
        if (r4.size() <= 1000) goto L24;
        BaseImMsg r8 = r1.a.get(0);
        if (r8 == null) goto L24;
    L23:
        I(r13, r8.getMsgId(), r8.getCseq(), true);
        goto L24
    L17:
        List<BaseImMsg> r10 = r1.a;
        if (r10 == null) goto L24;
        if (r10.size() <= 500) goto L24;
        r8 = r1.a.get(0);
        if (r8 == null) goto L24;
        goto L23
    }

    private void H(String r2, String r3, String r4) {
        I(r2, r3, r4, false);
    }

    private void I(String r16, String r17, String r18, boolean r19) {
        boolean r2 = false;
        boolean r9 = true;
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, delete msg:%s", new Object[]{r16, r17});
    L5:
        com.yy.hiyo.channel.base.db.a r10 = N(r16);
        BaseImMsg r11 = r10.d(r17);
        if (r11 == null) goto L44;
        String r14 = "";
        if (p1.k(r10.c, r11.getMsgId()) == false) goto L10;
        BaseImMsg r0 = r10.g(r11);
        long r3 = r10.f;
        if (r0 == null) goto L21;
        String r5 = r0.getMsgId();
    L22:
        z0(r16, r10, r3, r5);
    L23:
        r10.n(r11);
        if (p1.k(r11.getMsgId(), r10.d) == false) goto L31;
        BaseImMsg r1 = r10.i();
        if (r1 == null) goto L28;
        String r4 = r1.getMsgId();
    L29:
        x0(r16, r10, r4);
        goto L31
    L28:
        r4 = "";
    L31:
        if (p1.k(r11.getMsgId(), r10.e) == false) goto L36;
        BaseImMsg r6 = r10.k();
        if (r6 == null) goto L35;
        r14 = r6.getMsgId();
    L35:
        y0(r16, r10, r14);
    L36:
        long r7 = r11.getDBId();
        com.yy.hiyo.channel.base.db.b r8 = this.c;
        if (r8 != null) goto L39;
    L51:
        if (r9 == false) goto L55;
        if (r19 == true) goto L56;
        j0(r16, r17);
        return;
    L56:
        return;
    L55:
        return;
    L39:
        if (r7 > 0) goto L41;
        r8.x(r16, r11.getMsgId());
        goto L51
    L41:
        if (r8.w(r16, r7) == true) goto L51;
        this.c.x(r16, r11.getMsgId());
        goto L51
    L21:
        r5 = "";
        goto L22
    L10:
        if (r10.f <= 0) goto L23;
        if (p1.G(r10.c) == false) goto L23;
        if (com.yy.hiyo.channel.component.textgroup.a.a(r11.getFlags(), 2) == true) goto L23;
        if (r10.l(r11.getMsgId(), r10.c) == false) goto L23;
        r3 = r10.f - 1;
        r5 = r10.c;
        goto L22
    L44:
        com.yy.hiyo.channel.base.db.b r12 = this.c;
        if (r12 == null) goto L47;
        r2 = r12.x(r16, r11.getMsgId());
    L47:
        com.yy.hiyo.channel.base.db.a r13 = P(r16);
        BaseImMsg r15 = r13.f(r18, 100);
        if (r15 == null) goto L50;
        r15.setMsgState(3);
        r13.n(r15);
        goto L51
    L50:
        r9 = r2;
        goto L51
    }

    private void L(final String r7, com.yy.hiyo.channel.cbase.publicscreen.callback.e r8, final v0.c r9) {
        int r2 = 0;
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s", new Object[]{r7});
    L5:
        List<BaseImMsg> r0 = N(r7).h();
        if (r0 != null) goto L11;
        com.yy.hiyo.channel.base.db.b r4 = this.c;
        if (r4 == null) goto L11;
        r0 = r4.z(r7);
    L11:
        if (ChannelDefine.a == true) goto L15;
        if (r0 == null) goto L14;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, findMsg result:%s", new Object[]{r7, r0.toString()});
        goto L15
    L14:
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, not findMsg ", new Object[]{r7});
    L15:
        final BaseImMsg r1 = null;
        if (r0 != null) goto L18;
    L28:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.service.msg.localModel.d(r9, r7, r1));
        return;
    L18:
        if (r0.isEmpty() == true) goto L28;
        ArrayList r3 = new ArrayList(r0);
    L21:
        if (r2 >= r3.size()) goto L28;
        BaseImMsg r5 = (BaseImMsg) r3.get(r2);
        if (r8 == null) goto L27;
        if (r8.a(r5, r2) == false) goto L27;
        r1 = r5;
    L27:
        r2 = r2 + 1;
        goto L21
    }

    private void M(String r7, String r8, v0.c r9) {
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, findMsg msgID:%s", new Object[]{r7, r8});
    L5:
        BaseImMsg r0 = N(r7).d(r8);
        if (r0 != null) goto L11;
        com.yy.hiyo.channel.base.db.b r5 = this.c;
        if (r5 == null) goto L11;
        r0 = r5.y(r7, r8);
    L11:
        if (ChannelDefine.a == true) goto L15;
        if (r0 == null) goto L14;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, findMsg msgID:%s result:%s", new Object[]{r7, r8, r0.toString()});
        goto L15
    L14:
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, not findMsg msgID:%s", new Object[]{r7, r8});
    L15:
        com.yy.base.taskexecutor.u.W(new v(this, r9, r7, r0));
    }

    private synchronized com.yy.hiyo.channel.base.db.a N(String r7) {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.c == null) goto L6;
    L8:
        com.yy.hiyo.channel.base.db.a r0 = this.e.get(r7);     // Catch: Throwable -> L23
        if (r0 != null) goto L21;
        com.yy.hiyo.channel.base.db.b r1 = this.c;     // Catch: Throwable -> L23
        if (r1 == null) goto L13;
        r0 = r1.A(r7);     // Catch: Throwable -> L23
    L13:
        if (r0 != null) goto L18;
        r0 = new com.yy.hiyo.channel.base.db.a();     // Catch: Throwable -> L23
        com.yy.hiyo.channel.base.db.b r2 = this.c;     // Catch: Throwable -> L23
        if (r2 == null) goto L20;
        r2.u(r7, r0);     // Catch: Throwable -> L23
    L20:
        this.e.put(r7, r0);     // Catch: Throwable -> L23
        goto L21
    L18:
        if (ChannelDefine.a == true) goto L20;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "ChannelMsgData data fromDB:%s!", new Object[]{r0.toString()});     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);
        return r0;
    L6:
        if (this.b == false) goto L8;
        com.yy.hiyo.channel.base.db.b r3 = this.d.a(this.h);     // Catch: Throwable -> L23
        this.c = r3;     // Catch: Throwable -> L23
        r3.G(new com.yy.hiyo.channel.service.msg.localModel.f());     // Catch: Throwable -> L23
        goto L8
    }

    private void O(String r9, CInterregion r10, v0.h r11, int r12, boolean r13, v0.d r14) {
        ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).b2(r9, r10, r11, r12, r13, new b0(this, r14, r11));
    }

    private synchronized com.yy.hiyo.channel.base.db.a P(String r3) {
        monitor-enter(this);
        com.yy.hiyo.channel.base.db.a r0 = this.f.get(r3);     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new com.yy.hiyo.channel.base.db.a();     // Catch: Throwable -> L8
        this.f.put(r3, r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    private static List<BaseImMsg> Q(List<BaseImMsg> r6, long r7, int r9) {
        if (r6 == null) goto L15;
        ArrayList r0 = new ArrayList();
        int r1 = r6.size() - 1;
    L4:
        if (r1 < 0) goto L13;
        BaseImMsg r2 = r6.get(r1);
        if (r2 == null) goto L12;
        if (r2.getFrom() != r7) goto L12;
        r0.add(r2);
        if (r0.size() >= r9) goto L13;
    L12:
        r1 = r1 - 1;
    L13:
        return r0;
    L15:
        return Collections.emptyList();
    }

    private void R(String r7, BaseImMsg r8, int r9, String r10, long r11) {
        if (r9 == 1) goto L5;
        if (r9 == 2) goto L10;
    L15:
        if (ChannelDefine.a == true) goto L18;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "handleMsgStates cid:%s, msgid:%s, ts:%s", new Object[]{r7, r10, String.valueOf(r11)});
        return;
    L18:
        return;
    L10:
        if (r8.getMsgState() == 2) goto L15;
        if (r8.getMsgState() == 1) goto L15;
        com.yy.base.taskexecutor.j r4 = this.a;
        Runnable r5 = new l(this, r8, r9, r7);
    L7:
        r4.execute(r5, 0);
        goto L15
    L5:
        if (r8.getMsgState() == 1) goto L15;
        r8.setMsgId(r10);
        r8.setSeqid(r8.getSeqid());
        r8.setMsgState(r9);
        r8.setTs(r11);
        r4 = this.a;
        r5 = new k(this, r7, r8, r9);
        goto L7
    }

    private boolean S(BaseImMsg r6) {
        if (r6.isRevokeMsg() == false) goto L6;
        t0(r6.getCid(), r6);
        return true;
    L6:
        boolean r0 = G(r6.getCid(), r6, false);
        if (r6.isReplyMsg() == false) goto L10;
        s0(r6);
    L10:
        if (r0 == false) goto L14;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "onReceiveMsg, cid:%s, msg:%s, finded!", new Object[]{r6.getCid(), r6});
        return true;
    L14:
        if (ChannelDefine.a == true) goto L16;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "onReceiveMsg, cid:%s, msg:%s", new Object[]{r6.getCid(), r6});
    L16:
        return false;
    }

    private /* synthetic */ void T(String r4, BaseImMsg r5) {
        com.yy.hiyo.channel.base.db.a r0 = P(r4);
        if (r0.f(r5.getCseq(), 100) == null) goto L5;
        return;
    L5:
        if (ChannelDefine.a == true) goto L7;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, add msg:%s", new Object[]{r4, r5});
    L7:
        r0.b(r5);
    }

    private /* synthetic */ void U(String r6, List r7) {
        com.yy.hiyo.channel.base.db.a r0 = P(r6);
        Iterator r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        BaseImMsg r1 = (BaseImMsg) r8.next();
        if (r0.f(r1.getCseq(), 100) != null) goto L4;
        if (ChannelDefine.a == true) goto L10;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, add msg:%s", new Object[]{r6, r1});
    L10:
        r0.b(r1);
        goto L4
    }

    private /* synthetic */ void V(String r2) {
        this.e.remove(r2);
        this.f.remove(r2);
        com.yy.hiyo.channel.base.db.b r0 = this.c;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    private /* synthetic */ void W(String r2, String r3) {
        H(r2, r3, "");
    }

    private /* synthetic */ void X(String r11) {
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, exitMsgPage!", new Object[]{r11});
    L5:
        com.yy.hiyo.channel.base.db.a r0 = N(r11);
        if (r0.g == false) goto L8;
        z0(r11, r0, 0, r0.j());
    L8:
        r0.g = false;
    }

    private /* synthetic */ void Y(String r1, String r2, v0.c r3) {
        M(r1, r2, r3);
    }

    private /* synthetic */ void Z(String r1, com.yy.hiyo.channel.cbase.publicscreen.callback.e r2, v0.c r3) {
        L(r1, r2, r3);
    }

    public static /* synthetic */ void a(p r0, String r1, String r2, BaseImMsg r3, int r4) {
        r0.f0(r1, r2, r3, r4);
    }

    private static /* synthetic */ void a0(v0.c r0, String r1, BaseImMsg r2) {
        if (r0 == null) goto L5;
        r0.a(r1, r2);
        return;
    }

    public static /* synthetic */ void b(p r0, String r1) {
        r0.V(r1);
    }

    private static /* synthetic */ BaseImMsg b0(String r2, BaseImMsg r3) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class) == null) goto L5;
        ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().a(r2, r3);
    L5:
        return r3;
    }

    public static /* synthetic */ void c(p r0, String r1, List r2) {
        r0.U(r1, r2);
    }

    private /* synthetic */ void c0(String r11) {
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "cid:%s, inMsgPage!", new Object[]{r11});
    L5:
        com.yy.hiyo.channel.base.db.a r0 = N(r11);
        z0(r11, r0, 0, r0.j());
        r0.g = true;
    }

    public static /* synthetic */ void d(String r0, BaseImMsg r1) {
        e0(r0, r1);
    }

    private /* synthetic */ void d0(String r4, String r5) {
        List<BaseImMsg> r6 = N(r4).h();
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.isEmpty() == true) goto L17;
        ArrayList r0 = new ArrayList(r6);
        int r7 = 0;
    L8:
        if (r7 >= r0.size()) goto L18;
        BaseImMsg r1 = (BaseImMsg) r0.get(r7);
        if (p1.m(r1.getQuoteId(), r5) == false) goto L12;
        r1.setQuoteRevoked(true);
    L12:
        r7 = r7 + 1;
        goto L8
    L18:
        return;
    }

    public static /* synthetic */ void e(p r0, String r1, String r2) {
        r0.d0(r1, r2);
    }

    private static /* synthetic */ void e0(String r4, BaseImMsg r5) {
        if ((r5 instanceof ImageMsg) == true) goto L7;
        if ((r5 instanceof TextImageMsg) == true) goto L7;
    L14:
        if ((r5 instanceof VideoMsg) == true) goto L16;
        return;
    L16:
        if (r5.getMsgType() != IMSecType.IST_VIDEO.getValue()) goto L21;
        String r6 = ((VideoMsg) r5).getVideoUrl();
        com.yy.framework.core.v.r().e(com.yy.appbase.a.D, r6);
        return;
    L21:
        return;
    L7:
        if (r5.getFrom() == com.yy.appbase.account.b.n()) goto L14;
        Message r7 = Message.obtain();
        r7.what = com.yy.framework.core.d.CLOSE_WINDOW_PHOTO_WHEN_MSG_REVOKED;
        Bundle r0 = new Bundle();
        r0.putInt("from_entrance", 1);
        if ((r5 instanceof ImageMsg) == false) goto L11;
        ImageMsg r8 = (ImageMsg) r5;
    L12:
        r0.putString(RemoteMessageConst.Notification.URL, r8.getImageUrl());
        r7.setData(r0);
        com.yy.framework.core.v.r().v(r7);
        return;
    L11:
        r8 = ((TextImageMsg) r5).getImageMsg();
        goto L12
    }

    public static /* synthetic */ void f(p r0, String r1) {
        r0.c0(r1);
    }

    private /* synthetic */ void f0(String r8, String r9, BaseImMsg r10, int r11) {
        com.yy.hiyo.channel.base.db.a r0 = N(r8);
        BaseImMsg r1 = r0.d(r9);
        boolean r2 = true;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "replaceMsg findMsg = %s", new Object[]{r1});
        if (r1 != null) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "replaceMsg findMsg null, channelData =  %s", new Object[]{r0});
    L5:
        if (r1 != null) goto L9;
        com.yy.hiyo.channel.base.db.b r3 = this.c;
        if (r3 == null) goto L9;
        r1 = r3.y(r8, r9);
    L10:
        if (r1 != null) goto L12;
        return;
    L12:
        com.yy.hiyo.channel.base.db.b r4 = this.c;
        if (r4 == null) goto L15;
        r4.F(r8, r9, r10);
    L15:
        if (r2 == true) goto L19;
        int r12 = r0.a.indexOf(r1);
        if (r12 < 0) goto L19;
        r0.a.remove(r1);
        r0.a.add(r12, r10);
    L19:
        k0(r8, r1, r10, r11);
        return;
    L9:
        r2 = false;
        goto L10
    }

    public static /* synthetic */ BaseImMsg g(String r0, BaseImMsg r1) {
        return b0(r0, r1);
    }

    public static /* synthetic */ void h(p r0, String r1, String r2) {
        r0.W(r1, r2);
    }

    private void h0(final String r3, final String r4) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.h(this, r3, r4), 0);
    }

    public static /* synthetic */ void i(p r0, String r1, String r2, v0.c r3) {
        r0.Y(r1, r2, r3);
    }

    private void i0(String r2, String r3) {
        K(r2, r3, new com.yy.hiyo.channel.service.msg.localModel.k());
    }

    public static /* synthetic */ void j(p r0, String r1) {
        r0.X(r1);
    }

    private void j0(String r2, String r3) {
        com.yy.base.taskexecutor.u.W(new d(this, r2, r3));
    }

    public static /* synthetic */ void k(v0.c r0, String r1, BaseImMsg r2) {
        a0(r0, r1, r2);
    }

    private void k0(String r8, BaseImMsg r9, BaseImMsg r10, int r11) {
        com.yy.base.taskexecutor.u.W(new g(this, r8, r9, r10, r11));
    }

    public static /* synthetic */ void l(p r0, String r1, BaseImMsg r2) {
        r0.T(r1, r2);
    }

    private void l0(String r9, BaseImMsg r10, long r11, String r13) {
        com.yy.base.taskexecutor.u.W(new f(this, r9, r10, r11, r13));
    }

    public static /* synthetic */ void m(p r0, String r1, com.yy.hiyo.channel.cbase.publicscreen.callback.e r2, v0.c r3) {
        r0.Z(r1, r2, r3);
    }

    static /* synthetic */ com.yy.base.taskexecutor.j n(p r0) {
        return r0.a;
    }

    private void n0(String r2, BaseImMsg r3, int r4) {
        com.yy.base.taskexecutor.u.W(new e(this, r2, r3, r4));
    }

    static /* synthetic */ void o(p r0, String r1, String r2, String r3) {
        r0.H(r1, r2, r3);
    }

    private void o0(String r2, BaseImMsg r3) {
        com.yy.base.taskexecutor.u.W(new h(this, r2, r3));
    }

    static /* synthetic */ void p(p r0, String r1, BaseImMsg r2, int r3) {
        r0.n0(r1, r2, r3);
    }

    private void p0(String r2, long r3) {
        com.yy.base.taskexecutor.u.W(new i(this, r2, r3));
    }

    static /* synthetic */ void q(p r0, String r1, BaseImMsg r2) {
        r0.v0(r1, r2);
    }

    static /* synthetic */ int r() {
        return j;
    }

    static /* synthetic */ int s(int r0) {
        j = r0;
        return r0;
    }

    private void s0(BaseImMsg r3) {
        IMReplyInfo r0 = (IMReplyInfo) com.yy.base.utils.json.a.l(r3.getSections().get(0).getContent(), IMReplyInfo.class);
        if (r0 == null) goto L8;
        BaseImMsg r4 = N(r3.getCid()).e(r0.root_reply_to.uuid, 100);
        if (r4 == null) goto L9;
        r4.setReplyCount(r4.getReplyCount() + 1);
        return;
    L9:
        return;
    }

    static /* synthetic */ void t(p r0, String r1, BaseImMsg r2, int r3, String r4, long r5) {
        r0.R(r1, r2, r3, r4, r5);
    }

    private void t0(String r6, BaseImMsg r7) {
        String r0 = new com.google.gson.n().a(r7.getSections().get(0).getContent()).e().p("msgid").g();
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "onReceiveRevokedMsg msgid = %s", new Object[]{r0});
        i0(r6, r0);
        n2(r6, r0, r7, 0);
        h0(r6, r0);
    }

    static /* synthetic */ void u(p r0, String r1, BaseImMsg r2, long r3, String r5) {
        r0.l0(r1, r2, r3, r5);
    }

    static /* synthetic */ HashMap v(p r0) {
        return r0.e;
    }

    private void v0(String r15, BaseImMsg r16) {
        if (r16 != null) goto L6;
        com.yy.base.logger.m.d("FTRoomGroupMsgModel", "sendMsg input msg null error!!!", new Object[0]);
        return;
    L6:
        List<MsgSection> r3 = r16.getSections();
        if (r3 != null) goto L9;
    L94:
        com.yy.base.logger.m.d("FTRoomGroupMsgModel", "sendMsg input msg section empty!!!", new Object[0]);
        return;
    L9:
        if (r3.isEmpty() == true) goto L94;
        if (ChannelDefine.a == true) goto L15;
        com.yy.base.logger.m.l("FTRoomGroupMsgModel", "sendMsg cid:%s, msg:%s, cseqid:%s", new Object[]{r15, r16.toString(), r16.getCseq()});
    L15:
        if (p1.E(r16.getCseq()) == true) goto L17;
    L19:
        G(r15, r16, true);
        String r0 = "0";
        MsgBizExt r1 = r16.getMsgBizExt();
        if (r1 != null) goto L22;
    L55:
        SendMsgReq.Builder r2 = new SendMsgReq.Builder().to_cid(r15);
        if (p1.G(r16.getCseq()) == false) goto L58;
        String r5 = r16.getCseq();
    L59:
        r2.cseq(r5);
        if (r16.getChannelRobotInfo() == null) goto L62;
        r2.robotIns(r16.getChannelRobotInfo().b());
    L62:
        Iterator<MsgSection> r4 = r3.iterator();
        String r6 = "";
    L64:
        if (r4.hasNext() == false) goto L92;
        MsgSection r8 = r4.next();
        List<IMMsgSection> r11 = r2.sections;
        IMMsgSection.Builder r12 = new IMMsgSection.Builder();
        if (p1.G(r8.getContent()) == false) goto L68;
        String r13 = r8.getContent();
    L69:
        IMMsgSection.Builder r14 = r12.content(r13).type(Integer.valueOf(r8.getType()));
        if (p1.G(r8.getColor()) == false) goto L72;
        String r17 = r8.getColor();
    L73:
        IMMsgSection.Builder r18 = r14.color(r17);
        if (p1.G(r8.getExtention()) == false) goto L76;
        String r19 = r8.getExtention();
    L77:
        IMMsgSection.Builder r110 = r18.extention(r19);
        if (p1.G(r8.getJump()) == false) goto L80;
        String r111 = r8.getJump();
    L81:
        IMMsgSection.Builder r112 = r110.jump(r111);
        if (p1.G(r8.getTrans()) == false) goto L84;
        String r113 = r8.getTrans();
    L85:
        r11.add(r112.trans(r113).build());
        if (r8.getType() != IMSecType.IST_TAT.getValue()) goto L64;
        r6 = com.yy.base.utils.json.a.f(r8.getContent()).optString("uid");     // Catch: JSONException -> L89
    L91:
        r0 = "1";
    L89:
        e = move-exception;
        e.printStackTrace();
        goto L91
    L84:
        r113 = "";
        goto L85
    L80:
        r111 = "";
        goto L81
    L76:
        r19 = "";
        goto L77
    L72:
        r17 = "";
        goto L73
    L68:
        r13 = "";
        goto L69
    L92:
        long r7 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r r114 = com.yy.hiyo.proto.r.o();
        com.squareup.wire.Message r115 = r2.build();
        com.yy.hiyo.proto.callback.g r116 = new q(this, r15, r0, r6, r16, r7);
    L54:
        r114.N(r15, r115, r116);
        return;
    L58:
        r5 = "";
        goto L59
    L22:
        if (r1.a() != 1) goto L55;
        net.ihago.im.srv.limited.SendMsgReq.Builder r9 = new net.ihago.im.srv.limited.SendMsgReq.Builder();
        r9.group_type = GroupType.GROUP_TYPE_GAME.getValue();
        r9.group_id = r15;
        r9.seq_id = r16.getCseq();
        Iterator<MsgSection> r10 = r3.iterator();
        String r20 = "";
    L25:
        if (r10.hasNext() == false) goto L53;
        MsgSection r21 = r10.next();
        List<IMMsgSection> r117 = r9.sections;
        IMMsgSection.Builder r118 = new IMMsgSection.Builder();
        if (p1.G(r21.getContent()) == false) goto L29;
        String r119 = r21.getContent();
    L30:
        IMMsgSection.Builder r120 = r118.content(r119).type(Integer.valueOf(r21.getType()));
        if (p1.G(r21.getColor()) == false) goto L33;
        String r121 = r21.getColor();
    L34:
        IMMsgSection.Builder r122 = r120.color(r121);
        if (p1.G(r21.getExtention()) == false) goto L37;
        String r123 = r21.getExtention();
    L38:
        IMMsgSection.Builder r124 = r122.extention(r123);
        if (p1.G(r21.getJump()) == false) goto L41;
        String r125 = r21.getJump();
    L42:
        IMMsgSection.Builder r126 = r124.jump(r125);
        if (p1.G(r21.getTrans()) == false) goto L45;
        String r127 = r21.getTrans();
    L46:
        r117.add(r126.trans(r127).build());
        if (r21.getType() != IMSecType.IST_TAT.getValue()) goto L25;
        r20 = com.yy.base.utils.json.a.f(r21.getContent()).optString("uid");     // Catch: JSONException -> L50
    L52:
        r0 = "1";
    L50:
        e = move-exception;
        e.printStackTrace();
        goto L52
    L45:
        r127 = "";
        goto L46
    L41:
        r125 = "";
        goto L42
    L37:
        r123 = "";
        goto L38
    L33:
        r121 = "";
        goto L34
    L29:
        r119 = "";
        goto L30
    L53:
        long r22 = SystemClock.uptimeMillis();
        r114 = com.yy.hiyo.proto.r.o();
        r115 = r9.build();
        r116 = new C1711p(this, r15, r0, r20, r16, r22);
        goto L54
    L17:
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class) == null) goto L19;
        r16.setCseq(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().w());
        goto L19
    }

    static /* synthetic */ HashMap w(p r0) {
        return r0.f;
    }

    private void w0(String r5, BaseImMsg r6) {
        if (r6 != null) goto L5;
        com.yy.base.logger.m.d("FTRoomGroupMsgModel", "sendMsg input msg null error!!!", new Object[0]);
        return;
    L5:
        this.a.execute(new n(this, r5, r6), 0);
        com.yy.base.taskexecutor.u.X(new o(this, r6, r5), 1200);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.db.a x(p r0, String r1) {
        return r0.N(r1);
    }

    private void x0(String r2, com.yy.hiyo.channel.base.db.a r3, String r4) {
        if (p1.k(r3.d, r4) == false) goto L5;
        r3.d = r4;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L11;
        com.yy.hiyo.channel.base.db.b r6 = this.c;
        if (r6 == null) goto L12;
        r6.H(r2, r3);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r5 = false;
        goto L6
    }

    static /* synthetic */ void y(p r0, String r1, com.yy.hiyo.channel.base.db.a r2, long r3, String r5) {
        r0.z0(r1, r2, r3, r5);
    }

    private void y0(String r2, com.yy.hiyo.channel.base.db.a r3, String r4) {
        if (p1.k(r3.e, r4) == false) goto L5;
        r3.e = r4;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L11;
        com.yy.hiyo.channel.base.db.b r6 = this.c;
        if (r6 == null) goto L12;
        r6.H(r2, r3);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r5 = false;
        goto L6
    }

    static /* synthetic */ boolean z(p r0, BaseImMsg r1) {
        return r0.S(r1);
    }

    private void z0(String r5, com.yy.hiyo.channel.base.db.a r6, long r7, String r9) {
        boolean r1 = true;
        if (p1.k(r6.c, r9) == false) goto L5;
        r6.c = r9;
        boolean r10 = true;
    L7:
        if (r6.f == r7) goto L9;
        r6.f = r7;
        p0(r5, r7);
    L10:
        if (r1 == false) goto L15;
        com.yy.hiyo.channel.base.db.b r8 = this.c;
        if (r8 == null) goto L16;
        r8.H(r5, r6);
        return;
    L16:
        return;
    L15:
        return;
    L9:
        r1 = r10;
        goto L10
    L5:
        r10 = false;
        goto L7
    }

    public void J() {
        this.a.execute(new s(this), 0);
        ArrayList<c0> r0 = this.g;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public void K(final String r3, final String r4, final v0.c r5) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.c(this, r3, r4, r5), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void b2(String r11, CInterregion r12, v0.h r13, int r14, boolean r15, v0.d r16) {
        com.yy.appbase.service.j r0 = (com.yy.appbase.service.j) ServiceManagerProxy.d().U(com.yy.appbase.service.j.class);
        if (r0.tK() == true) goto L5;
        r0.mx();
        r0.av(new a0(this, r11, r12, r13, r14, r15, r16));
        return;
    L5:
        O(r11, r12, r13, r14, r15, r16);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void c2(final String r3, final String r4) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.i(this, r3, r4), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void d2(String r3, BaseImMsg r4) {
        if (com.yy.hiyo.login.base.utils.a.a(15) == false) goto L7;
        r4.setMsgState(2);
        return;
    L7:
        if (i == false) goto L9;
        w0(r3, r4);
        return;
    L9:
        if (r4 != null) goto L12;
        com.yy.base.logger.m.d("FTRoomGroupMsgModel", "sendMsg input msg null error!!!", new Object[0]);
        return;
    L12:
        this.a.execute(new m(this, r3, r4), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void e2(String r5) {
        this.a.execute(new w(this, r5), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void f2(String r8, BaseImMsg r9) {
        SendMsgReq.Builder r0 = new SendMsgReq.Builder().to_cid(r8);
        if (p1.G(r9.getCseq()) == false) goto L5;
        String r1 = r9.getCseq();
    L6:
        r0.cseq(r1);
        com.google.gson.m r2 = new com.google.gson.m();
        r2.o("cid", r9.getCid());
        r2.o("msgid", r9.getMsgId());
        Iterator<MsgSection> r10 = r9.getSections().iterator();
    L8:
        if (r10.hasNext() == false) goto L26;
        MsgSection r3 = r10.next();
        List<IMMsgSection> r4 = r0.sections;
        IMMsgSection.Builder r5 = new IMMsgSection.Builder().content(r2.toString()).type(Integer.valueOf(IMSecType.IST_REVOKE_MSG.getValue()));
        if (p1.G(r3.getColor()) == false) goto L12;
        String r6 = r3.getColor();
    L13:
        IMMsgSection.Builder r7 = r5.color(r6);
        if (p1.G(r3.getExtention()) == false) goto L16;
        String r11 = r3.getExtention();
    L17:
        IMMsgSection.Builder r12 = r7.extention(r11);
        if (p1.G(r3.getJump()) == false) goto L20;
        String r13 = r3.getJump();
    L21:
        IMMsgSection.Builder r14 = r12.jump(r13);
        if (p1.G(r3.getTrans()) == false) goto L24;
        String r15 = r3.getTrans();
    L25:
        r4.add(r14.trans(r15).build());
        goto L8
    L24:
        r15 = "";
        goto L25
    L20:
        r13 = "";
        goto L21
    L16:
        r11 = "";
        goto L17
    L12:
        r6 = "";
        goto L13
    L26:
        com.yy.hiyo.proto.r.o().N(r8, r0.build(), new u(this));
        return;
    L5:
        r1 = "";
        goto L6
    }

    public void g0() {
        this.a.execute(new r(this), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void g2(final String r5) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.b(this, r5), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void h2(final String r3, final List<BaseImMsg> r4) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.e(this, r3, r4), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void i2(final String r3, final com.yy.hiyo.channel.cbase.publicscreen.callback.e r4, final v0.c r5) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.j(this, r3, r4, r5), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void j2(String r3, String r4, BaseImMsg r5) {
        ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).Rz(r3, r4, r5, new j(this, r5));
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void k2(final String r5) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.m(this, r5), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void l2(final String r5) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.n(this, r5), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void m0(String r10, long r11, int r13, v0.e r14) {
        this.a.execute(new a(this, r10, r11, r13, r14), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void m2(String r2, v0.b r3) {
        if (r3 == null) goto L10;
        ArrayList<c0> r0 = this.g;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 0) goto L12;
        com.yy.base.taskexecutor.u.W(new c(this, r3, r2));
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void n2(final String r9, final String r10, final BaseImMsg r11, final int r12) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.l(this, r9, r10, r11, r12), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void o2(final String r3, final BaseImMsg r4) {
        this.a.execute(new com.yy.hiyo.channel.service.msg.localModel.g(this, r3, r4), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void p2(String r3, v0.c r4) {
        this.a.execute(new x(this, r3, r4), 0);
    }

    public void q0(String r3, BaseImMsg r4, com.yy.hiyo.channel.service.msg.a.InterfaceC1708a r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.a.execute(new y(this, r4, r5, r3), 0);
    }

    @Override // com.yy.hiyo.channel.service.msg.a
    public void q2(String r2, v0.b r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == true) goto L7;
    L11:
        com.yy.base.taskexecutor.u.W(new b(this, r3, r2));
        return;
    L7:
        if (com.yy.base.taskexecutor.u.O() == true) goto L11;
        throw new RuntimeException("lllllllllllll0");
    }

    public void r0(List<BaseImMsg> r3, com.yy.hiyo.channel.service.msg.a.InterfaceC1708a r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() != 0) goto L7;
        return;
    L7:
        if (r3.size() != 1) goto L12;
        BaseImMsg r0 = r3.get(0);
        if (r0 == null) goto L11;
        q0(r0.getCid(), r0, r4);
        goto L12
    L11:
        return;
    L12:
        this.a.execute(new z(this, r3, r4), 0);
    }

    public void u0() {
        this.a.execute(new t(this), 0);
    }
}
