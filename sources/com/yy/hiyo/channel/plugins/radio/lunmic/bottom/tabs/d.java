package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.SelectStatus;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.announcement.ui.NoticeCountView;
import com.yy.hiyo.channel.component.announcement.ui.NoticeEditText;
import com.yy.hiyo.channel.component.announcement.ui.NoticePushSelectView;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends YYConstraintLayout implements r {

    @NotNull
    private final NoticePresenter d;
    private final boolean f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.bottom.f g;

    @NotNull
    private final NoticeCountView h;

    @NotNull
    private final NoticeEditText i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final TextView k;

    @NotNull
    private final NoticePushSelectView l;

    @NotNull
    private final View m;

    @Nullable
    private com.yy.appbase.inputfilter.a n;

    @Nullable
    private String o;

    public static final class a implements TextWatcher {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            String r3 = r2.toString();
            d.u3(this.a, r3);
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

    public d(@NotNull Context r2, @NotNull NoticePresenter r3, boolean r4, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.bottom.f r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "presenter");
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r2);
        this.d = r3;
        this.f = r4;
        this.g = r5;
        View.inflate(r2, R.layout.layout_loop_mic_item_anchor_notice_tab, this);
        View r6 = findViewById(R.id.loopmic_count_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.loopmic_count_tv)");
        NoticeCountView r7 = (NoticeCountView) r6;
        this.h = r7;
        r7.setMaxCount(500);
        View r8 = findViewById(R.id.loopmic_notice_tv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.loopmic_notice_tv)");
        YYTextView r9 = (YYTextView) r8;
        this.j = r9;
        View r10 = findViewById(R.id.loopmic_notice_ed);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.loopmic_notice_ed)");
        this.i = (NoticeEditText) r10;
        View r11 = findViewById(R.id.loopmic_ok_tv);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.loopmic_ok_tv)");
        this.k = (TextView) r11;
        View r12 = findViewById(R.id.loopmic_notice_push_select_v);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.loopmic_notice_push_select_v)");
        this.l = (NoticePushSelectView) r12;
        View r13 = findViewById(R.id.loopmic_no_content_v);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.loopmic_no_content_v)");
        this.m = r13;
        this.n = new com.yy.appbase.inputfilter.a();
        v3();
        r9.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        r9.setTextIsSelectable(true);
        r9.setAutoLinkMask(1);
        r9.setLinkTextColor(x0.b(R.color.color_335aff));
        show();
    }

    private static final void B3(d r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.j();
    }

    public static /* synthetic */ void r3(d r0) {
        setListener$lambda$0(r0);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        w3(r0, r1);
    }

    private static final void setListener$lambda$0(d r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        int r0 = r4.i.getSelectionStart();
        Editable r5 = r4.i.getEditableText();
        ClipData r1 = q1.g(com.yy.base.g.b).getPrimaryClip();
        if (r1 == null) goto L5;
        ClipData.Item r3 = r1.getItemAt(0);
    L6:
        if (r3 != null) goto L8;
        return;
    L8:
        if (r1.getItemAt(0).getText() == null) goto L24;
        String r2 = r1.getItemAt(0).getText().toString();
        if (p1.E(r2) == false) goto L13;
        return;
    L13:
        if (com.yy.appbase.inputfilter.b.a(r5) < 500) goto L15;
        return;
    L15:
        String r6 = com.yy.appbase.inputfilter.b.b(r5, r2).toString();
        if (r0 >= 0) goto L18;
    L21:
        r5.append(r6);
        return;
    L18:
        if (r0 >= r5.length()) goto L21;
        r5.insert(r0, r6);
        return;
    L24:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void show() {
        this.o = this.d.sf();
        z3();
    }

    public static /* synthetic */ void t3(d r0, Boolean r1) {
        B3(r0, r1);
    }

    public static final /* synthetic */ void u3(d r0, String r1) {
        r0.y3(r1);
    }

    private final void v3() {
        com.yy.appbase.inputfilter.a r1 = this.n;
        Intrinsics.e(r1);
        this.i.setFilters(new InputFilter[]{r1});
        this.i.addTextChangedListener(new a(this));
        this.i.setTextPasteCallback(new b(this));
        this.k.setOnClickListener(new c(this));
    }

    private static final void w3(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r4 = r2.i.getText().toString();
        if (r2.l.getCurrSelectStatus() != SelectStatus.SELETED) goto L5;
        boolean r0 = true;
    L6:
        r2.d.Af(r4, r0);
        r2.g.j();
        LoopMicReportTrack.a.t(r2.d.getChannel());
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void y3(String r2) {
        int r3 = com.yy.appbase.inputfilter.b.a(r2);
        this.h.setCurEditCount(r3);
    }

    private final void z3() {
        if (this.f == false) goto L6;
        com.yy.weight.extensions.k.E(this.j);
        com.yy.weight.extensions.k.E(this.m);
        com.yy.weight.extensions.k.Y(this.i);
        com.yy.weight.extensions.k.Y(this.h);
        com.yy.weight.extensions.k.Y(this.k);
        this.i.setText(this.o);
        NoticeEditText r0 = this.i;
        String r1 = this.o;
        Intrinsics.e(r1);
        r0.setSelection(r1.length());
        String r2 = this.o;
        Intrinsics.e(r2);
        y3(r2);
        com.yy.weight.extensions.k.Y(this.l);
        this.l.y3();
        this.l.w3(this.d.e());
        return;
    L6:
        if (TextUtils.isEmpty(this.o) == true) goto L8;
        com.yy.weight.extensions.k.Y(this.j);
        com.yy.weight.extensions.k.E(this.m);
        this.j.setText(this.o);
        com.yy.hiyo.channel.component.base.util.b.a.a(this.j, new com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.a(this));
    L9:
        com.yy.weight.extensions.k.E(this.i);
        com.yy.weight.extensions.k.E(this.h);
        com.yy.weight.extensions.k.E(this.k);
        com.yy.weight.extensions.k.E(this.l);
        return;
    L8:
        com.yy.weight.extensions.k.E(this.j);
        com.yy.weight.extensions.k.Y(this.m);
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.r
    public void onHide() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.r
    public void onShow() {
        show();
    }
}
