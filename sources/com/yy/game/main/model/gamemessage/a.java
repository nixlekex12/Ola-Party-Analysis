package com.yy.game.main.model.gamemessage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.DefaultBarrageResBean;
import com.yy.hiyo.game.base.IGameMsgListener;
import com.yy.hiyo.game.service.n;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.cproxy.CProxy;
import ikxd.cproxy.JoinRoomReq;
import ikxd.cproxy.LeaveRoomReq;
import ikxd.through.KxdThrough;
import ikxd.through.SendMessageNotify;
import ikxd.through.SendMessageReq;
import ikxd.through.ThroughType;
import ikxd.through.Uri;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k implements n {
    private ConcurrentLinkedQueue<IGameMsgListener> a;
    private Map<String, DefaultBarrageResBean> b;
    com.yy.hiyo.proto.callback.f c;

    /* JADX INFO: renamed from: com.yy.game.main.model.gamemessage.a$a, reason: collision with other inner class name */
    class C0969a implements com.yy.hiyo.proto.callback.f<KxdThrough> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.main.model.gamemessage.a$a$a, reason: collision with other inner class name */
        class RunnableC0970a implements Runnable {
            final /* synthetic */ BarrageInfo[] a;
            final /* synthetic */ KxdThrough b;
            final /* synthetic */ C0969a c;

            RunnableC0970a(C0969a r1, BarrageInfo[] r2, KxdThrough r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a[0] = (BarrageInfo) com.yy.base.utils.json.a.j(this.b.send_message_notify.data.utf8(), BarrageInfo.class);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.main.model.gamemessage.a$a$b */
        class b implements Runnable {
            final /* synthetic */ BarrageInfo[] a;
            final /* synthetic */ KxdThrough b;
            final /* synthetic */ C0969a c;

            b(C0969a r1, BarrageInfo[] r2, KxdThrough r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator r0 = a.uO(this.c.a).iterator();
            L4:
                if (r0.hasNext() == false) goto L6;
                ((IGameMsgListener) r0.next()).onBarrageNotify(this.a[0], String.valueOf(this.b.send_message_notify.sender_id), 0);
                goto L4
            }
        }

        /* JADX INFO: renamed from: com.yy.game.main.model.gamemessage.a$a$c */
        class c implements Runnable {
            final /* synthetic */ BarrageInfo[] a;
            final /* synthetic */ KxdThrough b;
            final /* synthetic */ C0969a c;

            c(C0969a r1, BarrageInfo[] r2, KxdThrough r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a[0] = (BarrageInfo) com.yy.base.utils.json.a.j(this.b.send_message_notify.data.utf8(), BarrageInfo.class);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.main.model.gamemessage.a$a$d */
        class d implements Runnable {
            final /* synthetic */ BarrageInfo[] a;
            final /* synthetic */ KxdThrough b;
            final /* synthetic */ C0969a c;

            d(C0969a r1, BarrageInfo[] r2, KxdThrough r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                BarrageInfo r0 = this.a[0];
                if (r0 == null) goto L12;
                BarrageInfo.User r1 = r0.user;
                if (r1 != null) goto L7;
                return;
            L7:
                if (r1.uid == com.yy.appbase.account.b.n()) goto L15;
                Iterator r2 = a.uO(this.c.a).iterator();
            L10:
                if (r2.hasNext() == false) goto L16;
                ((IGameMsgListener) r2.next()).onBarrageNotify(this.a[0], this.b.send_message_notify.broadcast_id, 1);
                goto L10
            L16:
                return;
            L15:
                return;
            }
        }

        C0969a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull KxdThrough r12) {
            if (r12.uri != Uri.kUriSendMessageNotify) goto L33;
            SendMessageNotify r0 = r12.send_message_notify;
            ThroughType r1 = r0.type;
            if (r1 != ThroughType.ThroughTypeUnicast) goto L20;
            m.l("GameMessageController", "ThroughTypeUnicast", new Object[0]);
            if (r12.send_message_notify.data_type.longValue() != 1) goto L15;
            if (r12.send_message_notify.unicast_id.longValue() != com.yy.appbase.account.b.n()) goto L15;
            m.l("GameMessageController", "onExpressNotify", new Object[0]);
            Iterator r2 = a.uO(this.a).iterator();
        L12:
            if (r2.hasNext() == false) goto L15;
            ((IGameMsgListener) r2.next()).onExpressNotify(r12.send_message_notify.sender_id.longValue(), r12.send_message_notify.data.utf8());
        L15:
            if (r12.send_message_notify.data_type.longValue() == 4) goto L17;
            return;
        L17:
            if (r12.send_message_notify.unicast_id.longValue() != com.yy.appbase.account.b.n()) goto L37;
            m.l("GameMessageController", "PK_GAME_BARRAGE onBarrageNotify", new Object[0]);
            BarrageInfo[] r3 = new BarrageInfo[1];
            Runnable r4 = new RunnableC0970a(this, r3, r12);
            Runnable r5 = new b(this, r3, r12);
        L24:
            u.t(r4, r5);
            return;
        L37:
            return;
        L20:
            if (r1 == ThroughType.ThroughTypeBroadcast) goto L22;
            return;
        L22:
            if (r0.data_type.longValue() != 5) goto L26;
            m.l("GameMessageController", "TEAM_GAME_BARRAGE onBarrageNotify", new Object[0]);
            BarrageInfo[] r6 = new BarrageInfo[1];
            r4 = new c(this, r6, r12);
            r5 = new d(this, r6, r12);
            goto L24
        L26:
            if (r12.send_message_notify.data_type.longValue() != 1) goto L40;
            m.l("GameMessageController", "EMOJI_MSG onExpressBrocstNotify", new Object[0]);
            if (r12.send_message_notify.sender_id.longValue() == com.yy.appbase.account.b.n()) goto L41;
            m.l("GameMessageController", "onExpressNotify", new Object[0]);
            Iterator r7 = a.uO(this.a).iterator();
        L31:
            if (r7.hasNext() == false) goto L42;
            IGameMsgListener r8 = (IGameMsgListener) r7.next();
            SendMessageNotify r9 = r12.send_message_notify;
            r8.onExpressBrocstNotify(r9.broadcast_id, r9.sender_id.longValue(), r12.send_message_notify.data.utf8());
            goto L31
        L42:
            return;
        L41:
            return;
        L40:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_through_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.game.service.callback.e a;
        final /* synthetic */ DefaultBarrageResBean b;
        final /* synthetic */ a c;

        b(a r1, com.yy.hiyo.game.service.callback.e r2, DefaultBarrageResBean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    class c implements INetRespCallback<DefaultBarrageResBean> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.game.service.callback.e b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.game.main.model.gamemessage.a$c$a, reason: collision with other inner class name */
        class RunnableC0971a implements Runnable {
            final /* synthetic */ BaseResponseBean a;
            final /* synthetic */ c b;

            RunnableC0971a(c r1, BaseResponseBean r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.b.b.a((DefaultBarrageResBean) this.a.data);
            }
        }

        c(a r1, String r2, com.yy.hiyo.game.service.callback.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<DefaultBarrageResBean> r3, int r4) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.isSuccess() == false) goto L12;
            DefaultBarrageResBean r5 = r3.data;
            if (r5 != null) goto L8;
            return;
        L8:
            if (r5.msgs == null) goto L14;
            a.tO(this.c).put(this.a, r3.data);
            u.W(new RunnableC0971a(this, r3));
            return;
        L14:
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ BarrageInfo a;
        final /* synthetic */ long b;
        final /* synthetic */ a c;

        d(a r1, BarrageInfo r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.O8(new com.google.gson.e().v(this.a, BarrageInfo.class), this.b, 4);
        }
    }

    class e implements Runnable {
        final /* synthetic */ BarrageInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        e(a r1, BarrageInfo r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.vO(this.a, this.b, 5);
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<KxdThrough> {
        final /* synthetic */ a d;

        f(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable KxdThrough r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.uri != Uri.kUriSendMessageRes) goto L11;
            m.l("GameMessageController", "kUriSendMessageRes:", new Object[0]);
            Iterator r4 = a.uO(this.d).iterator();
        L7:
            if (r4.hasNext() == false) goto L12;
            ((IGameMsgListener) r4.next()).onSendMsgRes();
            goto L7
        L12:
            return;
        }
    }

    class g extends com.yy.hiyo.proto.callback.d<CProxy> {
        final /* synthetic */ a d;

        g(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((CProxy) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable CProxy r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.uri != ikxd.cproxy.Uri.kUriJoinRoomRes) goto L18;
            m.l("GameMessageController", "kUriJoinRoomRes:", new Object[0]);
            if (r6.header.code.longValue() != 0) goto L11;
            Iterator r7 = a.uO(this.d).iterator();
        L9:
            if (r7.hasNext() == false) goto L19;
            ((IGameMsgListener) r7.next()).onJoinRoomSuccess();
            goto L9
        L19:
            return;
        L11:
            Iterator r0 = a.uO(this.d).iterator();
        L13:
            if (r0.hasNext() == false) goto L20;
            ((IGameMsgListener) r0.next()).onJoinRoomFail(r6.header.code.longValue());
            goto L13
        L20:
            return;
        }
    }

    class h extends com.yy.hiyo.proto.callback.d<CProxy> {
        final /* synthetic */ String d;
        final /* synthetic */ a f;

        h(a r1, String r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((CProxy) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable CProxy r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.uri != ikxd.cproxy.Uri.kUriLeaveRoomRes) goto L8;
            m.l("GameMessageController", "leaveroom:roomId = %s", new Object[]{this.d});
            return;
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<KxdThrough> {
        final /* synthetic */ a d;

        i(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable KxdThrough r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.uri != Uri.kUriSendMessageRes) goto L11;
            m.l("GameMessageController", "sendMsgReqBroadcast kUriSendMessageRes:", new Object[0]);
            Iterator r4 = a.uO(this.d).iterator();
        L7:
            if (r4.hasNext() == false) goto L12;
            ((IGameMsgListener) r4.next()).onSendMsgRes();
            goto L7
        L12:
            return;
        }
    }

    class j extends com.yy.hiyo.proto.callback.d<KxdThrough> {
        final /* synthetic */ a d;

        j(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable KxdThrough r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.uri != Uri.kUriSendMessageRes) goto L11;
            m.l("GameMessageController", "sendMsgReqBroadcast kUriSendMessageRes:", new Object[0]);
            Iterator r4 = a.uO(this.d).iterator();
        L7:
            if (r4.hasNext() == false) goto L12;
            ((IGameMsgListener) r4.next()).onSendMsgRes();
            goto L7
        L12:
            return;
        }
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
        this.a = new ConcurrentLinkedQueue();
        this.b = new HashMap();
        this.c = new C0969a(this);
    }

    static /* synthetic */ Map tO(a r0) {
        return r0.b;
    }

    static /* synthetic */ ConcurrentLinkedQueue uO(a r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.game.service.n
    public void Dy(String r6, com.yy.hiyo.game.service.callback.e r7) {
        if (this.b.containsKey(r6) == false) goto L8;
        DefaultBarrageResBean r0 = this.b.get(r6);
        if (r0 == null) goto L8;
        u.W(new b(this, r7, r0));
        return;
    L8:
        m.l("GameMessageController", "getMessagePool gameId=%s", new Object[]{r6});
        String r1 = UriProvider.s0() + UriProvider.U0;
        HashMap r2 = new HashMap();
        com.google.gson.m r3 = new com.google.gson.m();
        r3.o("gid", r6);
        r2.put(RemoteMessageConst.DATA, r3.toString());
        HttpUtil.httpReq(r1, r2, 1, new c(this, r6, r7));
    }

    @Override // com.yy.hiyo.game.service.n
    public void Ew(String r6) {
        if (p1.E(r6) == false) goto L6;
        m.l("GameMessageController", "sendJoinRoomReq roomId = null", new Object[0]);
        return;
    L6:
        CProxy r0 = new CProxy.Builder().header(r.o().l("ikxd_cproxy_d")).uri(ikxd.cproxy.Uri.kUriJoinRoomReq).join_room_req(new JoinRoomReq.Builder().room_id(r6).build()).build();
        m.l("GameMessageController", "sendJoinRoomReq roomId=%s", new Object[]{r6});
        r.o().G(r0, new g(this));
    }

    @Override // com.yy.hiyo.game.service.n
    public void Fs(long r10, UserInfoKS r12, String r13) {
        String r0 = Integer.toHexString(16777215);
        u.q(new d(this, new BarrageInfo(new BarrageInfo.User(r12.uid, r12.avatar, r12.nick, r12.sex), new BarrageInfo.Barrage(r13, System.currentTimeMillis(), r0)), r10));
    }

    @Override // com.yy.hiyo.game.service.n
    public void Im(IGameMsgListener r2) {
        if (this.a != null) goto L5;
        this.a = new ConcurrentLinkedQueue();
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        if (this.a.contains(r2) == true) goto L11;
        this.a.add(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.n
    public void O8(String r3, long r4, long r6) {
        SendMessageReq r5 = new SendMessageReq.Builder().type(ThroughType.ThroughTypeUnicast).data_type(Long.valueOf(r6)).data(ByteString.encodeUtf8(r3)).unicast_id(Long.valueOf(r4)).build();
        Header r7 = r.o().l("ikxd_through_d");
        KxdThrough r8 = new KxdThrough.Builder().header(r7).uri(Uri.kUriSendMessageReq).send_message_req(r5).build();
        m.l("GameMessageController", "sendMsgReqUnio", new Object[0]);
        r.o().G(r8, new f(this));
    }

    @Override // com.yy.hiyo.game.service.n
    public void Rb(String r10, UserInfoKS r11, String r12) {
        String r0 = Integer.toHexString(16777215);
        u.q(new e(this, new BarrageInfo(new BarrageInfo.User(r11.uid, r11.avatar, r11.nick, r11.sex), new BarrageInfo.Barrage(r12, System.currentTimeMillis(), r0)), r10));
    }

    @Override // com.yy.hiyo.game.service.n
    public void aO(String r5) {
        if (p1.G(r5) == false) goto L6;
        CProxy r0 = new CProxy.Builder().header(r.o().l("ikxd_cproxy_d")).uri(ikxd.cproxy.Uri.kUriLeaveRoomReq).leave_room_req(new LeaveRoomReq.Builder().room_id(r5).build()).build();
        m.l("GameMessageController", "sendLeaveRoomReq roomId=%s", new Object[]{r5});
        r.o().G(r0, new h(this, r5));
        return;
    }

    @Override // com.yy.hiyo.game.service.n
    public void kH(IGameMsgListener r2) {
        ConcurrentLinkedQueue<IGameMsgListener> r0 = this.a;
        if (r0 == null) goto L6;
        r0.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.n
    public void r8(String r5, String r6, long r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        m.l("GameMessageController", "sendMsgReqBroadcast params is not valid", new Object[0]);
        return;
    L6:
        SendMessageReq r8 = new SendMessageReq.Builder().type(ThroughType.ThroughTypeBroadcast).data_type(Long.valueOf(r7)).data(ByteString.encodeUtf8(r5)).broadcast_id(r6).build();
        Header r9 = r.o().l("ikxd_through_d");
        KxdThrough r10 = new KxdThrough.Builder().header(r9).uri(Uri.kUriSendMessageReq).send_message_req(r8).build();
        m.l("GameMessageController", "sendMsgReqBroadcast", new Object[0]);
        r.o().G(r10, new j(this));
    }

    @Override // com.yy.hiyo.game.service.n
    public void vH() {
        r.o().B(this.c);
    }

    public void vO(BarrageInfo r6, String r7, long r8) {
        if (TextUtils.isEmpty(r7) == true) goto L11;
        if (r6 == null) goto L11;
        String r0 = com.yy.base.utils.json.a.o(r6);
        SendMessageReq r9 = new SendMessageReq.Builder().type(ThroughType.ThroughTypeBroadcast).data_type(Long.valueOf(r8)).data(ByteString.encodeUtf8(r0)).broadcast_id(r7).build();
        Header r10 = r.o().l("ikxd_through_d");
        KxdThrough r11 = new KxdThrough.Builder().header(r10).uri(Uri.kUriSendMessageReq).send_message_req(r9).build();
        m.l("GameMessageController", "sendMsgReqBroadcast", new Object[0]);
        r.o().G(r11, new i(this));
        Iterator<IGameMsgListener> r12 = this.a.iterator();
    L8:
        if (r12.hasNext() == false) goto L10;
        r12.next().onBarrageNotify(r6, r7, 1);
        goto L8
    L10:
        return;
    L11:
        m.l("GameMessageController", "sendMsgReqBroadcast params is not valid", new Object[0]);
    }
}
