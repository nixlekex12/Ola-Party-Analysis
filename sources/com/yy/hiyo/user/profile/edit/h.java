package com.yy.hiyo.user.profile.edit;

import android.app.Dialog;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.user.profile.k2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a s = null;

    @NotNull
    private final com.yy.hiyo.user.base.basic.e a;

    @Nullable
    private final com.yy.framework.core.ui.dialog.frame.h b;

    @Nullable
    private final Integer c;

    @Nullable
    private YYImageView d;

    @Nullable
    private YYImageView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYImageView j;

    @Nullable
    private CheckBox k;

    @Nullable
    private CheckBox l;

    @Nullable
    private Group m;

    @Nullable
    private Dialog n;
    private int o;
    private int p;

    @Nullable
    private UserInfoKS q;

    @Nullable
    private ConstraintLayout r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        s = new a(null);
    }

    public h(@NotNull com.yy.hiyo.user.base.basic.e r5, @Nullable com.yy.framework.core.ui.dialog.frame.h r6, @Nullable Integer r7) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r5;
        this.b = r6;
        this.c = r7;
        int r8 = -1;
        this.o = -1;
        this.p = -1;
        g0 r9 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r9 == null) goto L5;
        UserInfoKS r10 = r9.u3(com.yy.appbase.account.b.n());
    L6:
        this.q = r10;
        if (r10 == null) goto L14;
        long r0 = r10.flatBit;
        if (r0 > 0) goto L11;
    L13:
        r8 = r10.sex;
        goto L14
    L11:
        if ((r0 & 2) != 2) goto L13;
    L14:
        this.o = r8;
        this.p = r8;
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void a(h r0, CompoundButton r1, boolean r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void b(h r0, CompoundButton r1, boolean r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void c(h r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void d(h r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void e(h r0, View r1) {
        i(r0, r1);
    }

    private final void f() {
        YYTextView r0 = this.i;
        if (r0 == null) goto L7;
        r0.setText(this.a.b());
    L7:
        if (CommonExtensionsKt.k(this.a.a()) == false) goto L28;
        com.yy.base.logger.m.l("GenderSelectDialogNew", "timeTips: " + this.a.a(), new Object[0]);
        Group r1 = this.m;
        if (r1 == null) goto L12;
        r1.setVisibility(8);
    L12:
        YYTextView r2 = this.h;
        if (r2 == null) goto L16;
        r2.setVisibility(0);
    L16:
        YYTextView r3 = this.h;
        if (r3 == null) goto L21;
        r3.setText(this.a.a());
    L21:
        if (this.g != null) goto L23;
    L25:
        YYTextView r4 = this.g;
        if (r4 == null) goto L49;
        r4.setOnClickListener(new c(this));
        return;
    L49:
        return;
    L23:
        if (this.h == null) goto L25;
        androidx.constraintlayout.widget.b r5 = new androidx.constraintlayout.widget.b();
        r5.l(this.r);
        YYTextView r6 = this.g;
        Intrinsics.e(r6);
        int r7 = r6.getId();
        YYTextView r8 = this.h;
        Intrinsics.e(r8);
        r5.n(r7, 3, r8.getId(), 4);
        r5.d(this.r);
        goto L25
    L28:
        com.yy.base.logger.m.l("GenderSelectDialogNew", "timeTips: null", new Object[0]);
        Group r9 = this.m;
        if (r9 == null) goto L32;
        r9.setVisibility(0);
    L32:
        YYTextView r10 = this.h;
        if (r10 == null) goto L36;
        r10.setVisibility(8);
    L36:
        YYTextView r11 = this.g;
        if (r11 == null) goto L39;
        r11.setOnClickListener(new d(this));
    L39:
        YYImageView r12 = this.j;
        if (r12 == null) goto L42;
        r12.setOnClickListener(new e(this));
    L42:
        m(true);
        CheckBox r13 = this.k;
        if (r13 == null) goto L45;
        r13.setOnCheckedChangeListener(new f(this));
    L45:
        CheckBox r14 = this.l;
        if (r14 == null) goto L51;
        r14.setOnCheckedChangeListener(new g(this));
        return;
    }

    private static final void g(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.d(r0.b);
    }

    private static final void h(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l();
    }

    private static final void i(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.d(r0.b);
    }

    private static final void j(h r3, CompoundButton r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r5 == false) goto L10;
        r3.o = UserInfoKS.MALE;
        n(r3, false, 1, null);
        CheckBox r6 = r3.l;
        if (r6 == null) goto L8;
        r6.setChecked(false);
    L8:
        r3.o();
        return;
    L10:
        if (r3.o != UserInfoKS.MALE) goto L14;
        r3.o = -1;
        n(r3, false, 1, null);
        return;
    }

    private static final void k(h r3, CompoundButton r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r5 == false) goto L10;
        r3.o = UserInfoKS.FEMALE;
        n(r3, false, 1, null);
        CheckBox r6 = r3.k;
        if (r6 == null) goto L8;
        r6.setChecked(false);
    L8:
        r3.o();
        return;
    L10:
        if (r3.o != UserInfoKS.FEMALE) goto L14;
        r3.o = -1;
        n(r3, false, 1, null);
        return;
    }

    private final void l() {
        com.yy.base.logger.m.l("GenderSelectDialogNew", "onConfirmClick: curGender: " + this.o, new Object[0]);
        int r0 = this.o;
        if (r0 != UserInfoKS.MALE) goto L5;
    L8:
        Dialog r1 = this.n;
        if (r1 == null) goto L11;
        r1.dismiss();
    L11:
        this.a.c(this.o, this.b);
        p();
        return;
    L5:
        if (r0 == UserInfoKS.FEMALE) goto L8;
        ToastUtils.m(com.yy.base.g.b, R.string.gender_select_dialog_toast, 0);
    }

    private final void m(boolean r7) {
        com.yy.base.logger.m.l("GenderSelectDialogNew", "refreshGenderSelect: curGender: " + this.o, new Object[0]);
        int r0 = this.o;
        if (r0 != UserInfoKS.MALE) goto L22;
        if (r7 == false) goto L13;
        CheckBox r8 = this.k;
        if (r8 == null) goto L9;
        r8.setChecked(true);
    L9:
        CheckBox r9 = this.l;
        if (r9 == null) goto L13;
        r9.setChecked(false);
    L13:
        YYTextView r10 = this.g;
        if (r10 == null) goto L17;
        r10.setBackground(x0.e(R.drawable.bg_ffef16_5dp));
    L17:
        YYTextView r11 = this.g;
        if (r11 == null) goto L55;
    L19:
        int r1 = x0.b(R.color.black);
    L20:
        r11.setTextColor(r1);
        return;
    L55:
        return;
    L22:
        if (r0 != UserInfoKS.FEMALE) goto L39;
        if (r7 == false) goto L32;
        CheckBox r12 = this.k;
        if (r12 == null) goto L28;
        r12.setChecked(false);
    L28:
        CheckBox r13 = this.l;
        if (r13 == null) goto L32;
        r13.setChecked(true);
    L32:
        YYTextView r14 = this.g;
        if (r14 == null) goto L36;
        r14.setBackground(x0.e(R.drawable.bg_ffef16_5dp));
    L36:
        r11 = this.g;
        if (r11 != null) goto L19;
        return;
    L39:
        if (r7 == false) goto L48;
        CheckBox r15 = this.k;
        if (r15 == null) goto L44;
        r15.setChecked(false);
    L44:
        CheckBox r16 = this.l;
        if (r16 == null) goto L48;
        r16.setChecked(false);
    L48:
        YYTextView r17 = this.g;
        if (r17 == null) goto L52;
        r17.setBackground(x0.e(R.drawable.bg_ffef16_5dp_30));
    L52:
        r11 = this.g;
        if (r11 == null) goto L58;
        r1 = x0.b(R.color.grey_cccccc);
        goto L20
    }

    static /* synthetic */ void n(h r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.m(r1);
    }

    private final void o() {
        Integer r0 = this.c;
        if (r0 == null) goto L15;
        int r1 = r0.intValue();
        if (r1 >= 0) goto L8;
        return;
    L8:
        if (CommonExtensionsKt.k(this.a.a()) == false) goto L12;
        int r2 = 3;
    L10:
        k2.q(r1, r2);
        return;
    L12:
        if (this.p >= 0) goto L14;
        r2 = 1;
        goto L10
    L14:
        r2 = 2;
        goto L10
    }

    private final void p() {
        Integer r0 = this.c;
        if (r0 == null) goto L15;
        int r1 = r0.intValue();
        if (r1 >= 0) goto L8;
        return;
    L8:
        if (CommonExtensionsKt.k(this.a.a()) == false) goto L12;
        int r2 = 3;
    L10:
        k2.r(r1, r2);
        return;
    L12:
        if (this.p >= 0) goto L14;
        r2 = 1;
        goto L10
    L14:
        r2 = 2;
        goto L10
    }

    private final void q() {
        Integer r0 = this.c;
        if (r0 == null) goto L15;
        int r1 = r0.intValue();
        if (r1 >= 0) goto L8;
        return;
    L8:
        if (CommonExtensionsKt.k(this.a.a()) == false) goto L12;
        int r2 = 3;
    L10:
        k2.s(r1, r2);
        return;
    L12:
        if (this.p >= 0) goto L14;
        r2 = 1;
        goto L10
    L14:
        r2 = 2;
        goto L10
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.T0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        this.n = r3;
        if (r3 == null) goto L5;
        r3.setCancelable(true);
    L5:
        Dialog r4 = this.n;
        if (r4 == null) goto L8;
        r4.setCanceledOnTouchOutside(true);
    L8:
        Dialog r5 = this.n;
        if (r5 == null) goto L11;
        r5.setContentView(R.layout.dialog_gener_select_layout_new);
    L11:
        Dialog r6 = this.n;
        if (r6 == null) goto L14;
        r6.setCancelable(false);
    L14:
        Dialog r7 = this.n;
        Group r0 = null;
        if (r7 == null) goto L17;
        ConstraintLayout r8 = (ConstraintLayout) r7.findViewById(R.id.root);
    L18:
        this.r = r8;
        Dialog r9 = this.n;
        if (r9 == null) goto L21;
        YYImageView r10 = (YYImageView) r9.findViewById(R.id.iconMale);
    L22:
        this.d = r10;
        Dialog r11 = this.n;
        if (r11 == null) goto L25;
        YYImageView r12 = (YYImageView) r11.findViewById(R.id.iconFemale);
    L26:
        this.f = r12;
        Dialog r13 = this.n;
        if (r13 == null) goto L29;
        CheckBox r14 = (CheckBox) r13.findViewById(R.id.checkboxFemale);
    L30:
        this.l = r14;
        Dialog r15 = this.n;
        if (r15 == null) goto L33;
        CheckBox r16 = (CheckBox) r15.findViewById(R.id.checkboxMale);
    L34:
        this.k = r16;
        Dialog r17 = this.n;
        if (r17 == null) goto L37;
        YYTextView r18 = (YYTextView) r17.findViewById(R.id.btnConfirm);
    L38:
        this.g = r18;
        Dialog r19 = this.n;
        if (r19 == null) goto L41;
        YYImageView r20 = (YYImageView) r19.findViewById(R.id.iconClose);
    L42:
        this.j = r20;
        Dialog r21 = this.n;
        if (r21 == null) goto L45;
        YYTextView r22 = (YYTextView) r21.findViewById(R.id.tips);
    L46:
        this.i = r22;
        Dialog r23 = this.n;
        if (r23 == null) goto L49;
        YYTextView r24 = (YYTextView) r23.findViewById(R.id.timeTips);
    L50:
        this.h = r24;
        Dialog r25 = this.n;
        if (r25 == null) goto L53;
        r0 = (Group) r25.findViewById(R.id.genderGroup);
    L53:
        this.m = r0;
        f();
        q();
        return;
    L49:
        r24 = null;
        goto L50
    L45:
        r22 = null;
        goto L46
    L41:
        r20 = null;
        goto L42
    L37:
        r18 = null;
        goto L38
    L33:
        r16 = null;
        goto L34
    L29:
        r14 = null;
        goto L30
    L25:
        r12 = null;
        goto L26
    L21:
        r10 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    }
}
