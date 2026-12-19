package com.yy.hiyo.pk.video.business.bottom;

import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.databinding.w;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkBottomView extends YYConstraintLayout {

    @NotNull
    public static final a i = null;
    private int d;

    @NotNull
    private final com.yy.hiyo.pk.video.business.bottom.a f;

    @NotNull
    private String g;

    @NotNull
    private final w h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public PkBottomView(@Nullable Context r14, @NotNull com.yy.hiyo.pk.video.business.bottom.a r15) {
        Intrinsics.checkNotNullParameter(r15, "callback");
        super(r14);
        this.d = 1;
        this.f = r15;
        this.g = "";
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r1 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        w r17 = w.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r17, "bindingInflate(this, Lay…ReInviteBinding::inflate)");
        this.h = r17;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r17.g.setSelected(true);
        v3(1);
        k.k(r17.f, 0, new AnonymousClass1(this), 1, null);
        k.k(r17.c, 0, new AnonymousClass2(this), 1, null);
        k.k(r17.b, 0, new AnonymousClass3(this), 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r18 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r17 = w.b(r18, this);
        goto L7
    }

    private static final void B3(PkBottomView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r0 = r3.h.h.getMeasuredWidth();
        if (r0 > 0) goto L5;
        r0 = r3.getWaitingTextWidth();
    L5:
        YYTextView r1 = r3.h.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.reInviteWaitingTv");
        if (r1.getVisibility() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        r3.w3(r0);
    L11:
        YYTextView r4 = r3.h.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.reInviteWaitingTv");
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L16;
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        ((ViewGroup.MarginLayoutParams) r6).width = r0;
        r4.setLayoutParams(r6);
        return;
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L8:
        r2 = false;
        goto L9
    }

    private final int getWaitingTextWidth() {
        String r0 = this.h.h.getText().toString();
        Rect r1 = new Rect();
        this.h.h.getPaint().getTextBounds(r0, 0, r0.length(), r1);
        return r1.width() + w0.d(22.0f);
    }

    public static /* synthetic */ void r3(PkBottomView r0) {
        B3(r0);
    }

    public static final /* synthetic */ w s3(PkBottomView r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.business.bottom.a t3(PkBottomView r0) {
        return r0.f;
    }

    public static final /* synthetic */ int u3(PkBottomView r0) {
        return r0.d;
    }

    public static /* synthetic */ void z3(PkBottomView r1, long r2, boolean r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = false;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = false;
    L8:
        r1.y3(r2, r4, r5);
    }

    @NotNull
    public final String getPunishContent() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPunishContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.g = r2;
        this.h.g.setText(r2);
        this.h.g.requestFocus();
    }

    public final void v3(int r7) {
        m.l("PkReInviteView", "changeInviteState state = " + r7 + ", punishText=" + this.g, new Object[0]);
        this.d = r7;
        if (r7 != 1) goto L5;
        this.h.f.setVisibility(8);
        this.h.c.setVisibility(0);
        this.h.b.setVisibility(0);
        this.h.h.setVisibility(8);
        this.h.c.setText(x0.k(R.string.tips_button_invite));
        this.h.d.setVisibility(0);
        this.h.d.setText(x0.k(R.string.tip_invite_pk));
    L15:
        this.h.i.setVisibility(8);
        this.h.j.setBackgroundColor(x0.b(R.color.color_4d484848));
        YYTextView r8 = this.h.g;
        int r0 = x0.b(R.color.color_80ffffff);
    L16:
        r8.setTextColor(r0);
        w3(0);
        return;
    L5:
        if (r7 != 2) goto L7;
        this.h.f.setVisibility(0);
        this.h.c.setVisibility(0);
        this.h.b.setVisibility(8);
        this.h.h.setVisibility(8);
        this.h.c.setText(x0.k(R.string.button_pk_invite_accept));
        this.h.d.setVisibility(8);
        this.h.i.setVisibility(0);
        this.h.j.setBackgroundColor(x0.b(R.color.white));
        r8 = this.h.g;
        r0 = x0.b(R.color.color_333333);
        goto L16
    L7:
        if (r7 != 3) goto L9;
        this.h.f.setVisibility(8);
        this.h.c.setVisibility(8);
        this.h.b.setVisibility(8);
        this.h.h.setVisibility(0);
        this.h.d.setText(x0.k(R.string.tip_invite_pk));
        this.h.d.setVisibility(0);
        this.h.i.setVisibility(8);
        this.h.j.setBackgroundColor(x0.b(R.color.color_4d484848));
        this.h.g.setTextColor(x0.b(R.color.color_80ffffff));
        return;
    L9:
        if (r7 != 4) goto L19;
        this.h.d.setVisibility(0);
        this.h.f.setVisibility(8);
        this.h.c.setVisibility(8);
        this.h.b.setVisibility(8);
        this.h.h.setVisibility(8);
        goto L15
    }

    public final void w3(int r3) {
        YYTextView r0 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.reInviteTipsTv");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L7;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        r2.setMarginEnd(r3);
        r0.setLayoutParams(r2);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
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
    public final void y3(long r5, boolean r7, boolean r8) {
        if (r7 == false) goto L5;
        SpannableStringBuilder r9 = new SpannableStringBuilder(x0.k(R.string.tip_punish_time));
        SpannableStringBuilder r2 = new SpannableStringBuilder(x0.l(R.string.tip_punish_time_second, new Object[]{Long.valueOf(r5)}));
        r2.setSpan(com.yy.weight.span.f.d().e(9).c(x0.b(R.color.color_b3ffffff)).b(), 0, r2.length(), 17);
        r9.append(r2);
        this.h.d.setText(r9);
    L6:
        if (r8 == false) goto L9;
        this.h.h.post(new g(this));
        return;
    L9:
        return;
    L5:
        this.h.h.setText(x0.l(R.string.tip_invite_waiting, new Object[]{Long.valueOf(r5)}));
        goto L6
    }
}
