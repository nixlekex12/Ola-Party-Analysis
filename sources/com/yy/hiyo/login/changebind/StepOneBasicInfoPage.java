package com.yy.hiyo.login.changebind;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.AccountStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class StepOneBasicInfoPage extends YYFrameLayout {
    private final boolean a;

    @NotNull
    private final com.yy.hiyo.login.databinding.j b;

    @NotNull
    private Function0<Unit> c;

    @NotNull
    private AccountStatus d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AccountStatus.values().length];
            r0[AccountStatus.kOk.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r0[AccountStatus.kAlreadyBoundMobile.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r0[AccountStatus.kAlreadyBoundThirdparty.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[AccountStatus.kNotFound.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[AccountStatus.kAlreadyExistsClaim.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r0[AccountStatus.kReachClaimLimit.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            a = r0;
        }
    }

    @JvmOverloads
    public StepOneBasicInfoPage(@NotNull Context r8, @Nullable AttributeSet r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9);
        this.a = r10;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.login.databinding.j r13 = com.yy.hiyo.login.databinding.j.c(r12, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Log…sStepOneBinding::inflate)");
        this.b = r13;
        this.c = StepOneBasicInfoPage$onNext$1.INSTANCE;
        this.d = AccountStatus.UNRECOGNIZED;
        if (this.a == true) goto L10;
        TextView r14 = r13.i;
        Intrinsics.checkNotNullExpressionValue(r14, "bind.phoneNumLabel");
        com.yy.weight.extensions.k.E(r14);
        PhoneNumberItem r15 = r13.h;
        Intrinsics.checkNotNullExpressionValue(r15, "bind.phoneNumItem");
        com.yy.weight.extensions.k.E(r15);
        View r16 = r13.j;
        Intrinsics.checkNotNullExpressionValue(r16, "bind.phoneNumline");
        com.yy.weight.extensions.k.E(r16);
    L26:
        r13.n.b.setImeOptions(5);
        r13.g.b.setImeOptions(5);
        r13.c.b.setImeOptions(5);
        r13.d.b.setImeOptions(6);
        r13.d.b.setOnEditorActionListener(new f0(this));
        r13.f.setSelected(false);
        r13.g.d.setText(R.string.login_change_bind_most_use_phone_model);
        r13.g.b.setInputType(1);
        r13.g.b.setHint(com.yy.base.utils.x0.k(R.string.login_change_bind_hint_phone_model));
        AppCompatEditText r17 = r13.g.b;
        Intrinsics.checkNotNullExpressionValue(r17, "bind.phoneModelLayout.input");
        i.e(r17);
        r13.c.d.setText(R.string.login_change_bind_most_city);
        r13.c.b.setInputType(98304);
        r13.c.b.setHint(com.yy.base.utils.x0.k(R.string.login_change_bind_hint_city));
        AppCompatEditText r18 = r13.c.b;
        Intrinsics.checkNotNullExpressionValue(r18, "bind.cityLayout.input");
        i.e(r18);
        r13.d.b.setInputType(32);
        r13.d.b.setHint(com.yy.base.utils.x0.k(R.string.login_change_bind_hint_email));
        AppCompatEditText r19 = r13.d.b;
        Intrinsics.checkNotNullExpressionValue(r19, "bind.emailLayout.input");
        i.e(r19);
        YYTextView r110 = r13.f;
        Intrinsics.checkNotNullExpressionValue(r110, "bind.nextBtn");
        com.yy.weight.extensions.k.O(r110, 0.0f, 1, null);
        r13.f.setOnClickListener(new g0(this));
        Ac();
        if (this.a == false) goto L29;
        AppCompatEditText r5 = r13.n.b;
        Intrinsics.checkNotNullExpressionValue(r5, "bind.vidLayout.edittext");
        AppCompatEditText r20 = r13.g.b;
        Intrinsics.checkNotNullExpressionValue(r20, "bind.phoneModelLayout.input");
        AppCompatEditText r21 = r13.c.b;
        Intrinsics.checkNotNullExpressionValue(r21, "bind.cityLayout.input");
        List r22 = kotlin.collections.r.p(new EditText[]{r5, r13.h.getEditText(), r20, r21});
    L30:
        i.d(r22, new AnonymousClass5(this));
        return;
    L29:
        r22 = kotlin.collections.r.p(new AppCompatEditText[]{r13.n.b, r13.g.b, r13.c.b});
        goto L30
    L10:
        r13.h.setCountryClick(new e0(this));
        r13.h.v3();
        View r111 = r13.h.findViewById(R.id.codeBodyCl);
        if (r111 == null) goto L13;
        r111.setBackgroundResource(R.drawable.change_bind_phone_num_item_bar_bg);
    L13:
        View r112 = r13.h.findViewById(R.id.phoneIcon);
        if (r112 == null) goto L16;
        com.yy.weight.extensions.k.E(r112);
    L16:
        View r113 = r13.h.findViewById(R.id.phoneCountryTv);
        if (r113 == null) goto L25;
        ViewGroup.LayoutParams r114 = r113.getLayoutParams();
        if ((r114 instanceof ViewGroup.MarginLayoutParams) == false) goto L21;
        ViewGroup.MarginLayoutParams r115 = (ViewGroup.MarginLayoutParams) r114;
    L22:
        if (r115 == null) goto L25;
        r115.setMarginStart(0);
        goto L25
    L21:
        r115 = null;
    L25:
        r13.h.getEditText().setImeOptions(5);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r23 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        r13 = com.yy.hiyo.login.databinding.j.c(r23, this, true);
        goto L7
    }

    public /* synthetic */ StepOneBasicInfoPage(Context r1, AttributeSet r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    private final void Ac() {
        final Ref$BooleanRef r0 = new Ref$BooleanRef();
        r0.element = this.b.n.b.hasFocus();
        this.b.n.b.setOnFocusChangeListener(new i0(this, r0));
    }

    private static final void Bc(final StepOneBasicInfoPage r4) {
        r4.Kc();
        ((w) ServiceManagerProxy.getService(w.class)).gp(r4.a, r4.b.n.b.getEditableText().toString(), new StepOneBasicInfoPage$autoCheckVid$checkVid$1(r4));
    }

    private static final void Cc(StepOneBasicInfoPage r1, Ref$BooleanRef r2, View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$beforeHasFocus");
        if (r4 == true) goto L5;
        com.yy.base.utils.a0.b(r1.getContext(), r1.b.n.b);
    L5:
        if (r4 == false) goto L7;
    L14:
        r2.element = r4;
        return;
    L7:
        if (r2.element == false) goto L14;
        if (String.valueOf(r1.b.n.b.getText()).length() <= 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L14;
        Bc(r1);
        goto L14
    L11:
        r5 = false;
        goto L12
    }

    private final void Ec() {
        boolean r3 = true;
        if (this.a == false) goto L5;
        AppCompatEditText r5 = this.b.n.b;
        Intrinsics.checkNotNullExpressionValue(r5, "bind.vidLayout.edittext");
        AppCompatEditText r6 = this.b.g.b;
        Intrinsics.checkNotNullExpressionValue(r6, "bind.phoneModelLayout.input");
        AppCompatEditText r1 = this.b.c.b;
        Intrinsics.checkNotNullExpressionValue(r1, "bind.cityLayout.input");
        List r0 = kotlin.collections.r.p(new EditText[]{r5, this.b.h.getEditText(), r6, r1});
    L6:
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator r4 = r0.iterator();
    L8:
        if (r4.hasNext() == false) goto L11;
        r2.add(((EditText) r4.next()).getText().toString());
        goto L8
    L11:
        if (r2.isEmpty() == false) goto L13;
    L12:
        boolean r7 = false;
    L22:
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "checkNextEnable " + r7 + ", " + this.d, new Object[0]);
        YYTextView r8 = this.b.f;
        if (this.d != AccountStatus.kOk) goto L26;
        if (r7 == true) goto L26;
    L27:
        r8.setSelected(r3);
        return;
    L26:
        r3 = false;
        goto L27
    L13:
        Iterator r9 = r2.iterator();
    L15:
        if (r9.hasNext() == false) goto L12;
        if (((String) r9.next()).length() != 0) goto L19;
        boolean r10 = true;
    L20:
        if (r10 == false) goto L15;
        r7 = true;
        goto L22
    L19:
        r10 = false;
        goto L20
    L5:
        com.yy.hiyo.login.databinding.j r11 = this.b;
        r0 = kotlin.collections.r.p(new AppCompatEditText[]{r11.n.b, r11.g.b, r11.c.b});
        goto L6
    }

    private static final void Ic(StepOneBasicInfoPage r1, CountryHelper.CountryInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.h.B3(r2.numberCode, r2.code);
    }

    private final void Kc() {
        RecycleImageView r0 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r0, R.drawable.load);
        this.b.n.d.setTextColor(-6710887);
        this.b.n.d.setText(R.string.login_change_bind_vid_loading);
    }

    private final void Mc(AccountStatus r12) {
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "updateVidStatus " + r12, new Object[0]);
        this.d = r12;
        YYTextView r0 = this.b.n.d;
        int r13 = a.a[r12.ordinal()];
        int r3 = R.string.login_change_bind_vid_not_found;
        switch(r13) {
            case 1: goto L15;
            case 2: goto L12;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L7;
        };
    L5:
        this.b.n.d.setTextColor(-442539);
        RecycleImageView r14 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r14, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r14, R.drawable.login_account_id_error);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        ChangeBindTopError r15 = new ChangeBindTopError(r4, null, 2, null);
        String r1 = com.yy.base.utils.x0.k(R.string.login_change_bind_claim_limit_toast);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.login…e_bind_claim_limit_toast)");
        r15.b(r1);
        r3 = R.string.login_change_bind_claim_limit;
    L16:
        r0.setText(com.yy.base.utils.x0.k(r3));
        return;
    L6:
        this.b.n.d.setTextColor(-442539);
        RecycleImageView r16 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r16, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r16, R.drawable.login_account_id_error);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        ChangeBindTopError r17 = new ChangeBindTopError(r5, null, 2, null);
        String r2 = com.yy.base.utils.x0.k(R.string.login_change_bind_exist_claim_toast);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.login…e_bind_exist_claim_toast)");
        r17.b(r2);
        r3 = R.string.login_change_bind_exist_claim;
        goto L16
    L7:
        this.b.n.d.setTextColor(-442539);
        RecycleImageView r18 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r18, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r18, R.drawable.login_account_id_error);
    L15:
        this.b.n.d.setTextColor(-16725654);
        RecycleImageView r19 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r19, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r19, R.drawable.icon_success);
        r3 = R.string.login_change_bind_vid_ok;
        goto L16
    L9:
        if (this.a == false) goto L13;
        this.b.n.d.setTextColor(-442539);
        RecycleImageView r110 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r110, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r110, R.drawable.login_account_id_error);
        r3 = R.string.login_change_bind_not_bound_phone;
    L13:
        this.d = AccountStatus.kOk;
        goto L15
    L12:
        if (this.a == true) goto L13;
        this.b.n.d.setTextColor(-442539);
        RecycleImageView r111 = this.b.n.f;
        Intrinsics.checkNotNullExpressionValue(r111, "bind.vidLayout.statusIcon");
        com.yy.weight.extensions.k.r(r111, R.drawable.login_account_id_error);
        r3 = R.string.login_change_bind_vid_bound_phone;
        goto L16
    }

    public static /* synthetic */ void gc(StepOneBasicInfoPage r0, Ref$BooleanRef r1, View r2, boolean r3) {
        Cc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void hc(StepOneBasicInfoPage r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void jc(StepOneBasicInfoPage r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void lc(StepOneBasicInfoPage r0, CountryHelper.CountryInfo r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ boolean mc(StepOneBasicInfoPage r0, TextView r1, int r2, KeyEvent r3) {
        return qc(r0, r1, r2, r3);
    }

    private static final void pc(final StepOneBasicInfoPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.k;
        r3.obj = new h0(r1);
        com.yy.framework.core.v.r().v(r3);
    }

    private static final boolean qc(StepOneBasicInfoPage r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 6) goto L6;
        r0.b.f.performClick();
        return true;
    L6:
        return false;
    }

    private static final void uc(StepOneBasicInfoPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.b.f.isSelected() == false) goto L6;
        r2.c.invoke();
        return;
    L6:
        if (r2.d == AccountStatus.kOk) goto L21;
        YYTextView r4 = r2.b.n.d;
        Intrinsics.checkNotNullExpressionValue(r4, "bind.vidLayout.status");
        boolean r0 = true;
        if (r4.getVisibility() != 0) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == false) goto L20;
        CharSequence r6 = r2.b.n.d.getText();
        if (r6 != null) goto L15;
    L18:
        if (r0 == true) goto L20;
        ToastUtils.r(r2.b.n.d.getText());
        return;
    L15:
        if (r6.length() == 0) goto L18;
        r0 = false;
    L20:
        int r7 = R.string.login_change_bind_vid_not_found;
    L22:
        ToastUtils.j(r7);
        return;
    L10:
        r5 = false;
        goto L11
    L21:
        r7 = R.string.login_bind_info_not_input;
        goto L22
    }

    public static final /* synthetic */ void wc(StepOneBasicInfoPage r0) {
        r0.Ec();
    }

    public static final /* synthetic */ void xc(StepOneBasicInfoPage r0, AccountStatus r1) {
        r0.Mc(r1);
    }

    @NotNull
    public final d0 Fc() {
        boolean r1 = this.a;
        String r2 = String.valueOf(this.b.n.b.getText());
        if (this.a == false) goto L5;
        String r4 = this.b.h.getCountryCode();
    L7:
        if (this.a == false) goto L9;
        String r5 = this.b.h.getPhoneNumFormat();
    L10:
        String r3 = r4;
        String r6 = r5;
        return new d0(r1, r2, r3, r6, String.valueOf(this.b.g.b.getText()), String.valueOf(this.b.c.b.getText()), String.valueOf(this.b.d.b.getText()));
    L9:
        r5 = "";
        goto L10
    L5:
        r4 = "";
        goto L7
    }

    public final void Jc(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
