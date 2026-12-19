package com.yy.hiyo.channel.component.familygroup.setting;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.family.FamilyMemberItemData;
import com.yy.hiyo.channel.family.FamilyModuleData;
import com.yy.hiyo.channel.family.MemberPageData;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.money.api.family.GetMembersReq;
import net.ihago.money.api.family.GetMembersRes;
import net.ihago.money.api.family.Member;
import net.ihago.money.api.family.MemberLabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyMemberService implements com.yy.hiyo.channel.family.b {

    @NotNull
    public static final a c = null;

    @NotNull
    private final net.ihago.money.api.family.d a;

    @NotNull
    private final FamilyModuleData b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ FamilyMemberService a;

        b(FamilyMemberService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            m.l("FamilyMemberService", "getChannelDetailInfo onError channelId " + r1 + " errorCode " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
            StringBuilder r6 = new StringBuilder();
            r6.append("getChannelDetailInfo onSuccess masterLimit ");
            ChannelInfo r0 = null;
            if (r5 == null) goto L7;
            ChannelInfo r1 = r5.baseInfo;
            if (r1 == null) goto L7;
            Long r2 = Long.valueOf(r1.masterLimit);
        L8:
            r6.append(r2);
            m.l("FamilyMemberService", r6.toString(), new Object[0]);
            FamilyModuleData r7 = FamilyMemberService.b(this.a);
            if (r5 == null) goto L11;
            r0 = r5.baseInfo;
        L11:
            r7.setChannelInfo(r0);
            return;
        L7:
            r2 = null;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ FamilyMemberService b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.base.callback.a d;

        public c(boolean r1, FamilyMemberService r2, String r3, com.yy.base.callback.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a == false) goto L5;
            MemberPageData r0 = FamilyMemberService.b(this.b).getMemberPageData();
        L6:
            com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.family.a> r1 = r0.getTotalList();
            ArrayList r2 = new ArrayList();
            Iterator<com.yy.hiyo.channel.family.a> r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L17;
            com.yy.hiyo.channel.family.a r4 = r3.next();
            com.yy.hiyo.channel.family.a r5 = r4;
            boolean r6 = false;
            if ((r5 instanceof FamilyMemberItemData) == false) goto L14;
            String r7 = ((FamilyMemberItemData) r5).getUser().nick;
            Intrinsics.checkNotNullExpressionValue(r7, "it.user.nick");
            if (kotlin.text.h.U(r7, this.c, false, 2, null) == false) goto L14;
            r6 = true;
        L14:
            if (r6 == false) goto L8;
            r2.add(r4);
            goto L8
        L17:
            if (u.O() == false) goto L21;
            com.yy.base.callback.a r8 = this.d;
            if (r8 == null) goto L28;
            r8.onResponse(r2);
            return;
        L28:
            return;
        L21:
            u.W(new d(this.d, r2));
            return;
        L5:
            r0 = FamilyMemberService.b(this.b).getInActivityPageData();
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ List b;

        public d(com.yy.base.callback.a r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onResponse(this.b);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ FamilyMemberService b;
        final /* synthetic */ List c;

        public e(boolean r1, FamilyMemberService r2, List r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a == false) goto L8;
            com.yy.base.event.kvo.list.a<Long> r0 = FamilyMemberService.b(this.b).getAddList();
            List r2 = this.c;
            ArrayList r3 = new ArrayList(r.w(r2, 10));
            Iterator r1 = r2.iterator();
        L6:
            if (r1.hasNext() == false) goto L12;
            r3.add(((FamilyMemberItemData) r1.next()).getUser().uid);
        L12:
            r0.addAll(r3);
            return;
        L8:
            FamilyMemberService.b(this.b).getAddList().clear();
            r0 = FamilyMemberService.b(this.b).getAddList();
            List r4 = this.c;
            r3 = new ArrayList(r.w(r4, 10));
            Iterator r5 = r4.iterator();
        L10:
            if (r5.hasNext() == false) goto L12;
            r3.add(((FamilyMemberItemData) r5.next()).getUser().uid);
            goto L10
        }
    }

    public static final class f implements d1.q {
        final /* synthetic */ FamilyMemberService a;
        final /* synthetic */ com.yy.appbase.callback.b<HashMap<Long, d1.r>> b;
        final /* synthetic */ Context c;
        final /* synthetic */ String d;

        f(FamilyMemberService r1, com.yy.appbase.callback.b<HashMap<Long, d1.r>> r2, Context r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            m.l("FamilyMemberService", "set roles failed, channelId: " + r3 + " code: " + r4 + ", tips: " + r5, new Object[0]);
            this.b.W8(r4, r5, new Object[0]);
            if (r4 != ECode.NO_PERMIT.getValue()) goto L7;
            Context r7 = this.c;
            String r8 = x0.k(R.string.tips_channel_no_permission);
        L5:
            ToastUtils.q(r7, r8, 0);
            return;
        L7:
            if (TextUtils.isEmpty(this.d) == true) goto L9;
            r7 = this.c;
            r8 = this.d;
            goto L5
        L9:
            ToastUtils.l(this.c, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void b(@Nullable String r2, @Nullable HashMap<Long, d1.r> r3) {
            FamilyMemberService.c(this.a);
            this.b.O1(r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void e(@Nullable String r1) {
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ FamilyMemberService b;
        final /* synthetic */ boolean c;
        final /* synthetic */ n d;
        final /* synthetic */ GetMembersRes f;
        final /* synthetic */ List g;
        final /* synthetic */ int h;
        final /* synthetic */ boolean i;
        final /* synthetic */ com.yy.base.callback.a j;

        public g(boolean r1, FamilyMemberService r2, boolean r3, n r4, GetMembersRes r5, List r6, int r7, boolean r8, com.yy.base.callback.a r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
            this.j = r9;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a == false) goto L5;
            MemberPageData r0 = FamilyMemberService.b(this.b).getInActivityPageData();
        L7:
            if (this.c == true) goto L9;
            this.d.h(0);
            r0.getTotalList().clear();
        L10:
            FamilyMemberService.b(this.b).setLabelList(this.f.member_labels);
            FamilyModuleData r1 = FamilyMemberService.b(this.b);
            Integer r3 = this.f.member_role;
            Intrinsics.checkNotNullExpressionValue(r3, "it.member_role");
            r1.setRole(r3.intValue());
            Long r2 = this.f.page.total;
            Intrinsics.checkNotNullExpressionValue(r2, "it.page.total");
            r0.setMemberNum(r2.longValue());
            r0.getTotalList().addAll(this.g);
            if (this.a == false) goto L13;
        L18:
            this.d.g(this.i);
            this.d.f(r0.getTotalList());
            com.yy.base.callback.a r4 = this.j;
            if (r4 == null) goto L22;
            r4.onResponse(this.d);
            return;
        L22:
            return;
        L13:
            if (this.h != 1) goto L18;
            if (u.O() == false) goto L17;
            u.S(new h(this.b, r0, this.c));
            goto L18
        L17:
            FamilyMemberService.d(this.b, new CopyOnWriteArrayList(r0.getTotalList()), this.c);
            goto L18
        L9:
            this.d.h(1);
            goto L10
        L5:
            r0 = FamilyMemberService.b(this.b).getMemberPageData();
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ FamilyMemberService a;
        final /* synthetic */ MemberPageData b;
        final /* synthetic */ boolean c;

        public h(FamilyMemberService r1, MemberPageData r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FamilyMemberService.d(this.a, new CopyOnWriteArrayList(this.b.getTotalList()), this.c);
        }
    }

    static {
        c = new a(null);
    }

    public FamilyMemberService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.family.d.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.money.api.family.d) ((l) r1);
        this.b = new FamilyModuleData();
    }

    public static final /* synthetic */ FamilyModuleData b(FamilyMemberService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void c(FamilyMemberService r0) {
        r0.s();
    }

    public static final /* synthetic */ void d(FamilyMemberService r0, CopyOnWriteArrayList r1, boolean r2) {
        r0.t(r1, r2);
    }

    public static final /* synthetic */ void e(FamilyMemberService r0, com.yy.hiyo.proto.r.d r1, int r2, GetMembersRes r3, boolean r4, boolean r5, com.yy.base.callback.a r6) {
        r0.y(r1, r2, r3, r4, r5, r6);
    }

    private final void f(List<FamilyMemberItemData> r6, List<com.yy.hiyo.channel.family.a> r7, int r8) {
        if ((!r6.isEmpty()) == false) goto L6;
        String r9 = x0.l(R.string.tips_over_x_month, new Object[]{Integer.valueOf(r8), Integer.valueOf(r6.size())});
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_…onth, num, overList.size)");
        r7.add(new com.yy.hiyo.channel.family.c(r9));
        r7.addAll(r6);
        return;
    }

    private final List<com.yy.hiyo.channel.family.a> h(GetMembersRes r18) {
        ArrayList r2 = new ArrayList();
        List<FamilyMemberItemData> r3 = new ArrayList();
        List<FamilyMemberItemData> r4 = new ArrayList();
        List<FamilyMemberItemData> r5 = new ArrayList();
        List<com.yy.hiyo.channel.family.a> r6 = new ArrayList();
        double r7 = i() * 0.001d;
        List<Member> r9 = r18.members;
        Intrinsics.checkNotNullExpressionValue(r9, "it.members");
        ArrayList r10 = new ArrayList(r.w(r9, 10));
        Iterator<T> r11 = r9.iterator();
    L4:
        if (r11.hasNext() == false) goto L17;
        Member r12 = (Member) r11.next();
        Intrinsics.checkNotNullExpressionValue(r12, "status");
        List<MemberLabel> r13 = r18.member_labels;
        Intrinsics.checkNotNullExpressionValue(r13, "it.member_labels");
        FamilyMemberItemData r14 = x(r12, r13);
        if ((r7 - r14.getActivityTime()) <= 3.1536E7d) goto L9;
        r2.add(r14);
    L15:
        r10.add(r14);
        goto L4
    L9:
        if ((r7 - r14.getActivityTime()) <= 1.5552E7d) goto L12;
        r3.add(r14);
        goto L15
    L12:
        if ((r7 - r14.getActivityTime()) <= 7776000.0d) goto L14;
        r4.add(r14);
        goto L15
    L14:
        r5.add(r14);
        goto L15
    L17:
        if ((!r2.isEmpty()) == false) goto L19;
        String r8 = x0.l(R.string.tips_over_one_year, new Object[]{Integer.valueOf(r2.size())});
        Intrinsics.checkNotNullExpressionValue(r8, "getString(\n             …ize\n                    )");
        r6.add(new com.yy.hiyo.channel.family.c(r8));
        r6.addAll(r2);
    L19:
        f(r3, r6, 6);
        f(r4, r6, 3);
        f(r5, r6, 1);
        return r6;
    }

    private final long i() {
        long r0 = SystemClock.elapsedRealtime() - com.yy.hiyo.proto.r.o().h();
        return com.yy.hiyo.proto.r.o().r() + r0;
    }

    private final HashMap<Long, Integer> l() {
        com.yy.base.event.kvo.list.a<Long> r0 = this.b.getDelList();
        HashMap<Long, Integer> r1 = new HashMap();
        Iterator<Long> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L35;
        Long r3 = r2.next();
        long r6 = com.yy.appbase.account.b.n();
        if (r3 == null) goto L11;
        if (r3.longValue() == r6) goto L4;
    L11:
        Iterator<com.yy.hiyo.channel.family.a> r7 = this.b.getMemberPageData().getTotalList().iterator();
    L13:
        if (r7.hasNext() == false) goto L22;
        com.yy.hiyo.channel.family.a r8 = r7.next();
        com.yy.hiyo.channel.family.a r9 = r8;
        if ((r9 instanceof FamilyMemberItemData) == true) goto L17;
    L19:
        boolean r10 = false;
    L20:
        if (r10 == false) goto L13;
    L23:
        com.yy.hiyo.channel.family.a r11 = r8;
        if ((r11 instanceof FamilyMemberItemData) == true) goto L25;
        m.d("FamilyMemberService", "getDelRoleMap error  uid " + r3, new Object[0]);
        goto L4
    L25:
        FamilyMemberItemData r12 = (FamilyMemberItemData) r11;
        if (r12.getRoleType() == 10) goto L27;
        if (r12.getRoleType() == 5) goto L31;
        m.d("FamilyMemberService", "getDelRoleMap error  uid " + r3 + "  roleType " + r12.getRoleType(), new Object[0]);
        goto L4
    L31:
        Intrinsics.checkNotNullExpressionValue(r3, "uid");
        int r4 = 1;
    L28:
        r1.put(r3, r4);
        goto L4
    L27:
        Intrinsics.checkNotNullExpressionValue(r3, "uid");
        r4 = 5;
        goto L28
    L17:
        if (Intrinsics.c(((FamilyMemberItemData) r9).getUser().uid, r3) == false) goto L19;
        r10 = true;
        goto L20
    L22:
        r8 = null;
        goto L23
    L35:
        if (r0.size() == r1.size()) goto L37;
        m.d("FamilyMemberService", "getDelRoleMap error " + r0, new Object[0]);
    L37:
        return r1;
    }

    private final HashMap<Long, Integer> n() {
        HashMap<Long, Integer> r0 = new HashMap();
        com.yy.base.event.kvo.list.a<Long> r1 = this.b.getAddList();
        Iterator<com.yy.hiyo.channel.family.a> r2 = this.b.getMemberPageData().getTotalList().iterator();
    L4:
        if (r2.hasNext() == false) goto L16;
        com.yy.hiyo.channel.family.a r3 = r2.next();
        if ((r3 instanceof FamilyMemberItemData) == false) goto L4;
        FamilyMemberItemData r4 = (FamilyMemberItemData) r3;
        if (r1.contains(r4.getUser().uid) == true) goto L10;
        if (r4.getRoleType() != 10) goto L4;
        Long r5 = r4.getUser().uid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.user.uid");
        int r6 = 5;
    L15:
        r0.put(r5, r6);
        goto L4
    L10:
        if (r4.getRoleType() != 5) goto L4;
        r5 = r4.getUser().uid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.user.uid");
        r6 = 10;
        goto L15
    L16:
        return r0;
    }

    private final void p(com.yy.hiyo.proto.r.d r5, Page r6) {
        if (r6 != null) goto L4;
        long r0 = 0;
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
    L5:
        r5.d = r0;
        return;
    L4:
        Long r1 = r6.snap;
        Intrinsics.checkNotNullExpressionValue(r1, "serverPage.snap");
        r5.a = r1.longValue();
        Long r2 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r2, "serverPage.offset");
        r5.b = r2.longValue();
        Long r3 = r6.limit;
        Intrinsics.checkNotNullExpressionValue(r3, "serverPage.limit");
        r5.c = r3.longValue();
        Long r7 = r6.total;
        Intrinsics.checkNotNullExpressionValue(r7, "serverPage.total");
        r0 = r7.longValue();
        goto L5
    }

    static /* synthetic */ void q(FamilyMemberService r0, com.yy.hiyo.proto.r.d r1, Page r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r2 = null;
    L5:
        r0.p(r1, r2);
    }

    private final void s() {
        this.b.getDelList().clear();
        this.b.getAddList().clear();
    }

    private final void t(CopyOnWriteArrayList<com.yy.hiyo.channel.family.a> r12, boolean r13) {
        if (r13 == false) goto L22;
        ArrayList r3 = new ArrayList();
        Iterator<T> r14 = r12.iterator();
    L6:
        if (r14.hasNext() == false) goto L39;
        Object r4 = r14.next();
        com.yy.hiyo.channel.family.a r5 = (com.yy.hiyo.channel.family.a) r4;
        if ((r5 instanceof FamilyMemberItemData) == false) goto L19;
        FamilyMemberItemData r6 = (FamilyMemberItemData) r5;
        Long r7 = r6.getUser().uid;
        long r8 = com.yy.appbase.account.b.n();
        if (r7 == null) goto L15;
        if (r7.longValue() == r8) goto L19;
    L15:
        if (r6.getRoleType() != 10) goto L19;
        if (this.b.getAddList().contains(r6.getUser().uid) == true) goto L19;
        boolean r9 = true;
    L20:
        if (r9 == false) goto L6;
        r3.add(r4);
    L19:
        r9 = false;
    L39:
        if (u.O() == false) goto L51;
        com.yy.base.event.kvo.list.a<Long> r15 = b(this).getAddList();
        if (r13 == false) goto L46;
        ArrayList r16 = new ArrayList(r.w(r3, 10));
        Iterator r0 = r3.iterator();
    L44:
        if (r0.hasNext() == false) goto L50;
        r16.add(((FamilyMemberItemData) r0.next()).getUser().uid);
    L50:
        r15.addAll(r16);
        return;
    L46:
        r15.clear();
        r15 = b(this).getAddList();
        r16 = new ArrayList(r.w(r3, 10));
        Iterator r1 = r3.iterator();
    L48:
        if (r1.hasNext() == false) goto L50;
        r16.add(((FamilyMemberItemData) r1.next()).getUser().uid);
        goto L48
    L51:
        u.W(new e(r13, this, r3));
        return;
    L22:
        r3 = new ArrayList();
        Iterator<T> r17 = r12.iterator();
    L24:
        if (r17.hasNext() == false) goto L39;
        Object r10 = r17.next();
        com.yy.hiyo.channel.family.a r11 = (com.yy.hiyo.channel.family.a) r10;
        if ((r11 instanceof FamilyMemberItemData) == false) goto L35;
        FamilyMemberItemData r18 = (FamilyMemberItemData) r11;
        Long r19 = r18.getUser().uid;
        long r20 = com.yy.appbase.account.b.n();
        if (r19 == null) goto L33;
        if (r19.longValue() == r20) goto L35;
    L33:
        if (r18.getRoleType() != 10) goto L35;
        boolean r21 = true;
    L36:
        if (r21 == false) goto L24;
        r3.add(r10);
    L35:
        r21 = false;
        goto L36
    }

    private final void u(String r2, Context r3, HashMap<Long, Integer> r4, String r5, com.yy.appbase.callback.b<HashMap<Long, d1.r>> r6, String r7) {
        d1 r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r2).t3();
        if (r8 == null) goto L6;
        r8.w2(r4, r7, new f(this, r6, r3, r5));
        return;
    }

    static /* synthetic */ void v(FamilyMemberService r7, String r8, Context r9, HashMap r10, String r11, com.yy.appbase.callback.b r12, String r13, int r14, Object r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = "50";
    L5:
        r7.u(r8, r9, r10, r11, r12, r13);
    }

    private final FamilyMemberItemData x(Member r13, List<MemberLabel> r14) {
        UserInfo r1 = r13.uinfo;
        Intrinsics.checkNotNullExpressionValue(r1, "uinfo");
        Long r0 = r13.score;
        Intrinsics.checkNotNullExpressionValue(r0, "score");
        long r2 = r0.longValue();
        Long r3 = r13.next_score;
        Intrinsics.checkNotNullExpressionValue(r3, "next_score");
        long r4 = r3.longValue();
        List<Long> r6 = r13.label_ids;
        Intrinsics.checkNotNullExpressionValue(r6, "label_ids");
        Long r5 = r13.active_time;
        Intrinsics.checkNotNullExpressionValue(r5, "active_time");
        long r7 = r5.longValue();
        Integer r8 = r13.member_role;
        Intrinsics.checkNotNullExpressionValue(r8, "member_role");
        FamilyMemberItemData r10 = new FamilyMemberItemData(r1, r2, r4, r6, r7, r8.intValue());
        r10.setSelected(false);
        List<Long> r9 = r13.label_ids;
        Intrinsics.checkNotNullExpressionValue(r9, "label_ids");
        if ((!r9.isEmpty()) == true) goto L5;
    L20:
        return r10;
    L5:
        if ((!r14.isEmpty()) == false) goto L20;
        ArrayList r11 = new ArrayList();
        List<Long> r15 = r13.label_ids;
        Intrinsics.checkNotNullExpressionValue(r15, "label_ids");
        Iterator<T> r16 = r15.iterator();
    L8:
        if (r16.hasNext() == false) goto L19;
        Long r12 = (Long) r16.next();
        Iterator<T> r17 = r14.iterator();
    L11:
        if (r17.hasNext() == false) goto L15;
        Object r18 = r17.next();
        if (Intrinsics.c(((MemberLabel) r18).id, r12) == false) goto L11;
    L16:
        MemberLabel r19 = (MemberLabel) r18;
        if (r19 == null) goto L8;
        r11.add(r19);
        goto L8
    L15:
        r18 = null;
        goto L16
    L19:
        r10.setLabelList(r11);
        goto L20
    }

    private final void y(com.yy.hiyo.proto.r.d r15, int r16, GetMembersRes r17, boolean r18, boolean r19, com.yy.base.callback.a<n<com.yy.hiyo.channel.family.a>> r20) {
        p(r15, r17.page);
        Long r0 = r17.page.total;
        Intrinsics.checkNotNullExpressionValue(r0, "it.page.total");
        long r6 = r0.longValue();
        Long r1 = r17.page.offset;
        Intrinsics.checkNotNullExpressionValue(r1, "it.page.offset");
        if (r6 <= r1.longValue()) goto L5;
        boolean r8 = true;
    L6:
        n<com.yy.hiyo.channel.family.a> r4 = new n();
        if (r18 == false) goto L9;
        List<com.yy.hiyo.channel.family.a> r7 = h(r17);
    L15:
        if (u.O() == false) goto L34;
        FamilyModuleData r9 = b(this);
        if (r18 == false) goto L19;
        MemberPageData r10 = r9.getInActivityPageData();
    L20:
        if (r19 == true) goto L22;
        r4.h(0);
        r10.getTotalList().clear();
    L23:
        b(this).setLabelList(r17.member_labels);
        FamilyModuleData r2 = b(this);
        Integer r11 = r17.member_role;
        Intrinsics.checkNotNullExpressionValue(r11, "it.member_role");
        r2.setRole(r11.intValue());
        Long r3 = r17.page.total;
        Intrinsics.checkNotNullExpressionValue(r3, "it.page.total");
        r10.setMemberNum(r3.longValue());
        r10.getTotalList().addAll(r7);
        if (r18 == false) goto L26;
    L31:
        r4.g(r8);
        r4.f(r10.getTotalList());
        if (r20 == null) goto L37;
        r20.onResponse(r4);
        return;
    L37:
        return;
    L26:
        if (r16 != 1) goto L31;
        if (u.O() == false) goto L30;
        u.S(new h(this, r10, r19));
        goto L31
    L30:
        d(this, new CopyOnWriteArrayList(r10.getTotalList()), r19);
        goto L31
    L22:
        r4.h(1);
        goto L23
    L19:
        r10 = r9.getMemberPageData();
        goto L20
    L34:
        u.W(new g(r18, this, r19, r4, r17, r7, r16, r8, r20));
        return;
    L9:
        List<Member> r12 = r17.members;
        Intrinsics.checkNotNullExpressionValue(r12, "it.members");
        ArrayList r13 = new ArrayList(r.w(r12, 10));
        Iterator<T> r14 = r12.iterator();
    L11:
        if (r14.hasNext() == false) goto L13;
        Member r110 = (Member) r14.next();
        Intrinsics.checkNotNullExpressionValue(r110, "status");
        List<MemberLabel> r111 = r17.member_labels;
        Intrinsics.checkNotNullExpressionValue(r111, "it.member_labels");
        r13.add(x(r110, r111));
        goto L11
    L13:
        r7 = r13;
        goto L15
    L5:
        r8 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.family.b
    public void Ft(@NotNull String r11, @NotNull Context r12, @NotNull String r13, @NotNull com.yy.appbase.callback.b<HashMap<Long, d1.r>> r14) {
        Intrinsics.checkNotNullParameter(r11, "cid");
        Intrinsics.checkNotNullParameter(r12, "mContext");
        Intrinsics.checkNotNullParameter(r13, "mErrorTips");
        Intrinsics.checkNotNullParameter(r14, "callback");
        v(this, r11, r12, l(), r13, r14, null, 32, null);
    }

    @Override // com.yy.hiyo.channel.family.b
    public void Qa(@NotNull final String r12, @NotNull final com.yy.hiyo.proto.r.d r13, final int r14, int r15, final boolean r16, final boolean r17, @Nullable final com.yy.base.callback.a<n<com.yy.hiyo.channel.family.a>> r18) {
        Intrinsics.checkNotNullParameter(r12, "fid");
        Intrinsics.checkNotNullParameter(r13, "pageManager");
        if (r17 == true) goto L5;
        q(this, r13, null, 1, null);
    L5:
        this.a.c(new GetMembersReq(r12, Integer.valueOf(r15), Boolean.valueOf(r16), com.yy.hiyo.proto.r.z(r13))).a().a(new FamilyMemberService$getMemberReq$1(r16, r12, this, r13, r14, r17, r18)).a(FamilyMemberService$getMemberReq$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.family.b
    public void RN(@NotNull String r8, boolean r9, @Nullable com.yy.base.callback.a<List<FamilyMemberItemData>> r10) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CONTENT);
        if (r8.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L11;
        if (r10 == null) goto L38;
        r10.onResponse(r.m());
        return;
    L38:
        return;
    L11:
        if (u.O() == false) goto L13;
        u.S(new c(r9, this, r8, r10));
        return;
    L13:
        if (r9 == false) goto L15;
        MemberPageData r11 = b(this).getMemberPageData();
    L16:
        com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.family.a> r12 = r11.getTotalList();
        ArrayList r1 = new ArrayList();
        Iterator<com.yy.hiyo.channel.family.a> r13 = r12.iterator();
    L18:
        if (r13.hasNext() == false) goto L28;
        com.yy.hiyo.channel.family.a r3 = r13.next();
        com.yy.hiyo.channel.family.a r4 = r3;
        if ((r4 instanceof FamilyMemberItemData) == false) goto L24;
        String r5 = ((FamilyMemberItemData) r4).getUser().nick;
        Intrinsics.checkNotNullExpressionValue(r5, "it.user.nick");
        if (kotlin.text.h.U(r5, r8, false, 2, null) == false) goto L24;
        boolean r6 = true;
    L25:
        if (r6 == false) goto L18;
        r1.add(r3);
    L24:
        r6 = false;
        goto L25
    L28:
        if (u.O() == false) goto L31;
        if (r10 == null) goto L40;
        r10.onResponse(r1);
        return;
    L40:
        return;
    L31:
        u.W(new d(r10, r1));
        return;
    L15:
        r11 = b(this).getInActivityPageData();
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.family.b
    public void Xp(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r2);
        if (r3 == null) goto L8;
        y r4 = r3.x();
        if (r4 == null) goto L9;
        r4.fb(new b(this));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.family.b
    @NotNull
    public FamilyModuleData getData() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.family.b
    public void p2(int r3, boolean r4, @NotNull FamilyMemberItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        boolean r0 = true;
        if (r3 != 1) goto L5;
        com.yy.base.event.kvo.list.a<Long> r6 = this.b.getAddList();
    L9:
        if (r4 == true) goto L11;
        if (r6 == null) goto L25;
        r6.remove(r5.getUser().uid);
        return;
    L25:
        return;
    L11:
        if (r6 != null) goto L13;
    L15:
        r0 = false;
    L16:
        if (r0 == true) goto L22;
        if (r6 == null) goto L23;
        r6.add(r5.getUser().uid);
        return;
    L23:
        return;
    L22:
        return;
    L13:
        if (r6.contains(r5.getUser().uid) != true) goto L15;
    L5:
        if (r3 == 2) goto L7;
        r6 = null;
        goto L9
    L7:
        r6 = this.b.getDelList();
        goto L9
    }

    @Override // com.yy.hiyo.channel.family.b
    public void tC(@NotNull String r11, @NotNull Context r12, @NotNull String r13, @NotNull com.yy.appbase.callback.b<HashMap<Long, d1.r>> r14) {
        Intrinsics.checkNotNullParameter(r11, "cid");
        Intrinsics.checkNotNullParameter(r12, "mContext");
        Intrinsics.checkNotNullParameter(r13, "mErrorTips");
        Intrinsics.checkNotNullParameter(r14, "callback");
        v(this, r11, r12, n(), r13, r14, null, 32, null);
    }
}
