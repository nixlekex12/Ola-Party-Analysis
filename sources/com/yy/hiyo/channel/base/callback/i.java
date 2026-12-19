package com.yy.hiyo.channel.base.callback;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface i {

    public static final class a {
        public static /* synthetic */ void a(i r7, long r8, List r10, boolean r11, boolean r12, int r13, Object r14) {
            if (r14 != null) goto L14;
            if ((r13 & 4) == 0) goto L6;
            boolean r5 = false;
        L8:
            if ((r13 & 8) == 0) goto L10;
            boolean r6 = false;
        L11:
            r7.e(r8, r10, r5, r6);
            return;
        L10:
            r6 = r12;
            goto L11
        L6:
            r5 = r11;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addChannelData");
        }

        public static /* synthetic */ void b(i r0, String r1, int r2, String r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 4) == 0) goto L7;
            r3 = "";
        L7:
            if ((r5 & 8) == 0) goto L9;
            r4 = true;
        L9:
            r0.o(r1, r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processEnterChannelData");
        }
    }

    public interface b {
        void a();
    }

    @Nullable
    com.yy.appbase.recommend.bean.c T0();

    void a(@NotNull n r1);

    void b(long r1, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r3);

    void c(@NotNull Function0<Unit> r1);

    void d(@NotNull b r1);

    void e(long r1, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r3, boolean r4, boolean r5);

    int f();

    @NotNull
    List<String> g(int r1);

    void h(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r1);

    void i(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r1);

    void j(int r1, @NotNull List<RoomTabItem> r2);

    void k();

    boolean l(long r1);

    @Nullable
    com.yy.appbase.recommend.bean.c m();

    void n(boolean r1);

    boolean n1(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r1);

    void o(@Nullable String r1, int r2, @NotNull String r3, boolean r4);

    void p(long r1, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r3);

    @Nullable
    com.yy.appbase.recommend.bean.c q();

    boolean r();

    @Nullable
    n s();
}
