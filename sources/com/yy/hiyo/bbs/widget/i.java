package com.yy.hiyo.bbs.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.p;
import com.yy.appbase.service.q;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.w0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class i extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener, com.yy.hiyo.emotion.base.customemoji.i {

    @Nullable
    private String A;
    private int B;

    @Nullable
    private String C;
    private boolean D;

    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener E;

    @NotNull
    private final Context a;

    @NotNull
    private final w0 b;
    private int c;

    @Nullable
    private View d;

    @Nullable
    private a f;

    @Nullable
    private com.yy.hiyo.emotion.base.c g;

    @Nullable
    private BbsEditText h;

    @Nullable
    private YYImageView i;

    @Nullable
    private YYFrameLayout j;

    @Nullable
    private com.yy.appbase.util.n.a k;

    @Nullable
    private View l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;

    @Nullable
    private com.yy.hiyo.emotion.base.container.page.c q;

    @Nullable
    private ViewGroup r;

    @NotNull
    private final int[] s;
    private int t;

    @Nullable
    private BasePostInfo u;

    @Nullable
    private BasePostInfo v;

    @Nullable
    private ConstraintLayout w;

    @Nullable
    private LinearLayout x;

    @Nullable
    private YYImageView y;

    @Nullable
    private HashMap<String, CharSequence> z;

    public interface a {
        void k();

        void o(boolean r1, @NotNull q r2);

        void openAtWindow(int r1, int r2, @Nullable BasePostInfo r3, @NotNull CharSequence r4);

        void p0(@NotNull String r1);

        void q0(@Nullable BasePostInfo r1, @Nullable BasePostInfo r2, @Nullable String r3, int r4, @NotNull List<com.yy.hiyo.bbs.base.bean.a> r5);
    }

    public static final class b implements com.yy.hiyo.emotion.base.d.f {
        b() {
        }

        @Override // com.yy.hiyo.emotion.base.d.f
        public void a(@NotNull com.yy.hiyo.emotion.base.emoji.a r2) {
            Intrinsics.checkNotNullParameter(r2, "emoji");
        }
    }

    public static final class c implements com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a {
        c() {
        }

        @Override // com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a
        public void u3(@NotNull com.yy.hiyo.emotion.base.container.page.c r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "pageEntity");
        }
    }

    public static final class d implements TextWatcher {
        final /* synthetic */ i a;

        d(i r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r9) {
            boolean r2 = true;
            String r4 = null;
            if (i.L(this.a) == false) goto L52;
            BbsEditText r0 = i.D(this.a);
            if (r0 == null) goto L7;
            Editable r1 = r0.getText();
        L8:
            if (r1 == null) goto L52;
            BbsEditText r3 = i.D(this.a);
            if (r3 == null) goto L12;
            Editable r5 = r3.getText();
        L13:
            Intrinsics.e(r5);
            if (r5.length() <= 0) goto L16;
            boolean r6 = true;
        L17:
            if (r6 == false) goto L52;
            BbsEditText r7 = i.D(this.a);
            if (r7 == null) goto L21;
            Editable r8 = r7.getText();
        L22:
            Intrinsics.e(r8);
            if (Intrinsics.c("@", String.valueOf(kotlin.text.h.p1(r8))) == false) goto L52;
            i.P(this.a, 0);
            BbsEditText r10 = i.D(this.a);
            if (r10 == null) goto L27;
            Editable r11 = r10.getText();
        L29:
            if (Intrinsics.c(String.valueOf(r11), i.K(this.a)) == false) goto L32;
            i.P(this.a, -1);
        L32:
            if (i.H(this.a) != 0) goto L34;
        L41:
            this.a.dismiss();
            i r12 = this.a;
            BbsEditText r13 = i.D(r12);
            if (r13 == null) goto L44;
            Editable r14 = r13.getText();
        L45:
            Intrinsics.e(r14);
            i.P(r12, r14.length() - 1);
            a r15 = i.E(this.a);
            if (r15 == null) goto L52;
            int r16 = i.N(this.a);
            BasePostInfo r17 = i.I(this.a);
            BbsEditText r18 = i.D(this.a);
            if (r18 == null) goto L50;
            Editable r19 = r18.getText();
        L51:
            Intrinsics.e(r19);
            r15.openAtWindow(2, r16, r17, r19);
            goto L52
        L50:
            r19 = null;
            goto L51
        L44:
            r14 = null;
            goto L45
        L34:
            if (i.H(this.a) == (-1)) goto L52;
            int r20 = i.H(this.a);
            BbsEditText r21 = i.D(this.a);
            if (r21 == null) goto L38;
            Editable r22 = r21.getText();
        L39:
            Intrinsics.e(r22);
            if (r20 == (r22.length() - 1)) goto L52;
        L38:
            r22 = null;
            goto L39
        L27:
            r11 = null;
            goto L29
        L21:
            r8 = null;
            goto L22
        L16:
            r6 = false;
            goto L17
        L12:
            r5 = null;
            goto L13
        L7:
            r1 = null;
        L52:
            com.yy.base.logger.m.d("InputDialog", "afterTextChanged, editable:%s, preText:%s", new Object[]{r9, i.K(this.a)});
            i.R(this.a, String.valueOf(r9));
            com.yy.hiyo.bbs.base.f r23 = com.yy.hiyo.bbs.base.f.a;
            if (r9 == null) goto L55;
            String r24 = r9.toString();
        L57:
            if (r23.f(r24) >= i.F(this.a)) goto L59;
            YYFrameLayout r25 = i.C(this.a);
            if (r25 == null) goto L85;
            if (r9 == null) goto L78;
            r4 = r9.toString();
        L78:
            if (r23.f(r4) > 0) goto L81;
            r2 = false;
        L81:
            r25.setEnabled(r2);
            return;
        L85:
            return;
        L59:
            if (com.yy.base.g.f == false) goto L68;
            Object[] r26 = new Object[2];
            if (r9 == null) goto L63;
            String r27 = r9.toString();
        L64:
            r26[0] = r27;
            if (r9 == null) goto L67;
            r4 = r9.toString();
        L67:
            r26[1] = Integer.valueOf(r23.f(r4));
            com.yy.base.logger.m.b("InputDialog", "inputEt text:%s, length", r26);
            goto L68
        L63:
            r27 = null;
        L68:
            ToastUtils.q(this.a.getContext(), x0.l(R.string.tips_reply_max_length, new Object[]{Integer.valueOf(i.F(this.a))}), 0);
            YYFrameLayout r28 = i.C(this.a);
            if (r28 == null) goto L84;
            r28.setEnabled(false);
            return;
        L84:
            return;
        L55:
            r24 = null;
            goto L57
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            if (r1 != null) goto L5;
            i.P(this.a, 0);
            return;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public static final class e extends com.yy.appbase.util.n.a {
        final /* synthetic */ i k;

        e(i r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r1, int r2) {
            if (r1 == true) goto L5;
            this.k.dismiss();
            return;
        }
    }

    public i(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        super(r4, R.style.cTransparentDialog);
        this.a = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        w0 r6 = w0.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(LayoutInp…ialogBbsBinding::inflate)");
        this.b = r6;
        this.p = true;
        this.s = new int[2];
        this.t = 150;
        this.z = new HashMap();
        this.A = "";
        this.D = true;
        this.E = new com.yy.hiyo.bbs.widget.e(this);
        e0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = w0.c(r7);
        goto L7
    }

    public static /* synthetic */ void B(i r0, boolean r1) {
        z0(r0, r1);
    }

    public static final /* synthetic */ YYFrameLayout C(i r0) {
        return r0.j;
    }

    public static final /* synthetic */ BbsEditText D(i r0) {
        return r0.h;
    }

    public static final /* synthetic */ a E(i r0) {
        return r0.f;
    }

    public static final /* synthetic */ int F(i r0) {
        return r0.t;
    }

    public static final /* synthetic */ int H(i r0) {
        return r0.B;
    }

    public static final /* synthetic */ BasePostInfo I(i r0) {
        return r0.u;
    }

    public static final /* synthetic */ String K(i r0) {
        return r0.C;
    }

    public static final /* synthetic */ boolean L(i r0) {
        return r0.D;
    }

    public static final /* synthetic */ int N(i r0) {
        return r0.c;
    }

    public static final /* synthetic */ void P(i r0, int r1) {
        r0.B = r1;
    }

    public static final /* synthetic */ void R(i r0, String r1) {
        r0.C = r1;
    }

    private final void T() {
        W();
        if (g0() == false) goto L5;
        this.n = false;
        V();
        return;
    L5:
        this.n = true;
    }

    private final void V() {
        this.n = false;
        YYImageView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setImageResource(R.drawable.icon_emoji);
    L6:
        if (g0() == true) goto L8;
        return;
    L8:
        com.yy.hiyo.emotion.base.c r1 = this.g;
        if (r1 == null) goto L13;
        r1.setVisibility(8);
    L13:
        if (this.m == false) goto L15;
        return;
    L15:
        if (this.o == true) goto L19;
        dismiss();
        return;
    }

    private final void W() {
        a0.b(this.a, this.h);
    }

    private final void X() {
    }

    private final void Y() {
        BbsEditText r0 = this.h;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new g(this));
    L5:
        BbsEditText r1 = this.h;
        if (r1 == null) goto L9;
        r1.setTextPasteCallback(new h(this));
        return;
    }

    private static final void Z(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o = true;
        r0.V();
    }

    private static final void b0(i r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        BbsEditText r0 = r4.h;
        Intrinsics.e(r0);
        int r1 = r0.getSelectionStart();
        BbsEditText r5 = r4.h;
        Intrinsics.e(r5);
        Editable r6 = r5.getEditableText();
        ClipData r2 = q1.g(com.yy.base.g.b).getPrimaryClip();
        if (r2 == null) goto L5;
        ClipData.Item r3 = r2.getItemAt(0);
    L6:
        if (r3 != null) goto L8;
        return;
    L8:
        if (r2.getItemAt(0).getText() == null) goto L21;
        String r7 = r2.getItemAt(0).getText().toString();
        if (p1.E(r7) == false) goto L12;
        return;
    L12:
        EmojiManager r8 = EmojiManager.INSTANCE;
        SpannableString r9 = r8.getExpressionString(r8.replaceSelfEmojiForCode(r7));
        if (r1 >= 0) goto L15;
    L18:
        r6.append(r9);
        return;
    L15:
        if (r1 >= r6.length()) goto L18;
        r6.insert(r1, r9);
        return;
    L21:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void c0() {
        BbsEditText r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.q != null) goto L11;
        com.yy.hiyo.emotion.base.d r1 = com.yy.hiyo.emotion.base.d.a;
        com.yy.hiyo.emotion.base.container.page.c r2 = r1.d(this.a, r1.g(r0, new b()));
        this.q = r2;
        com.yy.hiyo.emotion.base.c r3 = this.g;
        if (r3 == null) goto L12;
        r3.lc(r2);
        return;
    L12:
        return;
    }

    private final void d0() {
        if (this.g != null) goto L15;
        com.yy.hiyo.emotion.base.c r0 = new com.yy.hiyo.emotion.base.c(this.a);
        this.g = r0;
        r0.hc(new c());
        com.yy.hiyo.emotion.base.c r1 = this.g;
        if (r1 == null) goto L8;
        r1.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    L8:
        com.yy.hiyo.emotion.base.c r2 = this.g;
        if (r2 == null) goto L12;
        r2.setVisibility(8);
    L12:
        ViewGroup r3 = U();
        if (r3 == null) goto L15;
        r3.addView(this.g);
    L15:
        c0();
        X();
        com.yy.hiyo.emotion.base.c r4 = this.g;
        if (r4 == null) goto L19;
        r4.uc();
        return;
    }

    private final void e0() {
        YYLinearLayout r0 = this.b.b();
        this.d = r0;
        Intrinsics.e(r0);
        setContentView(r0);
        l0((ViewGroup) findViewById(R.id.layout_inputting));
        Window r1 = getWindow();
        Intrinsics.e(r1);
        r1.clearFlags(131072);
        Window r2 = getWindow();
        Intrinsics.e(r2);
        r2.setSoftInputMode(4);
        View r3 = this.d;
        Intrinsics.e(r3);
        this.y = (YYImageView) r3.findViewById(R.id.iv_at);
        View r4 = this.d;
        Intrinsics.e(r4);
        this.h = (BbsEditText) r4.findViewById(R.id.et_msg);
        View r5 = this.d;
        Intrinsics.e(r5);
        this.i = (YYImageView) r5.findViewById(R.id.iv_emoji);
        View r6 = this.d;
        Intrinsics.e(r6);
        this.j = (YYFrameLayout) r6.findViewById(R.id.fl_send_btn);
        View r7 = this.d;
        Intrinsics.e(r7);
        this.w = (ConstraintLayout) r7.findViewById(R.id.layout_emoji);
        View r8 = this.d;
        Intrinsics.e(r8);
        this.x = (LinearLayout) r8.findViewById(R.id.ll_emoji_content);
        YYImageView r9 = this.i;
        Intrinsics.e(r9);
        r9.setOnClickListener(this);
        YYFrameLayout r10 = this.j;
        Intrinsics.e(r10);
        r10.setOnClickListener(this);
        View r11 = findViewById(R.id.view_else);
        this.l = r11;
        Intrinsics.e(r11);
        r11.setOnClickListener(this);
        YYFrameLayout r12 = this.j;
        if (r12 == null) goto L10;
        BbsEditText r13 = this.h;
        Intrinsics.e(r13);
        Editable r14 = r13.getText();
        Intrinsics.checkNotNullExpressionValue(r14, "inputEt!!.text");
        if (r14.length() <= 0) goto L8;
        boolean r15 = true;
    L9:
        r12.setEnabled(r15);
        goto L10
    L8:
        r15 = false;
    L10:
        BbsEditText r16 = this.h;
        if (r16 == null) goto L14;
        r16.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.t)});
    L14:
        BbsEditText r17 = this.h;
        if (r17 == null) goto L17;
        r17.addTextChangedListener(new d(this));
    L17:
        YYImageView r18 = this.y;
        if (r18 == null) goto L20;
        r18.setOnClickListener(new f(this));
    L20:
        Y();
    }

    private static final void f0(i r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.dismiss();
        a r5 = r3.f;
        if (r5 == null) goto L10;
        int r1 = r3.c;
        BasePostInfo r2 = r3.u;
        BbsEditText r6 = r3.h;
        if (r6 == null) goto L7;
        Editable r7 = r6.getText();
    L8:
        Intrinsics.e(r7);
        r5.openAtWindow(3, r1, r2, r7);
        return;
    L7:
        r7 = null;
        goto L8
    }

    private final boolean g0() {
        com.yy.hiyo.emotion.base.c r0 = this.g;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.getVisibility() != 0) goto L7;
        return true;
    L7:
        return false;
    }

    private static final void i0(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ViewGroup r0 = r1.U();
        if (r0 == null) goto L6;
        r0.getLocationOnScreen(r1.s);
        return;
    }

    public static /* synthetic */ void p(i r0) {
        b0(r0);
    }

    public static /* synthetic */ void r(i r0, DialogInterface r1) {
        u0(r0, r1);
    }

    public static /* synthetic */ void s(i r0, View r1) {
        f0(r0, r1);
    }

    private static final void u0(i r3, DialogInterface r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ViewGroup r5 = r3.U();
        if (r5 == null) goto L7;
        ViewTreeObserver r6 = r5.getViewTreeObserver();
        if (r6 == null) goto L7;
        r6.removeOnGlobalLayoutListener(r3.E);
    L7:
        r3.W();
        r3.V();
        com.yy.appbase.util.n.a r7 = r3.k;
        if (r7 == null) goto L12;
        BbsEditText r0 = r3.h;
        if (r0 == null) goto L12;
        com.yy.appbase.util.n.c(r0, r7);
    L12:
        BbsEditText r8 = r3.h;
        CharSequence r1 = null;
        if (r8 == null) goto L15;
        Editable r9 = r8.getText();
    L17:
        if (r.e(r9) == true) goto L28;
        HashMap<String, CharSequence> r10 = r3.z;
        if (r10 == null) goto L35;
        BasePostInfo r2 = r3.u;
        if (r2 == null) goto L23;
        String r11 = r2.getPostId();
    L24:
        BbsEditText r12 = r3.h;
        if (r12 == null) goto L27;
        r1 = r12.getText();
    L27:
        CharSequence r13 = r10.put(r11, r1);
        goto L35
    L23:
        r11 = null;
    L35:
        a r14 = r3.f;
        if (r14 == null) goto L46;
        BbsEditText r15 = r3.h;
        if (r15 == null) goto L43;
        Editable r16 = r15.getText();
        if (r16 == null) goto L43;
        String r17 = r16.toString();
        if (r17 == null) goto L43;
    L44:
        r14.p0(r17);
        return;
    L43:
        r17 = "";
        goto L44
    L46:
        return;
    L28:
        HashMap<String, CharSequence> r18 = r3.z;
        if (r18 == null) goto L35;
        BasePostInfo r19 = r3.u;
        if (r19 == null) goto L33;
        r1 = r19.getPostId();
    L33:
        r13 = r18.remove(r1);
        goto L35
    L15:
        r9 = null;
        goto L17
    }

    public static /* synthetic */ void v(i r0, View r1) {
        Z(r0, r1);
    }

    private final void w0() {
        this.n = false;
        YYImageView r1 = this.i;
        if (r1 == null) goto L5;
        r1.setImageResource(R.drawable.icon_emoji_pressed);
    L5:
        d0();
        com.yy.hiyo.emotion.base.c r2 = this.g;
        if (r2 == null) goto L10;
        r2.setVisibility(0);
        return;
    }

    public static /* synthetic */ void y0(i r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        r0.x0(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSoftKeyboard");
    }

    public static /* synthetic */ void z(i r0) {
        i0(r0);
    }

    private static final void z0(i r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        BbsEditText r0 = r2.h;
        if (r0 == null) goto L6;
        r0.requestFocus();
    L6:
        if (a0.d(r2.a, r2.h) == true) goto L10;
        if (r3 == false) goto L11;
        r2.x0(false);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void G(@NotNull FavorItem r2) {
        Intrinsics.checkNotNullParameter(r2, "entity");
    }

    public final void S(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        t0("");
        HashMap<String, CharSequence> r0 = this.z;
        if (r0 == null) goto L6;
        CharSequence r3 = r0.remove(r2);
        return;
    }

    @Nullable
    public ViewGroup U() {
        return this.r;
    }

    public final void h0(@Nullable BasePostInfo r1) {
        this.u = r1;
    }

    public final void j0() {
        this.B = -1;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void k() {
        dismiss();
        a r0 = this.f;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    public final void k0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "hint");
        BbsEditText r0 = this.h;
        if (r0 == null) goto L7;
        r0.setHint(r2);
        return;
    }

    public void l0(@Nullable ViewGroup r1) {
        this.r = r1;
    }

    public final void m0(@Nullable BasePostInfo r1) {
        this.v = r1;
    }

    public final void n0(int r5) {
        this.t = r5;
        BbsEditText r6 = this.h;
        if (r6 == null) goto L7;
        r6.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.t)});
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void o(boolean r2, @NotNull q r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        a r0 = this.f;
        if (r0 == null) goto L6;
        r0.o(r2, r3);
        return;
    }

    public final void o0(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f = r2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "v");
        if (r9.getId() != R.id.iv_emoji) goto L6;
        T();
        return;
    L6:
        if (r9.getId() != R.id.fl_send_btn) goto L36;
        if (com.yy.base.utils.network.g.N(this.a) == true) goto L11;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L11:
        BbsEditText r10 = this.h;
        if (r10 == null) goto L16;
        Editable r11 = r10.getText();
        if (r11 == null) goto L16;
        String r5 = r11.toString();
    L18:
        if (p1.E(r5) == true) goto L34;
        a r2 = this.f;
        if (r2 == null) goto L22;
        BasePostInfo r3 = this.u;
        BasePostInfo r4 = this.v;
        int r6 = this.c;
        BbsEditText r12 = this.h;
        Intrinsics.e(r12);
        r2.q0(r3, r4, r5, r6, r12.getAtUserList());
    L22:
        PushPermissionTipManager.h(PushPermissionTipManager.Source.BBS, null, 2, null);
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "comment_send_click");
        BasePostInfo r1 = this.u;
        if (r1 == null) goto L27;
        Long r7 = r1.getCreatorUid();
        if (r7 == null) goto L27;
        long r8 = r7.longValue();
    L28:
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("send_post_uid", String.valueOf(r8));
        BasePostInfo r15 = this.u;
        if (r15 == null) goto L32;
        Object r16 = r15.getPostId();
        if (r16 == null) goto L32;
    L33:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("post_id", String.valueOf(r16)).p("face_id", String.valueOf(this.A)));
    L37:
        dismiss();
        return;
    L32:
        r16 = 0;
    L27:
        r8 = 0;
        goto L28
    L34:
        ToastUtils.l(getContext(), R.string.tips_reply_null_toast);
        return;
    L16:
        r5 = null;
        goto L18
    L36:
        if (r9.getId() == R.id.view_else) goto L37;
    }

    public final void p0(@Nullable BasePostInfo r3) {
        this.u = r3;
        HashMap<String, CharSequence> r0 = this.z;
        CharSequence r1 = null;
        if (r0 == null) goto L8;
        if (r3 == null) goto L6;
        r1 = r3.getPostId();
    L6:
        r1 = r0.get(r1);
    L8:
        if (r.e(r1) == true) goto L15;
        BbsEditText r4 = this.h;
        if (r4 == null) goto L12;
        r4.setText(r1);
    L12:
        BbsEditText r5 = this.h;
        if (r5 == null) goto L19;
        Intrinsics.e(r1);
        r5.setSelection(r1.length());
        return;
    L19:
        return;
    L15:
        BbsEditText r6 = this.h;
        if (r6 == null) goto L21;
        r6.setText("");
        return;
    }

    public final void q0(int r1) {
        this.c = r1;
    }

    public final void r0(@NotNull SpannableStringBuilder r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        BbsEditText r0 = this.h;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        BbsEditText r1 = this.h;
        if (r1 == null) goto L9;
        r1.setSelection(r2.length());
    L9:
        BbsEditText r3 = this.h;
        if (r3 == null) goto L13;
        r3.requestFocus();
        return;
    }

    public final void s0(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        BbsEditText r0 = this.h;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        BbsEditText r1 = this.h;
        if (r1 == null) goto L8;
        r1.setSelection(r2.length());
    L8:
        BbsEditText r3 = this.h;
        if (r3 == null) goto L12;
        r3.requestFocus();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        r3.setPadding(0, 0, 0, 0);
    L7:
        Window r4 = getWindow();
        if (r4 == null) goto L11;
        r4.setAttributes(r1);
    L11:
        setOnDismissListener(new com.yy.hiyo.bbs.widget.d(this));
        if ((this.a instanceof Activity) == false) goto L17;
        e r5 = new e(this, this.d);
        this.k = r5;
        Intrinsics.e(r5);
        r5.f(true);
        BbsEditText r6 = this.h;
        if (r6 == null) goto L18;
        Intrinsics.e(r6);
        com.yy.appbase.util.n.d(r6, this.k);
        return;
    L18:
        return;
    }

    public final void t0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.A = "";
        BbsEditText r0 = this.h;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        BbsEditText r1 = this.h;
        if (r1 == null) goto L8;
        r1.setSelection(r2.length());
    L8:
        BbsEditText r3 = this.h;
        if (r3 == null) goto L12;
        r3.requestFocus();
        return;
    }

    @JvmOverloads
    public final void v0(boolean r3, @Nullable Spannable r4) {
        ViewGroup r0 = U();
        if (r0 == null) goto L7;
        ViewTreeObserver r1 = r0.getViewTreeObserver();
        if (r1 == null) goto L7;
        r1.addOnGlobalLayoutListener(this.E);
    L7:
        show();
        if (r3 == false) goto L10;
        w0();
    L11:
        YYImageView r5 = this.i;
        if (r5 == null) goto L15;
        r5.setVisibility(8);
    L15:
        if (r4 == null) goto L26;
        BbsEditText r6 = this.h;
        if (r6 == null) goto L19;
        r6.setText(r4);
    L19:
        BbsEditText r7 = this.h;
        if (r7 == null) goto L22;
        r7.setSelection(r4.length());
    L22:
        BbsEditText r8 = this.h;
        if (r8 == null) goto L27;
        r8.requestFocus();
        return;
    L27:
        return;
    L26:
        return;
    L10:
        y0(this, false, 1, null);
        goto L11
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void w(@NotNull p r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
    }

    public final void x0(final boolean r5) {
        BbsEditText r0 = this.h;
        if (r0 == null) goto L6;
        r0.postDelayed(new com.yy.hiyo.bbs.widget.c(this, r5), 140);
        return;
    }
}
