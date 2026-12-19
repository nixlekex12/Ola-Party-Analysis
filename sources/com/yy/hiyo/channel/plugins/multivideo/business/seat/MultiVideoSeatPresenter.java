package com.yy.hiyo.channel.plugins.multivideo.business.seat;

import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoKtvPresenter;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoPresenter;
import com.yy.hiyo.channel.plugins.multivideo.bottombar.MultiVideoBottomAddPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.bottom.MultiVideoBottomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MultiVideoSeatPresenter extends AbsRoomSeatPresenter<MultiVideoSeatWrapper> {
    private final t<List<SeatItem>> L;
    private final ArrayList<Long> M;
    private final d N;
    boolean O;
    boolean P;
    private final u Q;
    private final com.yy.hiyo.channel.base.callback.h R;

    class a implements u<List<SeatItem>> {
        final /* synthetic */ MultiVideoSeatPresenter a;

        a(MultiVideoSeatPresenter r1) {
            this.a = r1;
        }

        public void a(List<SeatItem> r2) {
            MultiVideoSeatPresenter.Yg(this.a, r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(List<SeatItem> r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d.a {
        final /* synthetic */ String a;
        final /* synthetic */ MultiVideoSeatPresenter b;

        b(MultiVideoSeatPresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d.a
        public void a() {
            m.l("MultiVideoSeatPresenter", "showSitDownPlzDialog onOK", new Object[0]);
            MultiVideoSeatPresenter.Zg(this.b).a();
            if (com.yy.appbase.permission.helper.e.z(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext()) == true) goto L5;
        L7:
            MultiVideoSeatPresenter r0 = this.b;
            MultiVideoSeatPresenter.bh(r0, this.a, r0.O);
        L8:
            MultiVideoSeatPresenter r1 = this.b;
            r1.P = !r1.O;
            SeatTrack.INSTANCE.downInviteYesClick(r1.getRoomId());
            com.yy.hiyo.channel.cbase.channelhiido.c r2 = com.yy.hiyo.channel.cbase.channelhiido.c.a;
            r2.F();
            r2.c();
            return;
        L5:
            if (com.yy.appbase.permission.helper.e.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext()) == false) goto L7;
            MultiVideoSeatPresenter r3 = this.b;
            MultiVideoSeatPresenter.ah(r3, this.a, r3.O);
            goto L8
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d.a
        public void b(boolean r2) {
            this.b.O = r2;
            com.yy.hiyo.channel.cbase.channelhiido.c.a.M(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d.a
        public void c() {
            m.l("MultiVideoSeatPresenter", "showSitDownPlzDialog onCancel", new Object[0]);
            MultiVideoSeatPresenter.ch(this.b).a();
            MultiVideoSeatPresenter.dh(this.b).q5(this.a, false, null);
            SeatTrack.INSTANCE.downInviteNoClick(this.b.getRoomId());
            com.yy.hiyo.channel.cbase.channelhiido.c.a.a();
        }
    }

    class c implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ boolean a;
        final /* synthetic */ MultiVideoSeatPresenter b;

        c(MultiVideoSeatPresenter r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Integer r5) {
            m.l("MultiVideoSeatPresenter", "showSitDownPlzDialog acceptSitDownPlz seatL %s", new Object[]{r5});
            v.r().a(com.yy.appbase.a.d.a);
            if (r5 != null) goto L5;
        L9:
            if (r5 != null) goto L12;
            this.b.P = false;
            return;
        L12:
            return;
        L5:
            if (r5.intValue() <= 0) goto L9;
            if (this.a == false) goto L9;
            this.b.uh();
            goto L9
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    public MultiVideoSeatPresenter() {
        this.L = new com.yy.hiyo.channel.component.seat.d();
        this.M = new ArrayList(6);
        this.N = new d();
        this.O = false;
        this.P = false;
        this.Q = new a(this);
        this.R = new e(this);
    }

    private void Ah(List<SeatItem> r7) {
        if (this.M.size() > 0) goto L6;
        return;
    L6:
        if (r7.size() > 0) goto L9;
        this.M.clear();
        return;
    L9:
        ArrayList r0 = new ArrayList(r7.size());
        ArrayList r1 = new ArrayList(r7.size());
        int r2 = 0;
        int r3 = 0;
    L11:
        if (r3 >= r7.size()) goto L14;
        r0.add(Long.valueOf(r7.get(r3).uid));
        r3 = r3 + 1;
    L14:
        if (r2 >= this.M.size()) goto L19;
        if (r0.contains(this.M.get(r2)) == true) goto L18;
        r1.add(this.M.get(r2));
    L18:
        r2 = r2 + 1;
        goto L14
    L19:
        this.M.removeAll(r1);
    }

    public static /* synthetic */ void Tg(MultiVideoSeatPresenter r0, String r1, boolean r2, Boolean r3) {
        r0.sh(r1, r2, r3);
    }

    public static /* synthetic */ void Ug(MultiVideoSeatPresenter r0, Integer r1) {
        r0.ph(r1);
    }

    public static /* synthetic */ void Vg(MultiVideoSeatPresenter r0, String r1, boolean r2, Boolean r3) {
        r0.rh(r1, r2, r3);
    }

    public static /* synthetic */ void Wg(MultiVideoSeatPresenter r0, com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d r1, Integer r2) {
        r0.qh(r1, r2);
    }

    public static /* synthetic */ void Xg(MultiVideoSeatPresenter r0, String r1, q r2) {
        r0.oh(r1, r2);
    }

    static /* synthetic */ void Yg(MultiVideoSeatPresenter r0, List r1) {
        r0.vh(r1);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h Zg(MultiVideoSeatPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ void ah(MultiVideoSeatPresenter r0, String r1, boolean r2) {
        r0.eh(r1, r2);
    }

    static /* synthetic */ void bh(MultiVideoSeatPresenter r0, String r1, boolean r2) {
        r0.xh(r1, r2);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h ch(MultiVideoSeatPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ h1 dh(MultiVideoSeatPresenter r0) {
        return r0.x;
    }

    private void eh(String r3, boolean r4) {
        this.x.q5(r3, true, new c(this, r4));
    }

    private /* synthetic */ void oh(String r3, q r4) {
        if (r4.b != q.b.Y) goto L8;
        NotifyDataDefine.h r0 = r4.c.X;
        if (r4.a.equals(r3) == false) goto L9;
        m.l("MultiVideoSeatPresenter", "notify UriLockAllSeat, %s, %s", new Object[]{r0.b, Boolean.valueOf(r0.a)});
        getChannel().t().dynamicInfo.mIsAllSeatLock = r0.a;
        return;
    L9:
        return;
    }

    private /* synthetic */ void ph(Integer r4) {
        m.l("MultiVideoSeatPresenter", "getBeautyLevel level: $data, isDestroy:$isDestroyed", new Object[0]);
        if (r4.intValue() < 2) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L9;
        ((MultiVideoBottomAddPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(MultiVideoBottomAddPresenter.class)).uf();
        return;
    }

    private /* synthetic */ void qh(com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d r6, Integer r7) {
        m.l("MultiVideoSeatPresenter", "getBeautyLevel level: %s, isDestroy:%s", new Object[]{r7, Boolean.valueOf(isDestroyed())});
        if (r7.intValue() < 2) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L9;
        boolean r8 = !((MultiVideoBottomAddPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(MultiVideoBottomAddPresenter.class)).lf();
        r6.g(r8);
        this.O = r8;
        return;
    }

    private /* synthetic */ void rh(String r2, boolean r3, Boolean r4) {
        if (r4.booleanValue() == false) goto L5;
        eh(r2, r3);
        return;
    L5:
        this.x.q5(r2, false, null);
    }

    private /* synthetic */ void sh(final String r2, final boolean r3, Boolean r4) {
        if (r4.booleanValue() == false) goto L5;
        ((MultiVideoPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(MultiVideoPresenter.class)).gg(new i(this, r2, r3));
        return;
    L5:
        this.x.q5(r2, false, null);
    }

    private void vh(List<SeatItem> r4) {
        List<SeatItem> r5 = this.N.b(r4);
        m.l("MultiVideoSeatPresenter", "sortList: %s", new Object[]{r5});
        this.L.q(r5);
        Ah(r5);
        Bh();
    }

    private void xh(final String r3, final boolean r4) {
        ((MultiVideoPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(MultiVideoPresenter.class)).hg(new g(this, r3, r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void Bh() {
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        List<SeatItem> r3 = this.L.f();
        if (r3 != null) goto L5;
        return;
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r3.size()) goto L14;
        SeatItem r5 = r3.get(r4);
        com.yy.hiyo.channel.plugins.multivideo.t r6 = com.yy.hiyo.channel.plugins.multivideo.t.a;
        com.yy.hiyo.voice.base.bean.d r7 = r6.c(r5, r4);
        if (this.M.contains(Long.valueOf(r5.uid)) == false) goto L13;
        if (r7.b() != 1) goto L13;
        r7.d(3);
    L13:
        r1.add(r7);
        r2.add(r6.d(r5, r4));
        r4 = r4 + 1;
        goto L7
    L14:
        com.yy.hiyo.multivideo.e r8 = new com.yy.hiyo.multivideo.e(r1, r2);
        boolean r9 = getChannel().T2().W8();
        this.N.d(getContext(), r8, r9, getMvpContext());
        ((MultiVideoBottomPresenter) getPresenter(MultiVideoBottomPresenter.class)).Nj(r3);
        ((MultiVideoBottomPresenter) getPresenter(MultiVideoBottomPresenter.class)).Oj(r3, this.M);
        ((MultiVideoKtvPresenter) getPresenter(MultiVideoKtvPresenter.class)).xf(r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return gh();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected void Jg(String r3, long r4) {
        m.l("MultiVideoSeatPresenter", "showSitDownPlzDialog plzIc %s", new Object[]{r3});
        com.yy.framework.core.ui.dialog.frame.h r5 = this.k;
        if (r5 != null) goto L5;
    L6:
        this.k = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        final com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d r6 = new com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.d();
        r6.h(new b(this, r3));
        this.A = true;
        this.k.x(r6);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.b();
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new f(this, r6));
        SeatTrack.INSTANCE.downInviteShow(getRoomId());
        return;
    L5:
        if (r5.m() == false) goto L6;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public int Nf(long r7) {
        boolean r1 = true;
        if (kh() == null) goto L14;
        Iterator<com.yy.hiyo.voice.base.bean.i> r0 = kh().iterator();
    L6:
        if (r0.hasNext() == false) goto L14;
        com.yy.hiyo.voice.base.bean.i r2 = r0.next();
        if (r2.d() != r7) goto L6;
        if (r2.b() == 1) goto L15;
        if (r2.b() != 3) goto L6;
    L15:
        if (r1 == false) goto L17;
        float r8 = 140.0f;
    L19:
        return w0.d(r8);
    L17:
        r8 = 33.0f;
    L14:
        r1 = false;
        goto L15
    }

    protected MultiVideoSeatWrapper gh() {
        MultiVideoSeatWrapper r0 = new MultiVideoSeatWrapper();
        this.w = r0;
        r0.g(this);
        return (MultiVideoSeatWrapper) this.w;
    }

    public ViewGroup hh() {
        T r0 = this.w;
        if (r0 != 0) goto L5;
        return null;
    L5:
        return ((MultiVideoSeatWrapper) r0).c();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r2) {
        super.mo751if(r2);
        if (ServiceManagerProxy.d() != null) goto L5;
    L7:
        U8().k(this.Q);
        return;
    L5:
        if (ServiceManagerProxy.d().U(l.class) == null) goto L7;
        ((l) ServiceManagerProxy.d().U(l.class)).Cb(this.R);
        goto L7
    }

    public ViewGroup ih() {
        T r0 = this.w;
        if (r0 != 0) goto L5;
        return null;
    L5:
        return ((MultiVideoSeatWrapper) r0).d();
    }

    public ViewGroup jh() {
        T r0 = this.w;
        if (r0 != 0) goto L5;
        return null;
    L5:
        return ((MultiVideoSeatWrapper) r0).e();
    }

    public List<com.yy.hiyo.voice.base.bean.i> kh() {
        T r0 = this.w;
        if (r0 != 0) goto L7;
        return null;
    L7:
        return ((MultiVideoSeatWrapper) r0).f();
    }

    public List<Long> lh() {
        return this.M;
    }

    public boolean mh() {
        return this.P;
    }

    public boolean nh() {
        if (getChannel().t().dynamicInfo.mIsAllSeatLock == false) goto L6;
        return true;
    L6:
        if (yh().f() != null) goto L9;
        return false;
    L9:
        if (yh().f().size() >= 6) goto L11;
        return false;
    L11:
        Iterator<SeatItem> r0 = yh().f().iterator();
    L13:
        if (r0.hasNext() == false) goto L17;
        if (0 != r0.next().uid) goto L13;
        return false;
    L17:
        return true;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (ServiceManagerProxy.d() != null) goto L5;
    L7:
        U8().o(this.Q);
        return;
    L5:
        if (ServiceManagerProxy.d().U(l.class) == null) goto L7;
        ((l) ServiceManagerProxy.d().U(l.class)).Fl(this.R);
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void th(long r4) {
        if (r4 != com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        if (this.M.contains(Long.valueOf(r4)) == true) goto L9;
        this.M.add(Long.valueOf(r4));
        Bh();
        return;
    }

    public void uh() {
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new h(this));
    }

    public void wh(boolean r1) {
        this.P = r1;
    }

    public LiveData<List<SeatItem>> yh() {
        return this.L;
    }

    public void zh(long r4) {
        if (r4 != com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        if (this.M.contains(Long.valueOf(r4)) == false) goto L9;
        this.M.remove(Long.valueOf(r4));
        Bh();
        return;
    }
}
