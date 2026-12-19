package com.yy.hiyo.newchannellist;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.yy.hiyo.teamup.list.bean.Game;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface h extends com.yy.appbase.service.x<NewChannelListData> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(h r9, l r10, int r11, long r12, int r14, String r15, Map r16, int r17, Object r18) {
            if (r18 != null) goto L14;
            if ((r17 & 16) == 0) goto L6;
            String r7 = "";
        L8:
            if ((r17 & 32) == 0) goto L10;
            Map r8 = j0.h();
        L11:
            r9.tx(r10, r11, r12, r14, r7, r8);
            return;
        L10:
            r8 = r16;
            goto L11
        L6:
            r7 = r15;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onItemClick");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(h r0, Function0 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.Oq(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestData");
        }

        public static /* synthetic */ void c(h r0, Game r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.ow(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toTeamUpTab");
        }

        public static void d(@NotNull h r0, @Nullable d r1) {
            r0.M().setNearByCountry(r1);
        }
    }

    void Oq(@Nullable Function0<Unit> r1);

    void Q9(long r1, @NotNull Function0<Unit> r3);

    void T1(@NotNull View r1, @Nullable com.yy.hiyo.teamup.list.d r2, @Nullable PopupWindow.OnDismissListener r3);

    void XI(long r1, @NotNull Function0<Unit> r3);

    void b0();

    void bv();

    @NotNull
    g cf();

    @Nullable
    com.yy.hiyo.newchannellist.v5.listui.o li(@NotNull Context r1, int r2, @NotNull com.yy.hiyo.newchannellist.v5.listui.m r3);

    void ml(@Nullable TabType r1, @Nullable f0 r2);

    void mw(@Nullable d r1);

    void ow(@Nullable Game r1);

    void rH();

    void tx(@NotNull l r1, int r2, long r3, int r5, @NotNull String r6, @NotNull Map<String, String> r7);

    void vD();
}
