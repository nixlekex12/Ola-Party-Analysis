package com.yy.hiyo.newhome.homgdialog.rate;

import android.app.Dialog;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final a a;

    public interface a {
        void a(@NotNull String r1);

        void onClose();
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ YYTextView a;
        final /* synthetic */ View b;
        final /* synthetic */ YYTextView c;
        final /* synthetic */ YYEditText d;
        final /* synthetic */ d f;

        b(YYTextView r1, View r2, YYTextView r3, YYEditText r4, d r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        public static /* synthetic */ void a(YYEditText r0, View r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void b(d r0, YYEditText r1, View r2) {
            c(r0, r1, r2);
        }

        private static final void c(d r0, YYEditText r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            d.c(r0).a(r1.getText().toString());
        }

        private static final void d(YYEditText r0, View r1) {
            r0.setHintTextColor(x0.b(R.color.error_toast_bg));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("(");
            if (r4 == null) goto L5;
            int r1 = r4.length();
        L6:
            r0.append(r1);
            r0.append("/");
            r0.append("500");
            r0.append(")");
            YYTextView r2 = this.a;
            if (r2 == null) goto L10;
            r2.setText(r0.toString());
        L10:
            if (r4 == null) goto L12;
            String r5 = r4.toString();
        L14:
            if (p1.G(r5) == false) goto L21;
            View r6 = this.b;
            if (r6 == null) goto L18;
            com.yy.weight.extensions.k.E(r6);
        L18:
            YYTextView r7 = this.c;
            if (r7 == null) goto L28;
            final d r3 = this.f;
            final YYEditText r8 = this.d;
            r7.setOnClickListener(new e(r3, r8));
            return;
        L28:
            return;
        L21:
            this.d.setHintTextColor(x0.b(R.color.dialog_hint));
            View r9 = this.b;
            if (r9 == null) goto L24;
            com.yy.weight.extensions.k.Y(r9);
        L24:
            YYTextView r10 = this.c;
            if (r10 == null) goto L30;
            final YYEditText r11 = this.d;
            r10.setOnClickListener(new f(r11));
            return;
        L30:
            return;
        L12:
            r5 = null;
            goto L14
        L5:
            r1 = 0;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public d(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void a(YYEditText r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(d r0, View r1) {
        d(r0, r1);
    }

    public static final /* synthetic */ a c(d r0) {
        return r0.a;
    }

    private static final void d(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onClose();
    }

    private static final void e(YYEditText r0, View r1) {
        if (r0 == null) goto L5;
        r0.setHintTextColor(x0.b(R.color.error_toast_bg));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.r0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r10) {
        if (r10 == null) goto L4;
        r10.setContentView(R.layout.dialog_make_complaints);
    L4:
        RecycleImageView r0 = null;
        if (r10 == null) goto L7;
        final YYEditText r1 = (YYEditText) r10.findViewById(R.id.et_content);
    L8:
        if (r10 == null) goto L10;
        YYTextView r3 = (YYTextView) r10.findViewById(R.id.tv_counter);
    L11:
        if (r10 == null) goto L13;
        YYTextView r8 = (YYTextView) r10.findViewById(R.id.btn_submit);
    L14:
        if (r10 == null) goto L16;
        View r4 = r10.findViewById(R.id.filter);
    L17:
        if (r10 == null) goto L19;
        r0 = (RecycleImageView) r10.findViewById(R.id.iv_close);
    L19:
        if (r0 == null) goto L21;
        r0.setOnClickListener(new com.yy.hiyo.newhome.homgdialog.rate.b(this));
    L21:
        if (r1 == null) goto L23;
        r1.addTextChangedListener(new b(r3, r4, r8, r1, this));
    L23:
        if (r8 == null) goto L25;
        r8.setOnClickListener(new c(r1));
    L25:
        if (r10 == null) goto L30;
        Window r11 = r10.getWindow();
        if (r11 == null) goto L31;
        r11.clearFlags(131072);
        return;
    L31:
        return;
    L30:
        return;
    L16:
        r4 = null;
        goto L17
    L13:
        r8 = null;
        goto L14
    L10:
        r3 = null;
        goto L11
    L7:
        r1 = null;
        goto L8
    }
}
