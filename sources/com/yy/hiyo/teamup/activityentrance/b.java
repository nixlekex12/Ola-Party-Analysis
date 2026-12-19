package com.yy.hiyo.teamup.activityentrance;

import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.callback.k;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Req;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Rsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    @Nullable
    private static GetActivityBannerInfoV2Rsp b;
    private static boolean c;
    private static boolean d;
    private static boolean e;

    @NotNull
    private static List<WeakReference<TeamUpWelfareCenterEntranceView>> f;

    @Nullable
    private static String g;

    @Nullable
    private static Integer h;

    @SourceDebugExtension
    public static final class a extends k<GetActivityBannerInfoV2Rsp> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetActivityBannerInfoV2Rsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            b.a.p(false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetActivityBannerInfoV2Rsp) r1, r2, r4);
        }

        public void x(@NotNull GetActivityBannerInfoV2Rsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            b r4 = b.a;
            r4.m(r2);
            boolean r6 = false;
            r4.p(false);
            if (b.b(r4) == false) goto L12;
            Iterator<T> r7 = r4.e().iterator();
        L6:
            if (r7.hasNext() == false) goto L10;
            TeamUpWelfareCenterEntranceView r8 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r7.next()).get();
            if (r8 == null) goto L6;
            r8.c0();
            r8.d0();
            goto L6
        L10:
            b r9 = b.a;
            r9.o(true);
        L11:
            r9.n(true);
        L33:
            b r10 = b.a;
            if (r10.d() == false) goto L52;
            r10.j();
            return;
        L52:
            return;
        L12:
            GetActivityBannerInfoV2Rsp r11 = r4.c();
            if (r11 == null) goto L19;
            List<ActivityBannerInfo> r12 = r11.infos;
            if (r12 == null) goto L19;
            if (r12.size() != 0) goto L19;
            r6 = true;
        L19:
            if (r6 == false) goto L26;
            Iterator<T> r13 = r4.e().iterator();
        L22:
            if (r13.hasNext() == false) goto L33;
            TeamUpWelfareCenterEntranceView r14 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r13.next()).get();
            if (r14 == null) goto L22;
            r14.Y();
            goto L22
        L26:
            Iterator<T> r15 = r4.e().iterator();
        L28:
            if (r15.hasNext() == false) goto L32;
            TeamUpWelfareCenterEntranceView r16 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r15.next()).get();
            if (r16 == null) goto L28;
            r16.c0();
            r16.b0();
            goto L28
        L32:
            r9 = b.a;
            goto L11
        }
    }

    static {
        a = new b();
        f = new ArrayList();
    }

    private b() {
    }

    public static /* synthetic */ int a(ActivityBannerInfo r0, ActivityBannerInfo r1) {
        return g(r0, r1);
    }

    public static final /* synthetic */ boolean b(b r0) {
        return r0.f();
    }

    private final boolean f() {
        ArrayList r0 = new ArrayList();
        GetActivityBannerInfoV2Rsp r1 = b;
        boolean r2 = false;
        if (r1 == null) goto L13;
        List<ActivityBannerInfo> r3 = r1.infos;
        if (r3 == null) goto L13;
        Iterator<T> r4 = r3.iterator();
        boolean r5 = false;
    L8:
        if (r4.hasNext() == false) goto L12;
        ActivityBannerInfo r6 = (ActivityBannerInfo) r4.next();
        if (d1.g("gang_up_activity_prefix" + r6.id, false) == true) goto L8;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        r0.add(r6);
        r5 = true;
        goto L8
    L12:
        r2 = r5;
    L13:
        r.z(r0, new com.yy.hiyo.teamup.activityentrance.a());
        ActivityBannerInfo r7 = (ActivityBannerInfo) r.j0(r0);
        if (r7 == null) goto L16;
        g = r7.link_url;
        h = r7.id;
    L16:
        return r2;
    }

    private static final int g(ActivityBannerInfo r1, ActivityBannerInfo r2) {
        Integer r3 = r1.id;
        Intrinsics.checkNotNullExpressionValue(r3, "o1.id");
        int r4 = r3.intValue();
        Integer r5 = r2.id;
        Intrinsics.checkNotNullExpressionValue(r5, "o2.id");
        if (r4 >= r5.intValue()) goto L5;
        return 1;
    L5:
        return -1;
    }

    private final void q() {
        Iterator<T> r0 = f.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        TeamUpWelfareCenterEntranceView r1 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.d0();
        goto L4
    }

    private final void r() {
        Iterator<T> r0 = f.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        TeamUpWelfareCenterEntranceView r1 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.b0();
        goto L4
    }

    @Nullable
    public final GetActivityBannerInfoV2Rsp c() {
        return b;
    }

    public final boolean d() {
        return e;
    }

    @NotNull
    public final List<WeakReference<TeamUpWelfareCenterEntranceView>> e() {
        return f;
    }

    public final void h(@NotNull com.yy.hiyo.teamup.list.base.a.InterfaceC2350a r4) {
        Intrinsics.checkNotNullParameter(r4, "entranceView");
        TeamUpWelfareCenterEntranceView r5 = (TeamUpWelfareCenterEntranceView) r4;
        Iterator<T> r0 = f.iterator();
        boolean r1 = false;
    L4:
        if (r0.hasNext() == false) goto L10;
        TeamUpWelfareCenterEntranceView r2 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r0.next()).get();
        if (r2 == null) goto L4;
        if (Intrinsics.c(r5, r2) == false) goto L4;
        r1 = true;
        goto L4
    L10:
        if (r1 == true) goto L20;
        f.add(new WeakReference(r5));
        return;
    }

    public final void i(@NotNull com.yy.hiyo.teamup.list.base.a.InterfaceC2350a r8) {
        Intrinsics.checkNotNullParameter(r8, "entranceView");
        TeamUpWelfareCenterEntranceView r9 = (TeamUpWelfareCenterEntranceView) r8;
        Iterator<T> r0 = f.iterator();
        boolean r1 = false;
        int r3 = -1;
        int r4 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        Object r5 = r0.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L8;
        r.v();
    L8:
        TeamUpWelfareCenterEntranceView r7 = (TeamUpWelfareCenterEntranceView) ((WeakReference) r5).get();
        if (r7 == null) goto L13;
        if (Intrinsics.c(r9, r7) == false) goto L13;
        r3 = r4;
    L13:
        r4 = r6;
        goto L4
    L15:
        if (r3 == (-1)) goto L17;
        r1 = true;
    L17:
        if (r1 != true) goto L24;
        f.remove(r3);
        return;
    }

    public final void j() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "home_welfare_center_enter_show");
        if (d == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("if_svga", r1));
        return;
    L5:
        r1 = "0";
        goto L6
    }

    public final void k() {
        if (b == null) goto L5;
        return;
    L5:
        if (c == true) goto L9;
        c = true;
        GetActivityBannerInfoV2Req.Builder r1 = new GetActivityBannerInfoV2Req.Builder();
        r1.sequence = System.currentTimeMillis();
        r1.location = 25;
        r1.multi_infos = true;
        r1.app_filter_time = true;
        GetActivityBannerInfoV2Req r0 = r1.build();
        com.yy.hiyo.proto.r.o().M(r0, new a());
        return;
    }

    public final void l() {
        if (d == false) goto L5;
        q();
        return;
    L5:
        r();
    }

    public final void m(@Nullable GetActivityBannerInfoV2Rsp r1) {
        b = r1;
    }

    public final void n(boolean r1) {
        e = r1;
    }

    public final void o(boolean r1) {
        d = r1;
    }

    public final void p(boolean r1) {
        c = r1;
    }
}
