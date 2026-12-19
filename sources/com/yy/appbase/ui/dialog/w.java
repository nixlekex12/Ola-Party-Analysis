package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.view.View;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final y a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private RecycleImageView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYImageView g;
    public Dialog h;

    @NotNull
    private GenderDialogType i;

    @NotNull
    private Gender j;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[Gender.values().length];
            r0[Gender.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L20:
            r0[Gender.MALE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L26:
            r0[Gender.FEMALE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L8:
            a = r0;
            int[] r1 = new int[GenderDialogType.values().length];
            r1[GenderDialogType.GENDER_TYPE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L22:
            r1[GenderDialogType.ABTEST_TYPE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L28:
            r1[GenderDialogType.CLICK_ENTRANCE_TYPE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L12:
            b = r1;
        }
    }

    public static final class b implements com.yy.appbase.service.callback.v {
        final /* synthetic */ w a;

        b(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            this.a.k().a(w.e(this.a));
        }
    }

    public w(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.i = GenderDialogType.NULL_TYPE;
        this.j = Gender.NONE;
    }

    public static /* synthetic */ void a(w r0, View r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void b(w r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void c(w r0, View r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void d(w r0, View r1) {
        o(r0, r1);
    }

    public static final /* synthetic */ GenderDialogType e(w r0) {
        return r0.i;
    }

    private final void f() {
        i(this.j);
        if (this.j != Gender.NONE) goto L6;
        ToastUtils.m(com.yy.base.g.b, R.string.gender_select_dialog_toast, 0);
        return;
    L6:
        l().dismiss();
        x(this.j);
    }

    private final void g() {
        Gender r0 = this.j;
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        com.yy.base.imageloader.g.P(this.b, R.drawable.icon_dialog_male_unselect);
    L12:
        com.yy.base.imageloader.g.P(this.c, R.drawable.icon_dialog_female_unselect);
        return;
    L5:
        if (r1 != 2) goto L7;
        com.yy.base.imageloader.g.P(this.b, R.drawable.icon_dialog_male_select);
        goto L12
    L7:
        if (r1 != 3) goto L15;
        com.yy.base.imageloader.g.P(this.b, R.drawable.icon_dialog_male_unselect);
        com.yy.base.imageloader.g.P(this.c, R.drawable.icon_dialog_female_select);
        return;
    }

    private final void h(Gender r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025229");
        if (r3 != Gender.MALE) goto L5;
        String r4 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("sex", r4).p("page_id", m()).p("function_id", "popup_gender_click"));
        return;
    L5:
        r4 = "2";
        goto L6
    }

    private final void i(Gender r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025229");
        if (r3 != Gender.MALE) goto L6;
        String r4 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("sex", r4).p("page_id", m()).p("function_id", "click_ok"));
        return;
    L6:
        if (r3 != Gender.FEMALE) goto L8;
        r4 = "0";
        goto L9
    L8:
        r4 = "10";
        goto L9
    }

    private final void j(Gender r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025229");
        if (r3 != Gender.MALE) goto L6;
        String r4 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("sex", r4).p("page_id", m()).p("function_id", "click_cancel"));
        return;
    L6:
        if (r3 != Gender.FEMALE) goto L8;
        r4 = "0";
        goto L9
    L8:
        r4 = "10";
        goto L9
    }

    private final String m() {
        GenderDialogType r0 = this.i;
        int r1 = a.b[r0.ordinal()];
        if (r1 != 1) goto L5;
        return "6";
    L5:
        if (r1 != 2) goto L7;
        return "7";
    L7:
        if (r1 == 3) goto L9;
        return "9";
    L9:
        return "8";
    }

    private final void n() {
        YYTextView r0 = this.d;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new s(this));
    L5:
        RecycleImageView r1 = this.b;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new t(this));
    L8:
        RecycleImageView r2 = this.c;
        if (r2 == null) goto L11;
        r2.setOnClickListener(new u(this));
    L11:
        YYImageView r3 = this.g;
        if (r3 == null) goto L15;
        r3.setOnClickListener(new v(this));
        return;
    }

    private static final void o(w r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f();
    }

    private static final void p(w r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Gender r2 = Gender.MALE;
        r0.h(r2);
        r0.u(r2);
    }

    private static final void q(w r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Gender r2 = Gender.FEMALE;
        r0.h(r2);
        r0.u(r2);
    }

    private static final void r(w r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l().dismiss();
        r0.j(r0.j);
    }

    private final void x(Gender r8) {
        long r2 = 1;
        if (r8 == Gender.MALE) goto L6;
        r2 = 0;
    L6:
        UserInfoKS r9 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r9, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L12;
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) r1.U(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L13;
        r0.ar(new UserInfo.Builder().sex(1L).flag_bit(1L).build(), new UserInfo.Builder().sex(Long.valueOf(r2)).flag_bit(Long.valueOf(r9.flatBit & (-3))).build(), new b(this));
        return;
    L13:
        return;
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
    public void init(@Nullable Dialog r2) {
        Intrinsics.e(r2);
        v(r2);
        r2.setContentView(R.layout.dialog_gener_select_layout);
        r2.setCancelable(false);
        this.b = (RecycleImageView) r2.findViewById(R.id.iv_male);
        this.c = (RecycleImageView) r2.findViewById(R.id.iv_female);
        this.d = (YYTextView) r2.findViewById(R.id.tvBtn);
        this.g = (YYImageView) r2.findViewById(R.id.icon_close);
        this.f = (YYTextView) r2.findViewById(R.id.tv_content);
        n();
    }

    @NotNull
    public final y k() {
        return this.a;
    }

    @NotNull
    public final Dialog l() {
        Dialog r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mDialog");
        return null;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "test");
        YYTextView r0 = this.d;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    public final void t(@NotNull GenderDialogType r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.i = r2;
    }

    public final void u(@NotNull Gender r2) {
        Intrinsics.checkNotNullParameter(r2, "gender");
        this.j = r2;
        g();
    }

    public final void v(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void w() {
        l().show();
    }
}
