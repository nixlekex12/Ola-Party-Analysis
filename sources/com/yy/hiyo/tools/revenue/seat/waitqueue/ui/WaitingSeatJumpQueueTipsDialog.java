package com.yy.hiyo.tools.revenue.seat.waitqueue.ui;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WaitingSeatJumpQueueTipsDialog extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.tools.revenue.databinding.b> {
    private long n;
    private long o;
    private long p;
    private long q;
    private boolean r;

    @Nullable
    private com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b s;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<WaitingSeatJumpQueueTipsDialog, com.yy.hiyo.tools.revenue.databinding.b> {

        @NotNull
        private final Context l;
        private long m;
        private long n;
        private long o;
        private long p;
        private boolean q;

        @Nullable
        private com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ WaitingSeatJumpQueueTipsDialog a() {
            return l();
        }

        @NotNull
        public WaitingSeatJumpQueueTipsDialog l() {
            WaitingSeatJumpQueueTipsDialog r0 = new WaitingSeatJumpQueueTipsDialog();
            f(CommonExtensionsKt.d(300).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.tools.revenue.databinding.b r1 = com.yy.hiyo.tools.revenue.databinding.b.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull WaitingSeatJumpQueueTipsDialog r10, @NotNull com.yy.hiyo.tools.revenue.databinding.b r11) {
            Intrinsics.checkNotNullParameter(r10, "dialog");
            Intrinsics.checkNotNullParameter(r11, "layout");
            super.b(r10, r11);
            com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r12 = this.r;
            if (r12 == null) goto L5;
            WaitingSeatJumpQueueTipsDialog.D(r10, r12);
        L5:
            WaitingSeatJumpQueueTipsDialog.C(r10, this.m);
            WaitingSeatJumpQueueTipsDialog.B(r10, this.n, this.o, this.p);
            WaitingSeatJumpQueueTipsDialog.E(r10, this.q);
        }

        @NotNull
        public final a n(long r1, long r3, long r5) {
            this.n = r1;
            this.o = r3;
            this.p = r5;
            return this;
        }

        @NotNull
        public final a o(long r1) {
            this.m = r1;
            return this;
        }

        @NotNull
        public final a p(@NotNull com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.r = r2;
            return this;
        }

        @NotNull
        public final a q(boolean r1) {
            this.q = r1;
            return this;
        }
    }

    public static final class b implements j0 {
        final /* synthetic */ Dialog a;
        final /* synthetic */ WaitingSeatJumpQueueTipsDialog b;

        b(Dialog r1, WaitingSeatJumpQueueTipsDialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@NotNull List<Integer> r5) {
            Intrinsics.checkNotNullParameter(r5, "list");
            if (r5.isEmpty() == true) goto L21;
            Dialog r0 = this.a;
            if (r0 == null) goto L7;
            Boolean r1 = Boolean.valueOf(r0.isShowing());
        L9:
            if (com.yy.appbase.extension.a.a(r1) == true) goto L12;
            return;
        L12:
            if (r5.get(0).intValue() != 0) goto L15;
            WaitingSeatJumpQueueTipsDialog.A(this.b, null);
            return;
        L15:
            c0 r2 = ServiceManagerProxy.d();
            Intrinsics.e(r2);
            String r6 = ((t) r2.U(t.class)).JD(r5.get(0).intValue());
            if (TextUtils.isEmpty(r6) == false) goto L19;
            WaitingSeatJumpQueueTipsDialog.A(this.b, null);
            return;
        L19:
            WaitingSeatJumpQueueTipsDialog.A(this.b, r6);
            return;
        L7:
            r1 = null;
            goto L9
        }
    }

    public WaitingSeatJumpQueueTipsDialog() {
        super(com.yy.framework.core.ui.dialog.frame.g.O);
    }

    public static final /* synthetic */ void A(WaitingSeatJumpQueueTipsDialog r0, String r1) {
        r0.J(r1);
    }

    public static final /* synthetic */ void B(WaitingSeatJumpQueueTipsDialog r0, long r1, long r3, long r5) {
        r0.L(r1, r3, r5);
    }

    public static final /* synthetic */ void C(WaitingSeatJumpQueueTipsDialog r0, long r1) {
        r0.M(r1);
    }

    public static final /* synthetic */ void D(WaitingSeatJumpQueueTipsDialog r0, com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ void E(WaitingSeatJumpQueueTipsDialog r0, boolean r1) {
        r0.O(r1);
    }

    private final void F(final Dialog r6) {
        long r0 = this.n;
        if (r0 > 0) goto L5;
        return;
    L5:
        com.yy.appbase.user.c.a.a(r0, new WaitingSeatJumpQueueTipsDialog$checkInitAvatar$1(r6, this));
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((t) r1.U(t.class)).at(this.n, new b(r6, this));
        P();
    }

    private static final void G(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    private static final void H(WaitingSeatJumpQueueTipsDialog r4, Dialog r5, View r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.r == false) goto L9;
        long r2 = r4.n;
        if (r2 <= 0) goto L9;
        com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r7 = r4.s;
        if (r7 == null) goto L12;
        r7.a(true, r2);
    L12:
        if (r5 == null) goto L15;
        r5.dismiss();
        return;
    L15:
        return;
    L9:
        com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r8 = r4.s;
        if (r8 == null) goto L12;
        r8.a(false, 0);
        goto L12
    }

    private final void I(String r3) {
        com.yy.hiyo.tools.revenue.databinding.b r0 = h();
        if (r0 == null) goto L9;
        HeadFrameImageView r1 = r0.l;
        if (r1 == null) goto L10;
        com.yy.base.imageloader.g.s0(r1.getCircleImageView(), r3 + x1.s(75)).m();
        return;
    L10:
        return;
    }

    private final void J(String r3) {
        com.yy.hiyo.tools.revenue.databinding.b r0 = h();
        if (r0 == null) goto L13;
        HeadFrameImageView r1 = r0.l;
        if (r1 != null) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        r3 = null;
    L11:
        r1.setHeadFrame(r3);
        return;
    L10:
        r1.setMaxSize(true);
        r1.setFrameWidthAndHeight(CommonExtensionsKt.d(80).intValue());
        goto L11
    }

    private final void K() {
        com.yy.hiyo.tools.revenue.databinding.b r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.r == false) goto L7;
        HeadFrameImageView r1 = r0.l;
        Intrinsics.checkNotNullExpressionValue(r1, "queueTipsTopAvatarIv");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = r0.m;
        Intrinsics.checkNotNullExpressionValue(r2, "queueTipsTopAvatarNameTv");
        com.yy.weight.extensions.k.Y(r2);
        YYTextView r3 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r3, "queueTipsGiftValueContentTv");
        com.yy.weight.extensions.k.Y(r3);
        YYTextView r4 = r0.d;
        int r5 = R.string.queue_tips_jump_button_send_gift;
    L8:
        r4.setText(x0.k(r5));
        return;
    L7:
        HeadFrameImageView r6 = r0.l;
        Intrinsics.checkNotNullExpressionValue(r6, "queueTipsTopAvatarIv");
        com.yy.weight.extensions.k.E(r6);
        YYTextView r7 = r0.m;
        Intrinsics.checkNotNullExpressionValue(r7, "queueTipsTopAvatarNameTv");
        com.yy.weight.extensions.k.E(r7);
        YYTextView r8 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r8, "queueTipsGiftValueContentTv");
        com.yy.weight.extensions.k.E(r8);
        r4 = r0.d;
        r5 = R.string.button_ok;
        goto L8
    }

    private final void L(long r1, long r3, long r5) {
        this.o = r1;
        this.p = r3;
        this.q = r5;
    }

    private final void M(long r1) {
        this.n = r1;
    }

    private final void N(com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b r1) {
        this.s = r1;
    }

    private final void O(boolean r1) {
        this.r = r1;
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
    private final void P() {
        String r7 = x0.l(R.string.queue_tips_jump_gift_content, new Object[]{"&&&", "&&&"});
        Intrinsics.checkNotNullExpressionValue(r7, "text");
        List r1 = kotlin.text.h.J0(r7, new String[]{"&&&"}, false, 0, 6, null);
        if (r1 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
    L33:
        com.yy.hiyo.tools.revenue.databinding.b r2 = h();
        if (r2 == null) goto L36;
        YYTextView r4 = r2.c;
    L37:
        if (r4 == null) goto L45;
        r4.setText(x0.l(R.string.queue_tips_jump_gift_content, new Object[]{Long.valueOf(this.p), Long.valueOf(this.q)}));
        return;
    L45:
        return;
    L36:
        r4 = null;
        goto L37
    L11:
        if (r1.size() != 3) goto L33;
        SpannableStringBuilder r5 = new SpannableStringBuilder();
        Iterator r6 = r1.iterator();
        int r8 = 0;
    L15:
        if (r6.hasNext() == false) goto L29;
        Object r9 = r6.next();
        int r10 = r8 + 1;
        if (r8 >= 0) goto L19;
        r.v();
    L19:
        String r11 = (String) r9;
        if (r8 == 1) goto L23;
        if (r8 == 2) goto L23;
    L28:
        r5.append(r11);
        r8 = r10;
    L23:
        int r12 = r5.length();
        if (r8 != 1) goto L26;
        long r13 = this.p;
    L27:
        String r14 = String.valueOf(r13);
        r5.append(r14);
        r5.setSpan(new AbsoluteSizeSpan(14, true), r12, r14.length() + r12, 17);
        r5.setSpan(new StyleSpan(1), r12, r14.length() + r12, 17);
        int r15 = r5.length();
        r5.append(" ");
        Drawable r16 = x0.e(R.drawable.icon_diamond_36);
        r16.setBounds(0, CommonExtensionsKt.d(1).intValue(), CommonExtensionsKt.d(14).intValue(), CommonExtensionsKt.d(14).intValue());
        r5.setSpan(new com.yy.weight.d(r16, 2, CommonExtensionsKt.d(1).floatValue(), CommonExtensionsKt.d(1).floatValue()), r15, r15 + 1, 17);
        goto L28
    L26:
        r13 = this.q;
        goto L27
    L29:
        com.yy.hiyo.tools.revenue.databinding.b r0 = h();
        if (r0 == null) goto L44;
        r0.c.setText(r5);
        return;
    L44:
        return;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void x(WaitingSeatJumpQueueTipsDialog r0, Dialog r1, View r2) {
        H(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.databinding.b y(WaitingSeatJumpQueueTipsDialog r0) {
        return r0.h();
    }

    public static final /* synthetic */ void z(WaitingSeatJumpQueueTipsDialog r0, String r1) {
        r0.I(r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r7) {
        super.init(r7);
        com.yy.hiyo.tools.revenue.databinding.b r0 = h();
        if (r0 == null) goto L5;
        r0.b.setOnClickListener(new h(r7));
        r0.d.setOnClickListener(new i(this, r7));
        DyResLoader r1 = DyResLoader.a;
        RoundImageView r2 = r0.n;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.base.h.b;
        Intrinsics.checkNotNullExpressionValue(r3, "dialog_bg_pick_me_send_gift_tips");
        r1.f(r2, r3);
    L5:
        com.yy.hiyo.tools.revenue.databinding.b r4 = h();
        if (r4 == null) goto L8;
        r4.g.setText(x0.l(R.string.queue_tips_jump_gift_rule1, new Object[]{String.valueOf(this.o)}));
    L8:
        F(r7);
        K();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
