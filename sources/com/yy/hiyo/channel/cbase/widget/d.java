package com.yy.hiyo.channel.cbase.widget;

import androidx.lifecycle.LiveData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface d {

    public static final class a {
        public static /* synthetic */ void a(d r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.j5(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeChannelListDrawer");
        }
    }

    public interface b {
    }

    void Jb();

    @NotNull
    LiveData<Integer> P2();

    void Te(@NotNull com.yy.base.callback.a<Integer> r1);

    void W1(@NotNull com.yy.base.callback.a<Integer> r1);

    void Z3();

    void j5(boolean r1);

    void z7(@NotNull String r1);
}
