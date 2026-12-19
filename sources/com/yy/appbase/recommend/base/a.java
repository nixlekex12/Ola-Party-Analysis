package com.yy.appbase.recommend.base;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.appbase.recommend.base.a$a, reason: collision with other inner class name */
    public static final class C0758a {
        public static void a(@NotNull a r0) {
        }

        public static void b(@NotNull a r0, long r1) {
        }

        public static void c(@NotNull a r0) {
        }

        public static void d(@NotNull a r0, @Nullable Object r1) {
        }

        public static /* synthetic */ void e(a r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = false;
        L6:
            r0.refreshData(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshData");
        }

        public static void f(@NotNull a r0) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void g(a r0, n r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = null;
        L7:
            if ((r3 & 2) == 0) goto L9;
            r2 = true;
        L9:
            r0.scrollTopRefresh(r1, r2);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollTopRefresh");
        }

        public static void h(@NotNull a r0, @NotNull b r1) {
            Intrinsics.checkNotNullParameter(r1, "callback");
        }

        public static void i(@NotNull a r0, int r1) {
        }

        public static void j(@NotNull a r0, @Nullable String r1) {
        }
    }

    void destroy();

    @NotNull
    View getView();

    void loadMore(int r1);

    void loadMore(long r1);

    void onAttach(boolean r1);

    void onDetach();

    void onPageHide();

    void onPageShow();

    void onPageShown();

    void publishPost(@Nullable Object r1);

    void refreshData(boolean r1);

    void refreshDataFromCache();

    void refreshTabPage();

    void scrollTopRefresh(@Nullable n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r1, boolean r2);

    void setRefreshCallback(@NotNull b r1);

    void setSource(int r1);

    void setUpdateText(@Nullable String r1);
}
