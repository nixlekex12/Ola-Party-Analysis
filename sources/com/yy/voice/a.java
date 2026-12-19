package com.yy.voice;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.m;
import com.yy.framework.core.p;
import com.yy.framework.core.v;
import com.yy.hiyo.voice.base.channelvoice.IKtvLiveServiceExtend;
import com.yy.mediaservice.StreamingService;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.f0;
import com.yy.mediaservice.x;
import com.yy.voice.debug.MediaRoomDebugInfoService;

/* JADX INFO: loaded from: classes10.dex */
public class a extends com.yy.appbase.core.d {

    /* JADX INFO: renamed from: com.yy.voice.a$a, reason: collision with other inner class name */
    class RunnableC2714a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2714a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.SHOW_LIVE_DEBUG_INFO_PANEL;
            v.r().v(r0);
        }
    }

    class b implements c0.a<IKtvLiveServiceExtend> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ IKtvLiveServiceExtend a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public IKtvLiveServiceExtend b(m r1, c0 r2) {
            return new com.yy.voice.yyvoicemanager.c(r1);
        }
    }

    class c implements c0.a<x> {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ x a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public x b(m r1, c0 r2) {
            return new f0();
        }
    }

    class d implements c0.a<d0> {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ d0 a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public d0 b(m r1, c0 r2) {
            return new StreamingService();
        }
    }

    class e implements c0.a<com.yy.hiyo.voice.base.channelvoice.a> {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ com.yy.hiyo.voice.base.channelvoice.a a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public com.yy.hiyo.voice.base.channelvoice.a b(m r1, c0 r2) {
            return new com.yy.voice.yyvoicemanager.a();
        }
    }

    class f implements c0.a<com.yy.hiyo.voice.base.voiceprogressbar.b> {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ com.yy.hiyo.voice.base.voiceprogressbar.b a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public com.yy.hiyo.voice.base.voiceprogressbar.b b(m r1, c0 r2) {
            return new com.yy.hiyo.voice.base.voiceprogressbar.f();
        }
    }

    class g implements c0.a<com.yy.hiyo.voice.base.roomvoice.b> {
        final /* synthetic */ a a;

        g(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ com.yy.hiyo.voice.base.roomvoice.b a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public com.yy.hiyo.voice.base.roomvoice.b b(m r1, c0 r2) {
            return new com.yy.voice.roomvoice.a(r1);
        }
    }

    class h implements c0.a<com.yy.hiyo.voice.base.offlinevoice.f> {
        final /* synthetic */ a a;

        h(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ com.yy.hiyo.voice.base.offlinevoice.f a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public com.yy.hiyo.voice.base.offlinevoice.f b(m r1, c0 r2) {
            return new com.yy.voice.officialvoice.b();
        }
    }

    class i implements c0.a<com.yy.voice.debug.a> {
        final /* synthetic */ a a;

        i(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ com.yy.voice.debug.a a(m r1, c0 r2) {
            return b(r1, r2);
        }

        public com.yy.voice.debug.a b(m r1, c0 r2) {
            return new MediaRoomDebugInfoService();
        }
    }

    class j implements p<com.yy.voice.debug.e> {
        final /* synthetic */ a a;

        j(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.p
        public /* bridge */ /* synthetic */ com.yy.framework.core.b a(m r1) {
            return b(r1);
        }

        public com.yy.voice.debug.e b(m r2) {
            return new com.yy.voice.debug.e(r2);
        }
    }

    public a() {
    }

    private void g() {
        ServiceManagerProxy.d().a(com.yy.voice.debug.a.class, new i(this));
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_LIVE_DEBUG_INFO_PANEL, com.yy.framework.core.d.HIDE_LIVE_DEBUG_INFO_PANEL}, null, com.yy.voice.debug.e.class, new j(this));
        if (d1.g("enable_media_debug_info_panel", false) == false) goto L6;
        u.W(new RunnableC2714a(this));
        return;
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        ServiceManagerProxy.d().a(IKtvLiveServiceExtend.class, new b(this));
        ServiceManagerProxy.d().a(x.class, new c(this));
        ServiceManagerProxy.d().a(d0.class, new d(this));
        ServiceManagerProxy.d().a(com.yy.hiyo.voice.base.channelvoice.a.class, new e(this));
        ServiceManagerProxy.d().a(com.yy.hiyo.voice.base.voiceprogressbar.b.class, new f(this));
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        g();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.voice.base.roomvoice.b.class, new g(this));
        ServiceManagerProxy.d().a(com.yy.hiyo.voice.base.offlinevoice.f.class, new h(this));
        ServiceManagerProxy.d().U(IKtvLiveServiceExtend.class);
    }
}
