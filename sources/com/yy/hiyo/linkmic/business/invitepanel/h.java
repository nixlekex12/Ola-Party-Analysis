package com.yy.hiyo.linkmic.business.invitepanel;

import androidx.lifecycle.LiveData;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.linkmic.LinkMicMvpContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.linkmic.data.model.b a;

    @NotNull
    private final String b;

    @NotNull
    private final c c;

    @NotNull
    private final LinkMicMvpContext d;

    @NotNull
    private final Map<String, List<com.yy.hiyo.linkmic.data.entity.f>> e;

    @NotNull
    private final a0 f;

    @Nullable
    private com.yy.hiyo.linkmic.data.entity.e g;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public h(@NotNull LinkMicMvpContext r3, @NotNull final a0 r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "linkMicTabHelper");
        Intrinsics.checkNotNullParameter(r5, "linkMicPanelPresenter");
        com.yy.hiyo.linkmic.data.model.b r0 = r3.h();
        this.a = r0;
        this.b = r3.g();
        this.c = r5;
        this.d = r3;
        this.e = new LinkedHashMap();
        this.f = r4;
        r0.e().j(r3, new d(this));
        r0.u().j(r3, new e(this));
        r0.c().j(r3, new f(this, r4));
    }

    public static /* synthetic */ void a(h r0, a0 r1, com.yy.hiyo.linkmic.data.entity.e r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void b(h r0, com.yy.hiyo.linkmic.data.entity.d r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(h r0, String r1, List r2, com.yy.hiyo.linkmic.data.entity.i r3) {
        n(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(h r0, com.yy.hiyo.linkmic.data.entity.g r1) {
        f(r0, r1);
    }

    private static final void e(h r12, com.yy.hiyo.linkmic.data.entity.d r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        com.yy.base.logger.m.l("FTLinkMic.LinkMicInviteDataManager", "getJoinMicOperationData " + r13, new Object[0]);
        if (r12.h == false) goto L5;
        String r0 = "1";
    L7:
        if (r13.a() == false) goto L9;
        r12.o(r13.b(), r0);
    L14:
        r12.t(r0);
        return;
    L9:
        UserInfoKS r4 = r13.d();
        if (r4 == null) goto L14;
        List<com.yy.hiyo.linkmic.data.entity.f> r2 = r12.e.get(r0);
        if (r2 == null) goto L14;
        r12.h(r2, kotlin.collections.r.r(new com.yy.hiyo.linkmic.data.entity.f[]{new com.yy.hiyo.linkmic.data.entity.f(r4, true, r13.c(), null, 8, null)}), r0);
        goto L14
    L5:
        r0 = "3";
        goto L7
    }

    private static final void f(h r12, com.yy.hiyo.linkmic.data.entity.g r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        com.yy.base.logger.m.l("FTLinkMic.LinkMicInviteDataManager", "getOnlineOperationData " + r13, new Object[0]);
        if (r13.c() == false) goto L5;
        r12.o(r13.b().uid, "2");
    L8:
        r12.t("2");
        return;
    L5:
        UserInfoKS r4 = r13.b();
        List<com.yy.hiyo.linkmic.data.entity.f> r0 = r12.e.get("2");
        if (r0 == null) goto L8;
        r12.h(r0, kotlin.collections.r.r(new com.yy.hiyo.linkmic.data.entity.f[]{new com.yy.hiyo.linkmic.data.entity.f(r4, true, r13.a(), null, 8, null)}), "2");
        goto L8
    }

    private static final void g(h r5, a0 r6, com.yy.hiyo.linkmic.data.entity.e r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$linkMicTabHelper");
        if (r7 != null) goto L6;
        com.yy.base.logger.m.l("FTLinkMic.LinkMicInviteDataManager", "observe LinkMicStatusData:" + r7 + " return", new Object[0]);
        return;
    L6:
        r5.g = r7;
        List<com.yy.hiyo.linkmic.data.entity.f> r1 = r5.e.get("2");
        if (r1 == null) goto L12;
        Iterator<T> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L12;
        ((com.yy.hiyo.linkmic.data.entity.f) r2.next()).e(r7);
    L12:
        LinkMicInviteTab r8 = r6.c().get("2");
        if (r8 == null) goto L17;
        me.drakeet.multitype.f r9 = r8.getMyAdapter();
        if (r9 == null) goto L17;
        r9.notifyDataSetChanged();
    L17:
        Long r10 = r7.c();
        long r3 = com.yy.appbase.account.b.n();
        if (r10 != null) goto L21;
    L22:
        Long r11 = r7.f();
        long r4 = com.yy.appbase.account.b.n();
        if (r11 != null) goto L26;
        return;
    L26:
        if (r11.longValue() == r4) goto L28;
        return;
    L28:
        if (r5.k() == false) goto L33;
        r5.c.s1(false);
        return;
    L33:
        return;
    L21:
        if (r10.longValue() == r3) goto L28;
        goto L22
    }

    private final void h(List<com.yy.hiyo.linkmic.data.entity.f> r7, List<com.yy.hiyo.linkmic.data.entity.f> r8, String r9) {
        r7.size();
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L17;
        com.yy.hiyo.linkmic.data.entity.f r0 = (com.yy.hiyo.linkmic.data.entity.f) r10.next();
        if (j(r7, r0.c().uid) == true) goto L4;
        if (Intrinsics.c(r9, "2") == true) goto L10;
    L15:
        boolean r1 = true;
    L16:
        r0.f(r1);
        r0.e(this.g);
        r7.add(r0);
        s(r9, r0.c().uid, false);
        goto L4
    L10:
        if (Intrinsics.c(r9, "2") == true) goto L12;
    L14:
        r1 = false;
        goto L16
    L12:
        if (j(this.e.get("1"), r0.c().uid) == true) goto L14;
    L17:
        LinkMicInviteTab r11 = this.f.c().get(r9);
        if (r11 == null) goto L28;
        me.drakeet.multitype.f r12 = r11.getMyAdapter();
        if (r12 == null) goto L29;
        r12.notifyDataSetChanged();
        return;
    L29:
        return;
    }

    private final LiveData<com.yy.hiyo.linkmic.data.entity.i> i(String r2) {
        switch(r2.hashCode()) {
            case 49: goto L14;
            case 50: goto L9;
            case 51: goto L6;
            default: goto L20;
        };
    L20:
        return null;
    L6:
        if (r2.equals("3") == true) goto L17;
        return null;
    L17:
        return this.a.w();
    L9:
        if (r2.equals("2") == true) goto L12;
        return null;
    L12:
        return this.a.y();
    L14:
        if (r2.equals("1") == true) goto L17;
        return null;
    }

    private final boolean j(List<com.yy.hiyo.linkmic.data.entity.f> r4, long r5) {
        if (r4 == null) goto L10;
        Iterator<T> r6 = r4.iterator();
    L5:
        if (r6.hasNext() == false) goto L15;
        if (((com.yy.hiyo.linkmic.data.entity.f) r6.next()).c().uid != r5) goto L5;
        return true;
    L15:
        return false;
    L10:
        return false;
    }

    private static final void n(h r1, String r2, List r3, com.yy.hiyo.linkmic.data.entity.i r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$tabType");
        Intrinsics.checkNotNullParameter(r3, "$list");
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r1.q(r4, r2, r3);
    }

    private final void q(com.yy.hiyo.linkmic.data.entity.i r8, String r9, List<com.yy.hiyo.linkmic.data.entity.f> r10) {
        LinkMicInviteTab r0 = this.f.c().get(r9);
        if (r0 == null) goto L6;
        r0.V3();
    L6:
        if (r8.c() == false) goto L25;
        r10.clear();
        Iterator<T> r1 = r8.b().iterator();
    L9:
        if (r1.hasNext() == false) goto L20;
        com.yy.hiyo.linkmic.data.entity.f r2 = (com.yy.hiyo.linkmic.data.entity.f) r1.next();
        if (Intrinsics.c(r9, "2") == true) goto L13;
    L18:
        boolean r3 = true;
    L19:
        r2.f(r3);
        r2.e(this.g);
        s(r9, r2.c().uid, false);
        goto L9
    L13:
        if (Intrinsics.c(r9, "2") == true) goto L15;
    L17:
        r3 = false;
        goto L19
    L15:
        if (j(this.e.get("1"), r2.c().uid) == true) goto L17;
    L20:
        r10.addAll(r8.b());
        LinkMicInviteTab r11 = this.f.c().get(r9);
        if (r11 == null) goto L26;
        me.drakeet.multitype.f r12 = r11.getMyAdapter();
        if (r12 == null) goto L26;
        r12.notifyDataSetChanged();
    L26:
        LinkMicInviteTab r13 = this.f.c().get(r9);
        if (r13 == null) goto L29;
        r13.setHasMore(r8.a());
    L29:
        t(r9);
        if (Intrinsics.c(r9, "3") == false) goto L38;
        LinkMicInviteTab r14 = this.f.c().get(r9);
        if (r14 == null) goto L39;
        r14.f4();
        return;
    L39:
        return;
    L38:
        return;
    L25:
        h(r10, r8.b(), r9);
        goto L26
    }

    private final void s(String r8, long r9, boolean r11) {
        if (Intrinsics.c(r8, "1") == false) goto L20;
        List<com.yy.hiyo.linkmic.data.entity.f> r10 = this.e.get("2");
        if (r10 == null) goto L26;
        int r1 = 0;
        Iterator<T> r12 = r10.iterator();
    L8:
        if (r12.hasNext() == false) goto L27;
        Object r2 = r12.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        com.yy.hiyo.linkmic.data.entity.f r4 = (com.yy.hiyo.linkmic.data.entity.f) r2;
        if (r4.c().uid != r9) goto L19;
        r4.f(r11);
        LinkMicInviteTab r5 = this.f.c().get("2");
        if (r5 == null) goto L19;
        me.drakeet.multitype.f r6 = r5.getMyAdapter();
        if (r6 == null) goto L19;
        r6.notifyItemRangeChanged(r1, 1);
    L19:
        r1 = r3;
        goto L8
    L27:
        return;
    L26:
        return;
    }

    private final void t(String r5) {
        if (Intrinsics.c(r5, "3") == false) goto L7;
        LinkMicInviteTab r0 = this.f.c().get(r5);
        if (r0 == null) goto L7;
        r0.Q3(j(this.e.get(r5), com.yy.appbase.account.b.n()));
    L7:
        boolean r1 = true;
        if (Intrinsics.c(r5, "1") == false) goto L17;
        c r2 = this.c;
        List<com.yy.hiyo.linkmic.data.entity.f> r3 = this.e.get(r5);
        if (r3 == null) goto L12;
        int r4 = r3.size();
    L13:
        if (r4 > 0) goto L15;
        boolean r6 = true;
    L16:
        r2.m1(r6);
        goto L17
    L15:
        r6 = false;
        goto L16
    L12:
        r4 = 0;
    L17:
        LinkMicInviteTab r7 = this.f.c().get(r5);
        if (r7 == null) goto L28;
        List<com.yy.hiyo.linkmic.data.entity.f> r8 = this.e.get(r5);
        if (r8 == null) goto L22;
        int r9 = r8.size();
    L23:
        if (r9 <= 0) goto L26;
        r1 = false;
    L26:
        r7.l4(r1);
        return;
    L22:
        r9 = 0;
        goto L23
    }

    public final boolean k() {
        com.yy.hiyo.linkmic.data.entity.e r0 = this.g;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public final void l(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "type");
        switch(r4.hashCode()) {
            case 49: goto L13;
            case 50: goto L9;
            case 51: goto L6;
            default: goto L25;
        };
    L25:
        return;
    L6:
        if (r4.equals("3") == false) goto L23;
    L15:
        com.yy.hiyo.linkmic.data.model.b r0 = this.a;
        String r1 = this.b;
        int r2 = 0;
        if (r5 == true) goto L21;
        List<com.yy.hiyo.linkmic.data.entity.f> r6 = this.e.get(r4);
        if (r6 == null) goto L21;
        r2 = r6.size();
    L21:
        r0.h(r1, r2);
        return;
    L23:
        return;
    L9:
        if (r4.equals("2") == false) goto L26;
        this.a.o(this.b, r5);
        return;
    L26:
        return;
    L13:
        if (r4.equals("1") == true) goto L15;
    }

    public final void m(@NotNull final String r4, @NotNull final List<com.yy.hiyo.linkmic.data.entity.f> r5) {
        Intrinsics.checkNotNullParameter(r4, "tabType");
        Intrinsics.checkNotNullParameter(r5, "list");
        this.e.put(r4, r5);
        LiveData<com.yy.hiyo.linkmic.data.entity.i> r0 = i(r4);
        if (r0 == null) goto L6;
        r0.j(this.d, new g(this, r4, r5));
        return;
    }

    public final void o(long r9, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "tabType");
        List<com.yy.hiyo.linkmic.data.entity.f> r0 = this.e.get(r11);
        if (r0 == null) goto L14;
        int r2 = 0;
        Iterator<T> r1 = r0.iterator();
        int r3 = -1;
    L6:
        if (r1.hasNext() == false) goto L15;
        Object r4 = r1.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        if (((com.yy.hiyo.linkmic.data.entity.f) r4).c().uid != r9) goto L13;
        r3 = r2;
    L13:
        r2 = r5;
    L15:
        if (r3 == (-1)) goto L29;
        List<com.yy.hiyo.linkmic.data.entity.f> r6 = this.e.get(r11);
        if (r6 == null) goto L19;
        com.yy.hiyo.linkmic.data.entity.f r7 = r6.remove(r3);
    L19:
        LinkMicInviteTab r8 = this.f.c().get(r11);
        if (r8 == null) goto L24;
        me.drakeet.multitype.f r10 = r8.getMyAdapter();
        if (r10 == null) goto L24;
        r10.notifyItemRemoved(r3);
    L24:
        s(r11, r9, true);
        return;
    L29:
        return;
    L14:
        r3 = -1;
        goto L15
    }

    public final void p() {
        this.h = false;
        this.e.clear();
    }

    public final void r(boolean r1) {
        this.h = r1;
    }
}
