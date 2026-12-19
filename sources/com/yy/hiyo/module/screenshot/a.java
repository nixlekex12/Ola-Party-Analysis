package com.yy.hiyo.module.screenshot;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import com.google.gson.annotations.SerializedName;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.framework.core.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.share.base.f;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k implements com.yy.hiyo.module.screenshot.b.d, f {

    /* JADX INFO: renamed from: com.yy.hiyo.module.screenshot.a$a, reason: collision with other inner class name */
    class RunnableC2149a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.screenshot.a$a$a, reason: collision with other inner class name */
        class RunnableC2150a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ RunnableC2149a b;

            /* JADX INFO: renamed from: com.yy.hiyo.module.screenshot.a$a$a$a, reason: collision with other inner class name */
            class DialogInterfaceOnDismissListenerC2151a implements DialogInterface.OnDismissListener {
                final /* synthetic */ RunnableC2150a a;

                DialogInterfaceOnDismissListenerC2151a(RunnableC2150a r1) {
                    this.a = r1;
                }

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface r2) {
                    RunnableC2150a r3 = this.a;
                    a.wO(r3.b.b, r3.a);
                }
            }

            RunnableC2150a(RunnableC2149a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.t == true) goto L5;
                return;
            L5:
                com.yy.hiyo.module.screenshot.b r0 = new com.yy.hiyo.module.screenshot.b(a.vO(this.b.b), this.b.b);
                r0.D(this.a);
                r0.setOnDismissListener(new DialogInterfaceOnDismissListenerC2151a(this));
                r0.show();
            }
        }

        RunnableC2149a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c r0 = a.tO(this.b, this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            String r1 = c.a(r0);
            if (a.uO(this.b, r1) == true) goto L8;
            return;
        L8:
            u.W(new RunnableC2150a(this, r1));
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        b(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.B(new File(this.a));
        }
    }

    class c {

        @SerializedName("imagePath")
        private String a;

        static /* synthetic */ String a(c r0) {
            return r0.a;
        }
    }

    public a(m r1) {
        super(r1);
    }

    private c AO(String r4) {
        if (r.e(r4) == false) goto L9;
        return null;
    L9:
        return (c) com.yy.base.utils.json.a.j(r4, c.class);
    L7:
        com.yy.base.logger.m.d("GameScreenShotController", "parseFromJson error", new Object[0]);
        return null;
    }

    static /* synthetic */ c tO(a r0, String r1) {
        return r0.AO(r1);
    }

    static /* synthetic */ boolean uO(a r0, String r1) {
        return r0.xO(r1);
    }

    static /* synthetic */ Context vO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ void wO(a r0, String r1) {
        r0.yO(r1);
    }

    private boolean xO(String r1) {
        return w1.j0(r1);
    }

    private void yO(String r2) {
        u.q(new b(this, r2));
    }

    private void zO(String r2) {
        u.q(new RunnableC2149a(this, r2));
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "game_screenshot_share_page";
    }

    @Override // com.yy.hiyo.module.screenshot.b.d
    public void fD(int r3, String r4) {
        ShareData r5 = ShareData.builder().k(1).j(1).e(r4).g(true).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(r3, r5);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3.what != d.MSG_GAME_SCREEN_SHOT_SHARE) goto L6;
        zO((String) r3.obj);
        return;
    }

    @Override // com.yy.hiyo.module.screenshot.b.d
    public List<com.yy.hiyo.share.base.a> i1() {
        return ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(this);
    }
}
