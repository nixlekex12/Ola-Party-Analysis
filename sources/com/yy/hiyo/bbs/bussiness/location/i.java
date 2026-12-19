package com.yy.hiyo.bbs.bussiness.location;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends r implements com.yy.hiyo.bbs.bussiness.location.a {

    @NotNull
    private final String b;

    @Nullable
    private LocationDetailWindow c;

    @Nullable
    private LocationDetailPageVM d;
    private boolean f;

    @NotNull
    private String g;
    private boolean h;

    @NotNull
    private String i;
    private boolean j;

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            i.IO(this.a, false);
            LocationDetailPageVM r4 = i.FO(this.a);
            if (r4 == null) goto L6;
            r4.p(i.EO(this.a), false);
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r5) {
            Intrinsics.checkNotNullParameter(r5, "permission");
            if (com.yy.location.d.f(false) == null) goto L10;
            i.IO(this.a, true);
            i r0 = this.a;
            com.yy.location.e r2 = com.yy.location.d.f(false);
            Intrinsics.e(r2);
            String r3 = r2.a();
            Intrinsics.checkNotNullExpressionValue(r3, "getLocationInfo(false)!!.city");
            i.HO(r0, r3);
            LocationDetailWindow r1 = i.GO(this.a);
            if (r1 == null) goto L7;
            r1.ad(i.EO(this.a));
        L7:
            LocationDetailWindow r4 = i.GO(this.a);
            if (r4 == null) goto L10;
            r4.Tc(false);
        L10:
            LocationDetailPageVM r6 = i.FO(this.a);
            if (r6 == null) goto L14;
            r6.p(i.EO(this.a), true);
            return;
        }
    }

    public i(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.b = "LocationDetailController";
        this.g = "";
        this.h = true;
        this.i = "";
    }

    public static /* synthetic */ void AO(i r0, u r1) {
        NO(r0, r1);
    }

    public static /* synthetic */ void BO(i r0, com.yy.hiyo.bbs.bussiness.tag.bean.r r1) {
        JO(r0, r1);
    }

    public static /* synthetic */ void CO(i r0, Integer r1) {
        OO(r0, r1);
    }

    public static /* synthetic */ void DO(i r0, String r1) {
        KO(r0, r1);
    }

    public static final /* synthetic */ String EO(i r0) {
        return r0.g;
    }

    public static final /* synthetic */ LocationDetailPageVM FO(i r0) {
        return r0.d;
    }

    public static final /* synthetic */ LocationDetailWindow GO(i r0) {
        return r0.c;
    }

    public static final /* synthetic */ void HO(i r0, String r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void IO(i r0, boolean r1) {
        r0.h = r1;
    }

    private static final void JO(i r2, com.yy.hiyo.bbs.bussiness.tag.bean.r r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L13;
        r3.h(r2.j);
        LocationDetailWindow r4 = r2.c;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.Fc(0) != null) goto L9;
    L11:
        r4.bd(r3);
        return;
    L9:
        if ((r4.Fc(0) instanceof com.yy.hiyo.bbs.bussiness.tag.bean.r) == true) goto L11;
        r4.Nc(r3);
        return;
    }

    private static final void KO(i r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(r3.b, "getCityData:%s", new Object[]{r4});
        LocationDetailWindow r5 = r3.c;
        if (r5 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r5.ad(r4);
        return;
    }

    private static final void LO(i r2, final u r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L14;
        final LocationDetailWindow r0 = r2.c;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r3.a().isEmpty() == false) goto L10;
        r0.showNoData();
        return;
    L10:
        if (r2.f == true) goto L12;
        com.yy.base.taskexecutor.u.X(new h(r0, r3), 200);
        return;
    L12:
        r0.Sc(r3.a(), r3.b().e());
        return;
    }

    private static final void MO(LocationDetailWindow r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r2, "$pageData");
        r1.Sc(r2.a(), r2.b().e());
    }

    private static final void NO(i r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        LocationDetailWindow r3 = r1.c;
        if (r3 == null) goto L9;
        r3.Oc(r2.a(), r2.b().e());
        return;
    L9:
        return;
    }

    private static final void OO(i r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r0 = ECode.E_CODE_TAG_NOT_EXIST.getValue();
        if (r2 != null) goto L6;
    L10:
        LocationDetailWindow r3 = r1.c;
        if (r3 == null) goto L16;
        LocationDetailWindow.Vc(r3, null, 1, null);
        return;
    L16:
        return;
    L6:
        if (r2.intValue() != r0) goto L10;
        LocationDetailWindow r4 = r1.c;
        if (r4 == null) goto L14;
        String r5 = x0.k(R.string.tips_tag_not_exist);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_tag_not_exist)");
        r4.Uc(r5);
        return;
    }

    private static final void PO(i r3, Long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(r3.b, "getPostCountData:%s", new Object[]{r4});
        LocationDetailWindow r5 = r3.c;
        if (r5 == null) goto L6;
        r5.Yc(r4);
        return;
    }

    private final void QO(String r7, int r8) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_page_show").p("token", this.i).p("location_name", this.g).p("enter_source", String.valueOf(r8)));
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.hiyo.mvp.base.h r4 = vO();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext");
        LocationDetailWindow r9 = new LocationDetailWindow(r1, this, this, r4, r7);
        this.c = r9;
        this.mWindowMgr.r(r9, true);
    }

    public static /* synthetic */ void xO(i r0, u r1) {
        LO(r0, r1);
    }

    public static /* synthetic */ void yO(i r0, Long r1) {
        PO(r0, r1);
    }

    public static /* synthetic */ void zO(LocationDetailWindow r0, u r1) {
        MO(r0, r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.a
    public void C() {
        LocationDetailPageVM r0 = this.d;
        if (r0 == null) goto L6;
        r0.p(this.g, this.h);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.a
    public void G0() {
        sendMessage(com.yy.appbase.a.v, 0, -1, null);
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "19", null, 2, null);
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.a
    public void T() {
        LocationDetailPageVM r0 = this.d;
        if (r0 == null) goto L6;
        r0.p(this.g, this.h);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.a
    public void h() {
        LocationDetailPageVM r0 = this.d;
        if (r0 == null) goto L6;
        r0.x();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r8) {
        super.handleMessage(r8);
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        if (r8.getData() != null) goto L12;
        return;
    L12:
        if (r8.getData().containsKey("city") == false) goto L50;
        String r3 = r8.getData().getString("city");
        if (r8.getData().containsKey("token") == false) goto L16;
        this.i = String.valueOf(r8.getData().getString("token"));
    L16:
        int r4 = r8.getData().getInt("source", 99);
        if (r8.getData().containsKey("isFromList") == false) goto L19;
        this.j = r8.getData().getBoolean("isFromList");
    L19:
        com.yy.base.logger.m.l(this.b, "open locationDetailController, city:%s, token:%s, isFromList:%s", new Object[]{r3, this.i, Boolean.valueOf(this.j)});
        if (r3 == null) goto L22;
        this.g = r3;
    L22:
        boolean r9 = com.yy.location.d.d();
        if (this.j == false) goto L29;
        if (r9 == true) goto L26;
        com.yy.appbase.permission.helper.e.H(getContext(), new a(this), true);
        goto L29
    L26:
        if (com.yy.location.d.f(false) == null) goto L29;
        com.yy.location.e r5 = com.yy.location.d.f(false);
        Intrinsics.e(r5);
        String r6 = r5.a();
        Intrinsics.checkNotNullExpressionValue(r6, "getLocationInfo(false)!!.city");
        this.g = r6;
    L29:
        if (r3 == null) goto L31;
        QO(r3, r4);
    L31:
        if (r9 == false) goto L35;
        LocationDetailWindow r10 = this.c;
        if (r10 == null) goto L38;
        r10.Tc(true);
    L38:
        LocationDetailWindow r11 = this.c;
        if (r11 == null) goto L41;
        r11.showLoading();
    L41:
        LocationDetailPageVM r12 = new LocationDetailPageVM();
        if (r3 == null) goto L44;
        r12.y(r3);
    L44:
        r12.t().j(vO().G2(), new b(this));
        r12.o().j(vO().G2(), new c(this));
        r12.n().j(vO().G2(), new d(this));
        r12.r().j(vO().G2(), new e(this));
        r12.s().j(vO().G2(), new f(this));
        r12.m().j(vO().G2(), new g(this));
        this.d = r12;
        if (r3 == null) goto L51;
        r12.p(r3, this.h);
        return;
    L51:
        return;
    L35:
        LocationDetailWindow r13 = this.c;
        if (r13 == null) goto L38;
        r13.Tc(false);
        goto L38
    L50:
        return;
    L5:
        if (r8.what != com.yy.appbase.a.C0726a.j) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.a
    public void i() {
        LocationDetailPageVM r0 = this.d;
        if (r0 == null) goto L6;
        r0.p(this.g, this.h);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.a
    public void onBack() {
        this.mWindowMgr.p(false, this.c);
        this.c = null;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.f = false;
        if (Intrinsics.c(this.c, r2) == false) goto L6;
        this.c = null;
        this.d = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        LocationDetailWindow r2 = this.c;
        if (r2 == null) goto L5;
        r2.hide();
    L5:
        this.f = false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        boolean r4 = com.yy.location.d.d();
        this.h = r4;
        if (this.j == false) goto L16;
        if (r4 == false) goto L16;
        if (com.yy.location.d.f(false) == null) goto L16;
        com.yy.location.e r0 = com.yy.location.d.f(false);
        Intrinsics.e(r0);
        if (Intrinsics.c(r0.a(), this.g) == true) goto L16;
        com.yy.location.e r5 = com.yy.location.d.f(false);
        Intrinsics.e(r5);
        String r6 = r5.a();
        Intrinsics.checkNotNullExpressionValue(r6, "getLocationInfo(false)!!.city");
        this.g = r6;
        LocationDetailPageVM r1 = this.d;
        if (r1 == null) goto L16;
        if (r1 == null) goto L13;
        r1.y(r6);
    L13:
        LocationDetailPageVM r7 = this.d;
        if (r7 == null) goto L16;
        r7.p(this.g, this.h);
    L16:
        LocationDetailPageVM r8 = this.d;
        if (r8 == null) goto L19;
        r8.q();
    L19:
        LocationDetailWindow r9 = this.c;
        if (r9 == null) goto L22;
        r9.show();
    L22:
        this.f = true;
    }
}
