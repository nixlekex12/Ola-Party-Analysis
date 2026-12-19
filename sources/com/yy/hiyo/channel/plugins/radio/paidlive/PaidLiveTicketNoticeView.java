package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.databinding.r;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class PaidLiveTicketNoticeView extends FrameLayout {

    @NotNull
    private final r a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final Runnable c;
    private float d;

    @JvmOverloads
    public PaidLiveTicketNoticeView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        r r8 = r.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Pai…etNoticeBinding::inflate)");
        this.a = r8;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.c = new e(this);
        r8.b.setFlipInterval(3000);
        r8.b.setAutoStart(false);
        r8.b.setInAnimation(r5, R.anim.slide_in_from_bottom);
        r8.b.setOutAnimation(r5, R.anim.slide_out_to_top);
        requestDisallowInterceptTouchEvent(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = r.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ PaidLiveTicketNoticeView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(PaidLiveTicketNoticeView r0) {
        h(r0);
    }

    public static /* synthetic */ void b(PaidLiveTicketNoticeView r0) {
        e(r0);
    }

    private static final void e(PaidLiveTicketNoticeView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("PaidLiveTicketNotice", "hideTask: run", new Object[0]);
        r3.g(true);
    }

    private final void g(boolean r4) {
        m.l("PaidLiveTicketNotice", "swipeToHide toLeft=" + r4, new Object[0]);
        e3 r0 = ViewCompat.e(this);
        float r1 = (float) w0.i();
        if (r4 == false) goto L5;
        int r5 = -1;
    L6:
        r0.p(r1 * r5).i(800).r(new d(this)).o();
        return;
    L5:
        r5 = 1;
        goto L6
    }

    private static final void h(PaidLiveTicketNoticeView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d();
    }

    @KvoMethodAnnotation(name = "notice", sourceClass = TicketNoticeEvent.class, thread = 1)
    private final void onTicketNoticeChanged(com.yy.base.event.kvo.b r2) {
        Object r3 = r2.o();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.paidlive.TicketNotice");
        k r4 = (k) r3;
        if (r4.c() == true) goto L5;
        return;
    L5:
        c(r4);
    }

    public final void c(@NotNull k r14) {
        Intrinsics.checkNotNullParameter(r14, "notice");
        m.l("PaidLiveTicketNotice", "addNotice: " + r14 + ", childCount: " + this.a.b.getChildCount() + "， displayedChild: " + this.a.b.getDisplayedChild(), new Object[0]);
        setTranslationX(0.0f);
        com.yy.weight.extensions.k.Y(this);
        YYTextView r0 = new YYTextView(getContext());
        ChainSpan r4 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r6 = r14.b();
        TextAppearanceSpan r9 = com.yy.weight.span.f.d().a(true).e(12).c(-16777216).b();
        Intrinsics.checkNotNullExpressionValue(r9, "of().bold(true).size(12)…olor(Color.BLACK).build()");
        IChainSpan r5 = r4.w(r6, new Object[]{r9}).d().append(x0.k(R.string.paid_live_ticket_notice)).d().q(R.drawable.icon_diamond, com.yy.weight.span.d.a(w0.d(16), w0.d(18)), com.yy.weight.span.c.f()).d();
        StringBuilder r7 = new StringBuilder();
        r7.append('+');
        r7.append(r14.a());
        String r8 = r7.toString();
        TextAppearanceSpan r10 = com.yy.weight.span.f.d().a(true).e(12).c(-16777216).b();
        Intrinsics.checkNotNullExpressionValue(r10, "of().bold(true).size(12)…olor(Color.BLACK).build()");
        r0.setText(r5.w(r8, new Object[]{r10}).l());
        this.a.b.addView(r0);
        if (this.a.b.getChildCount() <= 1) goto L5;
        this.a.b.startFlipping();
    L5:
        m.l("PaidLiveTicketNotice", "addNotice: " + r14 + ", post hideTask, childCount: " + this.a.b.getChildCount() + "， displayedChild: " + this.a.b.getDisplayedChild(), new Object[0]);
        removeCallbacks(this.c);
        postDelayed(this.c, ((long) (this.a.b.getChildCount() - this.a.b.getDisplayedChild())) * 3000);
    }

    public final void d() {
        m.l("PaidLiveTicketNotice", "clearNotices", new Object[0]);
        com.yy.weight.extensions.k.E(this);
        this.a.b.removeAllViews();
        this.a.b.stopFlipping();
    }

    public final void f(@NotNull TicketNoticeEvent r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.b.d(r2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        int r0 = r6.getAction();
        boolean r2 = false;
        if (r0 == 0) goto L23;
        if (r0 != 1) goto L6;
        m.l("PaidLiveTicketNotice", "onTouchEvent: ACTION_UP", new Object[0]);
        return true;
    L6:
        if (r0 != 2) goto L8;
        m.l("PaidLiveTicketNotice", "onTouchEvent: ACTION_MOVE", new Object[0]);
        float r7 = r6.getX();
        float r1 = this.d;
        float r8 = r7 - r1;
        if (r1 > 0.0f) goto L15;
    L20:
        return true;
    L15:
        if (Math.abs(r8) <= ViewConfiguration.get(getContext()).getScaledTouchSlop()) goto L20;
        this.d = 0.0f;
        if (r8 >= 0.0f) goto L19;
        r2 = true;
    L19:
        g(r2);
        goto L20
    L8:
        if (r0 == 3) goto L10;
        return true;
    L10:
        m.l("PaidLiveTicketNotice", "onTouchEvent: ACTION_CANCEL", new Object[0]);
        return true;
    L23:
        m.l("PaidLiveTicketNotice", "onTouchEvent: ACTION_DOWN", new Object[0]);
        this.d = r6.getX();
        return true;
    }
}
