package com.yy.hiyo.cactivity.base.service;

import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.cactivity.base.bean.RoomListData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface g {

    public static final class a {
        public static void a(@NotNull g r4, @Nullable AbstractWindow r5) {
            Message r6 = Message.obtain();
            r6.what = com.yy.appbase.a.b.c;
            r6.obj = new com.yy.hiyo.cactivity.base.param.c(r5, false, 2, null);
            v.r().v(r6);
        }

        public static /* synthetic */ void b(g r0, AbstractWindow r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.d(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDiscoverListPage");
        }

        public static void c(@NotNull g r1, @NotNull com.yy.hiyo.cactivity.base.param.d r2) {
            Intrinsics.checkNotNullParameter(r2, "openParam");
            r2.c(true);
            Message r3 = Message.obtain();
            r3.what = com.yy.appbase.a.b.b;
            r3.obj = r2;
            v.r().v(r3);
        }

        public static void d(@NotNull g r3) {
            Message r4 = Message.obtain();
            r4.what = com.yy.appbase.a.b.g;
            r4.obj = new com.yy.hiyo.cactivity.base.param.c(null, true, 1, null);
            v.r().v(r4);
        }

        public static void e(@NotNull g r1, @NotNull com.yy.hiyo.cactivity.base.param.d r2) {
            Intrinsics.checkNotNullParameter(r2, "openParam");
            Message r3 = Message.obtain();
            r3.what = com.yy.appbase.a.b.b;
            r3.obj = r2;
            v.r().v(r3);
        }
    }

    @NotNull
    RoomListData a(@NotNull String r1);

    void b(@NotNull com.yy.hiyo.cactivity.base.param.d r1);

    void c(@NotNull com.yy.hiyo.cactivity.base.param.d r1);

    void d(@Nullable AbstractWindow r1);

    void e();

    void f(@NotNull String r1);

    void refresh(@NotNull String r1);
}
