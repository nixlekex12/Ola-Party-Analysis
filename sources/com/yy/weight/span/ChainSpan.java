package com.yy.weight.span;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import com.bumptech.glide.load.DataSource;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ChainSpan implements IChainSpan {

    @NotNull
    public static final b h = null;

    @NotNull
    private final SpannableStringBuilder a;

    @Nullable
    private com.yy.weight.span.a b;

    @Nullable
    private Function1<? super Spannable, Unit> c;

    @Nullable
    private Function1<? super Spannable, Unit> d;

    @Nullable
    private com.yy.weight.reddot.e e;

    @Nullable
    private List<a> f;

    @NotNull
    private String g;

    public static final class ClickSpan extends ClickableSpan {

        @NotNull
        public static final Companion d = null;

        @NotNull
        private Function0<Unit> a;
        private boolean b;
        private int c;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            @NotNull
            public final ClickSpan a(@NotNull final Runnable r2) {
                Intrinsics.checkNotNullParameter(r2, "callback");
                return b(new ChainSpan$ClickSpan$Companion$of$1(r2));
            }

            @JvmStatic
            @NotNull
            public final ClickSpan b(@NotNull Function0<Unit> r2) {
                Intrinsics.checkNotNullParameter(r2, "callback");
                return new ClickSpan(r2);
            }
        }

        static {
            d = new Companion(null);
        }

        public ClickSpan(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.a = r2;
        }

        public ClickSpan(@NotNull Function0<Unit> r2, boolean r3, @ColorInt int r4) {
            Intrinsics.checkNotNullParameter(r2, "runnable");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public ClickSpan(boolean r2, @ColorInt int r3, @NotNull Function0<Unit> r4) {
            Intrinsics.checkNotNullParameter(r4, "runnable");
            this.a = r4;
            this.b = r2;
            this.c = r3;
        }

        @JvmStatic
        @NotNull
        public static final ClickSpan a(@NotNull Runnable r1) {
            return d.a(r1);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "widget");
            this.a.invoke();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            if (this.b == false) goto L6;
            r2.setColor(this.c);
            boolean r0 = true;
        L5:
            r2.setUnderlineText(r0);
            return;
        L6:
            int r1 = this.c;
            if (r1 == 0) goto L9;
            r2.setColor(r1);
        L9:
            r0 = false;
            goto L5
        }
    }

    private static abstract class a {

        @Nullable
        private ChainSpan a;

        @Nullable
        private com.yy.weight.reddot.a b;

        public a() {
        }

        @Nullable
        public final ChainSpan a() {
            return this.a;
        }

        public final void b(@Nullable ChainSpan r2) {
            this.a = r2;
            this.b = com.yy.weight.reddot.d.b(true);
            ChainSpan r3 = this.a;
            if (r3 == null) goto L8;
            com.yy.weight.reddot.e r4 = ChainSpan.D(r3);
            if (r4 == null) goto L9;
            r4.a(this.b);
            return;
        L9:
            return;
        }

        public abstract void c();

        public final void d(boolean r2) {
            com.yy.weight.reddot.a r0 = this.b;
            if (r0 == null) goto L7;
            r0.setVisible(!r2);
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ ChainSpan c(b r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = "[icon]";
        L6:
            return r0.b(r1);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final ChainSpan a() {
            return c(this, null, 1, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final ChainSpan b(@Nullable String r3) {
            ChainSpan r0 = new ChainSpan(null);
            String r4 = p1.h(r3);
            Intrinsics.checkNotNullExpressionValue(r4, "ensureNotNull(iconReplaceText)");
            ChainSpan.E(r0, r4);
            return r0;
        }
    }

    private static final class c extends a {

        @Nullable
        private String c;

        @Nullable
        private String d;
        private int e;
        private int f;

        @Nullable
        private ImageSpan g;
        private int h;
        private int i;
        private boolean j;

        @Nullable
        private com.yy.weight.span.c k;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r5) {
                Intrinsics.checkNotNullParameter(r5, "e");
                m.c("ChainSpan", "image onLoadFailed %s", r5, new Object[]{this.a.k()});
                if (this.a.i() != null) goto L12;
                ChainSpan r6 = this.a.a();
                if (r6 == null) goto L9;
                SpannableStringBuilder r7 = ChainSpan.C(r6);
                if (r7 == null) goto L9;
                r7.replace(this.a.j(), this.a.j() + this.a.g(), this.a.f());
            L9:
                ChainSpan r8 = this.a.a();
                if (r8 == null) goto L12;
                ChainSpan.G(r8);
            L12:
                this.a.d(true);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@NotNull Bitmap r11) {
                Intrinsics.checkNotNullParameter(r11, "bitmap");
                m.l("ChainSpan", "onResourceReady url %s, width %s, height %s", new Object[]{this.a.k(), Integer.valueOf(this.a.l()), Integer.valueOf(this.a.e())});
                if (this.a.i() == null) goto L9;
                ChainSpan r0 = this.a.a();
                if (r0 == null) goto L9;
                SpannableStringBuilder r1 = ChainSpan.C(r0);
                if (r1 == null) goto L9;
                r1.removeSpan(this.a.i());
            L9:
                ChainSpan r3 = this.a.a();
                if (r3 == null) goto L12;
                ChainSpan.F(r3, new BitmapDrawable(com.yy.base.g.b.getResources(), r11), com.yy.weight.span.d.a(this.a.l(), this.a.e()), this.a.j(), this.a.g(), this.a.m(), this.a.h());
            L12:
                ChainSpan r12 = this.a.a();
                if (r12 == null) goto L15;
                ChainSpan.G(r12);
            L15:
                this.a.d(true);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        public c() {
        }

        @Override // com.yy.weight.span.ChainSpan.a
        public void c() {
            if (p1.G(this.d) == false) goto L5;
            com.yy.base.imageloader.g.I(com.yy.base.g.b, this.d, new a(this), this.e, this.f);
            return;
        L5:
            d(true);
        }

        public final int e() {
            return this.f;
        }

        @Nullable
        public final String f() {
            return this.c;
        }

        public final int g() {
            return this.i;
        }

        @Nullable
        public final com.yy.weight.span.c h() {
            return this.k;
        }

        @Nullable
        public final ImageSpan i() {
            return this.g;
        }

        public final int j() {
            return this.h;
        }

        @Nullable
        public final String k() {
            return this.d;
        }

        public final int l() {
            return this.e;
        }

        public final boolean m() {
            return this.j;
        }

        public final void n(int r1) {
            this.f = r1;
        }

        public final void o(@Nullable String r1) {
            this.c = r1;
        }

        public final void p(int r1) {
            this.i = r1;
        }

        public final void q(@Nullable com.yy.weight.span.c r1) {
            this.k = r1;
        }

        public final void r(@Nullable ImageSpan r1) {
            this.g = r1;
        }

        public final void s(boolean r1) {
            this.j = r1;
        }

        public final void t(int r1) {
            this.h = r1;
        }

        public final void u(@Nullable String r1) {
            this.d = r1;
        }

        public final void v(int r1) {
            this.e = r1;
        }
    }

    private static final class d extends a {
        public d() {
        }

        @Override // com.yy.weight.span.ChainSpan.a
        public void c() {
            ChainSpan r0 = a();
            if (r0 == null) goto L5;
            ChainSpan.G(r0);
        L5:
            d(true);
        }
    }

    static {
        h = new b(null);
    }

    private ChainSpan() {
        this.a = new SpannableStringBuilder();
        this.g = "[icon]";
        I();
    }

    public /* synthetic */ ChainSpan(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void B(ChainSpan r0, boolean r1) {
        J(r0, r1);
    }

    public static final /* synthetic */ SpannableStringBuilder C(ChainSpan r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.weight.reddot.e D(ChainSpan r0) {
        return r0.e;
    }

    public static final /* synthetic */ void E(ChainSpan r0, String r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ ImageSpan F(ChainSpan r0, Drawable r1, com.yy.weight.span.d r2, int r3, int r4, boolean r5, com.yy.weight.span.c r6) {
        return r0.O(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void G(ChainSpan r0) {
        r0.P();
    }

    private final IChainSpan H(String r11, String r12, int r13, int r14, @DrawableRes int r15, boolean r16, com.yy.weight.span.c r17) {
        append(" ");
        int r2 = this.a.length();
        append(r11);
        append(" ");
        return K(r11, r2, r12, r13, r14, r15, r16, r17);
    }

    private final void I() {
        if (this.e != null) goto L6;
        com.yy.weight.reddot.e r0 = new com.yy.weight.reddot.e();
        this.e = r0;
        r0.b(new com.yy.weight.span.b(this));
    L6:
        if (this.f != null) goto L9;
        this.f = new ArrayList(2);
        return;
    }

    private static final void J(ChainSpan r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == true) goto L8;
        Function1<? super Spannable, Unit> r3 = r1.d;
        if (r3 == null) goto L9;
        r3.invoke(r1.a);
        return;
    L9:
        return;
    }

    private final IChainSpan K(String r12, int r13, String r14, int r15, int r16, @DrawableRes int r17, boolean r18, com.yy.weight.span.c r19) {
        int r10 = 0;
        ImageSpan r1 = null;
        if (r17 == (-1)) goto L16;
        if (r17 == 0) goto L16;
        Drawable r2 = x0.e(r17);
        if (r15 <= 0) goto L9;
        if (r16 <= 0) goto L9;
        com.yy.weight.span.d r3 = com.yy.weight.span.d.a(r15, r16);
    L10:
        Intrinsics.checkNotNullExpressionValue(r2, "drawable");
        if (r12 == null) goto L13;
        int r4 = r12.length();
    L14:
        r1 = O(r2, r3, r13, r4, r18, r19);
        goto L16
    L13:
        r4 = 0;
    L9:
        r3 = null;
    L16:
        if (p1.G(r14) == false) goto L23;
        c r0 = new c();
        r0.b(this);
        r0.u(r14);
        r0.v(r15);
        r0.n(r16);
        r0.s(r18);
        r0.q(r19);
        r0.r(r1);
        r0.t(r13);
        if (r12 == null) goto L20;
        r10 = r12.length();
    L20:
        r0.p(r10);
        r0.o(this.g);
        List<a> r5 = this.f;
        if (r5 == null) goto L23;
        r5.add(r0);
    L23:
        return this;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final ChainSpan L() {
        return h.a();
    }

    private final void M(Object r2, int r3, int r4) {
        N(r2, r3, r4, 33);
    }

    private final void N(Object r2, int r3, int r4, int r5) {
        if (r2 != null) goto L11;
        return;
    L11:
        this.a.setSpan(r2, r3, r4, r5);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.yy.base.g.f == true) goto L9;
        m.e("ChainSpan", e);
        return;
    L9:
        throw e;
    }

    private final ImageSpan O(Drawable r3, com.yy.weight.span.d r4, int r5, int r6, boolean r7, com.yy.weight.span.c r8) {
        if (r7 == false) goto L5;
        r3 = com.yy.weight.image.a.e(r3);
    L5:
        if (r4 == null) goto L9;
        r3.setBounds(0, 0, r4.a, r4.b);
        if ((r3 instanceof com.yy.weight.image.a) == false) goto L12;
        ((com.yy.weight.image.a) r3).j(r4.a);
    L12:
        h r9 = new h(r3, 2, 0.0f);
        if (r8 != null) goto L15;
    L18:
        M(r9, r5, r6 + r5);
        return r9;
    L15:
        if (r8.b() <= 0) goto L17;
        r9.c = r8.b();
        goto L18
    L17:
        r9.a = r8.a();
        r9.b = r8.c();
        goto L18
    L9:
        r3.setBounds(0, 0, r3.getIntrinsicWidth(), r3.getIntrinsicHeight());
        if ((r3 instanceof com.yy.weight.image.a) == false) goto L12;
        com.yy.weight.image.a r10 = (com.yy.weight.image.a) r3;
        r10.j(r10.getIntrinsicWidth());
        goto L12
    }

    private final void P() {
        if (com.yy.base.g.f == false) goto L5;
        m.l("ChainSpan", "update response, callback %s", new Object[]{this.c});
    L5:
        Function1<? super Spannable, Unit> r0 = this.c;
        if (r0 == null) goto L9;
        r0.invoke(this.a);
        return;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan A(@Nullable Drawable r8, @Nullable com.yy.weight.span.d r9, @Nullable com.yy.weight.span.c r10, boolean r11) {
        if (r8 == null) goto L4;
        int r3 = this.a.length();
        append("[icon]");
        O(r8, r9, r3, 6, false, r10);
    L4:
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan a(@NotNull Function1<? super Spannable, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (com.yy.base.g.f == false) goto L5;
        m.o();
    L5:
        this.d = r2;
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan append(@Nullable CharSequence r4) {
        return w(r4, new Object[]{new Object[0]});
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan b(@Nullable String r12, @Nullable String r13, int r14, int r15, int r16, @Nullable com.yy.weight.span.c r17) {
        if (r12 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == true) goto L12;
        String r2 = this.a.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "builder.toString()");
        int r3 = kotlin.text.h.h0(r2, r12, 0, false, 6, null);
    L14:
        return K(r12, r3, r13, r14, r15, r16, false, r17);
    L12:
        r3 = 0;
        goto L14
    L5:
        if (r12.length() == 0) goto L8;
        r1 = false;
        goto L10
    }

    @Override // com.yy.weight.span.IChainSpan
    public void build() {
        d r0 = new d();
        r0.b(this);
        List<a> r1 = this.f;
        if (r1 == null) goto L5;
        r1.add(r0);
    L5:
        List<a> r2 = this.f;
        if (r2 == null) goto L11;
        Iterator<a> r3 = r2.iterator();
    L9:
        if (r3.hasNext() == false) goto L13;
        r3.next().c();
        goto L9
    L13:
        return;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan c() {
        return IChainSpan.DefaultImpls.e(this);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan d() {
        return IChainSpan.DefaultImpls.j(this);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan e() {
        com.yy.weight.span.a r0 = new com.yy.weight.span.a();
        this.b = r0;
        r0.a = this.a.length();
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan f(boolean r1, @ColorInt int r2, @NotNull Runnable r3) {
        return IChainSpan.DefaultImpls.g(this, r1, r2, r3);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan g() {
        this.b = null;
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    public void h(@NotNull Function1<? super Spannable, Unit> r1) {
        IChainSpan.DefaultImpls.b(this, r1);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan i(@NotNull Object r1, int r2, int r3) {
        return IChainSpan.DefaultImpls.k(this, r1, r2, r3);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan j(@NotNull Function1<? super IChainSpan, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        r2.invoke(this);
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan k(@NotNull Runnable r1) {
        return IChainSpan.DefaultImpls.f(this, r1);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public SpannableStringBuilder l() {
        build();
        return this.a;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan m(int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r4, "span");
        return w(x0.k(r3), new Object[]{r4});
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan n(@NotNull Function1<? super Spannable, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (com.yy.base.g.f == false) goto L5;
        m.o();
    L5:
        this.c = r2;
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan o(@DrawableRes int r8, @Nullable com.yy.weight.span.d r9) {
        return IChainSpan.DefaultImpls.a(this, x0.e(r8), r9, com.yy.weight.span.c.f(), false, 8, null);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan p(@Nullable String r9, int r10, int r11, @DrawableRes int r12, @Nullable com.yy.weight.span.c r13) {
        return H(this.g, r9, r10, r11, r12, false, r13);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan q(@DrawableRes int r8, @Nullable com.yy.weight.span.d r9, @Nullable com.yy.weight.span.c r10) {
        return IChainSpan.DefaultImpls.a(this, x0.e(r8), r9, r10, false, 8, null);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan r(@Nullable String r1, int r2, int r3) {
        return IChainSpan.DefaultImpls.c(this, r1, r2, r3);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan s(@NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        int r1 = 0;
        if (this.b == null) goto L8;
        ClickSpan r0 = new ClickSpan(r4);
        com.yy.weight.span.a r5 = this.b;
        if (r5 == null) goto L7;
        r1 = r5.a;
    L7:
        t(r0, r1, this.a.length(), 33);
    L9:
        return this;
    L8:
        m.d("ChainSpan", "onBlockClick 未调用 beginBlock", new Object[0]);
        goto L9
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan t(@Nullable Object r1, int r2, int r3, int r4) {
        N(r1, r2, r3, r4);
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan u(boolean r3, int r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "runnable");
        int r1 = 0;
        if (this.b == null) goto L8;
        ClickSpan r0 = new ClickSpan(r3, r4, r5);
        com.yy.weight.span.a r6 = this.b;
        if (r6 == null) goto L7;
        r1 = r6.a;
    L7:
        t(r0, r1, this.a.length(), 33);
    L9:
        return this;
    L8:
        m.d("ChainSpan", "onBlockClick 未调用 beginBlock", new Object[0]);
        goto L9
    }

    @Override // com.yy.weight.span.IChainSpan
    public int v() {
        return this.a.length();
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan w(@Nullable CharSequence r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r6, "spans");
        if (r5 != null) goto L5;
        return this;
    L5:
        int r0 = this.a.length();
        int r1 = r5.length() + r0;
        this.a.append(r5);
        int r7 = 0;
        int r2 = r6.length;
    L6:
        if (r7 >= r2) goto L8;
        M(r6[r7], r0, r1);
        r7 = r7 + 1;
        goto L6
    L8:
        return this;
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan x(@Nullable String r1, int r2, int r3, @DrawableRes int r4) {
        return IChainSpan.DefaultImpls.d(this, r1, r2, r3, r4);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan y(@NotNull com.yy.base.callback.a<Spannable> r1) {
        return IChainSpan.DefaultImpls.h(this, r1);
    }

    @Override // com.yy.weight.span.IChainSpan
    @NotNull
    public IChainSpan z(@NotNull com.yy.base.callback.a<Spannable> r1) {
        return IChainSpan.DefaultImpls.i(this, r1);
    }
}
