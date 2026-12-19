package com.yy.hiyo.channel.component.setting.manager;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.o;
import com.yy.hiyo.channel.base.service.s;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.data.p;
import com.yy.hiyo.channel.component.setting.data.q;
import com.yy.hiyo.channel.component.setting.page.z3;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ViewMemberListWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    private final String a;
    private int b;
    private int c;

    @NotNull
    private List<com.yy.hiyo.channel.component.setting.data.i> d;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.viewmodel.j e;

    @NotNull
    private final GroupSettingViewModel f;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ViewMemberListWindow a;
        final /* synthetic */ f b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        a(ViewMemberListWindow r1, f r2, int r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            ViewMemberListWindow r0 = this.a;
            if (r0 == null) goto L8;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.Uc(r2);
            return;
        L9:
            return;
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r17, long r18) {
            Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.DATA);
            if (this.a != null) goto L5;
            return;
        L5:
            if (f.e(this.b) != this.c) goto L88;
            f r2 = this.b;
            f.g(r2, f.f(r2) + r17.size());
            com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r3 == null) goto L14;
            com.yy.hiyo.channel.base.service.j r4 = r3.tm(f.d(this.b));
            if (r4 == null) goto L14;
            o r5 = r4.r3();
            if (r5 == null) goto L14;
            Boolean r6 = r5.o6(f.d(this.b));
        L15:
            int r7 = 2;
            com.yy.base.logger.m.l("ChannelAllMemberManager", "fetchGroupMembersByRole channelId:%s, switchStatus:%s", new Object[]{f.d(this.b), r6});
            f r8 = this.b;
            Iterator<T> r12 = r17.iterator();
        L17:
            if (r12.hasNext() == false) goto L75;
            com.yy.hiyo.channel.component.setting.data.i r13 = (com.yy.hiyo.channel.component.setting.data.i) r12.next();
            if (r6 == null) goto L25;
            ChannelUser r14 = r13.c().a();
            if (r14 == null) goto L25;
            r14.isShowChannelNick = r6.booleanValue();
        L25:
            if (r13.c().a() == null) goto L73;
            Object[] r15 = new Object[r7];
            ChannelUser r16 = r13.c().a();
            Intrinsics.e(r16);
            r15[0] = Long.valueOf(r16.uid);
            ChannelUser r9 = r13.c().a();
            Intrinsics.e(r9);
            r15[1] = Integer.valueOf(r9.title);
            com.yy.base.logger.m.l("ChannelAllMemberManager", "channelUser uid:%s, title:%s", r15);
            com.yy.hiyo.channel.base.l r10 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r10 == null) goto L33;
            com.yy.hiyo.channel.base.service.j r11 = r10.tm(f.d(r8));
            if (r11 == null) goto L33;
            s r19 = r11.V2();
            if (r19 == null) goto L33;
            String r20 = f.d(r8);
            ChannelUser r110 = r13.c().a();
            Intrinsics.e(r110);
            String r21 = r19.xM(r20, r110.title);
        L35:
            if (r.e(r21) == true) goto L73;
            ChannelUser r22 = r13.c().a();
            Intrinsics.e(r22);
            com.yy.base.logger.m.l("ChannelAllMemberManager", "channelUser uid:%s, channelTitle:%s", new Object[]{Long.valueOf(r22.uid), r21});
            ChannelUser r23 = r13.c().a();
            if (r23 == null) goto L40;
            r23.channelTitleName = r21;
        L40:
            com.yy.hiyo.channel.base.l r24 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r24 == null) goto L43;
            com.yy.hiyo.channel.base.service.j r25 = r24.tm(f.d(r8));
        L44:
            if (r25 == null) goto L73;
            s r26 = r25.V2();
            ChannelUser r27 = r13.c().a();
            Intrinsics.e(r27);
            String r28 = r26.xG(r27.title);
            ChannelUser r29 = r13.c().a();
            Intrinsics.e(r29);
            r29.channelTitleBg = r28;
            com.yy.hiyo.channel.base.l r30 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r30 == null) goto L52;
            com.yy.hiyo.channel.base.service.j r31 = r30.tm(f.d(r8));
            if (r31 == null) goto L52;
            o r32 = r31.r3();
            if (r32 == null) goto L52;
            Boolean r33 = r32.I3(f.d(r8));
        L53:
            if (r33 == null) goto L55;
            ChannelUser r34 = r13.c().a();
            Intrinsics.e(r34);
            r34.isShowChannelTitle = r33.booleanValue();
        L55:
            ChannelUser r35 = r13.c().a();
            Intrinsics.e(r35);
            com.yy.base.logger.m.l("ChannelAllMemberManager", "channelUser uid:%s, titleColor:%s, titleSwitch:%s", new Object[]{Long.valueOf(r35.uid), r28, r33});
            UserInfoKS r36 = r13.c().c();
            if (r36 == null) goto L58;
            Long r37 = Long.valueOf(r36.uid);
        L59:
            if (r37 == null) goto L73;
            com.yy.hiyo.channel.base.l r38 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r38 == null) goto L69;
            com.yy.hiyo.channel.base.service.j r39 = r38.tm(f.d(r8));
            if (r39 == null) goto L69;
            d1 r40 = r39.t3();
            if (r40 == null) goto L69;
            if (r40.O(r37.longValue()) != true) goto L69;
            boolean r41 = true;
        L70:
            if (r41 == false) goto L73;
            ChannelUser r42 = r13.c().a();
            Intrinsics.e(r42);
            r42.isShowChannelTitle = false;
        L69:
            r41 = false;
            goto L70
        L58:
            r37 = null;
        L52:
            r33 = null;
            goto L53
        L43:
            r25 = null;
        L33:
            r21 = null;
        L73:
            r7 = 2;
            goto L17
        L75:
            if (this.d == false) goto L77;
            f.b(this.b, this.a, r17, this.c, r18);
        L80:
            f.c(this.b, this.a, r18, this.c);
            f.a(this.b, this.a, r18);
            return;
        L77:
            z3 r1 = this.a.getPage();
            if (r1 == null) goto L80;
            r1.Bc(r17, 9);
        L14:
            r6 = null;
            goto L15
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ViewMemberListWindow a;
        final /* synthetic */ f b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        b(ViewMemberListWindow r1, f r2, String r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void c(ViewMemberListWindow r0, int r1, f r2, long r3, List r5) {
            e(r0, r1, r2, r3, r5);
        }

        private static final void e(ViewMemberListWindow r2, int r3, f r4, long r5, List r7) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            if (r7.isEmpty() == false) goto L5;
            r2.getPage().uc();
            r2.getPage().Oc(x0.k(R.string.no_search_result), 0);
            return;
        L5:
            z3 r0 = r2.getPage();
            Intrinsics.checkNotNullExpressionValue(r7, "it");
            r0.Ic(r7, r3);
            r2.getPage().xc();
            f.a(r4, r2, r5);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            d(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        public void d(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r10, final long r11) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            ViewMemberListWindow r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.getPage().hideNoData();
            final f r1 = this.b;
            String r7 = this.c;
            final ViewMemberListWindow r2 = this.a;
            final int r3 = this.d;
            r1.t(r10, r7, new g(r2, r3, r1, r11));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.base.callback.a c;

        public c(List r1, String r2, com.yy.base.callback.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList r0 = new ArrayList();
            Iterator r1 = this.a.iterator();
        L4:
            if (r1.hasNext() == false) goto L33;
            com.yy.hiyo.channel.component.setting.data.i r2 = (com.yy.hiyo.channel.component.setting.data.i) r1.next();
            ChannelUser r3 = r2.c().a();
            boolean r4 = false;
            if (r3 != null) goto L8;
        L10:
            boolean r5 = false;
        L11:
            String r6 = null;
            if (r5 == false) goto L17;
            ChannelUser r7 = r2.c().a();
            if (r7 == null) goto L16;
            String r8 = r7.remark;
        L18:
            UserInfoKS r9 = r2.c().c();
            if (r9 == null) goto L21;
            r6 = r9.nick;
        L21:
            if (r6 != null) goto L23;
        L25:
            boolean r10 = false;
        L26:
            if (r10 == true) goto L32;
            if (r8 != null) goto L29;
        L31:
            if (r4 == false) goto L4;
        L29:
            if (kotlin.text.h.S(r8, this.b, true) != true) goto L31;
            r4 = true;
        L32:
            r0.add(r2);
            goto L4
        L23:
            if (kotlin.text.h.S(r6, this.b, true) != true) goto L25;
            r10 = true;
            goto L26
        L16:
            r8 = null;
            goto L18
        L17:
            r8 = "";
            goto L18
        L8:
            if (r3.isShowChannelNick != true) goto L10;
            r5 = true;
            goto L11
        L33:
            u.X(new d(this.c, r0), 0);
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
            this.a.onResponse(this.b);
        }
    }

    public f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r2;
        this.b = 15;
        this.d = new ArrayList();
        this.e = new com.yy.hiyo.channel.component.setting.viewmodel.j(r2);
        this.f = new GroupSettingViewModel(r2);
    }

    public static final /* synthetic */ void a(f r0, ViewMemberListWindow r1, long r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void b(f r0, ViewMemberListWindow r1, List r2, int r3, long r4) {
        r0.j(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void c(f r0, ViewMemberListWindow r1, long r2, int r4) {
        r0.k(r1, r2, r4);
    }

    public static final /* synthetic */ String d(f r0) {
        return r0.a;
    }

    public static final /* synthetic */ int e(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ int f(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ void g(f r0, int r1) {
        r0.c = r1;
    }

    private final void i(ViewMemberListWindow r4, long r5) {
        if (r5 < 20) goto L9;
        if (r4 == null) goto L10;
        z3 r6 = r4.getPage();
        if (r6 == null) goto L11;
        r6.hideLoading();
        return;
    L11:
        return;
    L10:
        return;
    }

    private final void j(ViewMemberListWindow r2, List<com.yy.hiyo.channel.component.setting.data.i> r3, int r4, long r5) {
        if (r3.isEmpty() == true) goto L5;
    L10:
        List<IGroupItem<?>> r6 = q(r4, r3, (int) r5);
        if (r2 == null) goto L19;
        z3 r7 = r2.getPage();
        if (r7 == null) goto L20;
        r7.Bc(r6, 9);
        return;
    L20:
        return;
    L19:
        return;
    L5:
        if (r4 >= 5) goto L10;
        if (r2 == null) goto L16;
        z3 r8 = r2.getPage();
        if (r8 == null) goto L17;
        z3.Cc(r8, r3, 0, 2, null);
        return;
    L17:
        return;
    }

    private final void k(ViewMemberListWindow r8, long r9, int r11) {
        if (this.c >= r9) goto L5;
        return;
    L5:
        if (r11 != 5) goto L7;
        if (r8 == null) goto L18;
        z3 r0 = r8.getPage();
        if (r0 == null) goto L18;
        r0.xc();
    L18:
        if (r8 == null) goto L25;
        z3 r1 = r8.getPage();
        if (r1 == null) goto L26;
        r1.hideLoading();
        return;
    L26:
        return;
    L25:
        return;
    L7:
        if (r11 != 10) goto L9;
        this.b = 5;
        this.c = 0;
        int r2 = 5;
    L13:
        m(this, r2, true, r8, false, 8, null);
        return;
    L9:
        if (r11 != 15) goto L27;
        this.b = 10;
        this.c = 0;
        r2 = 10;
        goto L13
    }

    public static /* synthetic */ void m(f r1, int r2, boolean r3, ViewMemberListWindow r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = false;
    L8:
        r1.l(r2, r3, r4, r5);
    }

    private final List<IGroupItem<?>> q(int r10, List<com.yy.hiyo.channel.component.setting.data.i> r11, int r12) {
        if (r10 == 5) goto L9;
        if (r10 == 10) goto L8;
        if (r10 == 15) goto L7;
        int r3 = R.string.title_group_guest;
    L10:
        String r4 = x0.k(r3);
        ArrayList r5 = new ArrayList();
        if (r11.isEmpty() == false) goto L15;
        if (this.f.B() > 5) goto L15;
    L20:
        if (r10 == 10) goto L22;
    L24:
        if (r10 == 5) goto L26;
    L28:
        r5.addAll(r11);
        return r5;
    L26:
        if (this.f.B() < 5) goto L28;
        String r0 = x0.k(R.string.title_channel_add_new_member);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string\n     …e_channel_add_new_member)");
        r5.add(new com.yy.hiyo.channel.component.setting.data.b(r0, false, 2, null));
        goto L28
    L22:
        if (this.f.B() != 15) goto L24;
        String r1 = x0.k(R.string.title_channel_add_new_master);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_channel_add_new_master)");
        r5.add(new com.yy.hiyo.channel.component.setting.data.a(r1, false, 2, null));
    L15:
        if (r10 != 10) goto L17;
        Intrinsics.checkNotNullExpressionValue(r4, "title");
        IGroupItem r7 = new q(new com.yy.hiyo.channel.component.setting.data.o(r4, r12, r10, true));
    L18:
        r5.add(0, r7);
        goto L20
    L17:
        Intrinsics.checkNotNullExpressionValue(r4, "title");
        r7 = new p(new com.yy.hiyo.channel.component.setting.data.o(r4, r12, r10, false));
        goto L18
    L7:
        r3 = R.string.title_channel_owner;
        goto L10
    L8:
        r3 = R.string.title_manage_administrator;
        goto L10
    L9:
        r3 = R.string.title_channel_member;
        goto L10
    }

    public final void h(@NotNull com.yy.hiyo.channel.component.setting.data.i r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.d.add(r2);
    }

    public final void l(int r7, boolean r8, @Nullable ViewMemberListWindow r9, boolean r10) {
        this.e.l(r7, 20, this.c, true, new a(r9, this, r7, r8));
    }

    public final void n(@NotNull String r3, @Nullable ViewMemberListWindow r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "searchKey");
        this.e.j(Integer.MAX_VALUE, 0, new b(r4, this, r3, r5));
    }

    public final int o() {
        return this.b;
    }

    @NotNull
    public final List<com.yy.hiyo.channel.component.setting.data.i> p() {
        return this.d;
    }

    public final void r(@NotNull com.yy.hiyo.channel.component.setting.data.i r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.d.remove(r2);
    }

    public final void s() {
        this.b = 15;
        this.c = 0;
    }

    public final void t(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r3, @NotNull String r4, @NotNull com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "searchKey");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(r3, r4, r5), 0, r0.a());
    }
}
