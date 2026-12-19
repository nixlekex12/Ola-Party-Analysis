package com.duowan.hiyo.dress.innner.business.mall;

import androidx.annotation.CallSuper;
import com.duowan.hiyo.dress.base.bean.g;
import com.duowan.hiyo.dress.innner.service.DressMallCategoryData;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TabUiState;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.i;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface IMallLayoutBehavior extends a {

    @SourceDebugExtension
    public static final class DefaultImpls {
        private static void a(IMallLayoutBehavior r4, TopMallTab r5, SubMallTab r6) {
            boolean r0 = false;
            if (r6 == null) goto L5;
            i.a.b(r6);
            r4.a().b(r6).setRedPoint(false);
        L5:
            if (r5 == null) goto L20;
            TabUiState r7 = r4.a().a(r5);
            Iterator<T> r8 = r5.getSubTabs().iterator();
        L8:
            if (r8.hasNext() == false) goto L12;
            Object r1 = r8.next();
            b r3 = r4.a();
            if (r3.b((SubMallTab) r1).getRedPoint() == false) goto L8;
        L13:
            if (r1 == null) goto L15;
            r0 = true;
        L15:
            r7.setRedPoint(r0);
            return;
        L12:
            r1 = null;
            goto L13
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static List<MallBaseItem> b(@NotNull IMallLayoutBehavior r0, @NotNull List<? extends MallBaseItem> r1) {
            Intrinsics.checkNotNullParameter(r1, "list");
            return r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static List<TopMallTab> c(@NotNull IMallLayoutBehavior r0, @NotNull List<? extends TopMallTab> r1) {
            Intrinsics.checkNotNullParameter(r1, "list");
            return r1;
        }

        @Nullable
        public static g d(@NotNull IMallLayoutBehavior r0) {
            return null;
        }

        private static void e(final IMallLayoutBehavior r4, List<? extends TopMallTab> r5) {
            Iterator<T> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L9;
            Iterator<T> r0 = ((TopMallTab) r6.next()).getSubTabs().iterator();
        L7:
            if (r0.hasNext() == false) goto L4;
            final SubMallTab r1 = (SubMallTab) r0.next();
            i.a.c(r1, new IMallLayoutBehavior$initRed$1$1$1(r4, r1));
            goto L7
        }

        public static boolean f(@NotNull IMallLayoutBehavior r0) {
            return false;
        }

        public static boolean g(@NotNull IMallLayoutBehavior r0) {
            return a.C0275a.a(r0);
        }

        public static boolean h(@NotNull IMallLayoutBehavior r0) {
            return false;
        }

        @CallSuper
        public static void i(@NotNull IMallLayoutBehavior r1, @NotNull List<? extends TopMallTab> r2) {
            Intrinsics.checkNotNullParameter(r2, "topList");
            e(r1, r2);
        }

        public static void j(@NotNull IMallLayoutBehavior r1, @NotNull MallBaseItem r2, @NotNull SelectState r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            Intrinsics.checkNotNullParameter(r3, "select");
            a.C0275a.b(r1, r2, r3);
        }

        public static void k(@NotNull IMallLayoutBehavior r1, @NotNull MallBaseItem r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            a.C0275a.c(r1, r2, r3);
        }

        public static void l(@NotNull IMallLayoutBehavior r0, @NotNull List<? extends MallBaseItem> r1) {
            Intrinsics.checkNotNullParameter(r1, "visibleList");
        }

        public static void m(@NotNull IMallLayoutBehavior r0, @Nullable MallBaseItem r1) {
            a.C0275a.d(r0, r1);
        }

        @CallSuper
        public static void n(@NotNull IMallLayoutBehavior r0, @Nullable TopMallTab r1, @Nullable SubMallTab r2) {
            a(r0, r1, r2);
        }
    }

    boolean o1();

    @CallSuper
    void p1(@NotNull List<? extends TopMallTab> r1);

    boolean q1(@NotNull DressMallCategoryData r1);

    boolean r1();

    @CallSuper
    void s1(@Nullable TopMallTab r1, @Nullable SubMallTab r2);

    @NotNull
    List<TopMallTab> t1(@NotNull List<? extends TopMallTab> r1);

    @NotNull
    List<MallBaseItem> u1(@NotNull List<? extends MallBaseItem> r1);

    @Nullable
    g v1();

    void w1(@NotNull List<? extends MallBaseItem> r1);
}
