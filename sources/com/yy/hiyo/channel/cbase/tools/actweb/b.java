package com.yy.hiyo.channel.cbase.tools.actweb;

import android.widget.FrameLayout;
import com.yy.hiyo.channel.base.s;
import com.yy.hiyo.channel.cbase.context.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends e {

    public static final class a {
        public static /* synthetic */ void a(b r0, boolean r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.r6(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRoomActivities");
        }
    }

    void C2(@NotNull com.yy.base.callback.a<int[]> r1);

    void K0();

    @Nullable
    FrameLayout Ta();

    void f();

    void h3(@NotNull com.yy.base.callback.a<int[]> r1);

    void onPause();

    void onResume();

    void r6(boolean r1, boolean r2);

    void sa(boolean r1);

    void se();

    void setVisible(boolean r1);

    void u5(@NotNull s r1);
}
