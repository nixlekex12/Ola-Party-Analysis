package com.duowan.hiyo.dress.innner.business.face;

import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressFaceBSInfo;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.innner.business.page.DressPage;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.page.bean.OperateStep;
import com.duowan.hiyo.dress.innner.service.o;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressFacePageHandle implements com.duowan.hiyo.dress.innner.business.page.service.a {

    @NotNull
    private final com.duowan.hiyo.dress.base.dresspage.b a;

    @Nullable
    private g b;

    @Nullable
    private DressFaceOperate c;

    @NotNull
    private final j d;

    public DressFacePageHandle(@NotNull com.duowan.hiyo.dress.base.dresspage.b r2, @Nullable g r3) {
        Intrinsics.checkNotNullParameter(r2, "appHandle");
        this.a = r2;
        this.b = r3;
        this.d = k.b(new DressFacePageHandle$operateTimeoutTask$2(this));
    }

    public static final /* synthetic */ void a(DressFacePageHandle r0) {
        r0.p();
    }

    public static final /* synthetic */ DressCustomizationOperationInfo g(DressFacePageHandle r0, DressCustomizationOperationInfo r1) {
        return r0.r(r1);
    }

    public static final /* synthetic */ DressFaceOperate j(DressFacePageHandle r0) {
        return r0.c;
    }

    public static final /* synthetic */ void k(DressFacePageHandle r0) {
        r0.w();
    }

    public static final /* synthetic */ void l(DressFacePageHandle r0) {
        r0.x();
    }

    public static final /* synthetic */ void m(DressFacePageHandle r0, DressFaceOperate r1) {
        r0.c = r1;
    }

    private final void n(final n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r3) {
        this.a.q(new DressFacePageHandle$callGameCurrentBsInfo$1(r3));
    }

    private final void o(final DressFaceOperate r3, DressCustomizationOperationInfo r4, final n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r5) {
        this.c = r3;
        v();
        r4.setType(r3.ordinal());
        this.a.k(r4, new DressFacePageHandle$callGameRollback$1(r3, this, r5));
    }

    private final void p() {
        g r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        DressPageData r1 = r0.a();
        g r2 = this.b;
        Intrinsics.e(r2);
        boolean r3 = true;
        if (r2.a().getOperateFaceStep().getLast() == null) goto L8;
        boolean r4 = true;
    L9:
        r1.setCanFaceBack(r4);
        g r5 = this.b;
        Intrinsics.e(r5);
        DressPageData r6 = r5.a();
        g r7 = this.b;
        Intrinsics.e(r7);
        if (r7.a().getOperateFaceStep().getNext() != null) goto L13;
        r3 = false;
    L13:
        r6.setCanFaceRecover(r3);
        return;
    L8:
        r4 = false;
        goto L9
    }

    private final boolean q(DressFaceOperate r5) {
        if (this.c == null) goto L18;
        g r0 = this.b;
        if (r0 == null) goto L9;
        DressPage r1 = r0.getPage();
        if (r1 == null) goto L9;
        boolean r2 = r1.j4();
    L10:
        m.l("FTDressDressFacePageHandle", "checkOperate operating: " + this.c + ", next: " + r5 + ", isLoading: " + r2, new Object[0]);
        if (r2 == true) goto L17;
        g r6 = this.b;
        if (r6 == null) goto L17;
        DressPage r7 = r6.getPage();
        if (r7 == null) goto L17;
        r7.T4(R.drawable.toast_warm_green, R.string.toast_operation_frequent);
    L17:
        return false;
    L9:
        r2 = false;
        goto L10
    L18:
        return true;
    }

    private final DressCustomizationOperationInfo r(DressCustomizationOperationInfo r6) {
        if (r6 == null) goto L5;
        DressCustomizationOperationInfo r4 = new DressCustomizationOperationInfo(0, 1, null);
        r4.setFaceBSList(r6.getFaceBSList());
        return r4;
    L5:
        return new DressCustomizationOperationInfo(0, 1, null);
    }

    private final Runnable u() {
        return (Runnable) this.d.getValue();
    }

    private final void v() {
        w();
        u.X(u(), 20000);
    }

    private final void w() {
        u.Y(u());
    }

    private final void x() {
        DressFaceOperate r0 = DressFaceOperate.RESET_ORIGIN;
        if (q(r0) == true) goto L5;
        return;
    L5:
        g r1 = this.b;
        if (r1 == null) goto L21;
        final DressPageData r2 = r1.a();
        if (r2 == null) goto L22;
        DressCustomizationOperationInfo r3 = r2.getOperateFaceStep().getCurrent();
        if (r3 == null) goto L13;
        List<DressFaceBSInfo> r4 = r3.getFaceBSList();
    L14:
        if (r4 != null) goto L19;
        DressUpListInfo r5 = ((o) ServiceManagerProxy.getService(o.class)).GB();
        if (r5 == null) goto L18;
        r4 = r5.getFaceBSList();
        goto L19
    L18:
        r4 = null;
    L19:
        m.l("FTDressDressFacePageHandle", "resetToOrigin cur " + r4, new Object[0]);
        o(r0, new DressCustomizationOperationInfo(0, 1, null), new DressFacePageHandle$resetToOrigin$1(this, r2));
        return;
    L13:
        r4 = null;
        goto L14
    L22:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void b() {
        this.a.b();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void c(@NotNull final Function1<? super Boolean, Unit> r9) {
        Intrinsics.checkNotNullParameter(r9, "callback");
        DressFaceOperate r0 = DressFaceOperate.RESET_LAST_SAVE;
        if (q(r0) == true) goto L5;
        return;
    L5:
        g r1 = this.b;
        if (r1 == null) goto L18;
        final DressPageData r2 = r1.a();
        if (r2 == null) goto L19;
        DressUpListInfo r3 = ((o) ServiceManagerProxy.getService(o.class)).GB();
        m.l("FTDressDressFacePageHandle", "resetToLastSave lastSave " + r3, new Object[0]);
        DressCustomizationOperationInfo r4 = new DressCustomizationOperationInfo(0, 1, null);
        if (r3 == null) goto L14;
        r4.setFaceBSList(r3.getFaceBSList());
    L14:
        if (r4.getFaceBSList() != null) goto L16;
        r4.setFaceBSList(r.m());
    L16:
        o(r0, r4, new DressFacePageHandle$resetToLastSave$1(r2, this, r9));
        return;
    L19:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void d() {
        DressFaceOperate r0 = DressFaceOperate.RECOVER;
        if (q(r0) == true) goto L5;
        return;
    L5:
        g r1 = this.b;
        if (r1 == null) goto L16;
        final DressPageData r2 = r1.a();
        if (r2 == null) goto L17;
        DressCustomizationOperationInfo r3 = r2.getOperateFaceStep().getNext();
        m.l("FTDressDressFacePageHandle", "recover next " + r3, new Object[0]);
        if (r3 != null) goto L14;
        r2.setCanFaceRecover(false);
        return;
    L14:
        o(r0, r3, new DressFacePageHandle$recoverFace$1(this, r2));
        return;
    L17:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void e() {
        g r0 = this.b;
        if (r0 == null) goto L17;
        DressPageData r1 = r0.a();
        if (r1 == null) goto L20;
        g r2 = this.b;
        if (r2 == null) goto L18;
        DressPage r3 = r2.getPage();
        if (r3 != null) goto L13;
        return;
    L13:
        if (r1.getOperateFaceStep().hadChanged() == false) goto L15;
        r3.K4(new DressFacePageHandle$resetFace$1(this));
        return;
    L15:
        r3.L4(R.string.dress_customization_back_origin, new DressFacePageHandle$resetFace$2(this));
        return;
    L18:
        return;
    L20:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void e1(@Nullable DressCustomizationOperationInfo r3) {
        g r0 = this.b;
        if (r0 == null) goto L12;
        DressPageData r1 = r0.a();
        if (r1 == null) goto L13;
        if (r3 != null) goto L10;
        m.d("FTDressDressFacePageHandle", "addDressAddFaceBSStep step is null！", new Object[0]);
        return;
    L10:
        r1.getOperateFaceStep().addStep(r3);
        p();
        return;
    L13:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void f() {
        DressFaceOperate r0 = DressFaceOperate.BACK;
        if (q(r0) == true) goto L5;
        return;
    L5:
        g r1 = this.b;
        if (r1 == null) goto L16;
        final DressPageData r2 = r1.a();
        if (r2 == null) goto L17;
        DressCustomizationOperationInfo r3 = r2.getOperateFaceStep().getLast();
        m.l("FTDressDressFacePageHandle", "rollback last " + r3, new Object[0]);
        if (r3 != null) goto L14;
        r2.setCanFaceBack(false);
        return;
    L14:
        o(r0, r3, new DressFacePageHandle$rollbackFace$1(this, r2));
        return;
    L17:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void h(@NotNull final Function2<? super Boolean, ? super String, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        g r0 = this.b;
        if (r0 == null) goto L9;
        DressPageData r1 = r0.a();
        if (r1 == null) goto L9;
        OperateStep<DressCustomizationOperationInfo> r2 = r1.getOperateFaceStep();
        if (r2 == null) goto L9;
        DressCustomizationOperationInfo r4 = r2.getCurrent();
    L10:
        if (r4 != null) goto L13;
        m.d("FTDressDressFacePageHandle", "save had not to save", new Object[0]);
        return;
    L13:
        n(new DressFacePageHandle$saveEditedBSList$1(this, r3));
        return;
    L9:
        r4 = null;
        goto L10
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void i() {
        g r0 = this.b;
        if (r0 == null) goto L11;
        DressPageData r1 = r0.a();
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.getOperateFaceStep().isEmpty() == false) goto L12;
        DressCustomizationOperationInfo r2 = new DressCustomizationOperationInfo(0, 1, null);
        r1.getOperateFaceStep().addStep(r2);
        r1.getOperateFaceStep().onSaveSuccess(r2);
        return;
    L12:
        return;
    }

    public final void s() {
        u.Y(u());
        this.b = null;
    }

    @Nullable
    public final g t() {
        return this.b;
    }
}
