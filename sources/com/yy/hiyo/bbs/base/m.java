package com.yy.hiyo.bbs.base;

import android.view.View;
import com.yy.hiyo.bbs.base.bean.a1;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface m {

    public static final class a {
        public static void a(@NotNull m r0) {
        }

        public static void b(@NotNull m r0) {
        }

        public static /* synthetic */ void c(m r0, kotlin.jvm.functions.n r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = true;
        L6:
            r0.scrollTopRefresh(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollTopRefresh");
        }
    }

    void disableRefresh();

    @Nullable
    a1 getCurrTopic();

    @NotNull
    View getView();

    void hide();

    void init();

    void refreshData();

    void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r1, boolean r2);

    void show();

    void shown();
}
