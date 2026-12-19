package com.yy.hiyo.channel.component.announcement.ui;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final NoticePresenter a;

    @NotNull
    private final String b;

    @Nullable
    private NoticeEditText c;

    @Nullable
    private TextView d;

    @Nullable
    private View f;

    @Nullable
    private YYImageView g;

    @Nullable
    private com.yy.appbase.inputfilter.a h;
    private boolean i;

    @Nullable
    private String j;

    @Nullable
    private NoticeCountView k;

    public static final class a implements TextWatcher {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            String r3 = r2.toString();
            d.v(this.a, r3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    public d(@NotNull Context r2, @NotNull NoticePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mPresenter");
        super(r2, R.style.normal_yydialog);
        this.a = r3;
        this.b = "NoticeDialog";
        this.i = r3.xf();
        this.j = r3.sf();
        z();
    }

    private static final void B(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    private final void C() {
        InputFilter[] r0 = {this.h};
        NoticeEditText r1 = this.c;
        Intrinsics.e(r1);
        r1.setFilters(r0);
        NoticeEditText r2 = this.c;
        Intrinsics.e(r2);
        r2.addTextChangedListener(new a(this));
        NoticeEditText r3 = this.c;
        Intrinsics.e(r3);
        r3.setTextPasteCallback(new b(this));
        TextView r4 = this.d;
        Intrinsics.e(r4);
        r4.setOnClickListener(new c(this));
    }

    private static final void D(d r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        NoticeEditText r0 = r4.c;
        Intrinsics.e(r0);
        int r1 = r0.getSelectionStart();
        NoticeEditText r5 = r4.c;
        Intrinsics.e(r5);
        Editable r6 = r5.getEditableText();
        ClipData r2 = q1.g(com.yy.base.g.b).getPrimaryClip();
        if (r2 == null) goto L5;
        ClipData.Item r3 = r2.getItemAt(0);
    L6:
        if (r3 != null) goto L8;
        return;
    L8:
        if (r2.getItemAt(0).getText() == null) goto L24;
        String r7 = r2.getItemAt(0).getText().toString();
        if (p1.E(r7) == false) goto L13;
        return;
    L13:
        if (com.yy.appbase.inputfilter.b.a(r6) < 500) goto L15;
        return;
    L15:
        String r8 = com.yy.appbase.inputfilter.b.b(r6, r7).toString();
        if (r1 >= 0) goto L18;
    L21:
        r6.append(r8);
        return;
    L18:
        if (r1 >= r6.length()) goto L21;
        r6.insert(r1, r8);
        return;
    L24:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void E(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NoticeEditText r3 = r1.c;
        Intrinsics.e(r3);
        String r4 = r3.getText().toString();
        r1.a.Af(r4, false);
    }

    private final void F(String r2) {
        int r3 = com.yy.appbase.inputfilter.b.a(r2);
        NoticeCountView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setCurEditCount(r3);
        return;
    }

    private final void H() {
        NoticeEditText r0 = this.c;
        Intrinsics.e(r0);
        r0.setText(this.j);
        NoticeEditText r1 = this.c;
        Intrinsics.e(r1);
        String r2 = this.j;
        Intrinsics.e(r2);
        r1.setSelection(r2.length());
    }

    public static /* synthetic */ void p(d r0) {
        D(r0);
    }

    public static /* synthetic */ void r(d r0, View r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void s(d r0, View r1) {
        B(r0, r1);
    }

    public static final /* synthetic */ void v(d r0, String r1) {
        r0.F(r1);
    }

    private final void z() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_loop_mic_notice_dialog, null);
        Intrinsics.checkNotNullExpressionValue(r0, "from(context).inflate(R.…_mic_notice_dialog, null)");
        setContentView(r0, new ViewGroup.LayoutParams((int) (((double) a1.f().m()) * 0.88d), -2));
        Window r1 = getWindow();
        Intrinsics.e(r1);
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.gravity = 17;
        Window r3 = getWindow();
        Intrinsics.e(r3);
        r3.setAttributes(r2);
        if (this.i == false) goto L5;
        Window r4 = getWindow();
        Intrinsics.e(r4);
        r4.clearFlags(131072);
        Window r5 = getWindow();
        Intrinsics.e(r5);
        r5.setSoftInputMode(4);
    L5:
        this.k = (NoticeCountView) r0.findViewById(R.id.tv_count);
        this.g = (YYImageView) r0.findViewById(R.id.img_close);
        NoticeCountView r6 = this.k;
        if (r6 == null) goto L8;
        r6.setMaxCount(500);
    L8:
        this.c = (NoticeEditText) r0.findViewById(R.id.ed_notice);
        this.d = (TextView) r0.findViewById(R.id.tv_ok);
        this.f = r0.findViewById(R.id.root_view);
        this.h = new com.yy.appbase.inputfilter.a();
        C();
        YYImageView r7 = this.g;
        if (r7 == null) goto L12;
        r7.setOnClickListener(new com.yy.hiyo.channel.component.announcement.ui.a(this));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        this.j = this.a.sf();
        H();
    }
}
