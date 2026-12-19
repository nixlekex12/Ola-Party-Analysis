package com.yy.hiyo.plugintools.voter.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class DiamondVoterDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final com.yy.hiyo.plugintools.voter.callback.a a;
    private final long b;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j c;

    @Nullable
    private Dialog d;

    @Nullable
    private View f;

    @Nullable
    private Context g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYEditText i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private RecycleImageView k;

    @Nullable
    private YYTextView l;
    private long m;
    private long n;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.voter.ui.DiamondVoterDialog$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2246a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2246a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.wallet.base.m.class, new C2246a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ DiamondVoterDialog a;

        b(DiamondVoterDialog r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r8) {
            YYEditText r9 = DiamondVoterDialog.g(this.a);
            Editable r0 = null;
            if (r9 == null) goto L5;
            Editable r10 = r9.getText();
        L7:
            if (TextUtils.isEmpty(r10) == false) goto L23;
            DiamondVoterDialog.k(this.a, 1);
            DiamondVoterDialog.l(this.a);
        L23:
            YYEditText r11 = DiamondVoterDialog.g(this.a);     // Catch: NumberFormatException -> L20
            if (r11 == null) goto L12;
            r0 = r11.getText();     // Catch: NumberFormatException -> L20
        L12:
            DiamondVoterDialog.k(this.a, Long.parseLong(String.valueOf(r0)));     // Catch: NumberFormatException -> L20
            if (DiamondVoterDialog.i(this.a) <= 99999) goto L16;
            DiamondVoterDialog.k(this.a, 99999);     // Catch: NumberFormatException -> L20
            DiamondVoterDialog.l(this.a);     // Catch: NumberFormatException -> L20
        L16:
            if (DiamondVoterDialog.i(this.a) >= 1) goto L18;
            DiamondVoterDialog.k(this.a, 1);     // Catch: NumberFormatException -> L20
            DiamondVoterDialog.l(this.a);     // Catch: NumberFormatException -> L20
        L18:
            DiamondVoterDialog.m(this.a);     // Catch: NumberFormatException -> L20
            return;
        L20:
            e = move-exception;
            com.yy.base.logger.m.d("DiamondVoterDialog", "NumberFormatException:" + e, new Object[0]);
            return;
        L5:
            r10 = null;
            goto L7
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

    public DiamondVoterDialog(@NotNull com.yy.hiyo.plugintools.voter.callback.a r2, long r3, @NotNull com.yy.hiyo.channel.base.service.j r5) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r5, "channel");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.m = 1;
        this.n = 1;
    }

    public static /* synthetic */ void a(DialogInterface r0) {
        p(r0);
    }

    public static /* synthetic */ void b(DiamondVoterDialog r0, View r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void c(DiamondVoterDialog r0, View r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void d(DiamondVoterDialog r0, View r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void e(Dialog r0, int r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void f(DiamondVoterDialog r0, View r1) {
        u(r0, r1);
    }

    public static final /* synthetic */ YYEditText g(DiamondVoterDialog r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYTextView h(DiamondVoterDialog r0) {
        return r0.h;
    }

    public static final /* synthetic */ long i(DiamondVoterDialog r2) {
        return r2.m;
    }

    public static final /* synthetic */ void j(DiamondVoterDialog r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void k(DiamondVoterDialog r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void l(DiamondVoterDialog r0) {
        r0.y();
    }

    public static final /* synthetic */ void m(DiamondVoterDialog r0) {
        r0.z();
    }

    private final void n(final Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        View r1 = r0.getDecorView();
    L6:
        if (r1 == null) goto L9;
        r1.setSystemUiVisibility(2050);
    L9:
        Window r2 = r3.getWindow();
        if (r2 == null) goto L15;
        View r4 = r2.getDecorView();
        if (r4 == null) goto L16;
        r4.setOnSystemUiVisibilityChangeListener(new f(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void o(Dialog r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Window r2 = r0.getWindow();
        if (r2 == null) goto L5;
        View r3 = r2.getDecorView();
    L6:
        if (r3 == null) goto L10;
        r3.setSystemUiVisibility(4354);
        return;
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void p(DialogInterface r0) {
    }

    private final void q() {
        ServiceManagerProxy.b(new a(new DiamondVoterDialog$initData$1(this)));
        YYTextView r0 = this.h;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new com.yy.hiyo.plugintools.voter.ui.b(this));
    L5:
        YYEditText r1 = this.i;
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.H(r1);
    L8:
        y();
        YYEditText r2 = this.i;
        if (r2 == null) goto L11;
        r2.addTextChangedListener(new b(this));
    L11:
        RecycleImageView r3 = this.j;
        if (r3 == null) goto L14;
        r3.setOnClickListener(new c(this));
    L14:
        RecycleImageView r4 = this.k;
        if (r4 == null) goto L17;
        r4.setOnClickListener(new d(this));
    L17:
        YYTextView r5 = this.l;
        if (r5 == null) goto L21;
        r5.setOnClickListener(new e(this));
        return;
    }

    private static final void r(DiamondVoterDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.x();
    }

    private static final void s(DiamondVoterDialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        long r0 = r4.m;
        if (r0 < 1) goto L5;
        r4.m = r0 - 1;
    L6:
        r4.y();
        return;
    L5:
        r4.m = 1;
        goto L6
    }

    private static final void t(DiamondVoterDialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        long r0 = r4.m;
        if (r0 >= 99999) goto L5;
        r4.m = r0 + 1;
    L6:
        r4.y();
        return;
    L5:
        r4.m = 99999;
        goto L6
    }

    private static final void u(DiamondVoterDialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        long r0 = r4.m;
        if (r0 <= r4.n) goto L8;
        r4.x();
        Dialog r6 = r4.d;
        if (r6 == null) goto L7;
        r6.dismiss();
    L7:
        com.yy.hiyo.plugintools.voter.c.a.z(r4.c.R2().yf().getPluginId(), "2", r4.m);
        return;
    L8:
        r4.a.k(r4.b, r0);
    }

    private final void v() {
        View r0 = this.f;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.diamondNumTv);
    L6:
        this.h = r2;
        View r3 = this.f;
        if (r3 == null) goto L9;
        YYEditText r4 = (YYEditText) r3.findViewById(R.id.diamondNumEt);
    L10:
        this.i = r4;
        View r5 = this.f;
        if (r5 == null) goto L13;
        RecycleImageView r6 = (RecycleImageView) r5.findViewById(R.id.minusVote);
    L14:
        this.j = r6;
        View r7 = this.f;
        if (r7 == null) goto L17;
        RecycleImageView r8 = (RecycleImageView) r7.findViewById(R.id.addVote);
    L18:
        this.k = r8;
        View r9 = this.f;
        if (r9 == null) goto L21;
        r1 = (YYTextView) r9.findViewById(R.id.voteBt);
    L21:
        this.l = r1;
        return;
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void w(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void x() {
        this.a.d();
    }

    private final void y() {
        YYEditText r0 = this.i;
        if (r0 == null) goto L5;
        r0.setText(String.valueOf(this.m));
    L5:
        z();
    }

    private final void z() {
        Drawable r0 = x0.e(R.drawable.icon_vote_type_diamond);
        r0.setBounds(0, 0, w0.d(19.0f), w0.d(19.0f));
        com.yy.weight.span.h r1 = new com.yy.weight.span.h(r0, 2, 0.0f);
        String r2 = x0.k(R.string.tips_voter_entrance_content);
        String r3 = r2 + '1' + this.m;
        int r4 = r2.length();
        SpannableStringBuilder r5 = new SpannableStringBuilder().append(r3);
        r5.setSpan(r1, r4, r4 + 1, 1);
        YYTextView r6 = this.l;
        if (r6 == null) goto L7;
        r6.setText(r5);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.k2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.d = r4;
        if (r4 == null) goto L6;
        this.g = r4.getContext();
        w(r4);
        View r0 = LayoutInflater.from(this.g).inflate(R.layout.layout_diamond_voter_dialog, null);
        this.f = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        v();
        q();
        r4.setOnDismissListener(new com.yy.hiyo.plugintools.voter.ui.a());
        n(r4);
        return;
    }
}
