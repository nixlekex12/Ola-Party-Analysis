package com.yy.weight.span;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface IChainSpan {

    public static final class DefaultImpls {
        public static /* synthetic */ IChainSpan a(IChainSpan r0, Drawable r1, d r2, c r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L7;
            r4 = false;
        L7:
            return r0.A(r1, r2, r3, r4);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: append");
        }

        public static void b(@NotNull IChainSpan r1, @NotNull Function1<? super Spannable, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            r1.a(r2);
            r1.build();
        }

        @NotNull
        public static IChainSpan c(@NotNull IChainSpan r1, @Nullable String r2, int r3, int r4) {
            return r1.x(r2, r3, r4, -1);
        }

        @NotNull
        public static IChainSpan d(@NotNull IChainSpan r6, @Nullable String r7, int r8, int r9, @DrawableRes int r10) {
            return r6.p(r7, r8, r9, r10, c.f());
        }

        @NotNull
        public static IChainSpan e(@NotNull IChainSpan r1) {
            return r1.append("\n");
        }

        @NotNull
        public static IChainSpan f(@NotNull IChainSpan r1, @NotNull final Runnable r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return r1.s(new IChainSpan$onBlockClick$1(r2));
        }

        @NotNull
        public static IChainSpan g(@NotNull IChainSpan r1, boolean r2, @ColorInt int r3, @NotNull final Runnable r4) {
            Intrinsics.checkNotNullParameter(r4, "runnable");
            return r1.u(r2, r3, new IChainSpan$onBlockClick$2(r4));
        }

        @NotNull
        public static IChainSpan h(@NotNull IChainSpan r1, @NotNull final com.yy.base.callback.a<Spannable> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return r1.a(new IChainSpan$onFinish$1(r2));
        }

        @NotNull
        public static IChainSpan i(@NotNull IChainSpan r1, @NotNull final com.yy.base.callback.a<Spannable> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return r1.n(new IChainSpan$onUpdate$1(r2));
        }

        @NotNull
        public static IChainSpan j(@NotNull IChainSpan r1) {
            return r1.append(" ");
        }

        @NotNull
        public static IChainSpan k(@NotNull IChainSpan r1, @NotNull Object r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "what");
            return r1.t(r2, r3, r4, 33);
        }
    }

    @NotNull
    IChainSpan A(@Nullable Drawable r1, @Nullable d r2, @Nullable c r3, boolean r4);

    @NotNull
    IChainSpan a(@NotNull Function1<? super Spannable, Unit> r1);

    @NotNull
    IChainSpan append(@Nullable CharSequence r1);

    @NotNull
    IChainSpan b(@Nullable String r1, @Nullable String r2, int r3, int r4, @DrawableRes int r5, @Nullable c r6);

    void build();

    @NotNull
    IChainSpan c();

    @NotNull
    IChainSpan d();

    @NotNull
    IChainSpan e();

    @NotNull
    IChainSpan f(boolean r1, @ColorInt int r2, @NotNull Runnable r3);

    @NotNull
    IChainSpan g();

    void h(@NotNull Function1<? super Spannable, Unit> r1);

    @NotNull
    IChainSpan i(@NotNull Object r1, int r2, int r3);

    @NotNull
    IChainSpan j(@NotNull Function1<? super IChainSpan, Unit> r1);

    @NotNull
    IChainSpan k(@NotNull Runnable r1);

    @NotNull
    SpannableStringBuilder l();

    @NotNull
    IChainSpan m(@StringRes int r1, @NotNull Object r2);

    @NotNull
    IChainSpan n(@NotNull Function1<? super Spannable, Unit> r1);

    @NotNull
    IChainSpan o(@DrawableRes int r1, @Nullable d r2);

    @NotNull
    IChainSpan p(@Nullable String r1, int r2, int r3, @DrawableRes int r4, @Nullable c r5);

    @NotNull
    IChainSpan q(@DrawableRes int r1, @Nullable d r2, @Nullable c r3);

    @NotNull
    IChainSpan r(@Nullable String r1, int r2, int r3);

    @NotNull
    IChainSpan s(@NotNull Function0<Unit> r1);

    @NotNull
    IChainSpan t(@Nullable Object r1, int r2, int r3, int r4);

    @NotNull
    IChainSpan u(boolean r1, @ColorInt int r2, @NotNull Function0<Unit> r3);

    int v();

    @NotNull
    IChainSpan w(@Nullable CharSequence r1, @NotNull Object... r2);

    @NotNull
    IChainSpan x(@Nullable String r1, int r2, int r3, @DrawableRes int r4);

    @NotNull
    IChainSpan y(@NotNull com.yy.base.callback.a<Spannable> r1);

    @NotNull
    IChainSpan z(@NotNull com.yy.base.callback.a<Spannable> r1);
}
