package com.yy.hiyo.channel.component.publicscreen;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import biz.IMMsgItem;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.n1;
import com.yy.hiyo.channel.base.bean.o1;
import com.yy.hiyo.channel.base.bean.q1;
import com.yy.hiyo.channel.base.bean.r1;
import com.yy.hiyo.channel.base.bean.t1;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.a0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.g0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class c extends com.yy.hiyo.channel.service.a implements v0, v0.b {
    private ArrayList<WeakReference<v0.b>> d;
    private com.yy.hiyo.channel.service.msg.a f;
    private com.yy.hiyo.channel.service.request.a g;
    private j h;
    private int i;
    private Runnable j;
    private boolean k;
    private WeakReference<v0.a> l;

    class a implements y.d {
        final /* synthetic */ v0.h a;
        final /* synthetic */ int b;
        final /* synthetic */ boolean c;
        final /* synthetic */ v0.d d;
        final /* synthetic */ c e;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.publicscreen.c$a$a, reason: collision with other inner class name */
        class C1337a implements v0.d {
            final /* synthetic */ a a;

            C1337a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.v0.d
            public void a(String r8, boolean r9, boolean r10, v0.h r11, List<BaseImMsg> r12) {
                if (r12 != null) goto L4;
            L6:
                v0.d r1 = this.a.d;
                if (r1 == null) goto L10;
                r1.a(r8, r9, r10, r11, r12);
                return;
            L10:
                return;
            L4:
                if (r12.size() <= 0) goto L6;
                c.Zh(this.a.e);
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.v0.d
            public BaseImMsg b(String r2, IMMsgItem r3, ChannelPushContent r4) {
                return c.Wh(this.a.e).b(r2, r3, r4);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.d
            public boolean c(IMMsgItem r2) {
                return c.Wh(this.a.e).c(r2);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.d
            public void onError(String r2, int r3, String r4) {
                v0.d r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.onError(r2, r3, r4);
                return;
            }
        }

        a(c r1, v0.h r2, int r3, boolean r4, v0.d r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public /* synthetic */ void a(String r1, int r2, String r3, Exception r4) {
            a0.a(this, r1, r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(String r8, ChannelInfo r9) {
            if (c.Wh(this.e) != null) goto L6;
            m.l("MsgService", "sendShareMsg getItemFactory is null", new Object[0]);
            return;
        L6:
            if (r9 != null) goto L8;
            return;
        L8:
            c.hi(this.e).b2(this.e.Eg(), r9.region, this.a, this.b, this.c, new C1337a(this));
        }
    }

    class b implements v0.g {
        final /* synthetic */ v0.g a;
        final /* synthetic */ c b;

        b(c r1, v0.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.g
        public void a(String r2, int r3, String r4, Exception r5) {
            v0.g r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.g
        public void c(String r5, boolean r6) {
            c r0 = this.b;
            if (r6 == false) goto L5;
            int r1 = 2;
        L6:
            c.oi(r0, r1);
            ((com.yy.hiyo.channel.service.a) c.si(this.b).t3()).kh(com.yy.appbase.account.b.n(), c.ki(this.b));
            c r2 = this.b;
            c.ui(r2, r6, c.ki(r2));
            v0.g r3 = this.a;
            if (r3 == null) goto L10;
            r3.c(r5, r6);
            return;
        L10:
            return;
        L5:
            r1 = 1;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.publicscreen.c$c, reason: collision with other inner class name */
    class C1338c implements d1.i {
        final /* synthetic */ long a;
        final /* synthetic */ v0.f b;
        final /* synthetic */ c c;

        C1338c(c r1, long r2, v0.f r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(com.yy.hiyo.channel.base.service.j r2, int r3, String r4, Exception r5) {
            v0.f r6 = this.b;
            if (r6 == null) goto L6;
            r6.d(this.c.Eg(), this.a, false);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(com.yy.hiyo.channel.base.service.j r7, long r8, List<ChannelUser> r10) {
            boolean r9 = false;
            if (r10 == null) goto L18;
            Iterator<ChannelUser> r11 = r10.iterator();
        L6:
            if (r11.hasNext() == false) goto L18;
            ChannelUser r0 = r11.next();
            if (r0.uid != this.a) goto L6;
            int r12 = r0.msgReceiveMode;
            if (c.ki(this.c) != r12) goto L12;
        L19:
            v0.f r1 = this.b;
            if (r1 == null) goto L29;
            String r2 = this.c.Eg();
            long r3 = this.a;
            if (r12 != 2) goto L24;
            r9 = true;
        L24:
            r1.d(r2, r3, r9);
            return;
        L29:
            return;
        L12:
            if (this.a != com.yy.appbase.account.b.n()) goto L19;
            c.oi(this.c, r12);
            c r4 = this.c;
            if (c.ki(r4) != 2) goto L16;
            boolean r5 = true;
        L17:
            c.ui(r4, r5, c.ki(this.c));
            goto L19
        L16:
            r5 = false;
        L18:
            r12 = 1;
            goto L19
        }
    }

    class d implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ boolean b;
        final /* synthetic */ c c;

        d(c r1, int r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.vi(this.c).df().t0(this.c.Eg(), this.a);
            if (c.Bi(this.c) != null) goto L5;
            return;
        L5:
            if (c.Bi(this.c).size() == 0) goto L23;
            Iterator r0 = c.Bi(this.c).iterator();
        L9:
            if (r0.hasNext() == false) goto L24;
            WeakReference r1 = (WeakReference) r0.next();
            if (r1 == null) goto L9;
            v0.b r2 = (v0.b) r1.get();
            if (r2 == null) goto L9;
            r2.S(this.b);
            goto L9
        L24:
            return;
        }
    }

    class e implements v0.c {
        final /* synthetic */ boolean a;
        final /* synthetic */ c b;

        e(c r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.c
        public void a(String r14, BaseImMsg r15) {
            if (com.yy.base.utils.g.e() == false) goto L9;
            Object[] r0 = new Object[2];
            r0[0] = r14;
            if (r15 == null) goto L7;
            String r1 = String.valueOf(r15.getTs());
        L8:
            r0[1] = r1;
            m.l("MsgService", "updateChannelMsgData:%s, %s", r0);
            goto L9
        L7:
            r1 = "";
        L9:
            if (r15 != null) goto L11;
        L17:
            long r2 = -1;
        L19:
            if (this.a == false) goto L21;
        L22:
            long r4 = s1.k();
            if (r2 >= r4) goto L25;
            long r10 = r4;
        L27:
            if (c.Fi(this.b) != null) goto L29;
            return;
        L29:
            if (r10 <= 0) goto L33;
            c.Hi(this.b).df().A0(this.b.Eg(), 0, r10, r15);
            return;
        L33:
            return;
        L25:
            r10 = r2;
            goto L27
        L21:
            if (r2 > 0) goto L25;
        L11:
            if (p1.G(r15.getCid()) == false) goto L17;
            if (r15.isLocalMsg() == true) goto L17;
            if (r15.isValid() == false) goto L17;
            r2 = (r15.getTs() * 1000) + 1020;
            goto L19
        }
    }

    class f implements Runnable {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.bi(this.a, null);
            if (c.ci(this.a) == true) goto L5;
            return;
        L5:
            c.Zh(this.a);
        }
    }

    class g implements v0.c {
        final /* synthetic */ c a;

        g(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.c
        public void a(String r14, BaseImMsg r15) {
            if (r15 != null) goto L4;
        L10:
            long r0 = -1;
        L12:
            if (r0 > 0) goto L16;
            long r4 = s1.k();
            if (r0 >= r4) goto L16;
            long r10 = r4;
        L18:
            if (c.fi(this.a) != null) goto L20;
            return;
        L20:
            if (r10 <= 0) goto L24;
            c.gi(this.a).df().A0(this.a.Eg(), 0, r10, r15);
            return;
        L24:
            return;
        L16:
            r10 = r0;
            goto L18
        L4:
            if (p1.G(r15.getCid()) == false) goto L10;
            if (r15.isLocalMsg() == true) goto L10;
            if (r15.isValid() == false) goto L10;
            r0 = (r15.getTs() * 1000) + 1020;
            goto L12
        }
    }

    public c(com.yy.hiyo.channel.service.msg.a r1, com.yy.hiyo.channel.base.service.j r2) {
        super(r2);
        this.i = 1;
        this.f = r1;
        this.g = new com.yy.hiyo.channel.service.request.a();
    }

    static /* synthetic */ ArrayList Bi(c r0) {
        return r0.d;
    }

    static /* synthetic */ g0 Fi(c r0) {
        return r0.b;
    }

    static /* synthetic */ g0 Hi(c r0) {
        return r0.b;
    }

    private void Mi(v0.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList<WeakReference<v0.b>> r0 = this.d;
        if (r0 != null) goto L7;
        this.d = new ArrayList(2);
    L15:
        this.d.add(new WeakReference(r3));
        return;
    L7:
        Iterator<WeakReference<v0.b>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        WeakReference<v0.b> r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.get() != r3) goto L9;
    }

    public static /* synthetic */ void Nh(c r0, String r1, com.yy.hiyo.channel.base.bean.d r2, int r3) {
        r0.Vi(r1, r2, r3);
    }

    private void Ni() {
        Pi(false);
    }

    private void Pi(boolean r4) {
        if (this.k == false) goto L8;
        if (Ri() == true) goto L8;
        this.f.e2(Eg());
        this.f.p2(Eg(), new e(this, r4));
        return;
    L8:
        if (com.yy.base.utils.g.e() == false) goto L12;
        m.l("MsgService", "chekUnread:%d, %d", new Object[]{Integer.valueOf(this.k ? 1 : 0), Integer.valueOf(Ri() ? 1 : 0)});
        return;
    }

    private com.yy.hiyo.channel.cbase.publicscreen.callback.g Qi() {
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class) != null) goto L5;
        return null;
    L5:
        return ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
    }

    private boolean Ri() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = this.a.R2();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.yf() != null) goto L7;
        return false;
    L7:
        if (r0.yf().mode == 1) goto L12;
        return true;
    L12:
        return false;
    }

    public static /* synthetic */ void Th(c r0, BaseImMsg r1, String r2, ChannelInfo r3) {
        r0.Ui(r1, r2, r3);
    }

    private /* synthetic */ void Ui(BaseImMsg r3, String r4, ChannelInfo r5) {
        if (r5 == null) goto L9;
        CInterregion r6 = r5.region;
        if (r6 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r6.region) == true) goto L11;
        this.f.j2(Eg(), r5.region.region.toLowerCase(Locale.US), r3);
        return;
    L11:
        return;
    }

    private /* synthetic */ void Vi(String r4, com.yy.hiyo.channel.base.bean.d r5, int r6) {
        this.f.d2(r4, Qi().n(r4, r5.d(), r6, 1));
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.callback.g Wh(c r0) {
        return r0.Qi();
    }

    private void Yi(boolean r2, int r3) {
        u.W(new d(this, r3, r2));
    }

    static /* synthetic */ void Zh(c r0) {
        r0.Ni();
    }

    static /* synthetic */ Runnable bi(c r0, Runnable r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean ci(c r0) {
        return r0.k;
    }

    private void cj(v0.b r4) {
        if (r4 == null) goto L23;
        ArrayList<WeakReference<v0.b>> r0 = this.d;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 0) goto L25;
        Iterator<WeakReference<v0.b>> r1 = this.d.iterator();
    L10:
        if (r1.hasNext() == false) goto L26;
        WeakReference<v0.b> r2 = r1.next();
        if (r2 == null) goto L10;
        if (r2.get() != r4) goto L10;
        this.d.remove(r2);
        return;
    L26:
        return;
    L25:
        return;
    }

    static /* synthetic */ g0 fi(c r0) {
        return r0.b;
    }

    static /* synthetic */ g0 gi(c r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.service.msg.a hi(c r0) {
        return r0.f;
    }

    private void ij(@NonNull final com.yy.hiyo.channel.base.bean.d r2, @NonNull final String r3, final int r4, BaseImMsg r5, boolean r6) {
        r5.setPid(r3);
        if (Qi() != null) goto L6;
        m.l("MsgService", "sendShareMsg getItemFactory is null", new Object[0]);
        return;
    L6:
        WeakReference<v0.a> r0 = this.l;
        if (r0 != null) goto L9;
    L12:
        this.f.d2(r3, r5);
        if (TextUtils.isEmpty(r2.d()) == true) goto L16;
        u.X(new com.yy.hiyo.channel.component.publicscreen.a(this, r3, r2, r4), 500);
        return;
    L16:
        return;
    L9:
        if (r0.get() == null) goto L12;
        if (r6 == false) goto L12;
        this.l.get().a(r5);
        goto L12
    }

    static /* synthetic */ int ki(c r0) {
        return r0.i;
    }

    static /* synthetic */ int oi(c r0, int r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j si(c r0) {
        return r0.a;
    }

    static /* synthetic */ void ui(c r0, boolean r1, int r2) {
        r0.Yi(r1, r2);
    }

    static /* synthetic */ g0 vi(c r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void C4() {
        if (com.yy.base.utils.g.e() == false) goto L5;
        m.l("MsgService", "exitMsgPage", new Object[0]);
    L5:
        Ni();
        if (this.k == false) goto L9;
        this.k = false;
        this.f.m2(Eg(), this);
        this.f.l2(Eg());
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void C8(@NonNull com.yy.hiyo.channel.base.bean.d r22, @NonNull String r23, boolean r24) {
        int r15 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r23).t3().H1(com.yy.appbase.account.b.n());
        if (Qi() != null) goto L51;
        m.l("MsgService", "sendShareMsg getItemFactory is null", new Object[0]);
        return;
    L51:
    L16:
        e = move-exception;
        m.d("MsgService", "IllegalArgumentException:" + e, new Object[0]);
        boolean r17 = false;
    L19:
        if ((r22 instanceof o1) == false) goto L23;
        o1 r0 = (o1) r22;
        int r20 = r15;
        BaseImMsg r5 = Qi().Y(r23, r15, r22.h(), r22.k(), r22.b(), r22.j(), r22.i(), r22.a(), r22.e(), r22.c(), r0.x(), r0.w(), r22.f());
    L21:
        int r4 = r20;
    L22:
        this.ij(r22, r23, r4, r5, r24);
        return;
    L23:
        r20 = r15;
        if ((r22 instanceof t1) == false) goto L30;
        if (r17 == false) goto L27;
        boolean r14 = false;
    L28:
        r5 = Qi().E(r23, r20, r22.h(), r22.k(), r22.b(), r22.j(), r22.i(), r22.a(), r22.e(), r22.c(), r14, r22.f(), r22.g(), r17);
        goto L21
    L27:
        r14 = ((t1) r22).w();
        goto L28
    L30:
        if ((r22 instanceof com.yy.hiyo.channel.base.bean.s1) == false) goto L33;
        int r16 = r20;
        r5 = Qi().n(r23, r22.a(), r16, r22.f());
    L32:
        c this = this;
        r22 = r22;
        r23 = r23;
        r4 = r16;
        goto L22
    L33:
        r16 = r20;
        if ((r22 instanceof r1) == false) goto L37;
        ImageMsg.a r7 = new ImageMsg.a();
        r1 r1 = (r1) r22;
        r7.a = r1.x();
        r7.b = r1.w();
        r5 = Qi().g(r23, r16, r22.c(), r7, r22.f());
        goto L32
    L37:
        if ((r22 instanceof com.yy.hiyo.channel.base.bean.p1) == false) goto L40;
        r5 = Qi().i(r23, (com.yy.hiyo.channel.base.bean.p1) r22, r16);
        goto L32
    L40:
        if ((r22 instanceof n1) == false) goto L45;
        if (r17 == false) goto L43;
        boolean r2 = false;
    L44:
        n1 r3 = (n1) r22;
        r5 = Qi().s0(r23, r16, r22.h(), r22.k(), r22.b(), r22.j(), r22.i(), r22.a(), r22.e(), r22.c(), r2, r22.f(), r22.g(), r17, r3.x(), r3.y());
        int r6 = r16;
        r23 = r23;
    L48:
        r4 = r6;
        goto L22
    L43:
        r2 = ((n1) r22).w();
        goto L44
    L45:
        r6 = r16;
        if ((r22 instanceof q1) == false) goto L49;
        r23 = r23;
        r5 = Qi().N(r23, (q1) r22, r6);
        goto L48
    L49:
        m.l("MsgService", "sendShareMsg data is error", new Object[0]);
        return;
    L7:
        if (((l) ServiceManagerProxy.d().U(l.class)).tm(r22.b()) != null) goto L9;
    L14:
        boolean r8 = false;
    L15:
        r17 = r8;
        goto L19
    L9:
        if (((l) ServiceManagerProxy.d().U(l.class)).tm(r22.b()).R2() == null) goto L14;
        if (((l) ServiceManagerProxy.d().U(l.class)).tm(r22.b()).R2().yf().mode != 15) goto L14;
        r8 = true;
        goto L15
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void Fb(v0.a r2) {
        this.l = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void Fc(v0.b r3) {
        cj(r3);
        this.f.m2(Eg(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void Fd(boolean r4, v0.g r5) {
        this.g.q0(Eg(), r4, new b(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
        w0.f(this, r1, r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
        w0.e(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void N4(v0.h r9, int r10, boolean r11, v0.d r12) {
        this.a.x().qa(new a(this, r9, r10, r11, r12));
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void S(boolean r1) {
        w0.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void Sd(BaseImMsg r4) {
        ChannelDetailInfo r0 = this.a.x().U5(null);
        String r1 = "";
        if (r0 == null) goto L5;
        String r2 = r0.baseInfo.pid;
    L6:
        if (r0 == null) goto L8;
        r1 = r0.baseInfo.name;
    L8:
        r4.setPid(r2);
        r4.setChannelName(r1);
        this.f.d2(Eg(), r4);
        return;
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
        return w0.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void Uf() {
        com.yy.hiyo.channel.service.msg.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.e2(Eg());
        this.f.p2(Eg(), new g(this));
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void Vg(String r1, BaseImMsg r2) {
        if (this.j != null) goto L6;
        f r3 = new f(this);
        this.j = r3;
        u.W(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public void W(BaseImMsg r1, int r2) {
        Ni();
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void W1(BaseImMsg r3) {
        this.f.f2(Eg(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void X4(BaseImMsg r3) {
        this.f.o2(Eg(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void af(String r1, long r2) {
        w0.i(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public BaseImMsg b(String r2, IMMsgItem r3, ChannelPushContent r4) {
        if (Qi() != null) goto L6;
        return null;
    L6:
        return Qi().b(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public boolean c(IMMsgItem r2) {
        if (Qi() != null) goto L5;
    L7:
        return false;
    L5:
        if (Qi().c(r2) == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void g8() {
        if (com.yy.base.utils.g.e() == false) goto L6;
        m.l("MsgService", "inMsgPage", new Object[0]);
    L6:
        if (this.k == true) goto L8;
        this.k = true;
        this.f.q2(Eg(), this);
        this.f.k2(Eg());
    L8:
        Pi(true);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void l0(final BaseImMsg r3) {
        this.a.x().qa(new com.yy.hiyo.channel.component.publicscreen.b(this, r3));
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void lg(String r1, String r2) {
        w0.c(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void m0(String r7, long r8, int r10, v0.e r11) {
        this.f.m0(r7, r8, r10, r11);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void n0(v0.b r3) {
        this.f.q2(Eg(), r3);
        Mi(r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void q0(String r8, String r9) {
        if (Qi() != null) goto L6;
        m.l("MsgService", "sendSysLocalMsg getItemFactory is null", new Object[0]);
        return;
    L6:
        PureTextMsg r10 = Qi().j(r8, r9, 0, 0);
        r10.setMsgState(1);
        WeakReference<v0.a> r11 = this.l;
        if (r11 != null) goto L9;
        return;
    L9:
        if (r11.get() == null) goto L13;
        this.l.get().a(r10);
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r6, ChannelDetailInfo r7, x r8) {
        super.sh(r6, r7, r8);
        ChannelUser r9 = r8.f;
        if (r9 == null) goto L10;
        if (r9.uid != com.yy.appbase.account.b.n()) goto L10;
        int r10 = r8.f.msgReceiveMode;
        if (r10 <= 0) goto L10;
    L13:
        this.i = r10;
        if (r6 == false) goto L33;
        ArrayList<WeakReference<v0.b>> r11 = this.d;
        if (r11 != null) goto L18;
        return;
    L18:
        if (r11.size() == 0) goto L47;
        boolean r12 = false;
        Iterator<WeakReference<v0.b>> r13 = this.d.iterator();
    L22:
        if (r13.hasNext() == false) goto L33;
        WeakReference<v0.b> r14 = r13.next();
        if (r14 == null) goto L22;
        v0.b r15 = r14.get();
        if (r15 == null) goto L22;
        if (r15.y(1) == false) goto L22;
        if (r12 == true) goto L22;
        this.f.g2(Eg());
        r12 = true;
        goto L22
    L47:
        return;
    L33:
        if (this.h != null) goto L48;
        this.h = u.k();
        return;
    L48:
        return;
    L10:
        if (u2(com.yy.appbase.account.b.n(), null) == false) goto L12;
        r10 = 2;
        goto L13
    L12:
        r10 = 1;
        goto L13
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public boolean u2(long r4, v0.f r6) {
        this.a.t3().Ha(Integer.MAX_VALUE, 0, new C1338c(this, r4, r6));
        if (com.yy.appbase.account.b.n() == r4) goto L5;
        return false;
    L5:
        if (this.i != 2) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        if (this.k == false) goto L5;
        this.k = false;
        this.f.m2(Eg(), this);
    L5:
        this.f.g2(Eg());
        super.xh();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean y(int r1) {
        return w0.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void yd(@NonNull GameMessageModel r9, @NonNull String r10, String r11) {
        GameInfo r6 = ((i) ServiceManagerProxy.d().U(i.class)).getGameInfoByGid(r9.getGameId());
        if (r6 != null) goto L5;
    L9:
        m.l("MsgService", "sendTeamGameInvite gameInfo is null", new Object[0]);
        return;
    L5:
        if (Qi() == null) goto L9;
        int r7 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r10).t3().H1(com.yy.appbase.account.b.n());
        OutsideGameInviteMsg r12 = Qi().h0(r10, r9.getPkId(), r6.getTeamTemplate(), r6, r7);
        r12.setPid(r10);
        r12.setChannelName(r11);
        this.f.d2(r10, r12);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void ye(BaseImMsg r1) {
        w0.h(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0
    public void za(List<BaseImMsg> r3) {
        this.f.h2(Eg(), r3);
    }
}
