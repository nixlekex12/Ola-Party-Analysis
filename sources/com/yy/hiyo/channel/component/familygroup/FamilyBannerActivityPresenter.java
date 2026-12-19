package com.yy.hiyo.channel.component.familygroup;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.s;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.act.ActivityContainer;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.appconfigcenter.BannerLocation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class FamilyBannerActivityPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.act.rightbanner.b, com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a, com.yy.hiyo.channel.cbase.context.e {
    private t<RoomActivityActionList> h;
    private t<Boolean> i;
    private com.yy.hiyo.wallet.base.e.a j;
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c k;
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d l;
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b m;

    @SuppressLint({"StaticFieldLeak"})
    private ActivityContainer n;

    @SuppressLint({"StaticFieldLeak"})
    protected FrameLayout o;
    private final j1 p;
    private int q;
    private final List<Long> r;
    private final com.yy.hiyo.wallet.base.e.c s;
    private final Runnable t;

    class a implements j1 {
        final /* synthetic */ FamilyBannerActivityPresenter a;

        a(FamilyBannerActivityPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.j1
        public void onSeatUpdate(List<m1> r1) {
            if (r.f(this.a.getChannel().T2().Af()) == false) goto L5;
            FamilyBannerActivityPresenter.kf(this.a);
            return;
        L5:
            FamilyBannerActivityPresenter.lf(this.a);
        }
    }

    class b implements com.yy.hiyo.wallet.base.e.a {
        final /* synthetic */ int a;
        final /* synthetic */ boolean b;
        final /* synthetic */ FamilyBannerActivityPresenter c;

        class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.wallet.base.action.b a;
            final /* synthetic */ b b;

            a(b r1, com.yy.hiyo.wallet.base.action.b r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                FamilyBannerActivityPresenter r0 = this.b.c;
                com.yy.hiyo.wallet.base.action.b r1 = this.a;
                if (r1 == null) goto L5;
                ActivityActionList r2 = (ActivityActionList) r1.d;
            L6:
                FamilyBannerActivityPresenter.nf(r0, r2);
                return;
            L5:
                r2 = null;
                goto L6
            }
        }

        b(FamilyBannerActivityPresenter r1, int r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void E3(List r1) {
            com.yy.hiyo.wallet.base.d.b(this, r1);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void ce(List r1) {
            com.yy.hiyo.wallet.base.d.c(this, r1);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public void k3(List<com.yy.hiyo.wallet.base.action.b<ActivityActionList>> r7) {
            com.yy.hiyo.wallet.base.action.b r0 = ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).Uk(r7, this.c.getRoomId(), FamilyBannerActivityPresenter.mf(this.c), this.a);
            com.yy.base.logger.m.l("FamilyActivity", "onFamilyActivityUpdate list size %d, item %s", new Object[]{Integer.valueOf(r.t(r7)), r0});
            if (this.b == false) goto L5;
            u.X(new a(this, r0), 100);
        L10:
            u.Z(FamilyBannerActivityPresenter.pf(this.c));
            if (r0 == null) goto L20;
            T r1 = r0.d;
            if (r1 == 0) goto L21;
            int r2 = ((ActivityActionList) r1).getMiniRefreshMin();
            com.yy.base.logger.m.l("FamilyActivity", "getMiniRefreshMin=%d", new Object[]{Integer.valueOf(r2)});
            if (r2 > 0) goto L17;
            return;
        L17:
            if (r2 >= Integer.MAX_VALUE) goto L23;
            u.X(FamilyBannerActivityPresenter.pf(this.c), (((long) r2) * 60) * 1000);
            return;
        L23:
            return;
        L21:
            return;
        L20:
            return;
        L5:
            FamilyBannerActivityPresenter r3 = this.c;
            if (r0 == null) goto L8;
            ActivityActionList r4 = (ActivityActionList) r0.d;
        L9:
            FamilyBannerActivityPresenter.nf(r3, r4);
            goto L10
        L8:
            r4 = null;
            goto L9
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void x4(List r1) {
            com.yy.hiyo.wallet.base.d.d(this, r1);
        }
    }

    class c implements com.yy.hiyo.wallet.base.e.c {
        final /* synthetic */ FamilyBannerActivityPresenter a;

        c(FamilyBannerActivityPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        public String a() {
            return this.a.getRoomId();
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        public com.yy.hiyo.wallet.base.action.c h(String r2) {
            if (this.a.getRoomId() != null) goto L5;
            return null;
        L5:
            if (this.a.getRoomId().equals(r2) == true) goto L7;
            return null;
        L7:
            return FamilyBannerActivityPresenter.mf(this.a);
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.ShowLogic.values().length];
            a = r0;
            r0[ActivityAction.ShowLogic.ALWAYS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[ActivityAction.ShowLogic.ONLY_ONCE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ActivityAction.ShowLogic.ONCE_PER_DAY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public FamilyBannerActivityPresenter() {
        this.p = new a(this);
        this.r = new ArrayList(6);
        this.s = new c(this);
        this.t = new com.yy.hiyo.channel.component.familygroup.a(this);
    }

    private void Af() {
        Bf(false);
    }

    private void Cf() {
        ActivityContainer r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() == 0) goto L9;
        this.n.onResume();
        this.n.setVisible(true);
        return;
    }

    public static /* synthetic */ void jf(FamilyBannerActivityPresenter r0) {
        r0.yf();
    }

    static /* synthetic */ void kf(FamilyBannerActivityPresenter r0) {
        r0.Cf();
    }

    static /* synthetic */ void lf(FamilyBannerActivityPresenter r0) {
        r0.vf();
    }

    @NotNull
    private com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName());
        r1.m(getChannel().R2().yf().mode);
        r1.k(getChannel().R2().yf().getPluginId());
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(getChannel().R2().yf()));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.action.c mf(FamilyBannerActivityPresenter r0) {
        return r0.m3();
    }

    static /* synthetic */ void nf(FamilyBannerActivityPresenter r0, ActivityActionList r1) {
        r0.zf(r1);
    }

    static /* synthetic */ Runnable pf(FamilyBannerActivityPresenter r0) {
        return r0.t;
    }

    private ActivityActionList qf(ActivityActionList r14) {
        if (r14 != null) goto L4;
    L31:
        return r14;
    L4:
        if (r.f(r14.list) == true) goto L31;
        ArrayList r0 = new ArrayList();
        Iterator<ActivityAction> r1 = r14.list.iterator();
    L7:
        if (r1.hasNext() == false) goto L30;
        ActivityAction r2 = r1.next();
        if (r2 == null) goto L7;
        long r3 = com.yy.hiyo.channel.cbase.utils.preference.a.b().getLong("room_activity_click_at" + r2.id, 0);
        boolean r7 = true;
        com.yy.base.logger.m.l("FamilyActivity", "filterFamilyActionData clickAt %d", new Object[]{Long.valueOf(r3)});
        int r8 = d.a[r2.showLogic.ordinal()];
        if (r8 != 1) goto L13;
    L26:
        if (r7 == false) goto L7;
        if (xf(r2) == false) goto L7;
        r0.add(r2);
        goto L7
    L13:
        if (r8 == 2) goto L23;
        if (r8 == 3) goto L18;
    L25:
        r7 = false;
        goto L26
    L18:
        if (r3 <= 0) goto L26;
        Calendar r5 = Calendar.getInstance();
        int r9 = r5.get(6);
        r5.setTimeInMillis(r3);
        int r4 = r5.get(6);
        com.yy.base.logger.m.l("FamilyActivity", "filterFamilyActionData ONCE_PER_DAY, now %d, clickDay %d", new Object[]{Integer.valueOf(r9), Integer.valueOf(r4)});
        if (r9 <= r4) goto L25;
    L23:
        if (r3 > 0) goto L25;
    L30:
        r14.list.clear();
        r14.list.addAll(r0);
        goto L31
    }

    private void rf(List<ActivityAction> r4) {
        if (r.f(r4) == true) goto L12;
        s r0 = (s) ServiceManagerProxy.d().U(s.class);
        if (r0.Wx() == false) goto L18;
        Iterator<ActivityAction> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L19;
        if (r0.Cg(String.valueOf(r5.next().id)) == false) goto L8;
        r5.remove();
        goto L8
    L19:
        return;
    L18:
        return;
    }

    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a sf() {
        if (this.m != null) goto L13;
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r0 = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b(this);
        this.m = r0;
        if (getChannel().t3().S1() == false) goto L7;
    L10:
        boolean r1 = true;
    L11:
        r0.f(r1);
        goto L13
    L7:
        if (getChannel().t3().N() == true) goto L10;
        r1 = false;
    L13:
        return this.m;
    }

    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a tf() {
        if (this.k != null) goto L6;
        this.k = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c(this);
    L6:
        return this.k;
    }

    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a uf() {
        if (this.l != null) goto L6;
        this.l = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d(this);
    L6:
        return this.l;
    }

    private void vf() {
        ActivityContainer r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        this.n.onPause();
        this.n.setVisible(false);
        return;
    }

    private void wf(ActivityActionList r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.list == null) goto L23;
        int r0 = 0;
    L8:
        if (r0 >= r5.list.size()) goto L24;
        ActivityAction r1 = r5.list.get(r0);
        if (r1.pictureType != ActivityAction.PictureType.H5) goto L16;
        if (com.yy.base.g.a() > 1) goto L16;
        if (p1.G(r1.lowEndUrl) == false) goto L16;
        r1.iconUrl = r1.lowEndUrl;
        r1.pictureType = ActivityAction.PictureType.IMAGE;
    L16:
        r0 = r0 + 1;
        goto L8
    L24:
        return;
    }

    private boolean xf(ActivityAction r7) {
        long r0 = System.currentTimeMillis();
        if (r7 == null) goto L9;
        long r1 = r0 / 1000;
        if (r7.startTime >= r1) goto L9;
        if (r7.endTime <= r1) goto L9;
        return true;
    L9:
        return false;
    }

    private /* synthetic */ void yf() {
        com.yy.base.logger.m.l("FamilyActivity", "refreshTask", new Object[0]);
        Af();
    }

    private void zf(@Nullable ActivityActionList r4) {
        com.yy.base.logger.m.l("FamilyActivity", "onFamilyActionUpdate %s", new Object[]{r4});
        if (r4 != null) goto L5;
    L8:
        vf();
    L9:
        if (r4 == null) goto L11;
        rf(r4.list);
    L11:
        wf(qf(r4));
        this.h.q(RoomActivityActionList.from(r4));
        return;
    L5:
        if (r.f(r4.list) == true) goto L8;
        Cf();
        goto L9
    }

    protected void Bf(boolean r7) {
        if (this.q != 1) goto L5;
        BannerLocation r1 = BannerLocation.FamilyActivity;
    L6:
        int r2 = r1.getValue();
        com.yy.hiyo.wallet.base.action.c r3 = m3();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).Ob(getRoomId(), r3, r2, null);
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).SA(this.s);
        if (this.j != null) goto L10;
        this.j = new b(this, r2, r7);
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).o9(this.j);
        return;
    L10:
        return;
    L5:
        r1 = BannerLocation.FamilyChattingWindow;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NonNull com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (this.n != null) goto L6;
        ActivityContainer r3 = new ActivityContainer(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.n = r3;
        r3.setPresenter(this);
    L6:
        if (this.o == null) goto L11;
        if (this.n.getParent() != null) goto L11;
        this.o.addView(this.n);
    L11:
        if (getChannel().R2().yf().mode != 1) goto L14;
        getChannel().T2().o2(this.p);
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public LiveData<RoomActivityActionList> Id() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a
    public void J1(ActivityAction r6) {
        com.yy.base.logger.m.l("FamilyActivity", "onActivityActionClick %s", new Object[]{r6});
        if (r6 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.wallet.base.action.a.a().b(r6);
        com.yy.hiyo.channel.cbase.utils.preference.a.b().edit().putLong("room_activity_click_at" + r6.id, System.currentTimeMillis()).apply();
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "lower_right _activity_entry_click").p("activity_id", String.valueOf(r6.id));
        if (this.q != 1) goto L8;
        String r0 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("pg_location", r0));
        return;
    L8:
        r0 = "2";
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public LiveData<Boolean> Lc() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public /* synthetic */ void U7(int[] r1) {
        com.yy.hiyo.channel.component.act.rightbanner.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public void Ub(ActivityAction r1) {
        J1(r1);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public String getRoomId() {
        return Ze().baseInfo.gid;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1) {
        super.mo751if(r1);
        this.q = r1.Nd().mode;
        this.h = new com.yy.hiyo.channel.component.seat.d();
        this.i = new com.yy.hiyo.channel.component.seat.d();
        Bf(true);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        getChannel().T2().Q6(this.p);
        FrameLayout r3 = this.o;
        if (r3 == null) goto L5;
        r3.removeAllViews();
        this.n = null;
    L5:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r4 = this.m;
        if (r4 == null) goto L9;
        r4.b();
        this.m = null;
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r1 = this.m;
        if (r1 == null) goto L5;
        r1.b();
        this.m = null;
    L5:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.c r2 = this.k;
        if (r2 == null) goto L8;
        r2.b();
        this.k = null;
    L8:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.d r3 = this.l;
        if (r3 == null) goto L11;
        r3.b();
        this.l = null;
    L11:
        ActivityContainer r4 = this.n;
        if (r4 == null) goto L14;
        r4.onDestroy();
    L14:
        getChannel().T2().Q6(this.p);
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).S7(this.j);
        u.Z(this.t);
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).SA(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(String r1, int r2) {
        Bf(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        ActivityContainer r0 = this.n;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        ActivityContainer r0 = this.n;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public void p2(int r3, @Nullable RoomActivityAction r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (ve() == false) goto L6;
        return;
    L6:
        if (com.yy.base.g.t == true) goto L8;
        return;
    L8:
        if (this.r.contains(Long.valueOf(r4.id)) == true) goto L18;
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "lower_right _activity_entry_show").p("activity_id", String.valueOf(r4.id));
        if (this.q != 1) goto L12;
        String r0 = "1";
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("pg_location", r0));
        this.r.add(Long.valueOf(r4.id));
        return;
    L12:
        r0 = "2";
        goto L13
    }

    public void sa(boolean r2) {
        t<Boolean> r0 = this.i;
        if (r0 == null) goto L6;
        r0.q(Boolean.valueOf(!r2));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r3) {
        if ((r3 instanceof YYPlaceHolderView) == true) goto L6;
        return;
    L6:
        if (this.o != null) goto L8;
        this.o = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L8:
        ((YYPlaceHolderView) r3).c(this.o);
        ActivityContainer r4 = this.n;
        if (r4 == null) goto L12;
        com.yy.framework.extension.d.a(r4);
        this.o.addView(this.n);
        return;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public boolean ve() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.b
    public com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a x9(ActivityAction.PictureType r2) {
        if (r2 != ActivityAction.PictureType.IMAGE) goto L7;
        return tf();
    L7:
        if (r2 != ActivityAction.PictureType.SVGA) goto L11;
        return uf();
    L11:
        if (r2 == ActivityAction.PictureType.H5) goto L13;
        return null;
    L13:
        return sf();
    }
}
