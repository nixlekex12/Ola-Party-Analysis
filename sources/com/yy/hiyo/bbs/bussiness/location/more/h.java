package com.yy.hiyo.bbs.bussiness.location.more;

import android.content.Context;
import android.os.Message;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.bbs.bussiness.location.more.a {
    private boolean b;

    @NotNull
    private String c;

    @Nullable
    private LocationMoreWindow d;
    private LocationMoreVM f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r5) {
            Intrinsics.checkNotNullParameter(r5, "permission");
            h.IO(this.a, false);
            LocationMoreVM r6 = h.DO(this.a);
            if (r6 != null) goto L5;
            Intrinsics.x("locationMoreVM");
            r6 = null;
        L5:
            r6.k(h.CO(this.a), h.FO(this.a), h.EO(this.a), false);
            LocationMoreWindow r7 = h.GO(this.a);
            if (r7 == null) goto L9;
            String r0 = x0.k(R.string.title_tag_city_no_permission);
            Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_tag_city_no_permission)");
            r7.Sc(r0);
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r5) {
            Intrinsics.checkNotNullParameter(r5, "permission");
            if (com.yy.location.d.f(false) == null) goto L7;
            h.IO(this.a, true);
            h r0 = this.a;
            com.yy.location.e r6 = com.yy.location.d.f(false);
            Intrinsics.e(r6);
            String r7 = r6.a();
            Intrinsics.checkNotNullExpressionValue(r7, "getLocationInfo(false)!!.city");
            h.HO(r0, r7);
            LocationMoreWindow r8 = h.GO(this.a);
            if (r8 == null) goto L7;
            r8.Oc(h.CO(this.a));
        L7:
            LocationMoreVM r9 = h.DO(this.a);
            if (r9 != null) goto L10;
            Intrinsics.x("locationMoreVM");
            r9 = null;
        L10:
            r9.k(h.CO(this.a), h.FO(this.a), h.EO(this.a), true);
        }
    }

    public h(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.c = "";
        this.i = true;
        this.j = true;
    }

    public static /* synthetic */ void AO(h r0, Integer r1) {
        MO(r0, r1);
    }

    public static /* synthetic */ void BO(h r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        JO(r0, r1);
    }

    public static final /* synthetic */ String CO(h r0) {
        return r0.c;
    }

    public static final /* synthetic */ LocationMoreVM DO(h r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean EO(h r0) {
        return r0.h;
    }

    public static final /* synthetic */ int FO(h r0) {
        return r0.g;
    }

    public static final /* synthetic */ LocationMoreWindow GO(h r0) {
        return r0.d;
    }

    public static final /* synthetic */ void HO(h r0, String r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void IO(h r0, boolean r1) {
        r0.i = r1;
    }

    private static final void JO(h r2, final com.yy.hiyo.bbs.bussiness.tag.bean.u r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L14;
        final LocationMoreWindow r0 = r2.d;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r3.a().isEmpty() == false) goto L10;
        r0.showNoData();
        return;
    L10:
        if (r2.b == true) goto L12;
        com.yy.base.taskexecutor.u.X(new f(r0, r3), 200);
        return;
    L12:
        r0.Kc(r3.a(), r3.b().e());
        return;
    }

    private static final void KO(LocationMoreWindow r1, com.yy.hiyo.bbs.bussiness.tag.bean.u r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r2, "$pageData");
        r1.Kc(r2.a(), r2.b().e());
    }

    private static final void LO(h r1, com.yy.hiyo.bbs.bussiness.tag.bean.u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        LocationMoreWindow r3 = r1.d;
        if (r3 == null) goto L9;
        r3.Jc(r2.a(), r2.b().e());
        return;
    L9:
        return;
    }

    private static final void MO(h r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r0 = ECode.E_CODE_TAG_NOT_EXIST.getValue();
        if (r2 != null) goto L6;
    L10:
        LocationMoreWindow r3 = r1.d;
        if (r3 == null) goto L16;
        LocationMoreWindow.Nc(r3, null, 1, null);
        return;
    L16:
        return;
    L6:
        if (r2.intValue() != r0) goto L10;
        LocationMoreWindow r4 = r1.d;
        if (r4 == null) goto L14;
        String r5 = x0.k(R.string.tips_tag_not_exist);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_tag_not_exist)");
        r4.Mc(r5);
        return;
    }

    private static final void NO(h r3, String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$cid");
        com.yy.framework.core.ui.dialog.frame.h r6 = r3.mDialogLinkManager;
        if (r6 == null) goto L6;
        r6.a();
        EnterParam r7 = EnterParam.of(r4).Z(LocationRequest.PRIORITY_NO_POWER).a0(new EntryInfo(FirstEntType.FRIENDS, "7", "4")).y0(r5).V();
        c0 r8 = ServiceManagerProxy.d();
        Intrinsics.e(r8);
        ((com.yy.hiyo.channel.base.t) r8.U(com.yy.hiyo.channel.base.t.class)).zd(r7);
        return;
    }

    private final void OO(String r8) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_list_show").p("nearby_show_source", "1").p("location_name", this.c));
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        com.yy.hiyo.mvp.base.h r4 = vO();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext");
        LocationMoreWindow r0 = new LocationMoreWindow(r2, this, r4, r8, this);
        this.d = r0;
        this.mWindowMgr.r(r0, true);
    }

    public static /* synthetic */ void xO(h r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        LO(r0, r1);
    }

    public static /* synthetic */ void yO(h r0, String r1, long r2) {
        NO(r0, r1, r2);
    }

    public static /* synthetic */ void zO(LocationMoreWindow r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        KO(r0, r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.a
    public void Al(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(0);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.a
    public void HD() {
        LocationMoreVM r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("locationMoreVM");
        r0 = null;
    L5:
        r0.o(this.c, this.g, this.h, this.i);
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.a
    public void Vg() {
        LocationMoreVM r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("locationMoreVM");
        r0 = null;
    L5:
        r0.k(this.c, this.g, this.h, this.i);
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.a
    public void gs(final long r4, @NotNull final String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "header");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_enter_channel_click").p("other_uid", String.valueOf(r4)).p("token", "").p("room_id", r6));
        this.mDialogLinkManager.x(new com.yy.hiyo.channel.dialog.a(r4, r6, r7));
        com.yy.base.taskexecutor.u.X(new g(this, r6, r4), 3000);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L39;
        this.g = 0;
        this.h = false;
        if (r6.getData() != null) goto L12;
        return;
    L12:
        if (r6.getData().containsKey("city") == false) goto L41;
        String r3 = r6.getData().getString("city");
        if (r6.getData().containsKey("isFromList") == false) goto L16;
        this.j = r6.getData().getBoolean("isFromList");
    L16:
        com.yy.base.logger.m.l("LocationMoreController", "open LocationMoreController, city:%s, isFromList:%s", new Object[]{r3, Boolean.valueOf(this.j)});
        if (r3 == null) goto L20;
        this.c = r3;
    L20:
        if (this.j == true) goto L22;
    L27:
        if (r3 == null) goto L29;
        OO(r3);
    L29:
        LocationMoreWindow r7 = this.d;
        if (r7 == null) goto L32;
        r7.showLoading();
    L32:
        LocationMoreVM r8 = new LocationMoreVM();
        if (r3 == null) goto L35;
        r8.p(r3);
    L35:
        r8.l().j(vO().G2(), new c(this));
        r8.j().j(vO().G2(), new d(this));
        r8.i().j(vO().G2(), new e(this));
        this.f = r8;
        if (r3 == null) goto L42;
        r8.k(r3, this.g, this.h, this.i);
        return;
    L42:
        return;
    L22:
        if (com.yy.location.d.d() == true) goto L24;
        com.yy.appbase.permission.helper.e.H(getContext(), new a(this), true);
        goto L27
    L24:
        if (com.yy.location.d.f(false) == null) goto L27;
        com.yy.location.e r9 = com.yy.location.d.f(false);
        Intrinsics.e(r9);
        String r10 = r9.a();
        Intrinsics.checkNotNullExpressionValue(r10, "getLocationInfo(false)!!.city");
        this.c = r10;
        goto L27
    L41:
        return;
    L39:
        return;
    L5:
        if (r6.what != com.yy.appbase.a.C0726a.k) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.a
    public void onBack() {
        this.mWindowMgr.p(false, this.d);
        this.d = null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.a
    public void q2(int r4, boolean r5) {
        this.g = r4;
        this.h = r5;
        LocationMoreVM r6 = this.f;
        if (r6 != null) goto L5;
        Intrinsics.x("locationMoreVM");
        r6 = null;
    L5:
        r6.k(this.c, this.g, this.h, this.i);
    }
}
