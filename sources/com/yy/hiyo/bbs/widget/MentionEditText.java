package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class MentionEditText extends AppCompatEditText {

    @NotNull
    public static final b u = null;

    @NotNull
    private static final String v = null;

    @NotNull
    private static final String w = null;

    @NotNull
    private static final String x = null;

    @NotNull
    private static final String y = null;

    @NotNull
    private final Map<String, Pattern> a;

    @Nullable
    private Runnable b;
    private int c;
    private boolean d;

    @Nullable
    private i f;

    @NotNull
    private final List<i> g;

    @Nullable
    private g h;

    @NotNull
    private String i;
    private boolean j;

    @NotNull
    private List<a> k;

    @Nullable
    private h l;
    private int m;
    private boolean n;
    private int o;
    private int p;

    @NotNull
    private CharSequence q;

    @NotNull
    private String r;
    private int s;

    @NotNull
    private final o t;

    public static final class a {
        private int a;
        private int b;

        @NotNull
        private String c;
        private long d;

        public a() {
            this.c = "";
        }

        public final int a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }

        public final long d() {
            return this.d;
        }

        public final void e(int r1) {
            this.b = r1;
        }

        public final void f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.c = r2;
        }

        public final void g(int r1) {
            this.a = r1;
        }

        public final void h(long r1) {
            this.d = r1;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return MentionEditText.l();
        }

        @NotNull
        public final String b() {
            return MentionEditText.m();
        }
    }

    private final class c extends InputConnectionWrapper {

        @NotNull
        private final EditText a;
        final /* synthetic */ MentionEditText b;

        public c(@NotNull MentionEditText r2, InputConnection r3, @NotNull boolean r4, MentionEditText r5) {
            Intrinsics.checkNotNullParameter(r3, "target");
            Intrinsics.checkNotNullParameter(r5, "editText");
            this.b = r2;
            super(r3, r4);
            this.a = r5;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int r5, int r6) {
            if (r5 != 1) goto L15;
            if (r6 != 0) goto L15;
        L12:
            e = move-exception;
            com.yy.base.logger.m.c("MentionEditText", "deleteSurroundingText sendKeyEvent error", e, new Object[0]);
            goto L15
        L7:
            if (sendKeyEvent(new KeyEvent(0, 67)) == false) goto L11;
            if (sendKeyEvent(new KeyEvent(1, 67)) == false) goto L11;
            return true;
        L11:
            return false;
        L15:
            return super.deleteSurroundingText(r5, r6);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(@NotNull KeyEvent r6) {
            Intrinsics.checkNotNullParameter(r6, "event");
            if (r6.getAction() != 0) goto L28;
            if (r6.getKeyCode() != 67) goto L28;
            int r0 = this.a.getSelectionStart();
            int r1 = this.a.getSelectionEnd();
            i r2 = MentionEditText.k(this.b, r0, r1);
            if (r2 != null) goto L15;
            MentionEditText.q(this.b, false);
            return super.sendKeyEvent(r6);
        L11:
            e = move-exception;
            com.yy.base.logger.m.c("MentionEditText", "sendKeyEvent error", e, new Object[0]);
            return true;
        L15:
            if (MentionEditText.f(this.b) == true) goto L23;
            if (r0 == r2.c()) goto L23;
            if (MentionEditText.e(this.b) == false) goto L26;
            MentionEditText.q(this.b, true);
            MentionEditText.r(this.b, r2);
            setSelection(r2.d(), r2.c());
        L26:
            return true;
        L23:
            if (MentionEditText.e(this.b) == false) goto L26;
            MentionEditText.q(this.b, false);
            return super.sendKeyEvent(r6);
        L28:
            return super.sendKeyEvent(r6);
        }
    }

    private final class d implements TextWatcher {
        final /* synthetic */ MentionEditText a;

        public d(MentionEditText r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(MentionEditText r0) {
            b(r0);
        }

        private static final void b(MentionEditText r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.setCursorVisible(true);
            r1.setSelection(MentionEditText.b(r1));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r4) {
            Intrinsics.checkNotNullParameter(r4, "editable");
            this.a.removeTextChangedListener(this);
            if (this.a.getLineCount() <= MentionEditText.g(this.a)) goto L7;
            MentionEditText r5 = this.a;
            r5.setTopicText(MentionEditText.c(r5));
            MentionEditText r6 = this.a;
            r6.setText(MentionEditText.d(r6));
            final MentionEditText r7 = this.a;
            r7.postDelayed(new k(r7), 200);
            this.a.setCursorVisible(false);
            g r8 = this.a.getMOnInputListener();
            if (r8 == null) goto L7;
            r8.c();
        L7:
            this.a.addTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "charSequence");
            MentionEditText r5 = this.a;
            MentionEditText.o(r5, MentionEditText.h(r5));
            MentionEditText.p(this.a, r1.toString());
            MentionEditText.n(this.a, r2);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    private final class e implements TextWatcher {
        final /* synthetic */ MentionEditText a;

        public e(MentionEditText r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "editable");
            g r0 = this.a.getMOnInputListener();
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "charSequence");
            if (r4 == 1) goto L5;
        L14:
            MentionEditText r5 = this.a;
            MentionEditText.t(r5, r5.getMentionTextLength());
            g r6 = this.a.getMOnInputListener();
            if (r6 == null) goto L24;
            r6.b(this.a.getEditableText().toString(), this.a.getEditableText().toString().length());
            return;
        L24:
            return;
        L5:
            if (TextUtils.isEmpty(r1) == true) goto L14;
            char r7 = r1.toString().charAt(r2);
            Iterator r8 = MentionEditText.j(this.a).entrySet().iterator();
        L8:
            if (r8.hasNext() == false) goto L14;
            String r9 = (String) ((Map.Entry) r8.next()).getKey();
            if (Intrinsics.c(r9, String.valueOf(r7)) == false) goto L8;
            if (MentionEditText.i(this.a) == null) goto L8;
            h r10 = MentionEditText.i(this.a);
            Intrinsics.e(r10);
            r10.a(r9);
            goto L14
        }
    }

    @SourceDebugExtension
    private static final class f implements View.OnKeyListener {

        @NotNull
        private MentionEditText a;

        public f(@NotNull MentionEditText r2) {
            Intrinsics.checkNotNullParameter(r2, "editText");
            this.a = r2;
        }

        private final boolean a() {
            String r0 = String.valueOf(this.a.getText());
            int r1 = this.a.getSelectionStart();
            Iterator<T> r2 = this.a.getMAtList().iterator();
            int r4 = -1;
            int r5 = 0;
        L4:
            if (r2.hasNext() == false) goto L12;
            Object r6 = r2.next();
            int r7 = r5 + 1;
            if (r5 >= 0) goto L8;
            r.v();
        L8:
            a r8 = (a) r6;
            if ((r8.c() + r8.a()) != r1) goto L11;
            r4 = r5;
        L11:
            r5 = r7;
            goto L4
        L12:
            if (r4 < 0) goto L33;
            int r3 = this.a.getMAtList().get(r4).c();
            int r9 = this.a.getMAtList().get(r4).a();
            int r10 = r3 + r9;
            if (r3 >= 0) goto L17;
            com.yy.base.logger.m.w("PETERTEST", "delete at warn start ", new Object[0]);
            return false;
        L17:
            Iterator<T> r11 = this.a.getMAtList().iterator();
            int r12 = 0;
        L19:
            if (r11.hasNext() == false) goto L27;
            Object r13 = r11.next();
            int r14 = r12 + 1;
            if (r12 >= 0) goto L23;
            r.v();
        L23:
            a r15 = (a) r13;
            if (r12 <= r4) goto L26;
            r15.g(r15.c() - r9);
        L26:
            r12 = r14;
            goto L19
        L27:
            this.a.getMAtList().remove(r4);
            MentionEditText.s(this.a, false);
            this.a.setText(kotlin.text.h.z0(r0, r3, r10).toString());     // Catch: Exception -> L30
            this.a.setSelection(r3);     // Catch: Exception -> L30
            return true;
        L30:
            com.yy.base.logger.m.w("MentionEditText", "removeRange fail: " + r3 + ' ' + r10, new Object[0]);
            return true;
        L33:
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

    public interface g {
        void a(@Nullable Editable r1);

        void b(@NotNull String r1, int r2);

        void c();
    }

    public interface h {
        void a(@NotNull String r1);
    }

    private final class i {
        private int a;
        private int b;
        final /* synthetic */ MentionEditText c;

        public i(MentionEditText r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public final boolean a(int r2, int r3) {
            if (this.a <= r2) goto L5;
        L7:
            return false;
        L5:
            if (this.b < r3) goto L7;
            return true;
        }

        public final int b(int r4) {
            int r0 = this.a;
            int r2 = this.b;
            if (((r4 - r0) - (r2 - r4)) >= 0) goto L5;
            return r0;
        L5:
            return r2;
        }

        public final int c() {
            return this.a;
        }

        public final int d() {
            return this.b;
        }

        public final boolean e(int r3, int r4) {
            int r0 = this.a;
            if (r0 == r3) goto L5;
        L6:
            if (r0 == r4) goto L8;
        L10:
            return false;
        L8:
            if (this.b != r3) goto L10;
        L9:
            return true;
        L5:
            if (this.b == r4) goto L9;
            goto L6
        }

        public final boolean f(int r6, int r7) {
            int r0 = this.a;
            int r1 = r0 + 1;
            int r2 = this.b;
            if (r6 >= r2) goto L6;
            if (r1 > r6) goto L6;
            boolean r8 = true;
        L7:
            if (r8 == true) goto L14;
            int r3 = r0 + 1;
            if (r7 >= r2) goto L12;
            if (r3 > r7) goto L12;
            boolean r9 = true;
        L13:
            if (r9 == true) goto L14;
            return false;
        L12:
            r9 = false;
        L14:
            return true;
        L6:
            r8 = false;
            goto L7
        }
    }

    static {
        u = new b(null);
        v = "@";
        w = "@[\\u4e00-\\u9fa5\\w\\-]+";
        x = "#";
        y = "#[\\u4e00-\\u9fa5\\w\\-]+";
    }

    public MentionEditText(@NotNull Context r7, @NotNull AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "attrs");
        super(r7, r8);
        this.a = new LinkedHashMap();
        this.g = new ArrayList();
        this.i = "";
        this.j = true;
        this.k = new ArrayList();
        this.n = true;
        this.o = 500;
        this.p = 12;
        this.q = "";
        this.r = "";
        this.t = new o(-1, -1, 0, 4, null);
        C();
    }

    public MentionEditText(@NotNull Context r7, @NotNull AttributeSet r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "attrs");
        super(r7, r8, r9);
        this.a = new LinkedHashMap();
        this.g = new ArrayList();
        this.i = "";
        this.j = true;
        this.k = new ArrayList();
        this.n = true;
        this.o = 500;
        this.p = 12;
        this.q = "";
        this.r = "";
        this.t = new o(-1, -1, 0, 4, null);
        C();
    }

    private final i A(int r5, int r6) {
        List<i> r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        Intrinsics.e(r0);
        Iterator<i> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        i r2 = r1.next();
        if (r2.a(r5, r6) == false) goto L7;
        return r2;
    L11:
        return null;
    }

    private final i B(int r5, int r6) {
        List<i> r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        Intrinsics.e(r0);
        Iterator<i> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        i r2 = r1.next();
        if (r2.f(r5, r6) == false) goto L7;
        return r2;
    L11:
        return null;
    }

    private final void C() {
        this.c = -65536;
        setInputType(524288);
        addTextChangedListener(new e(this));
        addTextChangedListener(new d(this));
        setBackground(null);
        setOnKeyListener(new f(this));
    }

    private final void D(int r3, int r4, int r5) {
        int r6 = r4 - r5;
        Iterator<T> r7 = this.k.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        a r0 = (a) r7.next();
        if (r0.c() < r3) goto L4;
        r0.g(r0.c() - r6);
        goto L4
    }

    private final void F(int r4) {
        setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.o + r4)});
    }

    public static /* synthetic */ void a(MentionEditText r0) {
        setText$lambda$0(r0);
    }

    public static final /* synthetic */ int b(MentionEditText r0) {
        return r0.s;
    }

    public static final /* synthetic */ String c(MentionEditText r0) {
        return r0.r;
    }

    public static final /* synthetic */ CharSequence d(MentionEditText r0) {
        return r0.q;
    }

    public static final /* synthetic */ boolean e(MentionEditText r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean f(MentionEditText r0) {
        return r0.d;
    }

    public static final /* synthetic */ int g(MentionEditText r0) {
        return r0.p;
    }

    private final int getMentionLength() {
        if (p1.E(this.i) == false) goto L7;
        return 0;
    L7:
        return this.i.length() + 1;
    }

    public static final /* synthetic */ String h(MentionEditText r0) {
        return r0.i;
    }

    public static final /* synthetic */ h i(MentionEditText r0) {
        return r0.l;
    }

    public static final /* synthetic */ Map j(MentionEditText r0) {
        return r0.a;
    }

    public static final /* synthetic */ i k(MentionEditText r0, int r1, int r2) {
        return r0.A(r1, r2);
    }

    public static final /* synthetic */ String l() {
        return y;
    }

    public static final /* synthetic */ String m() {
        return x;
    }

    public static final /* synthetic */ void n(MentionEditText r0, int r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void o(MentionEditText r0, String r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void p(MentionEditText r0, CharSequence r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void q(MentionEditText r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void r(MentionEditText r0, i r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void s(MentionEditText r0, boolean r1) {
        r0.n = r1;
    }

    private static final void setText$lambda$0(MentionEditText r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Editable r0 = r1.getText();
        Intrinsics.e(r0);
        r1.setSelection(r0.length());
    }

    public static final /* synthetic */ void t(MentionEditText r0, int r1) {
        r0.F(r1);
    }

    private final void v(int r3, int r4, int r5) {
        int r6 = r5 - r4;
        Iterator<T> r7 = this.k.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        a r0 = (a) r7.next();
        if (r0.c() < r3) goto L4;
        r0.g(r0.c() + r6);
        goto L4
    }

    private final void w() {
        this.d = false;     // Catch: Exception -> L45
        List<i> r1 = this.g;     // Catch: Exception -> L45
        if (r1 == null) goto L6;
        Intrinsics.e(r1);     // Catch: Exception -> L45
        r1.clear();     // Catch: Exception -> L45
    L6:
        Editable r2 = getText();     // Catch: Exception -> L45
        if (r2 != null) goto L9;
    L40:
        List<a> r3 = this.k;     // Catch: Exception -> L45
        if (r3 == null) goto L43;
        r3.clear();     // Catch: Exception -> L45
    L43:
        this.i = "";     // Catch: Exception -> L45
        return;
    L9:
        if (TextUtils.isEmpty(r2.toString()) == true) goto L40;
        ForegroundColorSpan[] r4 = (ForegroundColorSpan[]) r2.getSpans(0, r2.length(), ForegroundColorSpan.class);     // Catch: Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r4, "oldSpans");     // Catch: Exception -> L45
        int r5 = r4.length;     // Catch: Exception -> L45
        int r6 = 0;
    L12:
        if (r6 >= r5) goto L15;
        r2.removeSpan(r4[r6]);     // Catch: Exception -> L45
        r6 = r6 + 1;     // Catch: Exception -> L45
        goto L12
    L15:
        if (this.k.size() <= 0) goto L26;
        Iterator<T> r7 = this.k.iterator();     // Catch: Exception -> L45
    L18:
        if (r7.hasNext() == false) goto L26;
        a r8 = (a) r7.next();     // Catch: Exception -> L45
        if (r8.c() < 0) goto L18;
        if (r8.c() > r2.length()) goto L18;
        if ((r8.c() + r8.a()) > r2.length()) goto L18;
        r2.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r8.c(), r8.c() + r8.a(), 33);     // Catch: Exception -> L45
    L26:
        int r9 = kotlin.text.h.h0(r2, this.i, 0, false, 6, null);     // Catch: Exception -> L45
        int r10 = this.i.length() + r9;     // Catch: Exception -> L45
        if (r9 >= 0) goto L29;
        return;
    L29:
        if (r10 <= r2.length()) goto L31;
        return;
    L31:
        if (this.i.length() <= 0) goto L33;
        boolean r11 = true;
    L34:
        if (r11 == false) goto L61;
        r2.setSpan(new ForegroundColorSpan(this.c), r9, r10, 33);     // Catch: Exception -> L45
        if (r2.length() <= r10) goto L39;
        List<i> r12 = this.g;     // Catch: Exception -> L45
        i r13 = new i(this, r9, r10 + 1);     // Catch: Exception -> L45
    L38:
        r12.add(r13);     // Catch: Exception -> L45
        return;
    L39:
        r12 = this.g;     // Catch: Exception -> L45
        r13 = new i(this, r9, r10);     // Catch: Exception -> L45
        goto L38
    L61:
        return;
    L33:
        r11 = false;
    L45:
        e = move-exception;
        com.yy.base.logger.m.c("MentionEditText", "colorMentionString 崩溃:", e, new Object[0]);
    }

    public void E(int r2, int r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "nickName");
        a r0 = new a();
        r0.g(r2);
        r0.e(r3);
        r0.f(r4);
        r0.h(r5);
        this.k.add(r0);
        StringBuilder r6 = new StringBuilder();
        r6.append(" setAtList size= ");
        List<a> r7 = this.k;
        if (r7 == null) goto L5;
        Integer r8 = Integer.valueOf(r7.size());
    L6:
        r6.append(r8);
        com.yy.base.logger.m.l("MentionEditText", r6.toString(), new Object[0]);
        return;
    L5:
        r8 = null;
        goto L6
    }

    @NotNull
    public final List<a> getAtList() {
        return this.k;
    }

    @NotNull
    public final String getContentExclusiveMentionList() {
    L30:
        e = move-exception;
        com.yy.base.logger.m.e("MentionEditText", e);
        return "";
    L4:
        if (this.i.length() != 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L15;
        Editable r2 = getText();     // Catch: Exception -> L30
        if (r2 == null) goto L34;
        String r3 = r2.toString();     // Catch: Exception -> L30
        if (r3 != null) goto L14;
        return "";
    L14:
        return r3;
    L34:
        return "";
    L15:
        Editable r4 = getText();     // Catch: Exception -> L30
        if (r4 != null) goto L18;
        Boolean r5 = null;
    L24:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L36;
        Editable r6 = getText();     // Catch: Exception -> L30
        Intrinsics.e(r6);     // Catch: Exception -> L30
        StringBuilder r7 = new StringBuilder(r6);     // Catch: Exception -> L30
        int r8 = kotlin.text.h.d0(r7, this.i, 0, true);     // Catch: Exception -> L30
        if (r8 == (-1)) goto L28;
        r7.delete(r8, (this.i.length() + r8) + 1);     // Catch: Exception -> L30
    L28:
        String r9 = r7.toString();     // Catch: Exception -> L30
        Intrinsics.checkNotNullExpressionValue(r9, "finalText.toString()");     // Catch: Exception -> L30
        return kotlin.text.h.f1(r9).toString();
    L36:
        return "";
    L18:
        if (r4.length() <= 0) goto L20;
        boolean r10 = true;
    L21:
        r5 = Boolean.valueOf(r10);     // Catch: Exception -> L30
        goto L24
    L20:
        r10 = false;
        goto L21
    L6:
        r1 = false;
        goto L7
    }

    @NotNull
    public final List<a> getMAtList() {
        return this.k;
    }

    @Nullable
    public final g getMOnInputListener() {
        return this.h;
    }

    public final int getMaxContentLength() {
        return this.o;
    }

    @NotNull
    public final String getMentionText() {
        return this.i;
    }

    public final int getMentionTextLength() {
        String r0 = String.valueOf(getText());
        String r1 = this.i + ' ';
        if (p1.G(this.i) == true) goto L5;
    L8:
        return 0;
    L5:
        if (kotlin.text.h.P(r0, r1, false, 2, null) == false) goto L8;
        return r1.length();
    }

    @NotNull
    public final String getTopicText() {
        return this.i;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    @Nullable
    public InputConnection onCreateInputConnection(@NotNull EditorInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "outAttrs");
        InputConnection r4 = super.onCreateInputConnection(r3);
        if (r4 != null) goto L5;
        return r4;
    L5:
        return new c(this, r4, true, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, @Nullable Rect r3) {
        super.onFocusChanged(r1, r2, r3);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("MentionEditText", e);
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int r6, int r7) {
        super.onSelectionChanged(r6, r7);
        List<a> r1 = this.k;     // Catch: Exception -> L50
        if (r1 != null) goto L6;
    L28:
        i r2 = this.f;     // Catch: Exception -> L50
        if (r2 == null) goto L33;
        Intrinsics.e(r2);     // Catch: Exception -> L50
        if (r2.e(r6, r7) == false) goto L33;
        return;
    L33:
        i r3 = A(r6, r7);     // Catch: Exception -> L50
        if (r3 != null) goto L36;
    L38:
        i r4 = B(r6, r7);     // Catch: Exception -> L50
        if (r4 != null) goto L41;
        return;
    L41:
        if (r6 != r7) goto L44;
        setSelection(r4.b(r6));     // Catch: Exception -> L50
        return;
    L44:
        if (r7 >= r4.d()) goto L47;
        setSelection(r6, r4.d());     // Catch: Exception -> L50
    L47:
        if (r6 <= r4.c()) goto L63;
        setSelection(r4.c(), r7);     // Catch: Exception -> L50
        return;
    L63:
        return;
    L36:
        if (r3.d() != r7) goto L38;
        this.d = false;     // Catch: Exception -> L50
        goto L38
    L6:
        if (r1.size() <= 0) goto L28;
        if (r7 <= 0) goto L28;
        Iterator<T> r5 = this.k.iterator();     // Catch: Exception -> L50
    L10:
        if (r5.hasNext() == false) goto L28;
        a r8 = (a) r5.next();     // Catch: Exception -> L50
        if (r8.c() >= r6) goto L10;
        if (r7 >= (r8.c() + r8.a())) goto L10;
        int r9 = (r6 - r8.c()) - ((r8.c() + r8.a()) - r6);     // Catch: Exception -> L50
        if (r6 != r7) goto L22;
        if (r9 < 0) goto L19;
        setSelection(r8.c() + r8.a());     // Catch: Exception -> L50
        return;
    L19:
        setSelection(r8.c());     // Catch: Exception -> L50
        return;
    L22:
        if (r7 >= (r8.c() + r8.a())) goto L25;
        setSelection(r6, r8.c() + r8.a());     // Catch: Exception -> L50
    L25:
        if (r6 <= r8.c()) goto L61;
        setSelection(r8.c(), r7);     // Catch: Exception -> L50
        return;
    L61:
        return;
    L50:
        e = move-exception;
        com.yy.base.logger.m.c("MentionEidtText", "setSelection:%s", e, new Object[0]);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(@NotNull CharSequence r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "text");
        if (this.n == false) goto L12;
        if (r6 > r5) goto L6;
    L8:
        if (r6 >= r5) goto L12;
        if (r3.length() >= this.m) goto L12;
        D(r4, r5, r6);
        goto L12
    L6:
        if (r3.length() <= this.m) goto L8;
        v(r4, r5, r6);
    L12:
        this.n = true;
        w();
        this.m = r3.length();
    }

    public final void setEnableDelRange(boolean r1) {
        this.j = r1;
    }

    public final void setMAtList(@NotNull List<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void setMOnInputListener(@Nullable g r1) {
        this.h = r1;
    }

    public final void setMaxContentLength(int r1) {
        this.o = r1;
        F(getMentionTextLength());
    }

    public final void setMaxInputLine(int r1) {
        this.p = r1;
    }

    public final void setMentionTextColor(int r1) {
        this.c = r1;
    }

    public final void setNeedFreshAtIndex(boolean r1) {
        this.n = r1;
    }

    public final void setOnMentionInputListener(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "onMentionInputListener");
        this.l = r2;
    }

    @Override // android.widget.EditText
    public void setSelection(int r4) {
        if (this.t.b() == r4) goto L5;
    L10:
        this.t.d(0);
        this.t.e(r4);
        this.t.f(r4);
        super.setSelection(r4);
        return;
    L5:
        if (this.t.c() != r4) goto L10;
        o r0 = this.t;
        r0.d(r0.a() + 1);
        if (this.t.a() <= 5) goto L10;
        com.yy.base.logger.m.w("MentionEditText", "setSelection not change, index:" + r4 + "count:" + this.t.a(), new Object[0]);
    }

    @Override // android.widget.EditText
    public void setSelection(int r4, int r5) {
        if (this.t.b() == r4) goto L5;
    L10:
        this.t.d(0);
        this.t.e(r4);
        this.t.f(r5);
        super.setSelection(r4, r5);
        return;
    L5:
        if (this.t.c() != r5) goto L10;
        o r0 = this.t;
        r0.d(r0.a() + 1);
        if (this.t.a() <= 5) goto L10;
        com.yy.base.logger.m.w("MentionEditText", "setSelection not change, start:" + r4 + ", stop:" + r5 + ", count:" + this.t.a(), new Object[0]);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(@NotNull CharSequence r2, @NotNull TextView.BufferType r3) {
        Intrinsics.checkNotNullParameter(r2, "text");
        Intrinsics.checkNotNullParameter(r3, "type");
        super.setText(r2, r3);
        if (this.b != null) goto L5;
        this.b = new j(this);
    L5:
        post(this.b);
    }

    public final void setToipcFromDraft(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.i = r2;
        F(getMentionLength());
    }

    public final void setTopicText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.i = r2;
        F(getMentionLength());
    }

    public final void u(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, "pattern");
        Map<String, Pattern> r0 = this.a;
        Pattern r5 = Pattern.compile(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "compile(pattern)");
        r0.put(r3, r5);
    }

    public final void x() {
        Editable r0 = getText();     // Catch: Exception -> L22
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L13;
        return;
    L13:
        if (this.i.length() <= 0) goto L15;
        boolean r2 = true;
    L16:
        if (r2 == false) goto L28;
        Editable r3 = getText();     // Catch: Exception -> L22
        Intrinsics.e(r3);     // Catch: Exception -> L22
        int r4 = kotlin.text.h.d0(r3, this.i, 0, true);     // Catch: Exception -> L22
        if (r4 == (-1)) goto L20;
        r3.delete(r4, (this.i.length() + r4) + 1);     // Catch: Exception -> L22
    L20:
        setText(r3);     // Catch: Exception -> L22
        this.i = "";     // Catch: Exception -> L22
        return;
    L28:
        return;
    L15:
        r2 = false;
        goto L16
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r5 = true;
    L8:
        r1 = Boolean.valueOf(r5);     // Catch: Exception -> L22
        goto L11
    L7:
        r5 = false;
    L22:
        e = move-exception;
        com.yy.base.logger.m.e("MentionEditText", e);
    }

    public final void y() {
        if (this.i.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        CharSequence r1 = kotlin.text.h.J(String.valueOf(getText()), "#", "", false, 4, null);
    L8:
        setText(r1);
        return;
    L9:
        StringBuilder r2 = new StringBuilder(String.valueOf(getText()));
        int r3 = r2.indexOf("#", this.i.length());
        if (r3 > 0) goto L12;
        return;
    L12:
        if (r3 >= r2.length()) goto L16;
        r1 = r2.delete(r3, r3 + 1);
        goto L8
    L16:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final List<String> z(boolean r6) {
        ArrayList r0 = new ArrayList();
        Editable r1 = getText();
        Intrinsics.e(r1);
        if (TextUtils.isEmpty(r1.toString()) == false) goto L5;
        return r0;
    L5:
        Iterator<Map.Entry<String, Pattern>> r2 = this.a.entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L17;
        Pattern r3 = r2.next().getValue();
        Editable r4 = getText();
        Intrinsics.e(r4);
        Matcher r5 = r3.matcher(r4.toString());
    L10:
        if (r5.find() == false) goto L7;
        String r7 = r5.group();
        if (r6 == false) goto L15;
        Intrinsics.checkNotNullExpressionValue(r7, "mentionText");
        r7 = r7.substring(1);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).substring(startIndex)");
    L15:
        if (r0.contains(r7) == true) goto L10;
        r0.add(r7);
        goto L10
    L17:
        return r0;
    }
}
