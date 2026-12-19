package com.yy.hiyo.camera.photo;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.service.callback.c0;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class f extends k implements com.yy.hiyo.camera.photo.a {
    private PhotoWindow a;
    private com.yy.hiyo.camera.base.photo.a b;
    private long c;

    class a implements c0 {
        final /* synthetic */ String a;
        final /* synthetic */ f b;

        /* JADX INFO: renamed from: com.yy.hiyo.camera.photo.f$a$a, reason: collision with other inner class name */
        class RunnableC1202a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1202a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.q(f.uO(this.a.b), x0.k(R.string.check_network_and_retry), 0);
            }
        }

        class b implements Runnable {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.q(f.vO(this.a.b), x0.k(R.string.toast_delete_failed), 0);
            }
        }

        a(f r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.c0
        public void c(String r2, int r3) {
            ToastUtils.q(f.tO(this.b), x0.k(R.string.toast_delete_success), 0);
            z.i().l(y.b(a0.B, this.a));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r1, String r2, String r3) {
            u.W(new b(this));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            u.W(new RunnableC1202a(this));
        }
    }

    public f(m r1) {
        super(r1);
    }

    static /* synthetic */ Context tO(f r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context uO(f r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context vO(f r0) {
        return r0.mContext;
    }

    private void wO(Bundle r25) {
        if (r25 == null) goto L42;
        long r11 = r25.getLong("uid");
        int r13 = r25.getInt("index");
        boolean r15 = r25.getBoolean("disable_channel_miniview", true);
        boolean r5 = r25.getBoolean("add_water_mark", false);
        String r1 = r25.getString(RemoteMessageConst.Notification.URL);
        String r2 = r25.getString("thumbnail");
        ViewDimension r4 = (ViewDimension) r25.getParcelable("view_dimension");
        boolean r3 = r25.getBoolean("show_thumbnail", true);
        int r14 = r25.getInt("from_entrance");
        boolean r6 = r25.getBoolean("use_3d_avatar", false);
        boolean r9 = r25.getBoolean("modify_3d_avatar", false);
        boolean r7 = r25.getBoolean("recovery_2d_avatar", false);
        ArrayList<String> r19 = null;
        if (p1.E(r1) == true) goto L40;
        ArrayList<String> r0 = new ArrayList(1);
        r0.add(r1);
        if (p1.E(r2) == true) goto L9;
        ArrayList<String> r8 = new ArrayList(1);
        r8.add(r2);
        ArrayList<String> r10 = r8;
    L30:
        PhotoWindow r12 = this.a;
        if (r12 == null) goto L33;
        this.mWindowMgr.p(false, r12);
    L33:
        this.c = r11;
        PhotoWindow r16 = new PhotoWindow(this.mContext, this, r4, r5, r25.getString("watermark_nick"));
        this.a = r16;
        this.mWindowMgr.r(r16, true);
        this.a.setFromEntrance(r14);
        this.a.setUse3dAvatar(r6);
        this.a.setModify3dAvatar(r9);
        this.a.setRecovery2dAvatar(r7);
        this.a.ed(r0, r10, r11, r13, r25.getBoolean("hide_down_load", false));
        this.a.setDisableChannelMini(r15);
        com.yy.hiyo.camera.base.photo.a r17 = this.b;
        if (r17 == null) goto L43;
        this.a.setIPhotoWindowCallback(r17);
        return;
    L43:
        return;
    L9:
        if (r3 == false) goto L11;
        ArrayList<String> r18 = new ArrayList(1);
        r18.add(r1);
        r10 = r18;
    L11:
        r10 = r19;
        goto L30
    L40:
        ArrayList<String> r20 = r25.getStringArrayList("photo_list");     // Catch: Exception -> L27
    L24:
        e = e;
        ArrayList<String> r21 = null;
    L26:
        r19 = r20;
    L29:
        com.yy.base.logger.m.e("PhotoController", e);
        r10 = r21;
        r0 = r19;
        goto L30
    L14:
        if (r25.containsKey("thumbnail_list") == false) goto L16;
        r19 = r25.getStringArrayList("thumbnail_list");     // Catch: Exception -> L24
    L23:
        r0 = r20;
        goto L11
    L16:
        if (r3 == false) goto L23;
        if (r20 == null) goto L23;
        r21 = new ArrayList(r20.size());     // Catch: Exception -> L24
        r21.addAll(r20);     // Catch: Exception -> L21
        r19 = r21;
    L21:
        e = e;
    L27:
        e = e;
        r21 = null;
        goto L29
    }

    @Override // com.yy.hiyo.camera.photo.a
    public m getEnv() {
        return getEnvironment();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        Bundle r0 = r4.getData();
        int r1 = r4.what;
        if (r1 != com.yy.framework.core.d.OPEN_WINDOW_PHOTO) goto L6;
    L4:
        wO(r0);
        return;
    L6:
        if (r1 != com.yy.framework.core.d.CLOSE_WINDOW_PHOTO) goto L9;
        t();
        return;
    L9:
        if (r1 != com.yy.framework.core.d.OPEN_WINDOW_PHOTO_FOR_POST) goto L12;
        this.b = (com.yy.hiyo.camera.base.photo.a) r4.obj;
        goto L4
    L12:
        if (r1 != com.yy.framework.core.d.CLOSE_WINDOW_PHOTO_WHEN_MSG_REVOKED) goto L25;
        com.yy.base.logger.m.l("PhotoController", "CLOSE_WINDOW_PHOTO_WHEN_MSG_REVOKED RECEIVED", new Object[0]);
        if (this.a == null) goto L26;
        AbstractWindow r5 = this.mWindowMgr.f();
        PhotoWindow r2 = this.a;
        if (r5 == r2) goto L19;
        return;
    L19:
        if (r2.getFromEntrance() == r0.getInt("from_entrance")) goto L21;
        return;
    L21:
        String r6 = r0.getString(RemoteMessageConst.Notification.URL);
        this.a.kd(r6);
        return;
    L26:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        if (r5.a == a0.B) goto L5;
        return;
    L5:
        if (this.a != null) goto L7;
        return;
    L7:
        if (this.c == 0) goto L12;
        List<String> r6 = ((g0) getServiceManager().U(g0.class)).u3(this.c).album;
        this.a.qd(r6);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
    }

    @Override // com.yy.hiyo.camera.photo.a
    public void t() {
        PhotoWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        this.c = 0;
        return;
    }

    @Override // com.yy.hiyo.camera.photo.a
    public void xd(boolean r1, String r2, @Nullable String r3) {
        d.f(r2, r1, r3);
    }

    @Override // com.yy.hiyo.camera.photo.a
    public void y7(String r3) {
        ((g0) getServiceManager().U(g0.class)).Kl(r3, new a(this, r3));
    }
}
