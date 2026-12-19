package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;

/* JADX INFO: loaded from: classes6.dex */
public class q extends com.yy.framework.core.l {
    private CameraWindow a;
    private com.yy.hiyo.camera.camera.d b;

    class a implements d {
        final /* synthetic */ q a;

        a(q r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.camera.q.d
        public void a(String r5) {
            com.yy.base.logger.m.l("CameraWindowController", "handle photo pick  %s!", new Object[]{r5});
            if (q.tO(this.a) == null) goto L5;
            q.vO(this.a).p(false, q.tO(this.a));
        L5:
            q.uO(this.a, new CameraWindow(q.wO(this.a), q.xO(this.a)));
            q.yO(this.a).r(q.tO(this.a), false);
        }
    }

    class b implements e {
        final /* synthetic */ q a;

        b(q r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.camera.q.e
        public void b(AbstractWindow r2) {
            if (r2 != q.tO(this.a)) goto L6;
            q.uO(this.a, null);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Message a;
        final /* synthetic */ q b;

        c(q r1, Message r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.xO(this.b) == null) goto L6;
            Bundle r0 = this.a.getData();
            q.xO(this.b).WO(r0.getInt("requestCode"), r0.getInt("resultCode"), (Intent) r0.getParcelable(RemoteMessageConst.DATA));
            return;
        }
    }

    public interface d {
        void a(String r1);
    }

    public interface e {
        void b(AbstractWindow r1);
    }

    public q(com.yy.framework.core.m r1) {
        super(r1);
        registerMessage(com.yy.framework.core.f.a);
        registerMessage(com.yy.framework.core.f.c);
        registerMessage(com.yy.framework.core.f.d);
    }

    static /* synthetic */ CameraWindow tO(q r0) {
        return r0.a;
    }

    static /* synthetic */ CameraWindow uO(q r0, CameraWindow r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ com.yy.framework.core.ui.f vO(q r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ Context wO(q r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.camera.camera.d xO(q r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.framework.core.ui.f yO(q r0) {
        return r0.mWindowMgr;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r5) {
        int r0 = r5.what;
        if (r0 != com.yy.framework.core.f.a) goto L9;
        com.yy.base.logger.m.l("CameraWindowController", "MSG_HIDE_WINDOW_PHOTO_PICK", new Object[0]);
        CameraWindow r1 = this.a;
        if (r1 == null) goto L7;
        this.mWindowMgr.p(false, r1);
    L7:
        this.a = null;
    L17:
        return super.handleMessageSync(r5);
    L9:
        if (r0 != com.yy.framework.core.f.c) goto L12;
        com.yy.base.logger.m.l("CameraWindowController", "MSG_PHTOT_RESULT_FOR_WINDOW", new Object[0]);
        com.yy.base.taskexecutor.u.W(new c(this, r5));
        goto L17
    L12:
        if (r0 != com.yy.framework.core.f.d) goto L17;
        com.yy.base.logger.m.l("CameraWindowController", "MSG_PHOTO_BACK_HANDLER", new Object[0]);
        com.yy.hiyo.camera.camera.d r2 = this.b;
        if (r2 == null) goto L17;
        r2.NO();
        goto L17
    }

    public void zO(int r14, int r15, int r16, float r17, int r18, String r19, AlbumConfig r20) {
        com.yy.base.logger.m.l("CameraWindowController", "MSG_SHOW_WINDOW_PHOTO_PICK, style: %s, method: %s, requestCode: %s, from: %s", new Object[]{Integer.valueOf(r16), Integer.valueOf(r15), Integer.valueOf(r14), Integer.valueOf(r18)});
        com.yy.hiyo.camera.camera.d r1 = new com.yy.hiyo.camera.camera.d(getEnvironment(), r14, r15, r16, r17, r18, r19, r20);
        this.b = r1;
        r1.jP(new a(this));
        this.b.kP(new b(this));
    }
}
