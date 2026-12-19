package com.yy.hiyo.cactivity.create;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardRankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class AwardCardView extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.a a;

    @NotNull
    private Function0<Unit> b;

    public static final class a implements h0 {
        final /* synthetic */ AwardCardView a;

        a(AwardCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.d().invoke();
        }
    }

    @JvmOverloads
    public AwardCardView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.cactivity.databinding.a r7 = com.yy.hiyo.cactivity.databinding.a.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, CaA…CardViewBinding::inflate)");
        this.a = r7;
        this.b = AwardCardView$onDeleteClick$1.INSTANCE;
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "delete_award_icon_show", null, 2, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.cactivity.databinding.a.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ AwardCardView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(AwardCardView r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(y r0, View r1) {
        h(r0, r1);
    }

    private static final void g(AwardCardView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.j();
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "delete_award_icon_click", null, 2, null);
    }

    private static final void h(y r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$data");
        ActivityCreateWindow_AwardKt.l(r0.c());
    }

    private final void j() {
        f0 r0 = f0.b().e(x0.k(R.string.ca_award_card_delete_confirm)).c(true).f(x0.k(R.string.ca_delete)).d(new a(this)).a();
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "showDeleteConfirmDialog", new Object[0]);
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(r0);
    }

    @NotNull
    public final y c() {
        Object r0 = getTag(R.id.ca_award_card);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.cactivity.create.AwardCard");
        return (y) r0;
    }

    @NotNull
    public final Function0<Unit> d() {
        return this.b;
    }

    public final int e() {
        Iterator<T> r0 = c().a().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        b0 r2 = (b0) r0.next();
        r1 = r1 + (r2.a() * r2.b());
        goto L4
    L6:
        return r1;
    }

    public final void f(@NotNull final y r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        setTag(R.id.ca_award_card, r7);
        this.a.f.setText(r7.b());
        this.a.d.removeAllViews();
        Iterator<T> r0 = r7.a().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        b0 r1 = (b0) r0.next();
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        AwardItemView r2 = new AwardItemView(r3, null, 2, null);
        r2.b(r1);
        this.a.d.addView(r2);
        goto L4
    L6:
        this.a.c.setOnClickListener(new z(this));
        setOnClickListener(new a0(r7));
        ConstraintLayout r4 = this.a.b();
        AwardRankType r5 = r7.c();
        AwardRankType r6 = AwardRankType.ART_GIFT;
        if (r5 != r6) goto L9;
        int r8 = R.drawable.ca_award_card_bg_a;
    L10:
        r4.setBackgroundResource(r8);
        LinearLayout r9 = this.a.d;
        if (r7.c() != r6) goto L13;
        int r10 = R.drawable.ca_award_card_bg_a_inner;
    L14:
        r9.setBackgroundResource(r10);
        RecycleImageView r11 = this.a.c;
        if (r7.c() != r6) goto L17;
        int r12 = R.drawable.ca_award_close_a;
    L18:
        r11.setBackgroundResource(r12);
        return;
    L17:
        r12 = R.drawable.ca_award_close_b;
        goto L18
    L13:
        r10 = R.drawable.ca_award_card_bg_b_inner;
        goto L14
    L9:
        r8 = R.drawable.ca_award_card_bg_b;
        goto L10
    }

    public final void i(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
