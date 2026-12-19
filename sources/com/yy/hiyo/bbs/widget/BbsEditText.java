package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.taskexecutor.u;
import com.yy.weight.edit.FixEditTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class BbsEditText extends FixEditTextView {

    @NotNull
    public static final a h = null;

    public static class GroupTextSpan extends TextAppearanceSpan {
        private boolean allowSelected;

        public GroupTextSpan(int r2, boolean r3) {
            super(com.yy.base.g.b, r2);
            this.allowSelected = r3;
        }

        public /* synthetic */ GroupTextSpan(int r1, boolean r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = true;
        L5:
            this(r1, r2);
        }

        public final boolean getAllowSelected() {
            return this.allowSelected;
        }

        public final void setAllowSelected(boolean r1) {
            this.allowSelected = r1;
        }
    }

    public static final class TextAtSpan extends GroupTextSpan {

        @NotNull
        private final String atNick;
        private final long atUid;

        public TextAtSpan(long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "atNick");
            super(R.style.style_post_at, false, 2, null);
            this.atUid = r5;
            this.atNick = r7;
        }

        @NotNull
        public final String getAtNick() {
            return this.atNick;
        }

        public final long getAtUid() {
            return this.atUid;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final SpannableStringBuilder a(@NotNull CharSequence r6, @NotNull String r7, long r8, boolean r10) {
            Intrinsics.checkNotNullParameter(r6, "text");
            Intrinsics.checkNotNullParameter(r7, "atNick");
            int r0 = Selection.getSelectionStart(r6);
            int r1 = Selection.getSelectionEnd(r6);
            if (r0 >= 0) goto L5;
            r0 = r6.length();
        L5:
            if (r1 >= 0) goto L8;
            r1 = r6.length();
        L8:
            if (r10 == false) goto L15;
            Character r11 = kotlin.text.h.o1(r6, r0 - 1);
            if (r11 == null) goto L15;
            if (r11.charValue() != '@') goto L15;
            r0 = r0 - 1;
        L15:
            com.yy.hiyo.bbs.base.bean.a r12 = new com.yy.hiyo.bbs.base.bean.a();
            r12.d(Integer.valueOf(r0));
            r12.e(r7);
            r12.f(r8);
            CharSequence r13 = "";
            if (r0 <= 0) goto L18;
            CharSequence r3 = r6.subSequence(0, r0);
        L20:
            if (r1 >= r6.length()) goto L22;
            r13 = r6.subSequence(r1, r6.length());
        L22:
            String r9 = '@' + r7 + ' ';
            GroupTextSpan r14 = b(r8, r7);
            SpannableStringBuilder r15 = new SpannableStringBuilder().append(r3).append(r9).append(r13);
            r15.setSpan(r14, r0, r9.length() + r0, 33);
            Intrinsics.checkNotNullExpressionValue(r15, "spanBuilder");
            return r15;
        L18:
            r3 = "";
            goto L20
        }

        @NotNull
        public final GroupTextSpan b(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "atNick");
            return new TextAtSpan(r2, r4);
        }
    }

    private final class b extends InputConnectionWrapper {

        @NotNull
        private final YYEditText a;
        final /* synthetic */ BbsEditText b;

        public b(@NotNull BbsEditText r2, InputConnection r3, @NotNull boolean r4, YYEditText r5) {
            Intrinsics.checkNotNullParameter(r3, "target");
            Intrinsics.checkNotNullParameter(r5, "editText");
            this.b = r2;
            super(r3, r4);
            this.a = r5;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int r3, int r4) {
            if (r3 != 1) goto L11;
            if (r4 != 0) goto L11;
            if (sendKeyEvent(new KeyEvent(0, 67)) == true) goto L8;
            return false;
        L8:
            if (sendKeyEvent(new KeyEvent(1, 67)) == false) goto L13;
            return true;
        L13:
            return false;
        L11:
            return super.deleteSurroundingText(r3, r4);
        }
    }

    @SourceDebugExtension
    private static final class c implements View.OnKeyListener {

        @NotNull
        private BbsEditText a;

        public c(@NotNull BbsEditText r2) {
            Intrinsics.checkNotNullParameter(r2, "editText");
            this.a = r2;
        }

        private final boolean a() {
            if (this.a.getSelectionStart() >= this.a.getSelectionEnd()) goto L5;
            return false;
        L5:
            Editable r0 = this.a.getText();
            int r1 = this.a.getSelectionStart();
            GroupTextSpan[] r3 = (GroupTextSpan[]) r0.getSpans(0, r0.length(), GroupTextSpan.class);
            Intrinsics.checkNotNullExpressionValue(r3, "spans");
            int r4 = r3.length;
            int r5 = 0;
        L6:
            if (r5 >= r4) goto L18;
            GroupTextSpan r6 = r3[r5];
            int r7 = r0.getSpanStart(r6);
            int r8 = r0.getSpanEnd(r6);
            if (r7 > r1) goto L11;
            if (r1 > r8) goto L11;
            boolean r10 = true;
        L12:
            if (r10 == true) goto L14;
            r5 = r5 + 1;
            goto L6
        L14:
            if (r6.getAllowSelected() == false) goto L16;
            r0.replace(r7, r8, "");
        L16:
            return true;
        L11:
            r10 = false;
            goto L12
        L18:
            return false;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(@Nullable View r2, int r3, @Nullable KeyEvent r4) {
            if (r3 != 67) goto L12;
            if (r4 != null) goto L6;
        L8:
            boolean r5 = false;
        L9:
            if (r5 == true) goto L11;
            return false;
        L11:
            return a();
        L6:
            if (r4.getAction() != 0) goto L8;
            r5 = true;
            goto L9
        L12:
            return false;
        }
    }

    static {
        h = new a(null);
    }

    public BbsEditText(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        d();
    }

    public BbsEditText(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        d();
    }

    private final void d() {
        setOnKeyListener(new c(this));
    }

    public static /* synthetic */ void i(BbsEditText r0, int r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void j(BbsEditText r0, int r1, int r2) {
        n(r0, r1, r2);
    }

    private final void k(final int r2) {
        u.W(new com.yy.hiyo.bbs.widget.a(this, r2));
    }

    private final void l(final int r2, final int r3) {
        u.W(new com.yy.hiyo.bbs.widget.b(this, r2, r3));
    }

    private static final void m(BbsEditText r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setSelection(r2);
    }

    private static final void n(BbsEditText r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setSelection(r2, r3);
    }

    @NotNull
    public final List<com.yy.hiyo.bbs.base.bean.a> getAtUserList() {
        ArrayList r0 = new ArrayList();
        int r4 = 0;
        TextAtSpan[] r1 = (TextAtSpan[]) getText().getSpans(0, getText().length(), TextAtSpan.class);
        Intrinsics.checkNotNullExpressionValue(r1, "spans");
        int r2 = r1.length;
    L3:
        if (r4 >= r2) goto L5;
        TextAtSpan r3 = r1[r4];
        int r5 = getText().getSpanStart(r3);
        com.yy.hiyo.bbs.base.bean.a r6 = new com.yy.hiyo.bbs.base.bean.a();
        r6.d(Integer.valueOf(r5));
        r6.f(r3.getAtUid());
        r6.e(r3.getAtNick());
        r0.add(r6);
        r4 = r4 + 1;
        goto L3
    L5:
        return r0;
    }

    @Override // com.yy.weight.edit.FixEditTextView, com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.weight.edit.FixEditTextView, android.widget.TextView, android.view.View
    @NotNull
    public InputConnection onCreateInputConnection(@NotNull EditorInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "outAttrs");
        InputConnection r4 = super.onCreateInputConnection(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "super.onCreateInputConnection(outAttrs)");
        return new b(this, r4, true, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, @Nullable Rect r3) {
        super.onFocusChanged(r1, r2, r3);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("BbsEditText", e);
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int r10, int r11) {
        super.onSelectionChanged(r10, r11);
        int r3 = 0;
        GroupTextSpan[] r0 = (GroupTextSpan[]) getText().getSpans(0, getText().length(), GroupTextSpan.class);
        Intrinsics.checkNotNullExpressionValue(r0, "spans");
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L32;
        GroupTextSpan r4 = r0[r2];
        int r5 = getText().getSpanStart(r4);
        int r6 = getText().getSpanEnd(r4);
        int r7 = r5 + 1;
        boolean r8 = true;
        if (r7 > r10) goto L8;
        if (r10 >= r6) goto L8;
        boolean r9 = true;
    L9:
        if (r9 == true) goto L17;
        if (r7 > r11) goto L13;
        if (r11 >= r6) goto L13;
    L14:
        if (r8 == true) goto L17;
        r2 = r2 + 1;
    L13:
        r8 = false;
    L17:
        int r12 = r10 - r5;
        int r13 = r6 - r10;
        int r14 = r12 - r13;
        if (r10 != r11) goto L23;
        if (r14 < 0) goto L21;
        k(r6);
        return;
    L21:
        k(r5);
        return;
    L23:
        if (r10 <= r5) goto L25;
        if (r13 <= r12) goto L30;
        l(r5, r11);
        return;
    L30:
        l(r6, r11);
        return;
    L25:
        if ((r6 - r11) <= (r11 - r5)) goto L27;
        l(r10, r5);
        return;
    L27:
        l(r10, r6);
        return;
    L8:
        r9 = false;
        goto L9
    L32:
        int r15 = r0.length;
    L33:
        if (r3 >= r15) goto L46;
        GroupTextSpan r16 = r0[r3];
        int r17 = getText().getSpanStart(r16);
        int r18 = getText().getSpanEnd(r16);
        if (r10 > r17) goto L45;
        if (r11 < r18) goto L45;
        if (r16.getAllowSelected() == true) goto L45;
        if ((r11 - r18) <= (r17 - r10)) goto L43;
        l(r18, r11);
        return;
    L43:
        l(r10, r17);
        return;
    L45:
        r3 = r3 + 1;
        goto L33
    }
}
