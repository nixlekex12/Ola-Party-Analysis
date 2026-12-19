package com.yy.game.gamemodule.teamgame.teammatch.module;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.DataStatus;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.qb;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.services.g;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.through.KxdThrough;
import ikxd.through.SendMessageNotify;
import ikxd.through.SendMessageReq;
import ikxd.through.ThroughType;
import ikxd.through.Uri;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public class TeamGameBarrageController implements g {
    private List<WeakReference<com.yy.game.gamemodule.teamgame.teammatch.services.a>> a;
    private DefaultBarrages b;
    private BarrageData c;
    private volatile boolean d;
    private String e;
    private long f;
    private d g;

    public static final class BarrageData extends com.yy.base.event.kvo.e {

        @KvoFieldAnnotation(name = "barrages")
        public final com.yy.base.event.kvo.list.a<BarrageInfo> barrages;

        public BarrageData() {
            this.barrages = new com.yy.base.event.kvo.list.a(this, "barrages");
        }
    }

    public static final class DefaultBarrages extends com.yy.base.event.kvo.e {
        public final DataStatus mBarrageState;

        @KvoFieldAnnotation(name = "mDefBarrages")
        public final List<String> mDefBarrages;

        public DefaultBarrages() {
            this.mDefBarrages = new ArrayList();
            this.mBarrageState = new DataStatus();
        }

        public void loadData(String r3) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_GAME_MATCH_MSGS);
            if ((r0 instanceof qb) == false) goto L7;
            qb.a r4 = ((qb) r0).a(r3, true);
            if (r4 == null) goto L7;
            setValue("mDefBarrages", r4.b());
            this.mBarrageState.success();
            return;
        L7:
            this.mBarrageState.fail();
        }
    }

    class a extends d {
        final /* synthetic */ TeamGameBarrageController a;

        a(TeamGameBarrageController r1) {
            this.a = r1;
            super(null);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.module.TeamGameBarrageController.d
        void b(String r1, BarrageInfo r2) {
            TeamGameBarrageController.h(this.a, r2);
        }
    }

    class b implements Runnable {
        final /* synthetic */ BarrageInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ TeamGameBarrageController c;

        b(TeamGameBarrageController r1, BarrageInfo r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SendMessageReq r0 = new SendMessageReq.Builder().type(ThroughType.ThroughTypeBroadcast).data_type(3L).data(ByteString.encodeUtf8(this.a.toJson())).broadcast_id(this.b).build();
            Header r1 = r.o().l("ikxd_through_d");
            KxdThrough r2 = new KxdThrough.Builder().header(r1).uri(Uri.kUriSendMessageReq).send_message_req(r0).build();
            r.o().G(r2, null);
            TeamGameBarrageController.h(this.c, this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ BarrageInfo a;
        final /* synthetic */ TeamGameBarrageController b;

        c(TeamGameBarrageController r1, BarrageInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TeamGameBarrageController.i(this.b).barrages.add(this.a);
            if (TeamGameBarrageController.j(this.b).isEmpty() == true) goto L16;
            Iterator r0 = TeamGameBarrageController.j(this.b).iterator();
        L6:
            if (r0.hasNext() == false) goto L26;
            WeakReference r1 = (WeakReference) r0.next();
            if (r1 == null) goto L15;
            if (r1.get() == null) goto L15;
            com.yy.game.gamemodule.teamgame.teammatch.services.a r2 = (com.yy.game.gamemodule.teamgame.teammatch.services.a) r1.get();
            if (r2 == null) goto L6;
            ArrayList r3 = new ArrayList();
            r3.add(this.a);
            r2.a(r3);
        L15:
            r0.remove();
            goto L6
        L26:
            return;
        }
    }

    private static abstract class d implements f<KxdThrough> {

        class a implements Runnable {
            final /* synthetic */ KxdThrough a;
            final /* synthetic */ d b;

            a(d r1, KxdThrough r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                SendMessageNotify r2 = this.a.send_message_notify;     // Catch: Exception -> L24
                ThroughType r3 = r2.type;     // Catch: Exception -> L24
                long r4 = r2.data_type.longValue();     // Catch: Exception -> L24
                if (this.a.uri == Uri.kUriSendMessageNotify) goto L8;
                m.l("TeamGameBarrageController", "uri not match:" + this.a.uri, new Object[0]);     // Catch: Exception -> L24
                return;
            L8:
                if (r3 == ThroughType.ThroughTypeBroadcast) goto L12;
                m.l("TeamGameBarrageController", "send type not match:" + r3, new Object[0]);     // Catch: Exception -> L24
                return;
            L12:
                if (r4 == 3) goto L15;
                m.l("TeamGameBarrageController", "dataType not match:" + r4, new Object[0]);     // Catch: Exception -> L24
                return;
            L15:
                BarrageInfo r5 = (BarrageInfo) com.yy.base.utils.json.a.j(r2.data.utf8(), BarrageInfo.class);     // Catch: Exception -> L24
                if (r5 == null) goto L22;
                BarrageInfo.User r6 = r5.user;     // Catch: Exception -> L24
                if (r6 != null) goto L20;
                return;
            L20:
                if (r6.uid == com.yy.appbase.account.b.n()) goto L29;
                this.b.b(r2.broadcast_id, r5);     // Catch: Exception -> L24
                return;
            L29:
                return;
            L22:
                m.l("TeamGameBarrageController", "parse danmu info null", new Object[0]);     // Catch: Exception -> L24
                return;
            L24:
                e = move-exception;
                e.printStackTrace();
                m.d("TeamGameBarrageController", "parse broadcast err:" + e.getMessage(), new Object[0]);
            }
        }

        private d() {
        }

        /* synthetic */ d(a r1) {
            this();
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull KxdThrough r2) {
            u.q(new a(this, r2));
        }

        abstract void b(String r1, BarrageInfo r2);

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

    public TeamGameBarrageController() {
        this.a = new ArrayList();
        this.b = new DefaultBarrages();
        this.c = new BarrageData();
        this.d = false;
        this.g = new a(this);
        l();
    }

    static /* synthetic */ void h(TeamGameBarrageController r0, BarrageInfo r1) {
        r0.k(r1);
    }

    static /* synthetic */ BarrageData i(TeamGameBarrageController r0) {
        return r0.c;
    }

    static /* synthetic */ List j(TeamGameBarrageController r0) {
        return r0.a;
    }

    private synchronized void k(BarrageInfo r2) {
        monitor-enter(this);
        u.W(new c(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void l() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.d == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.d = true;     // Catch: Throwable -> L11
        r.o().B(this.g);     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public void a(String r7, BarrageInfo r8) {
        if (r8 != null) goto L5;
    L13:
        m.l("TeamGameBarrageController", "danmu params is not valid,teamId:" + r7 + " danmu:" + r8, new Object[0]);
        return;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L13;
        if ((SystemClock.elapsedRealtime() - this.f) >= 2000) goto L11;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.barrage_send_too_fast), 0);
        return;
    L11:
        this.f = SystemClock.elapsedRealtime();
        u.q(new b(this, r8, r7));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public void b(String r2) {
        this.e = r2;
        if (TextUtils.isEmpty(r2) == true) goto L6;
        this.b.loadData(this.e);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public BarrageData c() {
        return this.c;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public void d() {
        r.o().S(this.g);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public synchronized void e(com.yy.game.gamemodule.teamgame.teammatch.services.a r4) {
        monitor-enter(this);
        if (r4 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
        Iterator<WeakReference<com.yy.game.gamemodule.teamgame.teammatch.services.a>> r0 = this.a.iterator();     // Catch: Throwable -> L19
    L6:
        if (r0.hasNext() == false) goto L17;
        WeakReference<com.yy.game.gamemodule.teamgame.teammatch.services.a> r1 = r0.next();     // Catch: Throwable -> L19
        if (r1 == null) goto L16;
        if (r1.get() == null) goto L16;
        if (r1.get() != r4) goto L6;
        monitor-exit(this);
        return;
    L16:
        r0.remove();     // Catch: Throwable -> L19
        goto L6
    L17:
        this.a.add(new WeakReference(r4));     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public DefaultBarrages f() {
        if (TextUtils.isEmpty(this.e) == true) goto L6;
        this.b.loadData(this.e);
    L6:
        return this.b;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.g
    public synchronized void g(com.yy.game.gamemodule.teamgame.teammatch.services.a r4) {
        monitor-enter(this);
        if (r4 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
        Iterator<WeakReference<com.yy.game.gamemodule.teamgame.teammatch.services.a>> r0 = this.a.iterator();     // Catch: Throwable -> L19
    L6:
        if (r0.hasNext() == false) goto L22;
        WeakReference<com.yy.game.gamemodule.teamgame.teammatch.services.a> r1 = r0.next();     // Catch: Throwable -> L19
        if (r1 == null) goto L17;
        if (r1.get() == null) goto L17;
        if (r1.get() != r4) goto L6;
        r0.remove();     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L17:
        r0.remove();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
