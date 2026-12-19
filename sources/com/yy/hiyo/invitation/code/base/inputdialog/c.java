package com.yy.hiyo.invitation.code.base.inputdialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.appbase.common.d;
import com.yy.appbase.common.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.dialog.frame.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.internalinvite.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {
    private int a;

    @NotNull
    private final Function1<Boolean, Unit> b;
    private boolean c;

    @Nullable
    private View d;
    private boolean f;

    public static final class a implements e<d<Boolean>> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public void a(@Nullable d<Boolean> r6) {
            if (r6 == null) goto L5;
            boolean r1 = Intrinsics.c(r6.b(), Boolean.TRUE);
        L7:
            if (r1 == false) goto L10;
            this.a.d().invoke(Boolean.TRUE);
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "bind_succeed");
            String r2 = "buildHiidoEvent(EVENT_ID…tion_id\", \"bind_succeed\")";
        L9:
            Intrinsics.checkNotNullExpressionValue(r7, r2);
            com.yy.appbase.extensions.e.b(r7);
            this.a.g(false);
            return;
        L10:
            this.a.d().invoke(Boolean.FALSE);
            Intrinsics.e(r6);
            int r8 = r6.a();
            if (r8 != ECode.E_CODE_INVITE_CODE_NOT_EXIST.getValue()) goto L14;
            String r9 = "2";
        L17:
            r7 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "bind_fail").p("status", r9);
            r2 = "buildHiidoEvent(EVENT_ID…status\", errorCodeString)";
            goto L9
        L14:
            if (r8 != ECode.E_CODE_INVITE_CODE_USED.getValue()) goto L16;
            r9 = "1";
            goto L17
        L16:
            r9 = "0";
            goto L17
        L5:
            r1 = false;
            goto L7
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(d<Boolean> r1) {
            a(r1);
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            c.c(this.a, String.valueOf(r1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(int r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "cb");
        this.a = r2;
        this.b = r3;
        this.c = true;
    }

    public static /* synthetic */ void a(YYEditText r0, c r1, View r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        e(r0, r1);
    }

    public static final /* synthetic */ void c(c r0, String r1) {
        r0.h(r1);
    }

    private static final void e(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void f(YYEditText r2, c r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "enter_party_click");
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(EVENT_ID…id\", \"enter_party_click\")");
        com.yy.appbase.extensions.e.b(r5);
        String r6 = r2.getText().toString();
        if (TextUtils.isEmpty(r6) == false) goto L7;
        ToastUtils.l(g.b, R.string.invitation_code_input_empty_tips);
        return;
    L7:
        if (r3.f == false) goto L10;
        ToastUtils.l(g.b, R.string.invitation_code_is_requesting);
        return;
    L10:
        r3.f = true;
        ((com.yy.hiyo.invitation.code.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.invitation.code.base.service.a.class)).o7(r3.a, r6, new a(r3));
    }

    private final void h(String r2) {
        View r0 = this.d;
        if (r0 == null) goto L7;
        r0.setEnabled(!TextUtils.isEmpty(r2));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final Function1<Boolean, Unit> d() {
        return this.b;
    }

    public final void g(boolean r1) {
        this.f = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.l1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        r5.setCancelable(this.c);
        r5.setCanceledOnTouchOutside(this.c);
        Window r0 = r5.getWindow();
        if (r0 == null) goto L5;
        r0.clearFlags(131072);
        r0.setSoftInputMode(4);
        b r1 = new b(this);
        r0.setContentView(R.layout.layout_invitation_code_dialog);
        final YYEditText r2 = (YYEditText) r0.findViewById(R.id.et_input);
        r2.addTextChangedListener(r1);
        r0.setBackgroundDrawable(new ColorDrawable(0));
        r0.setLayout(-1, -1);
        r0.findViewById(R.id.icon_close).setOnClickListener(new com.yy.hiyo.invitation.code.base.inputdialog.a(r5));
        View r6 = r0.findViewById(R.id.okBtn);
        this.d = r6;
        Intrinsics.e(r6);
        r6.setOnClickListener(new com.yy.hiyo.invitation.code.base.inputdialog.b(r2, this));
    L5:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "code_page_expose");
        Intrinsics.checkNotNullExpressionValue(r7, "buildHiidoEvent(EVENT_ID…_id\", \"code_page_expose\")");
        com.yy.appbase.extensions.e.b(r7);
    }
}
