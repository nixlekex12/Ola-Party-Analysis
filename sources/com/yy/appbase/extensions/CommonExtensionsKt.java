package com.yy.appbase.extensions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import common.Result;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CommonExtensionsKt {

    /* JADX INFO: Add missing generic type declarations: [VH, T] */
    public static final class a<T, VH> extends BaseItemBinder<T, VH> {
        final /* synthetic */ Function1<ViewGroup, VH> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super ViewGroup, ? extends VH> r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        /* JADX WARN: Incorrect return type in method signature: (Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)TVH; */
        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder n(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
            Intrinsics.checkNotNullParameter(r2, "inflater");
            Intrinsics.checkNotNullParameter(r3, "parent");
            return (BaseItemBinder.ViewHolder) this.b.invoke(r3);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [VH, T] */
    public static final class b<T, VH> extends BaseItemBinder<T, VH> {
        final /* synthetic */ Function2<LayoutInflater, ViewGroup, VH> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super LayoutInflater, ? super ViewGroup, ? extends VH> r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        /* JADX WARN: Incorrect return type in method signature: (Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)TVH; */
        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder n(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
            Intrinsics.checkNotNullParameter(r2, "inflater");
            Intrinsics.checkNotNullParameter(r3, "parent");
            return (BaseItemBinder.ViewHolder) this.b.invoke(r2, r3);
        }
    }

    @NotNull
    public static final String A(@Nullable String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    @Deprecated
    @NotNull
    public static final String B(@Nullable String r0, @Dimension int r1, @Dimension int r2, boolean r3) {
        return D(r0, w0.d(r1), w0.d(r2), r3);
    }

    public static /* synthetic */ String C(String r0, int r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = 75;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r1;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = true;
    L12:
        return B(r0, r1, r2, r3);
    }

    @Deprecated
    @NotNull
    public static final String D(@Nullable String r4, @Dimension int r5, @Dimension int r6, boolean r7) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return "";
    L12:
        if (kotlin.text.h.U(r4, "resize", false, 2, null) == false) goto L14;
        return r4;
    L14:
        if (kotlin.text.h.P(r4, "http", false, 2, null) == true) goto L17;
        return r4;
    L17:
        return r4 + x1.v(r5, r6, r7);
    L5:
        if (r4.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public static /* synthetic */ String E(String r0, int r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = w0.d(75);
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r1;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = true;
    L12:
        return D(r0, r1, r2, r3);
    }

    public static final int F(@ColorInt int r1, @FloatRange float r2) {
        return G(r1, (int) (r2 * 255));
    }

    public static final int G(@ColorInt int r0, @IntRange int r1) {
        return androidx.core.graphics.c.f(r0, r1);
    }

    public static /* synthetic */ void a(Ref$IntRef r0) {
        v(r0);
    }

    public static /* synthetic */ void b(Ref$IntRef r0, Function1 r1, View r2, Runnable r3, View r4) {
        w(r0, r1, r2, r3, r4);
    }

    @NotNull
    public static final String c(@NotNull String r16) {
        Intrinsics.checkNotNullParameter(r16, "<this>");
        return r.r0(kotlin.text.h.J0(r16, new String[]{" "}, false, 0, 6, null), " ", null, null, 0, null, CommonExtensionsKt$capitalizeWords$1.INSTANCE, 30, null);
    }

    @NotNull
    public static final <T extends Number> T d(@NotNull Number r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Integer.valueOf(w0.d(r1.floatValue()));
    }

    @NotNull
    public static final String e(int r1, @NotNull String... r2) {
        Intrinsics.checkNotNullParameter(r2, "placeHolders");
        String r3 = p1.p(x0.k(r1), Arrays.copyOf(r2, r2.length));
        Intrinsics.checkNotNullExpressionValue(r3, "formatWitUSLocal(Resourc…ing(this), *placeHolders)");
        return r3;
    }

    @NotNull
    public static final String f(@Nullable Long r10) {
        if (r10 != null) goto L5;
        return "";
    L5:
        long r0 = (System.currentTimeMillis() / ((long) 1000)) - r10.longValue();
        if (r0 > 60) goto L10;
        String r11 = x0.k(R.string.now);
        String r1 = "getString(R.string.now)";
    L8:
        Intrinsics.checkNotNullExpressionValue(r11, r1);
        return r11;
    L10:
        if (r0 > 3600) goto L17;
        long r2 = r0 / ((long) 60);
        if (r2 != 1) goto L14;
        int r3 = R.string.x_min;
    L15:
        r11 = x0.l(r3, new Object[]{Long.valueOf(r2)});
        r1 = "getString(if (min == 1L)…lse R.string.x_mins, min)";
        goto L8
    L14:
        r3 = R.string.x_mins;
        goto L15
    L17:
        if (r0 > 86400) goto L24;
        long r4 = 60;
        long r5 = (r0 / r4) / r4;
        if (r5 != 1) goto L21;
        int r6 = R.string.x_hour;
    L22:
        r11 = x0.l(r6, new Object[]{Long.valueOf(r5)});
        r1 = "getString(if (hour == 1L…e R.string.x_hours, hour)";
        goto L8
    L21:
        r6 = R.string.x_hours;
        goto L22
    L24:
        if (r0 > 2592000) goto L30;
        long r7 = 60;
        long r8 = ((r0 / ((long) 24)) / r7) / r7;
        if (r8 != 1) goto L28;
        int r9 = R.string.x_day;
    L29:
        r11 = x0.l(r9, new Object[]{Long.valueOf(r8)});
        r1 = "getString(if (days == 1L…se R.string.x_days, days)";
        goto L8
    L28:
        r9 = R.string.x_days;
        goto L29
    L30:
        long r12 = 60;
        r11 = x0.l(R.string.x_month, new Object[]{Long.valueOf((((r0 / ((long) 30)) / ((long) 24)) / r12) / r12)});
        r1 = "getString(if (month == 1… R.string.x_month, month)";
        goto L8
    }

    @NotNull
    public static final String g(@Nullable Long r7) {
        if (r7 != null) goto L5;
        return "";
    L5:
        long r0 = r7.longValue();
        long r1 = r7.longValue();
        if (r0 > 60) goto L9;
        String r8 = p1.z((int) r1, R.plurals.x_second_unit_plus);
        String r2 = "getQuantityString(distan…urals.x_second_unit_plus)";
    L8:
        Intrinsics.checkNotNullExpressionValue(r8, r2);
        return r8;
    L9:
        long r3 = r7.longValue();
        if (r1 > 3600) goto L12;
        r8 = p1.z((int) (r3 / ((long) 60)), R.plurals.x_min_unit_plus);
        r2 = "getQuantityString(min.to….plurals.x_min_unit_plus)";
        goto L8
    L12:
        long r4 = r7.longValue();
        if (r3 > 86400) goto L15;
        long r5 = 60;
        r8 = p1.z((int) ((r4 / r5) / r5), R.plurals.x_hour_unit_plus);
        r2 = "getQuantityString(hour.t…plurals.x_hour_unit_plus)";
        goto L8
    L15:
        long r6 = r7.longValue();
        if (r4 > 2592000) goto L18;
        long r9 = 60;
        r8 = p1.z((int) (((r6 / ((long) 24)) / r9) / r9), R.plurals.x_day_unit_plus);
        r2 = "getQuantityString(days.t….plurals.x_day_unit_plus)";
        goto L8
    L18:
        long r10 = 60;
        r8 = p1.z((int) ((((r6 / ((long) 30)) / ((long) 24)) / r10) / r10), R.plurals.x_month_unit_plus);
        r2 = "getQuantityString(month.…lurals.x_month_unit_plus)";
        goto L8
    }

    @Nullable
    public static final String h(@Nullable String r1) {
        if (k(r1) == true) goto L7;
        return null;
    L7:
        return r1;
    }

    public static final boolean i(@NotNull Result r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return com.yy.hiyo.proto.callback.d.k(r1);
    }

    public static final boolean j(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        int r1 = 0;
    L3:
        boolean r3 = true;
        if (r1 >= r5.length()) goto L28;
        char r2 = r5.charAt(r1);
        if ('0' <= r2) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == true) goto L27;
        if ('a' <= r2) goto L15;
    L17:
        boolean r6 = false;
    L18:
        if (r6 == true) goto L27;
        if ('A' <= r2) goto L22;
    L24:
        r3 = false;
    L25:
        if (r3 == true) goto L27;
        return false;
    L22:
        if (r2 >= 'G') goto L24;
    L15:
        if (r2 >= 'g') goto L17;
        r6 = true;
    L27:
        r1 = r1 + 1;
        goto L3
    L8:
        if (r2 >= ':') goto L10;
        r4 = true;
        goto L11
    L28:
        return true;
    }

    public static final boolean k(@Nullable String r2) {
        if (r2 != null) goto L5;
    L10:
        return false;
    L5:
        if (r2.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L10;
        return true;
    L7:
        r3 = false;
        goto L8
    }

    public static final void l(@NotNull String r1, @Nullable String r2, @Nullable List<? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.TAG);
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        r0.append(" ");
        r0.append("list:");
        if (r3 == null) goto L8;
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r0.append(r4.next());
        r0.append(", ");
    L8:
        com.yy.base.logger.m.l(r1, r0.toString(), new Object[0]);
    }

    public static final void m(@Nullable Boolean r1, @NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "action");
        if (com.yy.appbase.extension.a.a(r1) == false) goto L6;
        r2.invoke();
        return;
    }

    public static final float n(@Nullable Float r0) {
        if (r0 != null) goto L6;
        return 0.0f;
    L6:
        return r0.floatValue();
    }

    public static final int o(@Nullable Integer r0) {
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.intValue();
    }

    public static final long p(@Nullable Long r2) {
        if (r2 != null) goto L6;
        return 0;
    L6:
        return r2.longValue();
    }

    @NotNull
    public static final <T extends Number> T q(@NotNull Number r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Integer.valueOf(w0.k(r1.intValue()));
    }

    public static final int r(@NotNull kotlin.ranges.f<Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        return new Random().nextInt((((Number) r3.a()).intValue() + 1) - ((Number) r3.b()).intValue()) + ((Number) r3.b()).intValue();
    }

    public static final <T, VH extends BaseItemBinder.ViewHolder<T>> void s(@NotNull me.drakeet.multitype.f r1, @NotNull Class<T> r2, @NotNull Function1<? super ViewGroup, ? extends VH> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "createHolder");
        r1.w(r2, new a(r3));
    }

    public static final <T, VH extends BaseItemBinder.ViewHolder<T>> void t(@NotNull me.drakeet.multitype.f r1, @NotNull Class<T> r2, @NotNull Function2<? super LayoutInflater, ? super ViewGroup, ? extends VH> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "createHolder");
        r1.w(r2, new b(r3));
    }

    public static final void u(@NotNull final View r3, @NotNull final Function1<? super View, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "onClick");
        final Ref$IntRef r0 = new Ref$IntRef();
        final Runnable r1 = new c(r0);
        r3.setOnClickListener(new d(r0, r4, r3, r1));
    }

    private static final void v(Ref$IntRef r1) {
        Intrinsics.checkNotNullParameter(r1, "$clickCount");
        r1.element = 0;
    }

    private static final void w(Ref$IntRef r0, Function1 r1, View r2, Runnable r3, View r4) {
        Intrinsics.checkNotNullParameter(r0, "$clickCount");
        Intrinsics.checkNotNullParameter(r1, "$onClick");
        Intrinsics.checkNotNullParameter(r2, "$this_setOnDoubleClickListener");
        Intrinsics.checkNotNullParameter(r3, "$timeOut");
        int r5 = r0.element + 1;
        r0.element = r5;
        if (r5 != 2) goto L5;
        r1.invoke(r2);
    L5:
        r2.removeCallbacks(r3);
        r2.postDelayed(r3, ViewConfiguration.getDoubleTapTimeout());
    }

    @NotNull
    public static final <T extends Number> T x(@NotNull Number r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Integer.valueOf(w0.n(r1.floatValue()));
    }

    public static final <T> T y(boolean r0, T r1, T r2) {
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r0)) == false) goto L6;
        return r1;
    L6:
        return r2;
    }

    public static final long z(@Nullable Integer r4) {
        if (r4 == null) goto L4;
        int r5 = r4.intValue();
    L6:
        return ((long) (((r5 * 24) * 60) * 60)) * 1000;
    L4:
        r5 = 0;
        goto L6
    }
}
