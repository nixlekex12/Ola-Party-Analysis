package com.yy.hiyo.pk.video.business;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.pk.databinding.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {

    @NotNull
    public static final C2212b f = null;

    @NotNull
    private final Context a;

    @Nullable
    private final c b;

    @NotNull
    private final String c;

    @NotNull
    private final x d;

    @SourceDebugExtension
    public static final class a implements TextWatcher {

        @NotNull
        private String a;
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
            this.a = "";
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r10) {
            if (r10 != null) goto L4;
            return;
        L4:
            boolean r2 = false;
            int r3 = 0;
            r3 = 0;
            r2 = false;
            int r4 = 0;
            r4 = 0;
            if (p1.A(this.a) == 50) goto L7;
        L15:
            String r0 = r10.toString();
            int r5 = r0.length() - 1;
            int r6 = 0;
            boolean r7 = false;
        L16:
            if (r6 > r5) goto L32;
            if (r7 == true) goto L19;
            int r8 = r6;
        L21:
            if (Intrinsics.h(r0.charAt(r8), 32) > 0) goto L23;
            boolean r9 = true;
        L24:
            if (r7 == false) goto L25;
            if (r9 == false) goto L32;
            r5 = r5 - 1;
            goto L16
        L25:
            if (r9 == false) goto L26;
            r6 = r6 + 1;
            goto L16
        L26:
            r7 = true;
            goto L16
        L23:
            r9 = false;
            goto L24
        L19:
            r8 = r5;
        L32:
            if (r0.subSequence(r6, r5 + 1).toString().length() != 0) goto L34;
            boolean r1 = true;
        L35:
            if (r1 == false) goto L38;
            YYButton r11 = b.p(this.b).b;
        L37:
            r11.setEnabled(r2);
            return;
        L38:
            StringBuilder r12 = new StringBuilder(r10.toString());
            if (p1.A(r12.toString()) >= 50) goto L41;
            r11 = b.p(this.b).b;
            if (p1.A(r12.toString()) <= 0) goto L37;
            r2 = true;
            goto L37
        L41:
            if (p1.A(r12.toString()) > 50) goto L43;
        L56:
            b.p(this.b).b.setEnabled(true);
            return;
        L43:
            if (p1.A(r12.toString()) <= 50) goto L45;
            r12 = r12.deleteCharAt(r12.length() - 1);
            Intrinsics.checkNotNullExpressionValue(r12, "sb.deleteCharAt(sb.length - 1)");
            goto L43
        L45:
            YYEditText r13 = b.p(this.b).c;
            if (r13 == null) goto L48;
            r13.setText(r12.toString());
        L48:
            YYEditText r14 = b.p(this.b).c;
            if (r14 == null) goto L56;
            YYEditText r15 = b.p(this.b).c;
            if (r15 == null) goto L55;
            Editable r16 = r15.getText();
            if (r16 == null) goto L55;
            r4 = r16.length();
        L55:
            r14.setSelection(r4);
            goto L56
        L34:
            r1 = false;
            goto L35
        L7:
            if (p1.A(r10.toString()) <= 50) goto L15;
            b.p(this.b).c.setText(this.a);
            YYEditText r17 = b.p(this.b).c;
            YYEditText r18 = b.p(this.b).c;
            if (r18 == null) goto L13;
            Editable r19 = r18.getText();
            if (r19 == null) goto L13;
            r3 = r19.length();
        L13:
            r17.setSelection(r3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            this.a = r1.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.b$b, reason: collision with other inner class name */
    public static final class C2212b {
        private C2212b() {
        }

        public /* synthetic */ C2212b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface c {
        @NotNull
        String a();

        void b(@Nullable Dialog r1, @Nullable String r2);
    }

    static {
        f = new C2212b(null);
    }

    public b(@NotNull Context r3, @Nullable c r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, R.style.cTransparentDialog);
        this.a = r3;
        this.b = r4;
        this.c = "";
        x r5 = x.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(layoutInflater)");
        this.d = r5;
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(w0.j(r3) - f.f, -2);
        setContentView(r5.b(), r0);
        r5.d.setOnClickListener(this);
        r5.b.setOnClickListener(this);
        r5.f.setOnClickListener(this);
        r5.c.addTextChangedListener(new a(this));
    }

    public static final /* synthetic */ x p(b r0) {
        return r0.d;
    }

    private final void r() {
        c r0 = this.b;
        if (r0 == null) goto L5;
        String r1 = r0.a();
    L6:
        s(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void s(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.d.c.setText(r2);
    L5:
        YYEditText r3 = this.d.c;
        r3.setSelection(r3.getText().length());
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View r0 = getCurrentFocus();
        if ((r0 instanceof TextView) == false) goto L5;
        a0.b(this.a, r0);
    L5:
        super.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        if (r3.getId() != R.id.iv_close) goto L6;
        dismiss();
        return;
    L6:
        if (r3.getId() != R.id.btn_save) goto L13;
        String r4 = this.d.c.getText().toString();
        if (p1.E(r4) == true) goto L17;
        c r0 = this.b;
        if (r0 == null) goto L18;
        r0.b(this, r4);
        return;
    L18:
        return;
    L17:
        return;
    L13:
        if (r3.getId() != R.id.iv_random) goto L20;
        r();
        return;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r();
        return;
    L5:
        s(r2);
    }
}
