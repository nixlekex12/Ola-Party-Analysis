package com.yy.hiyo.channel.service;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import biz.CInfo;
import biz.IMMsgItem;
import biz.IMSecType;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.VoiceRoomHistoryDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.utils.p1;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.NoticeResp;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.channelswipe.ChannelSwipeModel;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.config.ChannelPermissionModel;
import com.yy.hiyo.proto.p0;
import com.yy.webservice.event.JsEvent;
import common.Page;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import net.ihago.channel.srv.callact.GetRoomActsReq;
import net.ihago.channel.srv.callact.GetRoomActsRes;
import net.ihago.channel.srv.edge.PartyCancelToFrontReq;
import net.ihago.channel.srv.edge.PartyCancelToFrontRes;
import net.ihago.channel.srv.edge.PartyToFrontReq;
import net.ihago.channel.srv.edge.PartyToFrontRes;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.GetChannelPluginsReq;
import net.ihago.channel.srv.mgr.GetChannelPluginsRes;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.chatroom.srv.gameplugin.RoomPlugin;
import net.ihago.chatroom.srv.gameplugin.RoomPluginStatusReq;
import net.ihago.chatroom.srv.gameplugin.RoomPluginStatusRes;
import net.ihago.money.api.family.GetFamilyProfileRes;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends com.yy.framework.core.k implements com.yy.hiyo.channel.base.l, g0 {
    private final ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> a;
    private com.yy.hiyo.channel.service.myjoin.g b;
    private com.yy.hiyo.channel.service.config.l c;
    private com.yy.hiyo.channel.service.config.g d;
    private com.yy.hiyo.channel.publicscreen.b f;
    private com.yy.hiyo.channel.service.msg.localModel.p g;
    private com.yy.hiyo.channel.service.userjoin.a h;
    private ChannelPermissionModel i;
    private com.yy.hiyo.channel.service.discovery.a j;
    private com.yy.hiyo.channel.base.callback.i k;
    private int l;
    private CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> m;
    private ArrayList<WeakReference<com.yy.hiyo.channel.base.l.b>> n;
    private List<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> o;
    private com.yy.hiyo.channel.service.data.l p;
    private com.yy.hiyo.channel.service.notify.b q;
    private com.yy.hiyo.channel.service.notify.j r;
    private com.yy.hiyo.channel.service.notify.f s;
    private com.yy.hiyo.channel.service.request.a t;
    private com.yy.hiyo.channel.service.msg.localModel.a u;
    private final Map<String, Integer> v;
    private final Set<String> w;
    private ConcurrentHashMap<String, com.yy.appbase.callback.b> x;

    class a implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ com.yy.hiyo.channel.base.l.f a;
        final /* synthetic */ androidx.arch.core.util.a b;
        final /* synthetic */ c0 c;

        a(c0 r1, com.yy.hiyo.channel.base.l.f r2, androidx.arch.core.util.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r2, Exception r3) {
            com.yy.hiyo.channel.base.l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r4) {
            com.yy.hiyo.channel.base.l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(c0.KO(this.c, r4, this.b));
            return;
        }
    }

    class b implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ c0 a;

        b(c0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void Ej() {
            c0.PO(this.a);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void WH(String r1, s0 r2) {
            com.yy.hiyo.channel.base.m.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void j8(String r1, int r2) {
            com.yy.hiyo.channel.base.m.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            c0.PO(this.a);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void zC(HashMap r1) {
            com.yy.hiyo.channel.base.m.e(this, r1);
        }
    }

    class c implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ c0 a;

        c(c0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void Ej() {
            c0.PO(this.a);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void WH(String r1, s0 r2) {
            com.yy.hiyo.channel.base.m.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void j8(String r1, int r2) {
            com.yy.hiyo.channel.base.m.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            c0.PO(this.a);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void zC(HashMap r1) {
            com.yy.hiyo.channel.base.m.e(this, r1);
        }
    }

    class d implements com.yy.hiyo.channel.base.callback.j {
        final /* synthetic */ c0 a;

        d(c0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public BaseImMsg b(String r2, IMMsgItem r3, ChannelPushContent r4) {
            com.yy.hiyo.channel.cbase.publicscreen.c r0 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.i8().b(r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public boolean c(IMMsgItem r2) {
            com.yy.hiyo.channel.cbase.publicscreen.c r0 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.i8().c(r2) == false) goto L7;
            return true;
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public void d(String r2, BaseImMsg r3) {
            this.a.dP(r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.j
        public void e(String r2, List<BaseImMsg> r3) {
            this.a.eP(r2, r3);
        }
    }

    class e implements Runnable {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ String b;
        final /* synthetic */ c0 c;

        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ e b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.c0$e$a$a, reason: collision with other inner class name */
            class C1672a implements com.yy.hiyo.channel.service.msg.a.InterfaceC1708a {
                final /* synthetic */ a a;

                C1672a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.channel.service.msg.a.InterfaceC1708a
                public void d(String r3, BaseImMsg r4) {
                    com.yy.base.logger.m.l("ChannelService", "notifyReceiveMsg, msg:%s", new Object[]{this.a.b.a});
                    c0.QO(this.a.b.c).i(this.a.b.a.getCid(), this.a.b.a.getMsgId(), this.a.b.a);
                }
            }

            a(e r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == false) goto L5;
                return;
            L5:
                if (c0.GO(this.b.c) == null) goto L8;
                c0.GO(this.b.c).q0(this.b.a.getCid(), this.b.a, new C1672a(this));
            L8:
                if (p1.k("cim_source", this.b.b) == false) goto L12;
                e r0 = this.b;
                c0 r1 = r0.c;
                String r2 = r0.a.getCid();
                BaseImMsg r3 = this.b.a;
                c0.RO(r1, r2, r3, com.yy.hiyo.channel.component.textgroup.a.a(r3.getFlags(), 2));
                return;
            }
        }

        e(c0 r1, BaseImMsg r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = c0.QO(this.c).h(this.a.getCid(), this.a);
            if (r0 == true) goto L5;
            com.yy.base.taskexecutor.u.W(new a(this, r0));
            return;
        L5:
            if (this.a.getMsgType() != IMSecType.IST_TEXT.getValue()) goto L7;
            com.yy.base.logger.m.l("ChannelService", "onReceiveMsgs handleSignalMsg ESTText be handled, cid:%s, msg:%s!", new Object[]{this.b, this.a, 1});
            return;
        L7:
            com.yy.base.logger.m.l("ChannelService", "onReceiveMsgs handleSignalMsg cid:%s, msg:%s, handled!", new Object[]{this.b, this.a});
        }
    }

    class f implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ c0 c;

        class a implements com.yy.hiyo.channel.service.msg.a.InterfaceC1708a {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.service.msg.a.InterfaceC1708a
            public void d(String r3, BaseImMsg r4) {
                c0.QO(this.a.c).i(r4.getCid(), r4.getMsgId(), r4);
            }
        }

        class b implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ f b;

            b(f r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator r0 = this.a.iterator();
            L4:
                if (r0.hasNext() == false) goto L6;
                BaseImMsg r1 = (BaseImMsg) r0.next();
                c0.RO(this.b.c, r1.getCid(), r1, com.yy.hiyo.channel.component.textgroup.a.a(r1.getFlags(), 2));
                goto L4
            }
        }

        f(c0 r1, List r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList(this.a.size());
            r0.addAll(this.a);
            Iterator r1 = this.a.iterator();
        L4:
            if (r1.hasNext() == false) goto L13;
            BaseImMsg r2 = (BaseImMsg) r1.next();
            if (c0.QO(this.c).h(r2.getCid(), r2) == false) goto L4;
            if (r2.getMsgType() != IMSecType.IST_TEXT.getValue()) goto L10;
            com.yy.base.logger.m.l("ChannelService", "onReceiveMsgs handleSignalMsg ESTText be handled, cid:%s, msg:%s!", new Object[]{this.b, r2, 1});
        L11:
            r0.remove(r2);
            goto L4
        L10:
            com.yy.base.logger.m.l("ChannelService", "onReceiveMsgs handleSignalMsg cid:%s, msg:%s, handled!", new Object[]{this.b, r2});
            goto L11
        L13:
            if (r0.size() != 0) goto L16;
            return;
        L16:
            if (c0.GO(this.c) == null) goto L19;
            c0.GO(this.c).r0(r0, new a(this));
        L19:
            if (p1.k("cim_source", this.b) == false) goto L27;
            com.yy.base.taskexecutor.u.W(new b(this, r0));
            return;
        }
    }

    class g implements com.yy.appbase.data.j.l<VoiceRoomHistoryDbBean> {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.hiyo.channel.base.l.a b;
        final /* synthetic */ c0 c;

        g(c0 r1, List r2, com.yy.hiyo.channel.base.l.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<VoiceRoomHistoryDbBean> r5) {
            Collections.sort(r5);
            int r1 = 0;
            com.yy.base.featurelog.d.b("FTVoiceRoom", "getHistoryRoomDbDataResult" + r5.size(), new Object[0]);
            ArrayList r6 = c0.IO(this.c, r5);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "getHistoryRoomDbDataResultMax" + r6.size(), new Object[0]);
            ArrayList r7 = c0.JO(this.c, r6);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "getHistoryRoomDbDataSeven" + r7.size(), new Object[0]);
            if (r7.size() > 0) goto L5;
        L7:
            this.b.onResult(this.a);
            return;
        L5:
            if (r1 >= r7.size()) goto L7;
            this.a.add(((VoiceRoomHistoryDbBean) r7.get(r1)).getRoomId());
            r1 = r1 + 1;
            goto L5
        }
    }

    class h implements com.yy.appbase.callback.b<GetFamilyProfileRes> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.callback.b b;
        final /* synthetic */ c0 c;

        h(c0 r1, String r2, com.yy.appbase.callback.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetFamilyProfileRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.appbase.callback.b r0 = this.b;
            if (r0 == null) goto L6;
            r0.W8(r2, r3, r4);
            return;
        }

        public void a(GetFamilyProfileRes r3, Object... r4) {
            com.yy.hiyo.channel.base.service.j r0 = this.c.tm(this.a);
            if (r0 == null) goto L6;
            if (r3 == null) goto L6;
            r0.E3().u0(r3);
        L6:
            com.yy.appbase.callback.b r1 = this.b;
            if (r1 == null) goto L10;
            r1.O1(r3, r4);
            return;
        }
    }

    class i extends com.yy.hiyo.proto.callback.k<PartyToFrontRes> {
        final /* synthetic */ com.yy.appbase.callback.b g;
        final /* synthetic */ c0 h;

        i(c0 r1, com.yy.appbase.callback.b r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((PartyToFrontRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            com.yy.appbase.callback.b r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.W8(r4, r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((PartyToFrontRes) r1, r2, r4);
        }

        public void x(@NonNull PartyToFrontRes r1, long r2, String r4) {
            if (this.g != null) goto L6;
            return;
        L6:
            if (com.yy.hiyo.proto.r.u(r2) == false) goto L8;
            this.g.O1(null, new Object[0]);
            return;
        L8:
            this.g.W8((int) r2, "", new Object[0]);
        }
    }

    class j extends com.yy.hiyo.proto.callback.k<PartyCancelToFrontRes> {
        final /* synthetic */ com.yy.appbase.callback.b g;
        final /* synthetic */ c0 h;

        j(c0 r1, com.yy.appbase.callback.b r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((PartyCancelToFrontRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            com.yy.appbase.callback.b r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.W8(r4, r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((PartyCancelToFrontRes) r1, r2, r4);
        }

        public void x(@NonNull PartyCancelToFrontRes r1, long r2, String r4) {
            if (this.g != null) goto L6;
            return;
        L6:
            if (com.yy.hiyo.proto.r.u(r2) == false) goto L8;
            this.g.O1(null, new Object[0]);
            return;
        L8:
            this.g.W8((int) r2, "", new Object[0]);
        }
    }

    class k implements com.yy.hiyo.channel.service.notify.b.c {
        final /* synthetic */ c0 a;

        k(c0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.service.notify.b.c
        public com.yy.hiyo.channel.service.msg.a S() {
            return c0.GO(this.a);
        }
    }

    class l implements com.yy.hiyo.channel.service.notify.j.a {
        final /* synthetic */ c0 a;

        l(c0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.service.notify.j.a
        public com.yy.hiyo.channel.base.callback.f a(String r2) {
            com.yy.hiyo.channel.base.service.j r3 = this.a.tm(r2);
            if ((r3 instanceof com.yy.hiyo.channel.service.d) == true) goto L5;
            return null;
        L5:
            return (com.yy.hiyo.channel.service.d) r3;
        }
    }

    class m implements com.yy.hiyo.channel.base.service.j.a {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.a a;
        final /* synthetic */ c0 b;

        m(c0 r1, com.yy.hiyo.channel.base.service.j.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void a(int r2, String r3, Exception r4) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void b(Long r2) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void c(String r2) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void d(com.yy.hiyo.channel.base.bean.create.a r2, String r3) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.d(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void e(String r2) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.e(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void f(String r2) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void g(String r2) {
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.g(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void h(ChannelDetailInfo r3) {
            if (r3 == null) goto L4;
            this.b.df().s0(r3.baseInfo.gid);
        L4:
            com.yy.hiyo.channel.base.service.j.a r0 = this.a;
            if (r0 == null) goto L8;
            r0.h(r3);
            return;
        }
    }

    class n implements d1.n {
        final /* synthetic */ com.yy.hiyo.channel.base.l.h a;
        final /* synthetic */ c0 b;

        n(c0 r1, com.yy.hiyo.channel.base.l.h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.n
        public void a(int r2, String r3, Exception r4) {
            com.yy.hiyo.channel.base.l.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.n
        public void b(HashMap<Long, String> r2) {
            com.yy.hiyo.channel.base.l.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.n
        public void c(HashMap<Long, String> r2, List<Integer> r3) {
            com.yy.hiyo.channel.base.l.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(r2, r3);
            return;
        }
    }

    class o extends com.yy.hiyo.proto.callback.d<GetChannelPluginsRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.callback.l d;
        final /* synthetic */ long f;
        final /* synthetic */ c0 g;

        o(c0 r1, com.yy.hiyo.channel.base.callback.l r2, long r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        public static /* synthetic */ void m(com.yy.hiyo.channel.base.callback.l r0, long r1) {
            p(r0, r1);
        }

        public static /* synthetic */ void n(com.yy.hiyo.channel.base.callback.l r0, String r1, long r2, int r4) {
            o(r0, r1, r2, r4);
        }

        private static /* synthetic */ void o(com.yy.hiyo.channel.base.callback.l r6, String r7, long r8, int r10) {
            if (r6 == null) goto L4;
            r6.onFailed(r7);
        L4:
            com.yy.hiyo.channel.base.a.o("channel/queryChannelPlugins", SystemClock.uptimeMillis() - r8, false, r10);
        }

        private static /* synthetic */ void p(com.yy.hiyo.channel.base.callback.l r8, long r9) {
            if (r8 == null) goto L4;
            r8.onFailed("retryWhenTimeout");
        L4:
            com.yy.hiyo.channel.base.a.o("channel/queryChannelPlugins", SystemClock.uptimeMillis() - r9, false, 99);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r10, final String r11, final int r12) {
            com.yy.base.logger.m.l("ChannelService", "queryChannelPluginInfoByCid retryWhenError code: %d  reason: %s", new Object[]{Integer.valueOf(r12), r11});
            final com.yy.hiyo.channel.base.callback.l r4 = this.d;
            final long r6 = this.f;
            com.yy.base.taskexecutor.u.W(new e0(r4, r11, r6, r12));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("ChannelService", "queryChannelPluginInfoByCid retryWhenTimeout", new Object[0]);
            final com.yy.hiyo.channel.base.callback.l r0 = this.d;
            final long r1 = this.f;
            com.yy.base.taskexecutor.u.W(new d0(r0, r1));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetChannelPluginsRes r1, long r2, String r4) {
            q(r1, r2, r4);
        }

        public void q(@NonNull GetChannelPluginsRes r11, long r12, String r14) {
            com.yy.base.logger.m.l("ChannelService", "queryChannelPluginInfoByCid onResponse code: %s size: %s", new Object[]{Long.valueOf(r12), Integer.valueOf(com.yy.base.utils.r.t(r11.plugins))});
            if (com.yy.hiyo.proto.r.u(r12) == false) goto L8;
            com.yy.hiyo.channel.base.callback.l r13 = this.d;
            if (r13 == null) goto L7;
            r13.a(r11.plugins);
        L7:
            com.yy.hiyo.channel.base.a.o("channel/queryChannelPlugins", SystemClock.uptimeMillis() - this.f, true, -1);
            return;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/queryChannelPlugins", SystemClock.uptimeMillis() - this.f, false, r12);
            com.yy.hiyo.channel.base.callback.l r15 = this.d;
            if (r15 == null) goto L13;
            r15.onFailed(r14);
            return;
        }
    }

    class p extends com.yy.hiyo.proto.callback.k<RoomPluginStatusRes> {
        final /* synthetic */ com.yy.appbase.callback.b g;
        final /* synthetic */ c0 h;

        p(c0 r1, com.yy.appbase.callback.b r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((RoomPluginStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r5, int r6) {
            super.u(r5, r6);
            if (this.g == null) goto L6;
            com.yy.base.logger.m.d("ChannelService", "fetchRoomPluginStatus failed code=%s msgTip=%s", new Object[]{Integer.valueOf(r6), r5});
            this.g.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((RoomPluginStatusRes) r1, r2, r4);
        }

        public void x(@NonNull RoomPluginStatusRes r5, long r6, String r8) {
            super.w(r5, r6, r8);
            if (q(r6) == true) goto L5;
        L11:
            com.yy.base.logger.m.w("ChannelService", "fetchRoomPluginStatus failed code=%s msgTip=%s", new Object[]{Long.valueOf(r6), r8});
            this.g.W8((int) r6, r8, new Object[0]);
            return;
        L5:
            if (com.yy.base.utils.r.f(r5.plugins) == true) goto L11;
            List<RoomPlugin> r7 = r5.plugins;
            com.yy.base.logger.m.l("ChannelService", "fetchRoomPluginStatus resPlugins = ", new Object[]{r7});
            ArrayList r9 = new ArrayList();
            Iterator<RoomPlugin> r10 = r7.iterator();
        L8:
            if (r10.hasNext() == false) goto L10;
            RoomPlugin r11 = r10.next();
            r9.add(new com.yy.hiyo.channel.base.bean.plugins.d(r11.cid, r11.pid));
            goto L8
        L10:
            this.g.O1(r9, new Object[0]);
        }
    }

    class q extends com.yy.hiyo.channel.base.service.j.g {
        final /* synthetic */ EnterParam b;
        final /* synthetic */ c0 c;

        q(c0 r1, com.yy.hiyo.channel.base.service.j.c r2, EnterParam r3) {
            this.c = r1;
            this.b = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.j.g, com.yy.hiyo.channel.base.service.j.c
        public void e(EnterParam r3, ChannelDetailInfo r4, com.yy.hiyo.channel.base.bean.x r5) {
            c0 r6 = this.c;
            ChannelInfo r0 = r4.baseInfo;
            r6.KE(r0.gid, r0.pid);
            c0 r7 = this.c;
            ChannelInfo r1 = r4.baseInfo;
            c0.HO(r7, r1.pid, r1.gid).b3(this.b);
            c0 r8 = this.c;
            ChannelInfo r2 = r4.baseInfo;
            c0.HO(r8, r2.pid, r2.gid).n3(false, this.b, r4, r5);
            super.e(this.b, r4, r5);
        }
    }

    class r implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ com.yy.hiyo.channel.base.l.f a;
        final /* synthetic */ androidx.arch.core.util.a b;
        final /* synthetic */ c0 c;

        r(c0 r1, com.yy.hiyo.channel.base.l.f r2, androidx.arch.core.util.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r2, Exception r3) {
            com.yy.hiyo.channel.base.l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r4) {
            com.yy.hiyo.channel.base.l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(c0.KO(this.c, r4, this.b));
            return;
        }
    }

    class s implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ c0 a;

        s(c0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void Ej() {
            com.yy.hiyo.channel.base.m.b(this);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void WH(String r2, s0 r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            c0.OO(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void j8(String r2, int r3) {
            c0.NO(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            c0.LO(this.a);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void zC(HashMap<String, s0> r2) {
            c0.MO(this.a, r2);
        }
    }

    public c0(com.yy.framework.core.m r2) {
        super(r2);
        this.a = new ConcurrentHashMap();
        this.l = 0;
        this.t = new com.yy.hiyo.channel.service.request.a();
        this.v = new ConcurrentHashMap();
        this.w = Collections.synchronizedSet(new HashSet());
        this.x = new ConcurrentHashMap();
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.o, this);
        this.u = new com.yy.hiyo.channel.service.msg.localModel.a();
        this.q = new com.yy.hiyo.channel.service.notify.b(new k(this));
        this.r = new com.yy.hiyo.channel.service.notify.j(new l(this));
        this.q.l();
        this.q.d(this.r);
        com.yy.hiyo.channel.service.notify.f r3 = new com.yy.hiyo.channel.service.notify.f();
        this.s = r3;
        r3.i();
    }

    public static /* synthetic */ void AO(com.yy.hiyo.channel.base.callback.c r0) {
        sP(r0);
    }

    private void AP(String r3, s0 r4) {
        CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.c>> r1 = this.m.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.l.c> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.l.c r5 = r2.get();
        if (r5 == null) goto L9;
        r5.WH(r3, r4);
        goto L9
    L24:
        return;
    }

    public static /* synthetic */ void BO(com.yy.appbase.callback.b r0, List r1) {
        kP(r0, r1);
    }

    private void BP(HashMap<String, s0> r3) {
        CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.c>> r1 = this.m.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.l.c> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.l.c r4 = r2.get();
        if (r4 == null) goto L9;
        r4.zC(r3);
        goto L9
    L24:
        return;
    }

    public static /* synthetic */ Unit CO(com.yy.appbase.callback.b r0, List r1) {
        return lP(r0, r1);
    }

    private void CP(String r3, boolean r4) {
        ConcurrentHashMap<String, com.yy.appbase.callback.b> r0 = this.x;
        if (r4 == false) goto L5;
        com.yy.appbase.callback.b r5 = r0.remove(r3);
    L6:
        com.yy.appbase.callback.b r6 = r5;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r4 == false) goto L11;
        r6.O1(Boolean.valueOf(r4), new Object[0]);
        return;
    L11:
        r6.W8(-1, "", new Object[0]);
        return;
    L5:
        r5 = r0.get(r3);
        goto L6
    }

    public static /* synthetic */ Boolean DO(MyJoinChannelItem r0) {
        return pP(r0);
    }

    public static /* synthetic */ void EO(com.yy.hiyo.channel.base.service.j r0) {
        jP(r0);
    }

    public static /* synthetic */ void FO(com.yy.hiyo.channel.base.callback.l r0) {
        tP(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.service.msg.localModel.p GO(c0 r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j HO(c0 r0, String r1, String r2) {
        return r0.VO(r1, r2);
    }

    static /* synthetic */ ArrayList IO(c0 r0, ArrayList r1) {
        return r0.bP(r1);
    }

    static /* synthetic */ ArrayList JO(c0 r0, ArrayList r1) {
        return r0.fP(r1);
    }

    static /* synthetic */ ArrayList KO(c0 r0, ArrayList r1, androidx.arch.core.util.a r2) {
        return r0.TO(r1, r2);
    }

    static /* synthetic */ void LO(c0 r0) {
        r0.zP();
    }

    static /* synthetic */ void MO(c0 r0, HashMap r1) {
        r0.BP(r1);
    }

    static /* synthetic */ void NO(c0 r0, String r1, int r2) {
        r0.xP(r1, r2);
    }

    static /* synthetic */ void OO(c0 r0, String r1, s0 r2) {
        r0.AP(r1, r2);
    }

    static /* synthetic */ void PO(c0 r0) {
        r0.yP();
    }

    static /* synthetic */ com.yy.hiyo.channel.service.notify.b QO(c0 r0) {
        return r0.q;
    }

    static /* synthetic */ void RO(c0 r0, String r1, BaseImMsg r2, boolean r3) {
        r0.wP(r1, r2, r3);
    }

    private void SO() {
        com.yy.hiyo.channel.service.data.l r0 = this.p;
        if (r0 == null) goto L5;
        r0.destroy();
        this.p = null;
    L5:
        com.yy.hiyo.channel.service.notify.b r1 = this.q;
        if (r1 == null) goto L8;
        r1.o();
    L8:
        com.yy.hiyo.channel.service.notify.f r2 = this.s;
        if (r2 == null) goto L11;
        r2.k();
    L11:
        com.yy.hiyo.channel.service.config.l r3 = this.c;
        if (r3 == null) goto L14;
        r3.p(null);
        this.c = null;
    L14:
        com.yy.hiyo.channel.service.myjoin.g r4 = this.b;
        if (r4 == null) goto L17;
        r4.B0(com.yy.appbase.account.b.n());
    L17:
        com.yy.hiyo.channel.service.msg.localModel.p r5 = this.g;
        if (r5 == null) goto L20;
        r5.g0();
        this.g.J();
        this.g = null;
    L20:
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r6 = this.a;
        monitor-enter(r6);
        Collection<com.yy.hiyo.channel.service.d> r7 = this.a.values();     // Catch: Throwable -> L41
        monitor-exit(r6);     // Catch: Throwable -> L41
        if (r7 != null) goto L26;
    L33:
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r8 = this.a;
        monitor-enter(r8);
        this.a.clear();     // Catch: Throwable -> L38
        monitor-exit(r8);     // Catch: Throwable -> L38
        return;
    L38:
        th = move-exception;
        throw th;
    L26:
        if (r7.size() <= 0) goto L33;
        Iterator<com.yy.hiyo.channel.service.d> r9 = r7.iterator();
    L29:
        if (r9.hasNext() == false) goto L33;
        final com.yy.hiyo.channel.service.d r10 = r9.next();
        if (r10 == null) goto L29;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.service.o(r10));
    L41:
        th = move-exception;
        throw th;
    }

    private ArrayList<MyJoinChannelItem> TO(ArrayList<MyJoinChannelItem> r4, @Nullable androidx.arch.core.util.a<MyJoinChannelItem, Boolean> r5) {
        if (r4 == null) goto L4;
        if (r5 != null) goto L7;
    L19:
        return r4;
    L7:
        if (r4.isEmpty() == true) goto L19;
        ArrayList<MyJoinChannelItem> r0 = new ArrayList(r4.size());
        Iterator<MyJoinChannelItem> r6 = r4.iterator();
    L11:
        if (r6.hasNext() == false) goto L18;
        MyJoinChannelItem r1 = r6.next();
        if (r5.apply(r1).booleanValue() == false) goto L11;
        r0.add(r1);
        if ((r5 instanceof com.yy.hiyo.channel.base.l.j) == false) goto L11;
        if (((com.yy.hiyo.channel.base.l.j) r5).a() == false) goto L11;
    L18:
        return r0;
    L4:
        return new ArrayList(0);
    }

    private com.yy.hiyo.channel.service.d UO(String r4) {
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r0 = this.a;
        monitor-enter(r0);
        com.yy.hiyo.channel.service.d r1 = this.a.get(r4);     // Catch: Throwable -> L27
        monitor-exit(r0);     // Catch: Throwable -> L27
        if (r1 == null) goto L8;
        return r1;
    L8:
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r2 = this.a;
        monitor-enter(r2);
        Collection<com.yy.hiyo.channel.service.d> r3 = this.a.values();     // Catch: Throwable -> L24
        monitor-exit(r2);     // Catch: Throwable -> L24
        if (r3 != null) goto L14;
    L23:
        return r1;
    L14:
        if (r3.size() <= 0) goto L23;
        Iterator<com.yy.hiyo.channel.service.d> r5 = r3.iterator();
    L17:
        if (r5.hasNext() == false) goto L23;
        com.yy.hiyo.channel.service.d r6 = r5.next();
        if (r6 == null) goto L17;
        r1 = r6.S(r4);
        if (r1 == null) goto L17;
    L24:
        th = move-exception;
        throw th;
    L27:
        th = move-exception;
        throw th;
    }

    private com.yy.hiyo.channel.base.service.j VO(String r6, String r7) {
        if (p1.E(r7) == true) goto L30;
        if (p1.E(r6) == true) goto L28;
        if (p1.k(r7, r6) == true) goto L28;
        com.yy.hiyo.channel.service.d r0 = UO(r7);
        if (r0 == null) goto L12;
        return r0;
    L12:
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r1 = this.a;
        monitor-enter(r1);
        com.yy.hiyo.channel.service.d r2 = UO(r7);     // Catch: Throwable -> L24
        if (r2 == null) goto L18;
        monitor-exit(r1);     // Catch: Throwable -> L24
        return r2;
    L18:
        com.yy.hiyo.channel.service.d r3 = this.a.get(r6);     // Catch: Throwable -> L24
        if (r3 != null) goto L21;
        com.yy.base.logger.m.l("ChannelService", "createChannel parentId:%s, cid: %s", new Object[]{r6, r7});     // Catch: Throwable -> L24
        r3 = new com.yy.hiyo.channel.service.d(r6, null, ZO(), getEnvironment().getActivity());     // Catch: Throwable -> L24
        r3.o0(this);     // Catch: Throwable -> L24
        this.a.put(r6, r3);     // Catch: Throwable -> L24
        int r8 = this.l;     // Catch: Throwable -> L24
        this.l = r8 + 1;     // Catch: Throwable -> L24
        r3.p0(r8);     // Catch: Throwable -> L24
    L21:
        com.yy.hiyo.channel.base.service.j r9 = r3.Y(r7);     // Catch: Throwable -> L24
        monitor-exit(r1);     // Catch: Throwable -> L24
        return r9;
    L24:
        th = move-exception;
        throw th;
    L28:
        return tm(r7);
    L30:
        throw new RuntimeException("channelId is empty!");
    }

    private void WO(com.yy.base.env.l.c r4, List<String> r5) {
        if (r4 == null) goto L26;
        if (r5 == null) goto L27;
        String r6 = r4.u();
        if (com.yy.base.utils.r.e(r6) == false) goto L7;
        return;
    L7:
        if (r5.contains(r6) == true) goto L9;
        r5.add(r6);
    L9:
        com.yy.hiyo.channel.service.d r0 = UO(r6);
        if (r0 == null) goto L29;
        com.yy.hiyo.channel.base.service.j r1 = r0.W();
        if (r1 == null) goto L14;
        String r7 = r1.e();
    L21:
        if (com.yy.base.utils.r.e(r7) == false) goto L23;
        return;
    L23:
        if (r5.contains(r7) == true) goto L31;
        r5.add(r7);
        return;
    L31:
        return;
    L14:
        com.yy.base.logger.m.d("ChannelService", r6 + " get parent channel null", new Object[0]);
        ChannelDetailInfo r8 = r0.x().a1();
        if (r8 == null) goto L19;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L19;
        r7 = r9.pid;
    L19:
        r7 = "";
        goto L21
    L29:
        return;
    L27:
        return;
    }

    private com.yy.hiyo.channel.service.discovery.a YO() {
        if (this.j != null) goto L6;
        this.j = new com.yy.hiyo.channel.service.discovery.a(com.yy.appbase.account.b.n(), this.t);
    L6:
        return this.j;
    }

    private ArrayList<VoiceRoomHistoryDbBean> bP(ArrayList<VoiceRoomHistoryDbBean> r5) {
        if (r5.size() <= 100) goto L8;
        ArrayList<VoiceRoomHistoryDbBean> r0 = new ArrayList();
        int r2 = 0;
    L5:
        if (r2 >= 100) goto L7;
        r0.add(r5.get(r2));
        r2 = r2 + 1;
        goto L5
    L7:
        return r0;
    L8:
        return r5;
    }

    private void cP(boolean r2) {
        com.yy.hiyo.channel.service.myjoin.g r0 = this.b;
        if (r0 == null) goto L6;
        r0.i0(r2);
        return;
    }

    private ArrayList<VoiceRoomHistoryDbBean> fP(ArrayList<VoiceRoomHistoryDbBean> r6) {
        ArrayList<VoiceRoomHistoryDbBean> r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L9;
        VoiceRoomHistoryDbBean r2 = r6.get(r1);
        if (iP(r2.getTimestamp()) == false) goto L8;
        r0.add(r2);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    private void gP() {
        if (this.b != null) goto L6;
        com.yy.hiyo.channel.service.myjoin.g r0 = new com.yy.hiyo.channel.service.myjoin.g(this.t, com.yy.appbase.account.b.n(), new s(this));
        this.b = r0;
        this.q.d(r0);
        return;
    }

    private void hP() {
        if (this.h != null) goto L6;
        this.h = new com.yy.hiyo.channel.service.userjoin.a(this.t);
        return;
    }

    private boolean iP(long r3) {
        if (((int) ((System.currentTimeMillis() - r3) / 86400000)) >= 7) goto L5;
        return true;
    L5:
        return false;
    }

    private static /* synthetic */ void jP(com.yy.hiyo.channel.base.service.j r1) {
        r1.Z2(null);
        ((com.yy.hiyo.channel.service.d) r1).R();
    }

    private static /* synthetic */ void kP(com.yy.appbase.callback.b r1, List r2) {
        r1.O1(r2, new Object[0]);
    }

    private static /* synthetic */ Unit lP(com.yy.appbase.callback.b r1, List r2) {
        r1.O1(r2, new Object[0]);
        return null;
    }

    private static /* synthetic */ Unit mP(com.yy.appbase.callback.b r1, Long r2, String r3) {
        r1.W8(r2.intValue(), r3, new Object[0]);
        return null;
    }

    private static /* synthetic */ Boolean nP(MyJoinChannelItem r1) {
        return Boolean.valueOf(!r1.source.equals("hago.game"));
    }

    private static /* synthetic */ Boolean oP(MyJoinChannelItem r1) {
        return Boolean.valueOf(!r1.source.equals("hago.game"));
    }

    private static /* synthetic */ Boolean pP(MyJoinChannelItem r1) {
        return Boolean.valueOf(!r1.source.equals("hago.game"));
    }

    private /* synthetic */ Unit qP(com.yy.hiyo.channel.base.bean.i r3, GetRoomActsRes r4) {
        if (com.yy.base.utils.r.f(r4.act_details) == true) goto L5;
        String r5 = r4.act_details.get(0).act_info.act_id;
        ((com.yy.hiyo.cactivity.base.service.d) this.mServiceManager.U(com.yy.hiyo.cactivity.base.service.d.class)).VG().b(r5, 0);
        return null;
    L5:
        ((com.yy.hiyo.cactivity.base.service.d) this.mServiceManager.U(com.yy.hiyo.cactivity.base.service.d.class)).F3().c(new com.yy.hiyo.cactivity.base.param.d(r3.a()));
        return null;
    }

    private /* synthetic */ Unit rP(com.yy.hiyo.channel.base.bean.i r1, GetRoomActsRes r2, Long r3, String r4) {
        ((com.yy.hiyo.cactivity.base.service.d) this.mServiceManager.U(com.yy.hiyo.cactivity.base.service.d.class)).F3().c(new com.yy.hiyo.cactivity.base.param.d(r1.a()));
        return null;
    }

    private static /* synthetic */ void sP(com.yy.hiyo.channel.base.callback.c r1) {
        if (r1 == null) goto L5;
        r1.onFailed("service had been remove");
        return;
    }

    public static /* synthetic */ void tO(com.yy.hiyo.channel.base.callback.l r0) {
        uP(r0);
    }

    private static /* synthetic */ void tP(com.yy.hiyo.channel.base.callback.l r1) {
        if (r1 == null) goto L5;
        r1.a(Collections.EMPTY_LIST);
        return;
    }

    public static /* synthetic */ void uO(com.yy.appbase.callback.b r0, ArrayList r1) {
        vP(r0, r1);
    }

    private static /* synthetic */ void uP(com.yy.hiyo.channel.base.callback.l r1) {
        if (r1 == null) goto L5;
        r1.onFailed("the id max size is 100");
        return;
    }

    public static /* synthetic */ Unit vO(c0 r0, com.yy.hiyo.channel.base.bean.i r1, GetRoomActsRes r2) {
        return r0.qP(r1, r2);
    }

    private static /* synthetic */ void vP(com.yy.appbase.callback.b r1, ArrayList r2) {
        r1.O1(com.yy.hiyo.channel.service.notify.b.k(r2), new Object[0]);
    }

    public static /* synthetic */ Boolean wO(MyJoinChannelItem r0) {
        return oP(r0);
    }

    private void wP(String r3, BaseImMsg r4, boolean r5) {
        ArrayList<WeakReference<com.yy.hiyo.channel.base.l.b>> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.b>> r1 = this.n.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.l.b> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.l.b r6 = r2.get();
        if (r6 == null) goto L9;
        r6.a(r3, r4, r5);
        goto L9
    L24:
        return;
    }

    public static /* synthetic */ Unit xO(c0 r0, com.yy.hiyo.channel.base.bean.i r1, GetRoomActsRes r2, Long r3, String r4) {
        return r0.rP(r1, r2, r3, r4);
    }

    private void xP(String r3, int r4) {
        CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.c>> r1 = this.m.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.l.c> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.l.c r5 = r2.get();
        if (r5 == null) goto L9;
        r5.j8(r3, r4);
        goto L9
    L24:
        return;
    }

    public static /* synthetic */ Boolean yO(MyJoinChannelItem r0) {
        return nP(r0);
    }

    private void yP() {
        CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.c>> r1 = this.m.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.l.c> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.l.c r3 = r2.get();
        if (r3 == null) goto L9;
        r3.Ej();
        goto L9
    L24:
        return;
    }

    public static /* synthetic */ Unit zO(com.yy.appbase.callback.b r0, Long r1, String r2) {
        return mP(r0, r1, r2);
    }

    private void zP() {
        CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.c>> r1 = this.m.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<com.yy.hiyo.channel.base.l.c> r2 = r1.next();
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.l.c r3 = r2.get();
        if (r3 == null) goto L9;
        r3.x6();
        goto L9
    L24:
        return;
    }

    @Override // com.yy.hiyo.channel.base.l
    public ArrayList<MyJoinChannelItem> Aa(long r7, com.yy.hiyo.channel.base.l.i r9, com.yy.hiyo.channel.base.l.f r10) {
        return aP(r7, r9, r10, new t());
    }

    @Override // com.yy.hiyo.channel.base.l
    public void CF() {
        ((com.yy.appbase.service.j) getServiceManager().U(com.yy.appbase.service.j.class)).mx();
        if (this.f != null) goto L6;
        com.yy.hiyo.channel.component.publicscreen.receiver.a r0 = new com.yy.hiyo.channel.component.publicscreen.receiver.a(getEnvironment());
        this.f = r0;
        r0.ps(new d(this));
    L6:
        if (this.g != null) goto L9;
        this.g = new com.yy.hiyo.channel.service.msg.localModel.p(com.yy.appbase.account.b.n(), this.u);
        return;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Cb(com.yy.hiyo.channel.base.callback.h r2) {
        this.q.e(r2);
    }

    @Override // com.yy.hiyo.channel.service.g0
    public void D0(boolean r4, ChannelDetailInfo r5, com.yy.hiyo.channel.base.bean.x r6, EnterParam r7) {
        List<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        WeakReference<com.yy.hiyo.channel.base.lifecyle.a> r2 = r1.next();
        if (r2.get() == null) goto L10;
        r2.get().D0(r4, r5, r6, r7);
        goto L7
    L10:
        r1.remove();
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.l
    public void DJ(com.yy.appbase.callback.b<MyJoinChannelItem> r2) {
        this.t.N(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void DK(HashSet<String> r1, final com.yy.hiyo.channel.base.callback.c r2) {
        com.yy.base.taskexecutor.u.W(new a0(r2));
    }

    public void DP(boolean r7, boolean r8, boolean r9, List<Long> r10, com.yy.hiyo.channel.base.l.h r11) {
        this.t.Y(r7, r8, r9, r10, new n(this, r11));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Dm(com.yy.hiyo.channel.module.recommend.base.bean.n r2, List<com.yy.appbase.recommend.bean.c> r3) {
        if (oj().n1(r2) == false) goto L6;
        oj().h(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void E3(String r5, int r6) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("appendLunMicChannel", "lunmic channel cid:%s, type:%s", new Object[]{r5, Integer.valueOf(r6)});
    L5:
        this.w.remove(r5);
        this.v.put(r5, Integer.valueOf(r6));
        CP(r5, true);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void El(long r2, Page r4, com.yy.appbase.callback.b<com.yy.appbase.recommend.bean.j> r5) {
        YO().e(r2, r4, r5);
    }

    @Override // com.yy.hiyo.channel.base.l
    public JsEvent[] F(com.yy.framework.core.m r2) {
        return new com.yy.hiyo.channel.module.js.b(getEnvironment()).tO();
    }

    @Override // com.yy.hiyo.channel.base.l
    public MyChannelControlConfig FK() {
        com.yy.hiyo.channel.service.config.l r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.l();
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Fh(@NonNull String r4, @Nullable com.yy.appbase.callback.b<Void> r5) {
        com.yy.base.logger.m.l("ChannelService", "requestChannelPartyStickyOnTop cid " + r4, new Object[0]);
        com.yy.hiyo.proto.r.o().N(r4, new PartyToFrontReq.Builder().cid(r4).build(), new i(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Fl(com.yy.hiyo.channel.base.callback.h r2) {
        this.q.n(r2);
    }

    @Override // com.yy.hiyo.channel.service.g0
    public String GK() {
        Object r0 = sendMessageSync(com.yy.appbase.a.d.i);
        if ((r0 instanceof String) == true) goto L5;
        return "";
    L5:
        return (String) r0;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void H0(String r2, com.yy.appbase.callback.b<GetFamilyProfileRes> r3) {
        h r0 = new h(this, r2, r3);
        this.t.H(r2, r0);
    }

    @Override // com.yy.hiyo.channel.base.l
    public LiveData<y0<ChannelPermissionData>> HI(boolean r6, boolean r7, boolean r8, String r9) {
        if (com.yy.appbase.account.b.n() >= 0) goto L7;
        androidx.lifecycle.t r10 = new androidx.lifecycle.t();
        r10.n(new y0(-1, "is login out!"));
        return r10;
    L7:
        return L6().l(r6, r7, r8, r9);
    }

    @Override // com.yy.hiyo.channel.base.l
    public MyJoinChannelItem Hy() {
        return (MyJoinChannelItem) com.yy.base.utils.r.n(zu(null, false, new w()));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Is(Long r4, List<com.yy.appbase.recommend.bean.c> r5) {
        oj().b(r4.longValue(), r5);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void J0(EnterParam r2, com.yy.hiyo.channel.base.service.j.c r3) {
        com.yy.hiyo.channel.service.request.join.e.T(r2, new q(this, r3, r2));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Jh(String r9, boolean r10, double r11, double r13, com.yy.appbase.callback.b<Boolean> r15) {
        this.t.m0(r9, r10, r11, r13, r15);
    }

    @Override // com.yy.hiyo.channel.service.g0
    public void KE(String r6, String r7) {
        com.yy.base.logger.m.l("ChannelService", "updateChannelParent parentId:%s, cid: %s", new Object[]{r7, r6});
        if (p1.E(r6) == false) goto L6;
        return;
    L6:
        if (p1.E(r7) == false) goto L8;
        return;
    L8:
        if (p1.k(r6, r7) == true) goto L35;
        com.yy.hiyo.channel.service.d r8 = UO(r6);
        if (r8 != null) goto L13;
        return;
    L13:
        com.yy.hiyo.channel.base.service.j r0 = r8.W();
        com.yy.hiyo.channel.service.d r9 = (com.yy.hiyo.channel.service.d) tm(r7);
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r1 = this.a;
        monitor-enter(r1);
        if (r0 != null) goto L32;
    L19:
        int r2 = this.l;     // Catch: Throwable -> L28
        this.l = r2 + 1;     // Catch: Throwable -> L28
        r8.p0(r2);     // Catch: Throwable -> L28
        if (r9 == null) goto L22;
        int r3 = this.l;     // Catch: Throwable -> L28
        this.l = r3 + 1;     // Catch: Throwable -> L28
        r9.p0(r3);     // Catch: Throwable -> L28
    L22:
        monitor-exit(r1);     // Catch: Throwable -> L28
        if (r0 == r9) goto L34;
        if (r0 == null) goto L26;
        ((com.yy.hiyo.channel.service.d) r0).m0(r8);
    L26:
        r9.P(r8);
        r8.q0(r9);
        return;
    L34:
        return;
    L28:
        th = move-exception;
        throw th;
    L32:
        if ((r0 instanceof com.yy.hiyo.channel.service.d) == false) goto L19;
        int r4 = this.l;     // Catch: Throwable -> L28
        this.l = r4 + 1;     // Catch: Throwable -> L28
        ((com.yy.hiyo.channel.service.d) r0).p0(r4);     // Catch: Throwable -> L28
        goto L19
    }

    @Override // com.yy.hiyo.channel.service.g0
    public ChannelPermissionModel L6() {
        if (this.i != null) goto L6;
        gP();
        this.i = new ChannelPermissionModel(com.yy.appbase.account.b.n(), this.t, this.b);
    L6:
        return this.i;
    }

    @Override // com.yy.hiyo.channel.base.l
    @Nullable
    public GroupChatClassificationData Lg(int r2) {
        return this.t.K(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Lv(List<String> r4, com.yy.appbase.callback.b<List<com.yy.hiyo.channel.base.bean.plugins.d>> r5) {
        com.yy.base.logger.m.l("ChannelService", "fetchRoomPluginStatus cids = " + r4, new Object[0]);
        com.yy.hiyo.proto.r.o().H(new RoomPluginStatusReq.Builder().cids(r4).build(), new p(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void N3(boolean r7, boolean r8, List<Long> r9, com.yy.hiyo.channel.base.l.h r10) {
        DP(r7, r8, false, r9, r10);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Pj(com.yy.hiyo.channel.base.bean.create.a r2, com.yy.hiyo.channel.base.service.j.a r3) {
        com.yy.hiyo.channel.service.request.cinfo.b.E(r2, new m(this, r3));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Pt(com.yy.hiyo.channel.base.lifecyle.a r4) {
        List<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L13;
        WeakReference<com.yy.hiyo.channel.base.lifecyle.a> r2 = r1.next();
        if (r2.get() == null) goto L12;
        if (r2.get() != r4) goto L7;
    L12:
        r1.remove();
        goto L7
    }

    @Override // com.yy.hiyo.channel.service.g0
    public com.yy.hiyo.channel.service.msg.a S() {
        if (this.g != null) goto L6;
        this.g = new com.yy.hiyo.channel.service.msg.localModel.p(com.yy.appbase.account.b.n(), this.u);
    L6:
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void SJ(com.yy.hiyo.channel.base.l.e r6) {
        if (com.yy.appbase.account.b.n() >= 0) goto L7;
        r6.a(-1, "is login out!", new Exception());
        return;
    L7:
        if (this.c != null) goto L9;
        this.c = new com.yy.hiyo.channel.service.config.l(this.t, com.yy.appbase.account.b.n(), new b(this));
    L9:
        this.c.k(r6);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Sy(int r2, com.yy.hiyo.channel.base.l.g r3) {
        this.t.R(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.l
    public /* synthetic */ com.yy.hiyo.channel.base.service.j T0() {
        return com.yy.hiyo.channel.base.k.a(this);
    }

    @Override // com.yy.hiyo.channel.service.g0
    public void Ts(com.yy.hiyo.channel.base.service.j r2) {
        if ((r2 instanceof com.yy.hiyo.channel.service.d) == false) goto L6;
        int r0 = this.l + 1;
        this.l = r0;
        ((com.yy.hiyo.channel.service.d) r2).p0(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void U8(com.yy.appbase.callback.b<List<GroupChatClassificationData>> r2) {
        this.t.v(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Us(com.yy.appbase.callback.b<Boolean> r2) {
        cr().i(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void Wu(com.yy.hiyo.channel.base.l.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList<WeakReference<com.yy.hiyo.channel.base.l.b>> r0 = this.n;
        if (r0 != null) goto L7;
        this.n = new ArrayList(2);
    L15:
        this.n.add(new WeakReference(r3));
        return;
    L7:
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.b>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        WeakReference<com.yy.hiyo.channel.base.l.b> r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.get() != r3) goto L9;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void XL(String r7, String r8, long r9, com.yy.hiyo.channel.base.l.d r11) {
        this.t.A(r7, r8, r9, r11);
    }

    public List<String> XO() {
        ArrayList r0 = new ArrayList(3);
        WO(com.yy.base.env.l.p(), r0);
        WO(com.yy.base.env.l.o(), r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.l
    public List<GroupChatClassificationData> Z5() {
        return this.t.w();
    }

    public com.yy.hiyo.channel.service.data.l ZO() {
        if (this.p != null) goto L6;
        this.p = new com.yy.hiyo.channel.service.data.local.a(com.yy.appbase.account.b.n());
    L6:
        return this.p;
    }

    public ArrayList<MyJoinChannelItem> aP(long r6, com.yy.hiyo.channel.base.l.i r8, com.yy.hiyo.channel.base.l.f r9, @Nullable androidx.arch.core.util.a<MyJoinChannelItem, Boolean> r10) {
        if (com.yy.appbase.account.b.n() > 0) goto L8;
        if (r9 == null) goto L7;
        r9.a(-1, new Exception());
    L7:
        return new ArrayList();
    L8:
        hP();
        return TO(this.h.a(r6, r8, new a(this, r9, r10)), r10);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void bw(com.yy.hiyo.channel.base.lifecyle.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Pt(r3);
        if (this.o != null) goto L7;
        this.o = new ArrayList();
    L7:
        this.o.add(new WeakReference(r3));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void c8(com.yy.hiyo.channel.base.l.a<List<String>> r4) {
        ArrayList r0 = new ArrayList();
        com.yy.appbase.data.j r1 = ((com.yy.appbase.service.o) this.mServiceManager.U(com.yy.appbase.service.o.class)).Pk(VoiceRoomHistoryDbBean.class);
        if (r1 != null) goto L6;
        r4.onResult(r0);
        return;
    L6:
        r1.F(new g(this, r0, r4));
    }

    @Override // com.yy.hiyo.channel.service.g0
    public com.yy.hiyo.channel.service.config.g cr() {
        if (this.d != null) goto L6;
        gP();
        this.d = new com.yy.hiyo.channel.service.config.g(com.yy.appbase.account.b.n(), this.t, this.b);
    L6:
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.l
    public synchronized void dH(com.yy.hiyo.channel.base.l.c r4) {
        monitor-enter(this);
        if (r4 != null) goto L24;
        monitor-exit(this);
        return;
    L24:
        CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.base.l.c>> r0 = this.m;     // Catch: Throwable -> L21
        if (r0 != null) goto L9;
        this.m = new CopyOnWriteArrayList(new ArrayList(2));     // Catch: Throwable -> L21
    L18:
        this.m.add(new WeakReference(r4));     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L9:
        Iterator<WeakReference<com.yy.hiyo.channel.base.l.c>> r1 = r0.iterator();     // Catch: Throwable -> L21
    L11:
        if (r1.hasNext() == false) goto L18;
        WeakReference<com.yy.hiyo.channel.base.l.c> r2 = r1.next();     // Catch: Throwable -> L21
        if (r2 == null) goto L11;
        if (r2.get() != r4) goto L11;
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public void dP(String r4, BaseImMsg r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.l("ChannelService", "onReceiveMsgs cid:%s, msg:%s, inChannel:%s", new Object[]{r4, r5, com.yy.base.env.l.l()});
        com.yy.base.taskexecutor.u.q(new e(this, r5, r4));
    }

    @Override // com.yy.hiyo.channel.service.g0
    public com.yy.hiyo.channel.service.myjoin.g df() {
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        gP();
        return this.b;
    L5:
        return new com.yy.hiyo.channel.service.myjoin.g(this.t, -1, null);
    }

    @Override // com.yy.hiyo.channel.base.l
    public com.yy.hiyo.channel.base.callback.k dg() {
        return df();
    }

    @Override // com.yy.hiyo.channel.base.l
    public void e5(String r2) {
        this.v.remove(r2);
        this.w.add(r2);
        CP(r2, true);
    }

    public void eP(String r2, List<BaseImMsg> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() == 0) goto L9;
        com.yy.base.taskexecutor.u.q(new f(this, r3, r2));
        return;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void gK(@NonNull String r4, @Nullable com.yy.appbase.callback.b<Void> r5) {
        com.yy.base.logger.m.l("ChannelService", "requestChannelPartyCancelStickyOnTop cid " + r4, new Object[0]);
        com.yy.hiyo.proto.r.o().N(r4, new PartyCancelToFrontReq.Builder().cid(r4).build(), new j(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void hx(com.yy.appbase.callback.b<List<com.yy.appbase.recommend.bean.j>> r2) {
        YO().d(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public ArrayList<MyJoinChannelItem> jJ(long r7, com.yy.hiyo.channel.base.l.f r9) {
        androidx.arch.core.util.a<MyJoinChannelItem, Boolean> r5 = new com.yy.hiyo.channel.service.r();
        return aP(r7, com.yy.hiyo.channel.base.l.i.a(), r9, r5);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void ji(HashSet<String> r5, final com.yy.hiyo.channel.base.callback.l r6) {
        if (com.yy.base.utils.r.f(r5) == false) goto L7;
        com.yy.base.taskexecutor.u.W(new x(r6));
        return;
    L7:
        if (com.yy.base.utils.r.t(r5) <= 100) goto L10;
        com.yy.base.taskexecutor.u.W(new y(r6));
        return;
    L10:
        ArrayList r0 = new ArrayList(r5);
        GetChannelPluginsReq r7 = new GetChannelPluginsReq.Builder().cids(r0).build();
        long r1 = SystemClock.uptimeMillis();
        com.yy.hiyo.proto.r.o().M(r7, new o(this, r6, r1));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void jp(boolean r7, Long r8, List<com.yy.appbase.recommend.bean.c> r9) {
        if (r7 == true) goto L4;
        oj().e(r8.longValue(), r9, false, false);
        return;
    L4:
        oj().p(r8.longValue(), r9);
    }

    @Override // com.yy.hiyo.channel.base.l
    public boolean n1(com.yy.hiyo.channel.module.recommend.base.bean.n r2) {
        return oj().n1(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public com.yy.hiyo.channel.base.callback.forwardjoinnotify.b nA() {
        return this.s;
    }

    @Override // com.yy.hiyo.channel.base.l
    public ChannelDetailInfo nL(CInfo r4, int r5, List<String> r6) {
        ChannelDetailInfo r0 = new ChannelDetailInfo();
        r0.baseInfo = com.yy.hiyo.channel.base.a.m(r4);
        r0.dynamicInfo.onlines = r5;
        r0.userAvatorList = r6;
        return r0;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r9) {
        int r0 = r9.a;
        if (r0 != com.yy.framework.core.e.r) goto L6;
        SO();
        return;
    L6:
        if (r0 != com.yy.framework.core.e.q) goto L17;
        Object r10 = r9.b;
        if ((r10 instanceof Boolean) == true) goto L10;
    L11:
        SO();
        this.q.l();
        com.yy.hiyo.channel.service.notify.f r11 = this.s;
        if (r11 == null) goto L15;
        r11.i();
    L15:
        if (this.g != null) goto L110;
        this.g = new com.yy.hiyo.channel.service.msg.localModel.p(com.yy.appbase.account.b.n(), this.u);
        return;
    L110:
        return;
    L10:
        if (((Boolean) r10).booleanValue() == true) goto L15;
    L17:
        int r1 = com.yy.appbase.notify.a.w;
        boolean r2 = true;
        if (r0 == r1) goto L62;
        int r4 = com.yy.appbase.notify.a.v;
        if (r0 == r4) goto L62;
        if (r0 != com.yy.framework.core.e.e) goto L28;
        Object r12 = r9.b;
        if (r12 == null) goto L112;
        cP(((Boolean) r12).booleanValue());
        return;
    L112:
        return;
    L28:
        if (r0 != com.yy.framework.core.e.h) goto L31;
        com.yy.framework.core.z.i().p(r1, this);
        com.yy.framework.core.z.i().p(r4, this);
        return;
    L31:
        if (r0 != com.yy.framework.core.e.o) goto L115;
        com.yy.hiyo.channel.service.data.l r13 = this.p;
        if (r13 == null) goto L35;
        r13.onTrimMemory();
    L35:
        int r14 = com.yy.base.utils.d1.l("channelservicereleaseopt", 15);
        if (r14 <= 10) goto L59;
        List<String> r3 = XO();
        com.yy.base.logger.m.l("ChannelService", "onTrimMemory, curChannelsId" + r3, new Object[0]);
        com.yy.base.logger.m.l("ChannelService", "onTrimMemory, curChannelIndex:%d", new Object[]{Integer.valueOf(this.l)});
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r5 = this.a;
        monitor-enter(r5);
        Set<String> r6 = this.a.keySet();     // Catch: Throwable -> L56
        if (r6 != null) goto L42;
    L54:
        monitor-exit(r5);     // Catch: Throwable -> L56
        goto L59
    L42:
        if (r6.size() <= r14) goto L54;
        Iterator<String> r7 = r6.iterator();     // Catch: Throwable -> L56
    L45:
        if (r7.hasNext() == false) goto L54;
        String r8 = r7.next();     // Catch: Throwable -> L56
        if (r3.contains(r8) == true) goto L45;
        com.yy.hiyo.channel.service.d r15 = this.a.get(r8);     // Catch: Throwable -> L56
        if (r15 == null) goto L45;
        if (r15.T() >= (this.l - r14)) goto L45;
        com.yy.base.logger.m.l("ChannelService", "onTrimMemory, remove channel " + r8, new Object[0]);     // Catch: Throwable -> L56
        this.a.remove(r8);     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    L59:
        com.yy.hiyo.channel.service.msg.localModel.p r16 = this.g;
        if (r16 == null) goto L116;
        r16.u0();
        return;
    L116:
        return;
    L115:
        return;
    L62:
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r17 = this.a;
        monitor-enter(r17);
        Collection<com.yy.hiyo.channel.service.d> r18 = this.a.values();     // Catch: Throwable -> L87
        monitor-exit(r17);     // Catch: Throwable -> L87
        if (r18 != null) goto L68;
    L79:
        com.yy.hiyo.channel.service.myjoin.g r19 = this.b;
        if (r19 != null) goto L82;
        return;
    L82:
        if (r9.a == com.yy.appbase.notify.a.v) goto L85;
        r2 = false;
    L85:
        r19.v0(r2);
        return;
    L68:
        if (r18.size() <= 0) goto L79;
        Iterator<com.yy.hiyo.channel.service.d> r20 = r18.iterator();
    L71:
        if (r20.hasNext() == false) goto L79;
        com.yy.hiyo.channel.service.d r21 = r20.next();
        if (r21 == null) goto L71;
        com.yy.hiyo.channel.service.d r22 = r21;
        if (r9.a != com.yy.appbase.notify.a.v) goto L77;
        boolean r23 = true;
    L78:
        r22.l0(r23);
        goto L71
    L77:
        r23 = false;
    L87:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.l
    public com.yy.hiyo.channel.base.callback.i oj() {
        if (this.k != null) goto L6;
        this.k = new ChannelSwipeModel();
    L6:
        return this.k;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void op(final ArrayList<Notify> r2, final com.yy.appbase.callback.b<List<com.yy.hiyo.channel.base.bean.q>> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.channel.service.s(r3, r2));
    }

    @Override // com.yy.hiyo.channel.base.l
    public boolean ox() {
        return L6().p();
    }

    @Override // com.yy.hiyo.channel.base.l
    public void pJ(long r9, long r11, long r13, com.yy.appbase.callback.b<NoticeResp> r15) {
        this.t.C(r9, r11, r13, r15);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void qp(com.yy.hiyo.channel.base.l.e r6) {
        if (com.yy.appbase.account.b.n() >= 0) goto L8;
        if (r6 == null) goto L12;
        r6.a(-1, "is login out!", new Exception());
        return;
    L12:
        return;
    L8:
        if (this.c != null) goto L10;
        this.c = new com.yy.hiyo.channel.service.config.l(this.t, com.yy.appbase.account.b.n(), new c(this));
    L10:
        this.c.q(r6);
    }

    @Override // com.yy.hiyo.channel.base.l
    public ArrayList<MyJoinChannelItem> s7(com.yy.hiyo.channel.base.l.f r2, boolean r3) {
        return zu(r2, r3, new z());
    }

    @Override // com.yy.hiyo.channel.base.l
    public LiveData<y0<Boolean>> sp(boolean r6) {
        if (com.yy.appbase.account.b.n() >= 0) goto L7;
        androidx.lifecycle.t r7 = new androidx.lifecycle.t();
        r7.n(new y0(-1, "is login out!"));
        return r7;
    L7:
        return L6().j(r6);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void tJ(final com.yy.appbase.callback.b<List<FamilyTheme>> r4) {
        com.yy.hiyo.channel.creator.service.c r0 = (com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class);
        final List<FamilyTheme> r1 = r0.a().getFamilyThemes();
        if (r1.isEmpty() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new b0(r4, r1));
        return;
    L5:
        r0.NJ(new com.yy.hiyo.channel.service.p(r4), new com.yy.hiyo.channel.service.q(r4));
    }

    @Override // com.yy.hiyo.channel.base.l
    public com.yy.hiyo.channel.base.service.j tm(String r7) {
        if (p1.E(r7) == false) goto L5;
        return null;
    L5:
        com.yy.hiyo.channel.service.d r0 = UO(r7);
        if (r0 == null) goto L8;
        return r0;
    L8:
        ConcurrentHashMap<String, com.yy.hiyo.channel.service.d> r1 = this.a;
        monitor-enter(r1);
        com.yy.hiyo.channel.service.d r2 = UO(r7);     // Catch: Throwable -> L17
        if (r2 == null) goto L14;
        monitor-exit(r1);     // Catch: Throwable -> L17
        return r2;
    L14:
        com.yy.base.logger.m.l("ChannelService", "getChannel cid: %s", new Object[]{r7});     // Catch: Throwable -> L17
        com.yy.hiyo.channel.service.d r3 = new com.yy.hiyo.channel.service.d(r7, null, ZO(), getEnvironment().getActivity());     // Catch: Throwable -> L17
        r3.o0(this);     // Catch: Throwable -> L17
        this.a.put(r7, r3);     // Catch: Throwable -> L17
        int r8 = this.l;     // Catch: Throwable -> L17
        this.l = r8 + 1;     // Catch: Throwable -> L17
        r3.p0(r8);     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        return r3;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void uj(com.yy.hiyo.channel.module.recommend.base.bean.n r2, List<com.yy.appbase.recommend.bean.c> r3) {
        if (oj().n1(r2) == false) goto L6;
        oj().k();
        oj().i(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.l
    public void vj(final com.yy.hiyo.channel.base.bean.i r6) {
        GetRoomActsReq r0 = new GetRoomActsReq.Builder().cid(r6.a()).page(new Page(0L, 0L, 2L, 0L)).build();
        ((net.ihago.channel.srv.callact.a) p0.a(net.ihago.channel.srv.callact.a.class)).t(r0).a().a(new u(this, r6)).a(new v(this, r6));
    }

    @Override // com.yy.hiyo.channel.base.l
    public void vw(int r2, com.yy.appbase.callback.b<GroupChatClassificationData> r3) {
        this.t.J(r2, r3);
    }

    @Override // com.yy.hiyo.channel.service.g0
    public void w2(String r4) {
        List<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<WeakReference<com.yy.hiyo.channel.base.lifecyle.a>> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        WeakReference<com.yy.hiyo.channel.base.lifecyle.a> r2 = r1.next();
        if (r2.get() == null) goto L10;
        r2.get().w2(r4);
        goto L7
    L10:
        r1.remove();
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.l
    public void wD(com.yy.hiyo.channel.base.callback.f r2) {
        this.q.d(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public void wI(com.yy.hiyo.channel.base.service.h0 r2) {
        com.yy.hiyo.channel.service.family.a.a.c(r2);
    }

    @Override // com.yy.hiyo.channel.base.l
    public ArrayList<MyJoinChannelItem> zu(com.yy.hiyo.channel.base.l.f r6, boolean r7, @Nullable androidx.arch.core.util.a<MyJoinChannelItem, Boolean> r8) {
        if (com.yy.appbase.account.b.n() > 0) goto L8;
        if (r6 == null) goto L7;
        r6.a(-1, new Exception());
    L7:
        return new ArrayList();
    L8:
        gP();
        return TO(this.b.f0(new r(this, r6, r8), r7), r8);
    }
}
