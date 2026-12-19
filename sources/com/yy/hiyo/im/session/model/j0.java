package com.yy.hiyo.im.session.model;

import android.text.TextUtils;
import androidx.databinding.Bindable;
import com.live.party.R;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.potential.UserLabel;
import java.util.List;
import net.ihago.medal.srv.mgr.MedalInfo;

/* JADX INFO: loaded from: classes8.dex */
public class j0 extends androidx.databinding.a implements com.yy.hiyo.im.session.ui.adapter.d {
    private String a;
    private String b;
    private long c;
    private int d;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private UserOnlineDBBean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private k0 n;
    private final com.yy.base.event.kvo.helper.a o;

    class a implements Runnable {
        final /* synthetic */ j0 a;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.model.j0$a$a, reason: collision with other inner class name */
        class C1958a implements com.yy.base.callback.a<Integer> {
            final /* synthetic */ a a;

            C1958a(a r1) {
                this.a = r1;
            }

            public void a(Integer r4) {
                UserLabel r0 = ((com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.potential.a.class)).Dh(j0.a(this.a.a));
                k0 r1 = new k0();
                r1.f(r0.getCafe());
                r1.g(r0.getHighDevice());
                r1.e(r0.getAcList());
                r1.h(r4.intValue());
                this.a.a.t(r1);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
                a(r1);
            }
        }

        a(j0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.potential.a.class);
            if (r0 == null) goto L6;
            r0.Qj(new C1958a(this));
            return;
        }
    }

    public j0(long r2, String r4) {
        this.o = new com.yy.base.event.kvo.helper.a(this);
        this.a = "";
        this.b = r4;
        this.c = r2;
        this.d = 0;
        this.i = false;
        this.h = "";
        this.g = x0.k(R.string.profile_no_location);
        this.k = false;
        this.l = false;
        this.n = new k0();
    }

    public j0(com.yy.hiyo.relation.base.friend.data.a r6) {
        this.o = new com.yy.base.event.kvo.helper.a(this);
        UserInfoKS r0 = r6.a();
        this.a = r0.avatar;
        this.b = r0.nick;
        this.c = r0.uid;
        this.d = r0.sex;
        this.i = r6.b();
        this.h = r0.birthday;
        this.k = com.yy.appbase.extensions.f.m(r0, false);
        this.l = com.yy.appbase.extensions.f.k(r0, false);
        this.n = new k0();
        if (r0.hideLocation == 0) goto L5;
        String r7 = "";
    L9:
        this.g = r7;
        return;
    L5:
        if (TextUtils.isEmpty(r0.lastLoginLocation) == true) goto L7;
        r7 = r0.lastLoginLocation;
        goto L9
    L7:
        r7 = x0.k(R.string.profile_no_location);
        goto L9
    }

    static /* synthetic */ long a(j0 r2) {
        return r2.c;
    }

    private void m() {
        com.yy.base.taskexecutor.u.W(new a(this));
    }

    @Bindable
    public String getAvatarUrl() {
        return this.a;
    }

    public String getBirthday() {
        return this.h;
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 0;
    }

    public int getSex() {
        return this.d;
    }

    @Bindable
    public long getUid() {
        return this.c;
    }

    @Bindable
    public String h() {
        return this.f;
    }

    public String i() {
        return this.g;
    }

    @Bindable
    public String j() {
        return this.b;
    }

    @Bindable
    public k0 k() {
        return this.n;
    }

    @Bindable
    public UserOnlineDBBean l() {
        return this.j;
    }

    @Bindable
    public boolean n() {
        return this.m;
    }

    public boolean o() {
        return this.l;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserBBSMedal(com.yy.base.event.kvo.b r2) {
        List r3 = (List) r2.o();
        if (com.yy.base.utils.r.f(r3) == false) goto L5;
        String r4 = "";
    L6:
        r(r4);
        return;
    L5:
        r4 = ((MedalInfo) r3.get(0)).url;
        goto L6
    }

    public boolean p() {
        return this.k;
    }

    public void q() {
        com.yy.base.event.kvo.a.a(UserBBSMedalInfo.info(this.c), this, "onUserBBSMedal");
        UserLabel r0 = ((com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.potential.a.class)).Dh(this.c);
        this.o.d(r0);
    }

    public void r(String r1) {
        this.f = r1;
        notifyPropertyChanged(8);
    }

    public void s(boolean r1) {
        this.m = r1;
    }

    public void t(k0 r1) {
        this.n = r1;
        notifyPropertyChanged(60);
    }

    public void u(UserOnlineDBBean r1) {
        this.j = r1;
    }

    @KvoMethodAnnotation(name = "kvo_ac_list", sourceClass = UserLabel.class)
    public void updateAcListLabel(com.yy.base.event.kvo.b r1) {
        m();
    }

    @KvoMethodAnnotation(name = "kvo_have_cafe", sourceClass = UserLabel.class, thread = 1)
    public void updateUserLabelCafe(com.yy.base.event.kvo.b r1) {
        m();
    }

    @KvoMethodAnnotation(name = "kvo_high_device", sourceClass = UserLabel.class, thread = 1)
    public void updateUserLabelDevice(com.yy.base.event.kvo.b r1) {
        m();
    }
}
