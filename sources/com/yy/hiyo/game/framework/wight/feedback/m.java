package com.yy.hiyo.game.framework.wight.feedback;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class m extends com.yy.framework.core.ui.l {

    @NotNull
    public static final a j = null;

    @NotNull
    private final b a;

    @Nullable
    private com.yy.hiyo.game.framework.wight.feedback.a b;

    @NotNull
    private final List<com.yy.hiyo.game.framework.wight.feedback.c> c;
    private int d;

    @NotNull
    private String f;

    @NotNull
    private final int[] g;

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.a h;

    @Nullable
    private View i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(int r2) {
            if (r2 != 1) goto L5;
            String r3 = x0.k(R.string.tip_game_feedback_complaint);
            String r0 = "getString(R.string.tip_game_feedback_complaint)";
        L12:
            Intrinsics.checkNotNullExpressionValue(r3, r0);
            return r3;
        L5:
            if (r2 != 2) goto L7;
            r3 = x0.k(R.string.tip_game_feedback_error);
            r0 = "getString(R.string.tip_game_feedback_error)";
            goto L12
        L7:
            if (r2 == 3) goto L9;
            return "";
        L9:
            r3 = x0.k(R.string.tip_game_feedback_suggestions);
            r0 = "getString(R.string.tip_game_feedback_suggestions)";
            goto L12
        }
    }

    public interface b {
        void a(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, int r5);
    }

    public static final class c implements TextWatcher {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            m.c0(this.a);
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

    public static final class d implements TextWatcher {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            m.c0(this.a);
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

    static {
        j = new a(null);
    }

    public m(@NotNull b r4, @Nullable Context r5) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r5);
        this.a = r4;
        this.c = new ArrayList();
        this.d = -1;
        this.f = "";
        this.g = new int[]{1, 2, 3};
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.game.framework.databinding.a r7 = com.yy.hiyo.game.framework.databinding.a.c(r1, this, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, fal…FeedbackBinding::inflate)");
        this.h = r7;
        f0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.game.framework.databinding.a.c(r8, this, false);
        goto L7
    }

    public static /* synthetic */ void U(m r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void V(m r0, View r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void W(m r0, String r1) {
        j0(r0, r1);
    }

    public static /* synthetic */ void X(View r0) {
        g0(r0);
    }

    public static /* synthetic */ void Y(m r0, View r1) {
        n0(r0, r1);
    }

    public static /* synthetic */ void Z(m r0, com.yy.hiyo.game.framework.wight.feedback.c r1, int r2) {
        h0(r0, r1, r2);
    }

    public static /* synthetic */ void b0(m r0, View r1) {
        m0(r0, r1);
    }

    public static final /* synthetic */ void c0(m r0) {
        r0.d0();
    }

    private final void d0() {
        com.yy.hiyo.game.framework.databinding.a r0 = this.h;
        Editable r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = r0.b;
    L6:
        if (r2 == null) goto L32;
        if (r0 == null) goto L12;
        YYEditText r3 = r0.f;
        if (r3 == null) goto L12;
        Editable r4 = r3.getText();
    L13:
        boolean r5 = true;
        if (String.valueOf(r4).length() <= 0) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L29;
        com.yy.hiyo.game.framework.databinding.a r7 = this.h;
        if (r7 == null) goto L24;
        YYEditText r8 = r7.d;
        if (r8 == null) goto L24;
        r1 = r8.getText();
    L24:
        if (String.valueOf(r1).length() <= 0) goto L26;
        boolean r9 = true;
    L27:
        if (r9 == false) goto L29;
    L30:
        r2.setEnabled(r5);
        return;
    L26:
        r9 = false;
    L29:
        r5 = false;
        goto L30
    L16:
        r6 = false;
    L12:
        r4 = null;
        goto L13
    L32:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void f0() {
        this.i = this.h.b();
        setCanHideOutside(true);
        setCanKeyback(true);
        setOutHideAnim(false);
        View r1 = this.i;
        if (r1 == null) goto L5;
        r1.setOnClickListener(new f());
    L5:
        int[] r2 = this.g;
        int r3 = r2.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L8;
        this.c.add(new com.yy.hiyo.game.framework.wight.feedback.c(Integer.valueOf(r2[r4]), false));
        r4 = r4 + 1;
        goto L6
    L8:
        com.yy.hiyo.game.framework.wight.feedback.a r5 = new com.yy.hiyo.game.framework.wight.feedback.a();
        this.b = r5;
        r5.setData(this.c);
        com.yy.hiyo.game.framework.databinding.a r6 = this.h;
        YYRecyclerView r7 = null;
        if (r6 == null) goto L11;
        YYRecyclerView r8 = r6.c;
    L12:
        if (r8 == null) goto L15;
        r8.setLayoutManager(new LinearLayoutManager(this.mContext));
    L15:
        com.yy.hiyo.game.framework.wight.feedback.a r9 = this.b;
        if (r9 == null) goto L18;
        r9.t(new g(this));
    L18:
        com.yy.hiyo.game.framework.databinding.a r10 = this.h;
        if (r10 == null) goto L21;
        YYTextView r11 = r10.b;
    L22:
        if (r11 == null) goto L25;
        r11.setEnabled(false);
    L25:
        com.yy.hiyo.game.framework.databinding.a r0 = this.h;
        if (r0 == null) goto L28;
        r7 = r0.c;
    L28:
        if (r7 == null) goto L31;
        r7.setAdapter(this.b);
    L31:
        this.h.h.b.setOnClickListener(new h(this));
        this.h.h.f.setOnClickListener(new i(this));
        RecycleImageView r12 = this.h.g;
        if (r12 == null) goto L34;
        r12.setOnClickListener(new j(this));
    L34:
        com.yy.hiyo.game.framework.databinding.a r13 = this.h;
        if (r13 == null) goto L39;
        YYTextView r14 = r13.b;
        if (r14 == null) goto L39;
        r14.setOnClickListener(new k(this));
    L39:
        com.yy.hiyo.game.framework.databinding.a r15 = this.h;
        if (r15 == null) goto L44;
        YYEditText r16 = r15.f;
        if (r16 == null) goto L44;
        r16.addTextChangedListener(new c(this));
    L44:
        com.yy.hiyo.game.framework.databinding.a r17 = this.h;
        if (r17 == null) goto L49;
        YYEditText r18 = r17.d;
        if (r18 == null) goto L49;
        r18.addTextChangedListener(new d(this));
    L49:
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-1, -2);
        r19.setMarginStart(w0.d(25.0f));
        r19.setMarginEnd(w0.d(25.0f));
        r19.addRule(13);
        setContent(this.i, r19);
        return;
    L21:
        r11 = null;
        goto L22
    L11:
        r8 = null;
        goto L12
    }

    private static final void g0(View r0) {
    }

    private static final void h0(m r0, com.yy.hiyo.game.framework.wight.feedback.c r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o0(r1.a());
    }

    private static final void i0(final m r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        com.yy.hiyo.camera.base.a r5 = (com.yy.hiyo.camera.base.a) r4.U(com.yy.hiyo.camera.base.a.class);
        if (r5 == null) goto L9;
        r5.xx(null, new l(r2), 3);
        return;
    L9:
        return;
    }

    private static final void j0(m r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "path");
        r1.f = r2;
        r1.p0(r2);
    }

    private static final void k0(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f = "";
        r0.p0("");
    }

    private static final void m0(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(false);
    }

    private static final void n0(m r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.game.framework.databinding.a r9 = r7.h;
        Editable r0 = null;
        if (r9 == null) goto L7;
        YYEditText r10 = r9.f;
        if (r10 == null) goto L7;
        Editable r11 = r10.getText();
    L8:
        com.yy.hiyo.game.framework.databinding.a r1 = r7.h;
        if (r1 == null) goto L13;
        YYEditText r2 = r1.d;
        if (r2 == null) goto L13;
        r0 = r2.getText();
    L13:
        r7.a.a(j.a(r7.d), String.valueOf(r11), String.valueOf(r0), r7.f, r7.d);
        return;
    L7:
        r11 = null;
        goto L8
    }

    private final void o0(int r4) {
        this.d = r4;
        Iterator<com.yy.hiyo.game.framework.wight.feedback.c> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        com.yy.hiyo.game.framework.wight.feedback.c r1 = r0.next();
        if (r1.a() != r4) goto L8;
        boolean r2 = true;
    L9:
        r1.c(r2);
        goto L4
    L8:
        r2 = false;
        goto L9
    L11:
        if (this.c.size() <= 0) goto L19;
        com.yy.hiyo.game.framework.wight.feedback.a r5 = this.b;
        if (r5 == null) goto L20;
        r5.notifyDataSetChanged();
        return;
    L20:
        return;
    }

    private final void p0(String r4) {
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        com.yy.base.imageloader.g.R(this.h.h.d, r4, -1);
        this.h.h.d.setVisibility(0);
        this.h.h.f.setVisibility(0);
        return;
    L8:
        this.h.h.d.setVisibility(8);
        this.h.h.f.setVisibility(8);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final b getCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        a0.b(getContext(), this);
    }
}
