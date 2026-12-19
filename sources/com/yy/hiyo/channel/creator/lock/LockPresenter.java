package com.yy.hiyo.channel.creator.lock;

import android.content.Context;
import android.content.DialogInterface;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.b0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public class LockPresenter extends BasePresenter implements com.yy.hiyo.channel.creator.lock.c {
    private com.yy.hiyo.channel.creator.lock.a a;
    private Context b;
    private com.yy.hiyo.channel.creator.lock.b c;
    private d d;
    private String f;
    private com.yy.hiyo.channel.cbase.model.bean.a g;
    private int h;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LockType {
    }

    class a implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ LockPresenter a;

        a(LockPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            LockPresenter.Xe(this.a);
            if (LockPresenter.Ye(this.a) == null) goto L6;
            LockPresenter.Ye(this.a).onCancel();
            return;
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ LockPresenter a;

        b(LockPresenter r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            LockPresenter.Xe(this.a);
            if (LockPresenter.Ye(this.a) == null) goto L6;
            LockPresenter.Ye(this.a).onCancel();
            return;
        }
    }

    class c implements y.l {
        final /* synthetic */ LockPresenter a;

        c(LockPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(String r1, int r2, String r3, Exception r4) {
            ToastUtils.q(LockPresenter.Ze(this.a), x0.k(R.string.tips_channel_lock_failed), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(j r4) {
            ToastUtils.q(LockPresenter.Ze(this.a), x0.k(R.string.tips_channel_lock_success), 0);
            this.a.t9();
            if (LockPresenter.af(this.a) != null) goto L5;
            LockPresenter.bf(this.a, new com.yy.hiyo.channel.cbase.model.bean.a());
        L5:
            if (r4 != null) goto L7;
        L9:
            LockPresenter.af(this.a).b(true);
            if (LockPresenter.Ye(this.a) == null) goto L13;
            LockPresenter.Ye(this.a).c(LockPresenter.af(this.a));
            return;
        L13:
            return;
        L7:
            if (r4.x().U5(null) == null) goto L9;
            String r5 = r4.x().U5(null).baseInfo.password;
            LockPresenter.af(this.a).c(r5);
            goto L9
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.l(LockPresenter.Ze(this.a), R.string.tips_channel_no_permission);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ToastUtils.q(LockPresenter.Ze(this.a), x0.k(R.string.tips_channel_lock_failed), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            b0.b(this, r1);
        }
    }

    public interface d {
        void a(String r1);

        void b(String r1);

        void c(com.yy.hiyo.channel.cbase.model.bean.a r1);

        void onCancel();
    }

    public LockPresenter(Context r1) {
        this.b = r1;
        this.c = new com.yy.hiyo.channel.creator.lock.b();
    }

    static /* synthetic */ void Xe(LockPresenter r0) {
        r0.gf();
    }

    static /* synthetic */ d Ye(LockPresenter r0) {
        return r0.d;
    }

    static /* synthetic */ Context Ze(LockPresenter r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.model.bean.a af(LockPresenter r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.model.bean.a bf(LockPresenter r0, com.yy.hiyo.channel.cbase.model.bean.a r1) {
        r0.g = r1;
        return r1;
    }

    private void ff(String r4, int r5) {
        this.c.a(this.f, r4, r5, new c(this));
    }

    private void gf() {
        if (this.h != 1) goto L6;
        RoomTrack.INSTANCE.clickUserLockCancel(this.f);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.lock.c
    public void Ed(int r3, String r4, d r5) {
        if (this.a != null) goto L6;
        this.a = new com.yy.hiyo.channel.creator.lock.a(this.b);
    L6:
        if (r3 == 1) goto L10;
        if (r3 == 3) goto L10;
    L12:
        this.d = r5;
        this.h = r3;
        this.a.H(this);
        this.a.I(r3);
        this.a.setCancelable(true);
        this.a.F(new a(this));
        this.a.setOnCancelListener(new b(this));
        return;
    L10:
        if (this.a.isShowing() == false) goto L12;
        this.a.K(r4);
        RoomTrack.INSTANCE.showUserLockError(this.f);
    }

    public void cf(String r5, int r6) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "LockDialog 点击ok，lockType: %s", new Object[]{Integer.valueOf(this.h)});
        int r1 = this.h;
        if (r1 != 2) goto L6;
    L4:
        ff(r5, r6);
        RoomTrack.INSTANCE.clickLockOk(this.f);
        return;
    L6:
        if (r1 == 4) goto L4;
        if (r1 != 1) goto L14;
        d r7 = this.d;
        if (r7 == null) goto L12;
        r7.b(r5);
    L12:
        RoomTrack.INSTANCE.clickUserLockEnter(this.f);
        return;
    L14:
        if (r1 != 3) goto L22;
        d r8 = this.d;
        if (r8 == null) goto L18;
        r8.a(r5);
    L18:
        RoomTrack.INSTANCE.clickUnlockOk(this.f);
        return;
    }

    public String df() {
        com.yy.hiyo.channel.cbase.model.bean.a r0 = this.g;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.a();
    }

    public void ef() {
        a0.b(this.b, this.a.getCurrentFocus());
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.creator.lock.a r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.a.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.creator.lock.c
    public void setChannelId(String r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.channel.creator.lock.c
    public void t9() {
        if (this.a == null) goto L6;
        ef();
        this.a.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.creator.lock.c
    public void zc(com.yy.hiyo.channel.cbase.model.bean.a r1) {
        this.g = r1;
    }
}
