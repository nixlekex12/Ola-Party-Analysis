package com.yy.hiyo.tools.revenue.turntable;

import android.app.Activity;
import android.content.Context;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private Context a;
    private h b;
    private boolean c;
    private Runnable d;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.turntable.a$a, reason: collision with other inner class name */
    class C2383a implements com.yy.hiyo.tools.revenue.turntable.ui.a.g {
        final /* synthetic */ j a;
        final /* synthetic */ d b;
        final /* synthetic */ com.yy.hiyo.tools.revenue.turntable.ui.a c;
        final /* synthetic */ a d;

        C2383a(a r1, j r2, d r3, com.yy.hiyo.tools.revenue.turntable.ui.a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void a() {
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "owner turntable onGoClicked", new Object[0]);
            a.d(this.d, false);
            this.c.l();
            d r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void b(String r3) {
            a.d(this.d, true);
            d r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r3);
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void c() {
            if ((a.c(this.d) instanceof Activity) == false) goto L6;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "turntable dismiss", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void d(String r3) {
            RoomTrack.INSTANCE.reportTurnTableCloseEvent("1", this.a.e());
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "turntable click close", new Object[0]);
            u.Y(a.a(this.d));
            a.b(this.d).a();
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void onFinished() {
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "owner turntable finished", new Object[0]);
            u.X(a.a(this.d), 3000);
        }
    }

    class b implements com.yy.hiyo.tools.revenue.turntable.ui.a.g {
        final /* synthetic */ j a;
        final /* synthetic */ d b;
        final /* synthetic */ a c;

        b(a r1, j r2, d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void a() {
            d r0 = this.b;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void b(String r2) {
            d r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void c() {
            if ((a.c(this.c) instanceof Activity) == false) goto L6;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "guest turntable dismiss", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void d(String r3) {
            RoomTrack.INSTANCE.reportTurnTableCloseEvent("2", this.a.e());
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "guest turntable click close", new Object[0]);
            u.Y(a.a(this.c));
            a.b(this.c).a();
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.a.g
        public void onFinished() {
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "guest turntable finished", new Object[0]);
            u.X(a.a(this.c), 3000);
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.b(this.a) == null) goto L6;
            a.b(this.a).a();
            return;
        }
    }

    public interface d {
        void b(String r1);

        void c();
    }

    private a(Context r2) {
        this.c = true;
        this.d = new c(this);
        this.a = r2;
        this.b = new h(r2);
    }

    static /* synthetic */ Runnable a(a r0) {
        return r0.d;
    }

    static /* synthetic */ h b(a r0) {
        return r0.b;
    }

    static /* synthetic */ Context c(a r0) {
        return r0.a;
    }

    static /* synthetic */ boolean d(a r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    public static a g(Context r1) {
        return new a(r1);
    }

    public boolean e() {
        return this.c;
    }

    public void f() {
        u.Y(this.d);
        h r0 = this.b;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void h(int r3, com.yy.hiyo.tools.revenue.turntable.ui.a r4, d r5, j r6) {
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "guest turntable show, index:%s", new Object[]{Integer.valueOf(r3)});
        this.b.a();
        this.b.A(r4);
        r4.i(new b(this, r6, r5));
    }

    public void i(j r4, com.yy.hiyo.tools.revenue.turntable.ui.a r5, d r6) {
        if (r5 != null) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "showOwnerTurnTable turnTableDialog null", new Object[0]);
        return;
    L6:
        com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "owner turntable show", new Object[0]);
        this.b.A(r5);
        r5.i(new C2383a(this, r4, r6, r5));
    }
}
