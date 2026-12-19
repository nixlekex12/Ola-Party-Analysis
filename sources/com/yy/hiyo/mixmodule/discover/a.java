package com.yy.hiyo.mixmodule.discover;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import androidx.annotation.Nullable;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mixmodule.discover.ui.DiscoverPeopleWindow;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.yylite.commonbase.hiido.i;
import ikxd.apigateway.EFromType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k implements d, com.yy.location.a, e {
    private int a;
    private DiscoverPeopleWindow b;
    private Set<com.yy.hiyo.mixmodule.base.discover.a> c;
    private boolean d;
    private final List<com.yy.hiyo.mixmodule.discover.bean.e> f;
    private long g;
    private boolean h;
    private com.yy.hiyo.mixmodule.discover.bean.a i;
    private boolean j;
    private Uri k;
    private boolean l;
    private boolean m;
    private boolean n;
    private String o;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.discover.a$a, reason: collision with other inner class name */
    class RunnableC2088a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2088a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.location.d.h();
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.location.d.h();
        }
    }

    class c implements com.yy.appbase.callback.b<List<com.yy.hiyo.mixmodule.discover.bean.e>> {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<com.yy.hiyo.mixmodule.discover.bean.e> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(List<com.yy.hiyo.mixmodule.discover.bean.e> r4, Object... r5) {
            this.a.Xq();
            if (this.a.UK() == true) goto L5;
        L9:
            Collections.shuffle(r4);
            a.tO(this.a).addAll(r4);
            a r6 = this.a;
            a.uO(r6, a.tO(r6), true);
            return;
        L5:
            if (r.t(r4) < 1) goto L9;
            com.yy.hiyo.mixmodule.discover.bean.e r7 = r4.get(0);
            if (SystemUtils.r(r7.h()) == false) goto L9;
            r4.remove(r7);
            a.tO(this.a).add(r7);
            goto L9
        }
    }

    public a(m r3) {
        super(r3);
        this.c = new androidx.collection.b(2);
        this.d = false;
        this.f = new ArrayList();
        this.g = 0;
        this.h = false;
        this.j = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = "9";
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(com.yy.framework.core.e.h, this);
        com.yy.location.d.c(this);
    }

    private void BO(List<com.yy.hiyo.mixmodule.discover.bean.e> r5, boolean r6) {
        ArrayList r0 = new ArrayList(r5);
        EO(r0, r6);
        com.yy.base.logger.m.o();
        DiscoverPeopleWindow r1 = this.b;
        if (r1 == null) goto L5;
        r1.Sc(r0, true);
    L5:
        Iterator<com.yy.hiyo.mixmodule.base.discover.a> r2 = this.c.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        r2.next().e(vO(r5), true);
        goto L7
    L9:
        if (r6 == false) goto L13;
        FO();
        return;
    }

    private void FO() {
        h.k(this.f);
    }

    private void checkBackToSquare() {
        ((com.yy.hiyo.newhome.v5.d) getServiceManager().U(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
    }

    static /* synthetic */ List tO(a r0) {
        return r0.f;
    }

    static /* synthetic */ void uO(a r0, List r1, boolean r2) {
        r0.BO(r1, r2);
    }

    private List<com.yy.hiyo.mixmodule.base.discover.b> vO(List<com.yy.hiyo.mixmodule.discover.bean.e> r6) {
        if (r.f(r6) == false) goto L6;
        ArrayList r7 = new ArrayList(4);
        com.yy.hiyo.mixmodule.base.discover.b r0 = new com.yy.hiyo.mixmodule.base.discover.b();
        r0.b = "http://o-id.ihago.net/user_avatar/icon_1010836492";
        r0.a = 101083649;
        r7.add(r0);
        com.yy.hiyo.mixmodule.base.discover.b r1 = new com.yy.hiyo.mixmodule.base.discover.b();
        r1.b = "http://o-id.ihago.net/user_avatar/101094552_1526222569262.jpg";
        r1.a = 101094552;
        r7.add(r1);
        com.yy.hiyo.mixmodule.base.discover.b r2 = new com.yy.hiyo.mixmodule.base.discover.b();
        r2.b = "https://o-id.ihago.net/user_avatar/icon_1011453002";
        r2.a = 101145300;
        r7.add(r2);
        com.yy.hiyo.mixmodule.base.discover.b r3 = new com.yy.hiyo.mixmodule.base.discover.b();
        r3.b = "https://o-id.ihago.net/user_avatar/101176920_1526817474237.jpg";
        r3.a = 101176920;
        r7.add(r3);
        return r7;
    L6:
        ArrayList r4 = new ArrayList(r6.size());
        Iterator<com.yy.hiyo.mixmodule.discover.bean.e> r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L12;
        com.yy.hiyo.mixmodule.discover.bean.e r5 = r8.next();
        if ((r5 instanceof com.yy.hiyo.mixmodule.discover.bean.e) == false) goto L8;
        com.yy.hiyo.mixmodule.discover.bean.e r9 = r5;
        String r10 = r9.d();
        long r11 = r9.h();
        com.yy.hiyo.mixmodule.base.discover.b r12 = new com.yy.hiyo.mixmodule.base.discover.b();
        r12.b = r10;
        r12.a = r11;
        r4.add(r12);
        goto L8
    L12:
        return r4;
    }

    private void wO() {
        com.yy.hiyo.mixmodule.discover.bean.b.f().h(xO(), k8(), pq(), new c(this));
    }

    private EFromType xO() {
        if (UK() == false) goto L11;
        if (DeepLinkService.a.w(this.k) == false) goto L9;
        return EFromType.Deeplink;
    L9:
        return EFromType.FirstTime;
    L11:
        return EFromType.None;
    }

    private void yO(long r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r6);
        if (this.l == true) goto L5;
    L7:
        boolean r2 = false;
    L8:
        r1.putBoolean("is_target_ai", r2);
        r1.putInt("im_page_source", 3);
        r0.setData(r1);
        sendMessageSync(r0);
        if (this.l == true) goto L11;
        return;
    L11:
        if (SystemUtils.r(r6) == false) goto L15;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023805").p("function_id", "guide_click").p("ai_uid", "" + r6));
        LM(false);
        return;
    L15:
        return;
    L5:
        if (SystemUtils.r(r6) == false) goto L7;
        r2 = true;
        goto L8
    }

    private void zO(long r5) {
        com.yy.base.logger.m.l("DiscoverPeople", "open profile window:%s", new Object[]{String.valueOf(r5)});
        ProfileReportBean r1 = new ProfileReportBean();
        r1.setUid(Long.valueOf(r5));
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.n()));
        r1.setSource(4);
        sendMessage(com.yy.hiyo.user.base.e.z, 1, -1, r1);
    }

    public void AO(boolean r4) {
        DiscoverPeopleWindow r0 = this.b;
        if (r4 == false) goto L10;
        if (r0 == null) goto L11;
        u.q(new RunnableC2088a(this));
        boolean r5 = k8();
        if (r5 == this.d) goto L8;
        BO(this.f, true);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023805").p("function_id", "location_success"));
    L8:
        this.d = r5;
        return;
    L11:
        return;
    }

    public void CO() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        com.yy.base.logger.m.o();
        wO();
    }

    public void DO() {
        DiscoverPeopleWindow r0 = new DiscoverPeopleWindow(this.mContext, this, this);
        this.b = r0;
        this.mWindowMgr.r(r0, true);
    }

    public void EO(List<com.yy.hiyo.mixmodule.discover.bean.a> r5, boolean r6) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r6 == true) goto L7;
        this.h = false;
    L7:
        boolean r7 = k8();
        if (this.h == false) goto L16;
        if (r7 == false) goto L16;
        int r1 = r5.size();
        int r2 = this.a;
        if (r1 <= r2) goto L16;
        if ((r5.get(r2) instanceof com.yy.hiyo.mixmodule.discover.bean.d) == false) goto L16;
        this.f.remove(this.a);
        this.h = false;
    L16:
        if (this.h == true) goto L19;
        if (r7 == true) goto L19;
        this.a = 0;
        com.yy.hiyo.mixmodule.discover.bean.d r3 = new com.yy.hiyo.mixmodule.discover.bean.d();
        this.i = r3;
        r5.add(this.a, r3);
        this.h = true;
    L19:
        com.yy.base.logger.m.l("DiscoverPeople", "updateLocationPermissionData permission = %s", new Object[]{Boolean.valueOf(r7)});
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void GH() {
        com.yy.hiyo.mixmodule.discover.bean.b.f().i();
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void LM(boolean r4) {
        com.yy.base.logger.m.l("DiscoverPeople", "setAiGuideItemClick %b", new Object[]{Boolean.valueOf(r4)});
        this.l = r4;
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void Pv(com.yy.hiyo.mixmodule.discover.bean.a r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        long r0 = System.currentTimeMillis();
        if ((r0 - this.g) >= 500) goto L8;
        return;
    L8:
        if ((r8 instanceof com.yy.hiyo.mixmodule.discover.bean.e) == true) goto L10;
        return;
    L10:
        if (this.l == false) goto L14;
        com.yy.hiyo.mixmodule.discover.bean.e r2 = (com.yy.hiyo.mixmodule.discover.bean.e) r8;
        if (SystemUtils.r(r2.h()) == false) goto L14;
        yO(r2.h());
        LM(false);
    L15:
        this.g = r0;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023805").p("function_id", "head_click"));
        return;
    L14:
        zO(((com.yy.hiyo.mixmodule.discover.bean.e) r8).h());
        goto L15
    }

    @Override // com.yy.hiyo.mixmodule.discover.e
    public void Ri(@Nullable List<com.yy.hiyo.mixmodule.discover.bean.e> r5) {
        com.yy.base.logger.m.l("DiscoverPeople", "onReadCache list: %s", new Object[]{Integer.valueOf(r.t(r5))});
        if (r.f(r5) == false) goto L5;
        CO();
        return;
    L5:
        if (r.f(this.f) == false) goto L9;
        this.f.addAll(r5);
        BO(this.f, false);
        return;
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public boolean UK() {
        return com.yy.hiyo.mixmodule.discover.bean.b.f().g();
    }

    public void Xq() {
        com.yy.base.logger.m.l("DiscoverPeople", "onLoginOut clear discover data", new Object[0]);
        this.f.clear();
        this.h = false;
        h.f();
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void Xy() {
        CO();
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void f() {
        if (this.b == null) goto L6;
        checkBackToSquare();
        this.mWindowMgr.p(true, this.b);
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void gJ(int r5) {
        d1.w("selected_sex_" + com.yy.appbase.account.b.n(), r5);
        CO();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != com.yy.hiyo.mixmodule.base.b.p) goto L11;
        Object r1 = r5.obj;
        if ((r1 instanceof Uri) == false) goto L7;
        this.k = (Uri) r1;
    L7:
        this.m = r5.getData().getBoolean("back_to_discover_tab", false);
        this.o = r5.getData().getString("pg_source", "9");
        this.n = r5.getData().getBoolean("back_to_square", false);
        DO();
        if (r.f(this.f) == false) goto L22;
    L9:
        CO();
        return;
    L22:
        return;
    L11:
        if (r0 != com.yy.hiyo.mixmodule.base.b.q) goto L25;
        Object r6 = r5.obj;
        if ((r6 instanceof com.yy.hiyo.mixmodule.base.discover.a) == false) goto L16;
        this.c.add((com.yy.hiyo.mixmodule.base.discover.a) r6);
    L16:
        if (r.f(this.f) == true) goto L9;
        Iterator<com.yy.hiyo.mixmodule.base.discover.a> r7 = this.c.iterator();
    L20:
        if (r7.hasNext() == false) goto L26;
        r7.next().e(vO(this.f), true);
        goto L20
    L26:
        return;
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public void i() {
        CO();
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public boolean k8() {
        return com.yy.location.d.d();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        int r0 = r3.a;
        Object r4 = r3.b;
        if (r0 != com.yy.framework.core.e.e) goto L8;
        com.yy.base.logger.m.o();
        if ((r4 instanceof Boolean) == false) goto L11;
        AO(((Boolean) r4).booleanValue());
        return;
    L11:
        return;
    L8:
        if (r0 != com.yy.framework.core.e.h) goto L13;
        h.j(this);
        return;
    }

    @Override // com.yy.location.a
    public void onLocationChanged(com.yy.location.e r1, boolean r2) {
        if (r2 == true) goto L5;
        CO();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        checkBackToSquare();
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.b != r2) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r3) {
        super.onWindowShown(r3);
        if (com.yy.location.d.f(false) != null) goto L5;
        u.q(new b(this));
    L5:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023805").p("function_id", "show").p("pg_source", this.o));
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public int pq() {
        return d1.l("selected_sex_" + com.yy.appbase.account.b.n(), 2);
    }

    @Override // com.yy.hiyo.mixmodule.discover.d
    public List<com.yy.hiyo.mixmodule.discover.bean.a> z2() {
        return new ArrayList(this.f);
    }
}
