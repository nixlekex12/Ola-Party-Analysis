package com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext;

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
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PickMeVipSeatRuleDialog extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.channel.plugins.pickme.databinding.a> {
    private long n;
    private long o;
    private long p;
    private boolean q;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a r;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<PickMeVipSeatRuleDialog, com.yy.hiyo.channel.plugins.pickme.databinding.a> {

        @NotNull
        private final Context l;
        private long m;
        private long n;
        private long o;
        private boolean p;

        @Nullable
        private com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a q;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ PickMeVipSeatRuleDialog a() {
            return l();
        }

        @NotNull
        public PickMeVipSeatRuleDialog l() {
            PickMeVipSeatRuleDialog r0 = new PickMeVipSeatRuleDialog();
            f(CommonExtensionsKt.d(300).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.channel.plugins.pickme.databinding.a r1 = com.yy.hiyo.channel.plugins.pickme.databinding.a.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull PickMeVipSeatRuleDialog r5, @NotNull com.yy.hiyo.channel.plugins.pickme.databinding.a r6) {
            Intrinsics.checkNotNullParameter(r5, "dialog");
            Intrinsics.checkNotNullParameter(r6, "layout");
            super.b(r5, r6);
            com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a r7 = this.q;
            if (r7 == null) goto L5;
            PickMeVipSeatRuleDialog.D(r5, r7);
        L5:
            PickMeVipSeatRuleDialog.C(r5, this.m);
            PickMeVipSeatRuleDialog.B(r5, this.n, this.o);
            PickMeVipSeatRuleDialog.E(r5, this.p);
        }

        @NotNull
        public final a n(long r1, long r3) {
            this.n = r1;
            this.o = r3;
            return this;
        }

        @NotNull
        public final a o(boolean r1) {
            this.p = r1;
            return this;
        }

        @NotNull
        public final a p(@NotNull com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.q = r2;
            return this;
        }

        @NotNull
        public final a q(long r1) {
            this.m = r1;
            return this;
        }
    }

    public static final class b implements j0 {
        final /* synthetic */ Dialog a;
        final /* synthetic */ PickMeVipSeatRuleDialog b;

        b(Dialog r1, PickMeVipSeatRuleDialog r2) {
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
            PickMeVipSeatRuleDialog.A(this.b, null);
            return;
        L15:
            c0 r2 = ServiceManagerProxy.d();
            Intrinsics.e(r2);
            String r6 = ((t) r2.U(t.class)).JD(r5.get(0).intValue());
            if (TextUtils.isEmpty(r6) == false) goto L19;
            PickMeVipSeatRuleDialog.A(this.b, null);
            return;
        L19:
            PickMeVipSeatRuleDialog.A(this.b, r6);
            return;
        L7:
            r1 = null;
            goto L9
        }
    }

    public PickMeVipSeatRuleDialog() {
        super(g.R);
    }

    public static final /* synthetic */ void A(PickMeVipSeatRuleDialog r0, String r1) {
        r0.J(r1);
    }

    public static final /* synthetic */ void B(PickMeVipSeatRuleDialog r0, long r1, long r3) {
        r0.L(r1, r3);
    }

    public static final /* synthetic */ void C(PickMeVipSeatRuleDialog r0, long r1) {
        r0.M(r1);
    }

    public static final /* synthetic */ void D(PickMeVipSeatRuleDialog r0, com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ void E(PickMeVipSeatRuleDialog r0, boolean r1) {
        r0.O(r1);
    }

    private final void F(final Dialog r6) {
        long r0 = this.o;
        if (r0 > 0) goto L5;
        return;
    L5:
        com.yy.appbase.user.c.a.a(r0, new PickMeVipSeatRuleDialog$checkInitAvatar$1(r6, this));
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((t) r1.U(t.class)).at(this.o, new b(r6, this));
        P();
    }

    private static final void G(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    private static final void H(PickMeVipSeatRuleDialog r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.q == false) goto L7;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a r3 = r0.r;
        if (r3 == null) goto L7;
        r3.a();
    L7:
        if (r1 == null) goto L10;
        r1.dismiss();
        return;
    }

    private final void I(String r3) {
        com.yy.hiyo.channel.plugins.pickme.databinding.a r0 = h();
        if (r0 == null) goto L9;
        HeadFrameImageView r1 = r0.j;
        if (r1 == null) goto L10;
        com.yy.base.imageloader.g.s0(r1.getCircleImageView(), r3 + x1.s(75)).m();
        return;
    L10:
        return;
    }

    private final void J(String r3) {
        com.yy.hiyo.channel.plugins.pickme.databinding.a r0 = h();
        if (r0 == null) goto L13;
        HeadFrameImageView r1 = r0.j;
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
        com.yy.hiyo.channel.plugins.pickme.databinding.a r0 = h();
        if (r0 == null) goto L14;
        long r1 = this.o;
        HeadFrameImageView r2 = r0.j;
        Intrinsics.checkNotNullExpressionValue(r2, "queueTipsTopAvatarIv");
        if (r1 <= 0) goto L7;
        k.Y(r2);
        YYTextView r3 = r0.k;
        Intrinsics.checkNotNullExpressionValue(r3, "queueTipsTopAvatarNameTv");
        k.Y(r3);
        YYTextView r4 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r4, "queueTipsGiftValueContentTv");
        k.Y(r4);
    L8:
        boolean r5 = this.q;
        YYTextView r6 = r0.d;
        if (r5 == false) goto L11;
        int r7 = R.string.pickme_vip_seat_rule_manager_btn;
    L12:
        r6.setText(x0.k(r7));
        return;
    L11:
        r7 = R.string.button_ok;
        goto L12
    L7:
        k.E(r2);
        YYTextView r8 = r0.k;
        Intrinsics.checkNotNullExpressionValue(r8, "queueTipsTopAvatarNameTv");
        k.E(r8);
        YYTextView r9 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r9, "queueTipsGiftValueContentTv");
        k.E(r9);
        goto L8
    }

    private final void L(long r1, long r3) {
        this.n = r1;
        this.p = r3;
    }

    private final void M(long r1) {
        this.o = r1;
    }

    private final void N(com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.a r1) {
        this.r = r1;
    }

    private final void O(boolean r1) {
        this.q = r1;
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
        String r6 = x0.l(R.string.pickme_vip_seat_rule_send_gift, new Object[]{"&&&"});
        Intrinsics.checkNotNullExpressionValue(r6, "text");
        List r2 = h.J0(r6, new String[]{"&&&"}, false, 0, 6, null);
        if (r2 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L11;
    L27:
        com.yy.hiyo.channel.plugins.pickme.databinding.a r1 = h();
        if (r1 == null) goto L30;
        YYTextView r3 = r1.c;
    L31:
        if (r3 == null) goto L39;
        r3.setText(x0.l(R.string.pickme_vip_seat_rule_send_gift, new Object[]{Long.valueOf(this.p)}));
        return;
    L39:
        return;
    L30:
        r3 = null;
        goto L31
    L11:
        if (r2.size() != 2) goto L27;
        SpannableStringBuilder r5 = new SpannableStringBuilder();
        Iterator r7 = r2.iterator();
        int r8 = 0;
    L15:
        if (r7.hasNext() == false) goto L23;
        Object r9 = r7.next();
        int r10 = r8 + 1;
        if (r8 >= 0) goto L19;
        r.v();
    L19:
        String r11 = (String) r9;
        if (r8 != 1) goto L22;
        int r12 = r5.length();
        String r13 = String.valueOf(this.p);
        r5.append(r13);
        r5.setSpan(new AbsoluteSizeSpan(14, true), r12, r13.length() + r12, 17);
        r5.setSpan(new StyleSpan(1), r12, r13.length() + r12, 17);
        int r14 = r5.length();
        r5.append(" ");
        Drawable r15 = x0.e(R.drawable.icon_diamond_36);
        r15.setBounds(0, CommonExtensionsKt.d(1).intValue(), CommonExtensionsKt.d(14).intValue(), CommonExtensionsKt.d(14).intValue());
        r5.setSpan(new com.yy.weight.d(r15, 2, CommonExtensionsKt.d(1).floatValue(), CommonExtensionsKt.d(1).floatValue()), r14, r14 + 1, 17);
    L22:
        r5.append(r11);
        r8 = r10;
        goto L15
    L23:
        com.yy.hiyo.channel.plugins.pickme.databinding.a r0 = h();
        if (r0 == null) goto L38;
        r0.c.setText(r5);
        return;
    L38:
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        r4 = false;
        goto L9
    }

    public static /* synthetic */ void w(PickMeVipSeatRuleDialog r0, Dialog r1, View r2) {
        H(r0, r1, r2);
    }

    public static /* synthetic */ void x(Dialog r0, View r1) {
        G(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.databinding.a y(PickMeVipSeatRuleDialog r0) {
        return r0.h();
    }

    public static final /* synthetic */ void z(PickMeVipSeatRuleDialog r0, String r1) {
        r0.I(r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r7) {
        super.init(r7);
        com.yy.hiyo.channel.plugins.pickme.databinding.a r0 = h();
        if (r0 == null) goto L5;
        r0.b.setOnClickListener(new c(r7));
        r0.d.setOnClickListener(new d(this, r7));
        DyResLoader r1 = DyResLoader.a;
        RoundImageView r2 = r0.l;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.base.h.b;
        Intrinsics.checkNotNullExpressionValue(r3, "dialog_bg_pick_me_send_gift_tips");
        r1.f(r2, r3);
    L5:
        com.yy.hiyo.channel.plugins.pickme.databinding.a r4 = h();
        if (r4 == null) goto L8;
        r4.g.setText(x0.l(R.string.pickme_vip_seat_rule_content1, new Object[]{String.valueOf(this.n)}));
    L8:
        F(r7);
        K();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
