package com.yy.hiyo.game.framework.msg.gamemsgproxy;

import android.os.Message;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.GameLifeBean;
import com.yy.hiyo.game.base.gamemode.IGameMessageInterface;
import com.yy.hiyo.game.base.protocol.IGameLifeCallBack;
import com.yy.hiyo.game.service.bean.j;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.gamecallapp.a a;
    private IGameMessageInterface b;
    private com.yy.hiyo.game.service.c c;
    private h d;
    private Set<IGameLifeCallBack> e;
    private IGameMessageInterface.IGameMessageNotify f;

    class a implements IGameMessageInterface.IGameMessageNotify {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        private Vector<String> a(Object r2) {
            if ((r2 instanceof Vector) == false) goto L7;
            return (Vector) r2;
        L7:
            if ((r2 instanceof List) == true) goto L9;
            return null;
        L9:
            return new Vector((List) r2);
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface.IGameMessageNotify
        public void onReceiveMessage(String r22, Map<String, Object> r23, int r24) {
            boolean r6 = com.yy.base.g.a;
            byte r7 = -1;
        L42:
            e = move-exception;
            m.e("CocosMessageProxy", e);
            return;
        L4:
            switch(r22.hashCode()) {
                case -1172100833: goto L19;
                case -789486992: goto L16;
                case -522814874: goto L13;
                case 234173304: goto L10;
                case 1906391534: goto L7;
                default: goto L22;
            };     // Catch: Throwable -> L42 ClassCastException -> L44
        L22:
            if (r7 != 0) goto L24;
            String r16 = (String) r23.get("context");     // Catch: Throwable -> L42 ClassCastException -> L44
            long r17 = ((Number) r23.get("seqId")).longValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            int r19 = ((Number) r23.get("event")).intValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            Vector<String> r20 = a(r23.get("args"));     // Catch: Throwable -> L42 ClassCastException -> L44
            b.a(this.a).vb(r16, r17, r19, r20);     // Catch: Throwable -> L42 ClassCastException -> L44
            return;
        L24:
            if (r7 == 1) goto L39;
            if (r7 == 2) goto L31;
            if (r7 == 3) goto L30;
            if (r7 == 4) goto L29;
            b.b(this.a).CO(r22, r23, r24);     // Catch: Throwable -> L42 ClassCastException -> L44
            b.a(this.a).Xk(r22, r23, r24);     // Catch: Throwable -> L42 ClassCastException -> L44
            return;
        L29:
            String r0 = (String) r23.get("context");     // Catch: Throwable -> L42 ClassCastException -> L44
            long r3 = ((Number) r23.get("seqId")).longValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            int r2 = ((Number) r23.get("event")).intValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            b.a(this.a).vo(r0, r3, r2);     // Catch: Throwable -> L42 ClassCastException -> L44
            return;
        L30:
            String r1 = (String) r23.get("context");     // Catch: Throwable -> L42 ClassCastException -> L44
            long r4 = ((Number) r23.get("seqId")).longValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            int r5 = ((Number) r23.get("event")).intValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            b.a(this.a).QC(r1, r4, r5);     // Catch: Throwable -> L42 ClassCastException -> L44
            return;
        L31:
            JSONObject r8 = com.yy.base.utils.json.a.f((String) r23.get("jsondata"));     // Catch: Throwable -> L42 ClassCastException -> L44
            int r9 = r8.getInt("stage");     // Catch: Throwable -> L42 ClassCastException -> L44
            if (r8.has("code") == false) goto L34;
            int r10 = r8.getInt("code");     // Catch: Throwable -> L42 ClassCastException -> L44
        L35:
            String r11 = "";
            if (r8.has("result") == false) goto L38;
            r11 = r8.getString("result");     // Catch: Throwable -> L42 ClassCastException -> L44
        L38:
            this.a.g(r9, r10, r11);     // Catch: Throwable -> L42 ClassCastException -> L44
            return;
        L34:
            r10 = 0;
            goto L35
        L39:
            String r18 = (String) r23.get("context");     // Catch: Throwable -> L42 ClassCastException -> L44
            long r110 = ((Number) r23.get("seqId")).longValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            int r111 = ((Number) r23.get("stage")).intValue();     // Catch: Throwable -> L42 ClassCastException -> L44
            Vector<String> r21 = a(r23.get("args"));     // Catch: Throwable -> L42 ClassCastException -> L44
            this.a.h(r18, r110, r111, r21);     // Catch: Throwable -> L42 ClassCastException -> L44
            return;
        L7:
            if (r22.equals("hg.onGameStageChange") == false) goto L22;
            r7 = 2;
            goto L22
        L10:
            if (r22.equals("didRegisterEvent") == false) goto L22;
            r7 = 3;
            goto L22
        L13:
            if (r22.equals("sendGameEventToApp") == false) goto L22;
            r7 = 0;
            goto L22
        L16:
            if (r22.equals("onGameComeTo") == false) goto L22;
            r7 = 1;
            goto L22
        L19:
            if (r22.equals("didUnRegisterEvent") == false) goto L22;
            r7 = 4;
            goto L22
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameMessageInterface.IGameMessageNotify
        public Object onReceiveMessageSync(String r2, Map<String, Object> r3, int r4) {
            return b.a(this.a).RF(r2, r3, r4);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.b$b, reason: collision with other inner class name */
    class C1850b extends u.i {
        final /* synthetic */ IGameLifeCallBack a;
        final /* synthetic */ String b;
        final /* synthetic */ GameLifeBean c;
        final /* synthetic */ b d;

        C1850b(b r1, IGameLifeCallBack r2, String r3, GameLifeBean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onGameLifeChange(this.b, this.c);
        }
    }

    class c extends u.i {
        final /* synthetic */ IGameLifeCallBack a;
        final /* synthetic */ GameLifeBean b;
        final /* synthetic */ b c;

        c(b r1, IGameLifeCallBack r2, GameLifeBean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onGameLifeChange("", this.b);
        }
    }

    public b(com.yy.framework.core.m r3) {
        this.e = new HashSet();
        this.f = new a(this);
        this.d = new h(r3, this);
        this.a = new com.yy.hiyo.game.framework.msg.gamemsgproxy.gamecallapp.a(r3, this.d);
        this.c = new g(r3, this);
    }

    static /* synthetic */ com.yy.hiyo.game.service.c a(b r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.msg.gamemsgproxy.gamecallapp.a b(b r0) {
        return r0.a;
    }

    public void c(String r2, Map<String, Object> r3, int r4) {
        IGameMessageInterface r0 = this.b;
        if (r0 == null) goto L6;
        r0.sendMessage(r2, r3, r4);
        return;
    }

    public com.yy.hiyo.game.service.c d() {
        return this.c;
    }

    public h e() {
        return this.d;
    }

    public void f(j r3) {
        if (r3 == null) goto L5;
        this.a.FO(r3.getPlayerSessionId());
        this.a.EO(r3.getGameInfo().gid);
        return;
    }

    public void g(int r2, int r3, String r4) {
        GameLifeBean r5 = GameLifeBean.newBuilder().stage(r2).result(r4).build();
        if (r2 != 7) goto L5;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("CompleteGames"));
    L5:
        Iterator<IGameLifeCallBack> r6 = this.e.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        u.W(new c(this, r6.next(), r5));
        goto L7
    }

    public void h(String r2, long r3, int r5, Vector<String> r6) {
        GameLifeBean.Builder r4 = GameLifeBean.newBuilder().context(r2).seqId(r3).stage(r5);
        if (r6 != null) goto L5;
    L7:
        GameLifeBean r7 = r4.build();
        if (r5 != 7) goto L10;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("CompleteGames"));
    L10:
        Iterator<IGameLifeCallBack> r8 = this.e.iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        u.W(new C1850b(this, r8.next(), r2, r7));
        goto L12
    L14:
        return;
    L5:
        if (r6.size() <= 0) goto L7;
        r4.result(r6.get(0));
        goto L7
    }

    public void i(IGameLifeCallBack r2) {
        if (r2 == null) goto L5;
        this.e.add(r2);
        return;
    }

    public void j(String r2, Message r3) {
        IGameMessageInterface r0 = this.b;
        if (r0 == null) goto L6;
        r0.sendMessageToGameProcess(r2, r3);
        return;
    }

    public Object k(String r2, Message r3) {
        IGameMessageInterface r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.sendMessageToGameProcessSync(r2, r3);
    }

    public void l(IGameLifeCallBack r2) {
        if (r2 == null) goto L5;
        this.e.remove(r2);
        return;
    }

    public synchronized void m(IGameMessageInterface r3) {
        monitor-enter(this);
        IGameMessageInterface r0 = this.b;     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        r0.unRegisterGameMessageNotify(this.f);     // Catch: Throwable -> L11
    L6:
        this.b = r3;     // Catch: Throwable -> L11
        if (r3 == null) goto L9;
        r3.registerGameMessageNotify(this.f);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
