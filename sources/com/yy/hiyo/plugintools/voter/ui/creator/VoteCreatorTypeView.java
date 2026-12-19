package com.yy.hiyo.plugintools.voter.ui.creator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.databinding.a0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.vote.EVoteStatWay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoteCreatorTypeView extends YYConstraintLayout {

    @NotNull
    private final a0 d;

    @NotNull
    private EVoteStatWay f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[EVoteStatWay.values().length];
            r0[EVoteStatWay.STAT_FREE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[EVoteStatWay.STAT_PAID.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @JvmOverloads
    public VoteCreatorTypeView(@NotNull Context r9, @NotNull final Function1<? super EVoteStatWay, Unit> r10, @NotNull final com.yy.hiyo.plugintools.voter.ui.creator.a r11, @Nullable AttributeSet r12) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "callback");
        Intrinsics.checkNotNullParameter(r11, "panelCallback");
        super(r9, r12);
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        LayoutInflater r14 = LayoutInflater.from(r13);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");     // Catch: Exception -> L5
        a0 r15 = a0.b(r14, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(this, Lay…ntroTypeBinding::inflate)");
        this.d = r15;
        EVoteStatWay r16 = EVoteStatWay.STAT_FREE;
        this.f = r16;
        setBackgroundResource(R.drawable.bg_1e2027_10_top);
        setClickable(true);
        com.yy.weight.extensions.k.k(r15.b, 0, new AnonymousClass1(this), 1, null);
        r15.m.setOnClickListener(new m(this, r11));
        r15.h.setOnClickListener(new n(this, r11));
        r15.k.setOnClickListener(new o(this, r11));
        com.yy.weight.extensions.k.k(r15.d, 0, new AnonymousClass5(r10, this, r11), 1, null);
        B3(r16);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r17 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        r15 = a0.b(r17, this);
        goto L7
    }

    public /* synthetic */ VoteCreatorTypeView(Context r1, Function1 r2, com.yy.hiyo.plugintools.voter.ui.creator.a r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    private final void B3(EVoteStatWay r5) {
        int r0 = a.a[r5.ordinal()];
        if (r0 != 1) goto L5;
        this.d.l.setImageResource(R.drawable.button_selected);
        this.d.f.setImageResource(R.drawable.icon_vote_un_select);
    L9:
        this.d.i.setImageResource(R.drawable.icon_vote_un_select);
    L10:
        this.f = r5;
        return;
    L5:
        if (r0 == 2) goto L7;
        this.d.l.setImageResource(R.drawable.icon_vote_un_select);
        this.d.f.setImageResource(R.drawable.icon_vote_un_select);
        this.d.i.setImageResource(R.drawable.button_selected);
        goto L10
    L7:
        this.d.l.setImageResource(R.drawable.icon_vote_un_select);
        this.d.f.setImageResource(R.drawable.button_selected);
        goto L9
    }

    public static /* synthetic */ void r3(VoteCreatorTypeView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        v3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(VoteCreatorTypeView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        w3(r0, r1, r2);
    }

    public static /* synthetic */ void t3(VoteCreatorTypeView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        u3(r0, r1, r2);
    }

    private static final void u3(VoteCreatorTypeView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$panelCallback");
        r0.B3(EVoteStatWay.STAT_FREE);
        com.yy.hiyo.plugintools.voter.c.a.f(r1.c());
    }

    private static final void v3(VoteCreatorTypeView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$panelCallback");
        r0.B3(EVoteStatWay.STAT_PAID);
        com.yy.hiyo.plugintools.voter.c.a.e(r1.c());
    }

    private static final void w3(VoteCreatorTypeView r0, com.yy.hiyo.plugintools.voter.ui.creator.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$panelCallback");
        r0.B3(EVoteStatWay.STAT_GIFT);
        com.yy.hiyo.plugintools.voter.c.a.g(r1.c());
    }

    public static final /* synthetic */ a0 y3(VoteCreatorTypeView r0) {
        return r0.d;
    }

    public static final /* synthetic */ EVoteStatWay z3(VoteCreatorTypeView r0) {
        return r0.f;
    }

    public final void C3(boolean r2, @NotNull EVoteStatWay r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        if (r2 == false) goto L5;
        YYConstraintLayout r4 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.typeGiftLy");
        com.yy.weight.extensions.k.Y(r4);
    L6:
        B3(r3);
        return;
    L5:
        YYConstraintLayout r5 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.typeGiftLy");
        com.yy.weight.extensions.k.E(r5);
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCristalTypeVisible(boolean r3) {
        if (r3 == false) goto L5;
        YYConstraintLayout r4 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.typeCristalLy");
        com.yy.weight.extensions.k.Y(r4);
        YYTextView r5 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.typeTipsTv");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        YYConstraintLayout r6 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.typeCristalLy");
        com.yy.weight.extensions.k.E(r6);
        YYTextView r7 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.typeTipsTv");
        com.yy.weight.extensions.k.E(r7);
    }

    public final void setRate(long r4) {
        YYTextView r0 = this.d.n;
        StringBuilder r2 = new StringBuilder();
        r2.append(r4);
        r2.append('%');
        r0.setText(x0.l(R.string.tips_voter_entrance_panel_type_tips1, new Object[]{r2.toString()}));
    }
}
