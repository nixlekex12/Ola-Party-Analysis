package com.yy.hiyo.channel.component.guide;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.guide.composequeue.ComposeQueue;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.g;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomBubblePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final j h;

    public static final class a {

        @NotNull
        private BubbleStyle.ArrowDirection a;
        private int b;

        @Nullable
        private Function2<? super View, ? super g, Unit> c;

        @Nullable
        private Function0<Unit> d;
        private long e;
        private int f;
        private boolean g;
        private boolean h;

        public a() {
            this.a = BubbleStyle.ArrowDirection.Up;
            this.b = CommonExtensionsKt.d(2).intValue();
            this.e = 5000;
            this.g = true;
            this.h = true;
        }

        @NotNull
        public final BubbleStyle.ArrowDirection a() {
            return this.a;
        }

        public final long b() {
            return this.e;
        }

        public final boolean c() {
            return this.g;
        }

        public final boolean d() {
            return this.h;
        }

        public final int e() {
            return this.f;
        }

        public final int f() {
            return this.b;
        }

        @Nullable
        public final Function0<Unit> g() {
            return this.d;
        }

        @Nullable
        public final Function2<View, g, Unit> h() {
            return this.c;
        }

        public final void i(@NotNull BubbleStyle.ArrowDirection r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void j(long r1) {
            this.e = r1;
        }

        public final void k(boolean r1) {
            this.g = r1;
        }

        public final void l(boolean r1) {
            this.h = r1;
        }

        public final void m(int r1) {
            this.f = r1;
        }

        public final void n(int r1) {
            this.b = r1;
        }

        public final void o(@Nullable Function0<Unit> r1) {
            this.d = r1;
        }

        public final void p(@Nullable Function2<? super View, ? super g, Unit> r1) {
            this.c = r1;
        }
    }

    public static final class b extends v {
        final /* synthetic */ View c;
        final /* synthetic */ BubbleStyle d;
        final /* synthetic */ a e;

        b(View r1, BubbleStyle r2, a r3) {
            this.c = r1;
            this.d = r2;
            this.e = r3;
            super(0, 1, null);
        }

        public static /* synthetic */ void c(a r0, Function0 r1) {
            d(r0, r1);
        }

        private static final void d(a r1, Function0 r2) {
            Intrinsics.checkNotNullParameter(r1, "$opt");
            Intrinsics.checkNotNullParameter(r2, "$next");
            Function0<Unit> r3 = r1.g();
            if (r3 == null) goto L5;
            r3.invoke();
        L5:
            r2.invoke();
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull final Function0<Unit> r6) {
            Intrinsics.checkNotNullParameter(r6, "next");
            if (this.c.isShown() == true) goto L6;
            r6.invoke();
            return;
        L6:
            Object r1 = this.d;
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.View");
            g r0 = new g((View) r1, this.d);
            r0.k(this.e.b());
            r0.l(this.e.c());
            r0.m(this.e.d());
            r0.o(this.e.e());
            final a r2 = this.e;
            r0.setOnDismissListener(new d(r2, r6));
            r0.r(this.c, this.e.a(), this.e.f());
            Function2<View, g, Unit> r7 = this.e.h();
            if (r7 == null) goto L10;
            Object r3 = this.d;
            Intrinsics.f(r3, "null cannot be cast to non-null type android.view.View");
            r7.invoke((View) r3, r0);
            return;
        }
    }

    public RoomBubblePresenter() {
        this.h = k.b(RoomBubblePresenter$bubbleQueue$2.INSTANCE);
    }

    private final BubbleTextView jf(String r4) {
        View r0 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.dialog_channel_common_guide, null);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.weight.bubble.BubbleTextView");
        BubbleTextView r1 = (BubbleTextView) r0;
        r1.setText(r4);
        r1.setFillColor(x0.b(R.color.color_E6FFFFFF));
        r1.setTextColor(x0.b(R.color.color_black));
        r1.setCornerRadius(w0.d(5.0f));
        return r1;
    }

    private final ComposeQueue kf() {
        return (ComposeQueue) this.h.getValue();
    }

    public final void lf(@NotNull View r2, @NotNull String r3, @Nullable Function1<? super a, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "anchorView");
        Intrinsics.checkNotNullParameter(r3, "text");
        mf(r2, jf(r3), r4);
    }

    public final void mf(@NotNull View r3, @NotNull BubbleStyle r4, @Nullable Function1<? super a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "anchorView");
        Intrinsics.checkNotNullParameter(r4, "bubbleView");
        a r0 = new a();
        if (r5 == null) goto L5;
        r5.invoke(r0);
    L5:
        kf().b(new b(r3, r4, r0));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        kf().h();
    }
}
