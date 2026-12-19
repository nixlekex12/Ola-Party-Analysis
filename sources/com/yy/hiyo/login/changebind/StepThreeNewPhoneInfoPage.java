package com.yy.hiyo.login.changebind;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.ErrCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class StepThreeNewPhoneInfoPage extends YYFrameLayout implements com.yy.framework.core.t {

    @NotNull
    private final com.yy.hiyo.login.databinding.l a;

    @NotNull
    private String b;

    @NotNull
    private Function1<? super Function1<? super ErrCode, Unit>, Unit> c;

    public static final class a implements com.yy.hiyo.login.phone.b {
        final /* synthetic */ StepThreeNewPhoneInfoPage a;

        a(StepThreeNewPhoneInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.phone.b
        public void a(boolean r3) {
            PhoneCodeItem r0 = StepThreeNewPhoneInfoPage.uc(this.a).c;
            if (r3 == false) goto L7;
            PhoneCodeItem r4 = StepThreeNewPhoneInfoPage.uc(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r4, "bind.phoneCodeItem");
            if (com.yy.hiyo.login.phone.views.c.b(r4) == true) goto L7;
            boolean r5 = true;
        L8:
            r0.setCodeBtnEnable(r5);
            return;
        L7:
            r5 = false;
            goto L8
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ErrCode.values().length];
            r0[ErrCode.kOrderAlreadyExist.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[ErrCode.kMobileAlreadyBind.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[ErrCode.kVerifyFail.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[ErrCode.kIllegalReceiptNo.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    @JvmOverloads
    public StepThreeNewPhoneInfoPage(@NotNull final Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.login.databinding.l r8 = com.yy.hiyo.login.databinding.l.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Log…tepThreeBinding::inflate)");
        this.a = r8;
        this.b = "";
        this.c = StepThreeNewPhoneInfoPage$onNext$1.INSTANCE;
        r8.b.setSelected(false);
        r8.c.u3();
        r8.d.v3();
        YYTextView r0 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.nextBtn");
        com.yy.weight.extensions.k.O(r0, 0.0f, 1, null);
        r8.b.setOnClickListener(new j0(this));
        r8.d.z3(new a(this));
        r8.d.setCountryClick(new k0(this));
        r8.c.setCodeBtnClick(new l0(this, r5));
        r8.c.B3(new AnonymousClass5(this));
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.f1, this);
        t.b(t.a, "newaccount_exposure", null, 2, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.login.databinding.l.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ StepThreeNewPhoneInfoPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void Ac(StepThreeNewPhoneInfoPage r1, CountryHelper.CountryInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.d.B3(r2.numberCode, r2.code);
    }

    private final void Bc(ErrCode r7) {
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "createFail " + r7, new Object[0]);
        int r8 = b.a[r7.ordinal()];
        if (r8 == 1) goto L14;
        if (r8 != 2) goto L6;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        ChangeBindTopError r9 = new ChangeBindTopError(r0, null, 2, null);
        int r1 = R.string.login_change_bind_phone_alread_bind;
        String r2 = com.yy.base.utils.x0.k(R.string.login_change_bind_phone_alread_bind);
        String r3 = "getString(R.string.login…e_bind_phone_alread_bind)";
    L15:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r9.b(r2);
        ToastUtils.j(r1);
        return;
    L6:
        if (r8 != 3) goto L8;
        PhoneCodeItem r4 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r4, "bind.phoneCodeItem");
        int r10 = R.string.login_code_invalid_check_tips;
        PhoneCodeItem.J3(r4, true, com.yy.base.utils.x0.k(R.string.login_code_invalid_check_tips), null, 4, null);
    L12:
        ToastUtils.j(r10);
        return;
    L8:
        if (r8 == 4) goto L10;
        r10 = R.string.tips_unknown_error;
        goto L12
    L10:
        r10 = R.string.login_change_bind_order_no_invalid;
        goto L12
    L14:
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r9 = new ChangeBindTopError(r5, null, 2, null);
        r1 = R.string.login_change_bind_exist_claim;
        r2 = com.yy.base.utils.x0.k(R.string.login_change_bind_exist_claim);
        r3 = "getString(R.string.login_change_bind_exist_claim)";
        goto L15
    }

    public static /* synthetic */ void gc(StepThreeNewPhoneInfoPage r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(StepThreeNewPhoneInfoPage r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void jc(StepThreeNewPhoneInfoPage r0, CountryHelper.CountryInfo r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void lc(StepThreeNewPhoneInfoPage r0, Context r1, View r2) {
        qc(r0, r1, r2);
    }

    private static final void mc(final StepThreeNewPhoneInfoPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "nextBtn click, phone: " + r2.a.d.getPhoneNumFormat() + ", code " + r2.a.c.getCode(), new Object[0]);
        if (r2.a.b.isSelected() == false) goto L6;
        r2.c.invoke(new StepThreeNewPhoneInfoPage$1$1(r2));
        return;
    }

    private static final void pc(final StepThreeNewPhoneInfoPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.k;
        r3.obj = new m0(r1);
        com.yy.framework.core.v.r().v(r3);
    }

    private static final void qc(final StepThreeNewPhoneInfoPage r7, final Context r8, View r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$context");
        ((w) ServiceManagerProxy.getService(w.class)).bN("10", r7.a.d.getPhoneNumFormat(), r7.a.d.getCountryCode(), r7.b, new StepThreeNewPhoneInfoPage$4$1(r7, r8), new StepThreeNewPhoneInfoPage$4$2(r8, r7));
    }

    public static final /* synthetic */ com.yy.hiyo.login.databinding.l uc(StepThreeNewPhoneInfoPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void wc(StepThreeNewPhoneInfoPage r0, ErrCode r1) {
        r0.Bc(r1);
    }

    public final void Cc(@NotNull Function1<? super Function1<? super ErrCode, Unit>, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.appbase.notify.a.f1) goto L11;
        Object r4 = r3.b;
        if ((r4 instanceof Intent) == false) goto L7;
        Intent r5 = (Intent) r4;
    L8:
        if (r5 == null) goto L12;
        com.yy.hiyo.login.phone.j.d(r5, new StepThreeNewPhoneInfoPage$notify$1$1(this));
        return;
    L12:
        return;
    L7:
        r5 = null;
        goto L8
    }

    @NotNull
    public final n0 xc() {
        return new n0(this.a.d.getCountryCode(), this.a.d.getPhoneNumFormat(), this.a.c.getCodeFormat());
    }
}
