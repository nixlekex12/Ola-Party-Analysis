package com.yy.hiyo.linkmic.business.invitepanel;

import androidx.lifecycle.LiveData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends b {

    public static final class a {
        public static /* synthetic */ void a(c r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.s1(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hidePanel");
        }

        public static /* synthetic */ void b(c r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.q1(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinVideo");
        }

        public static /* synthetic */ void c(c r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.p1(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinVoice");
        }
    }

    boolean c();

    long l1();

    void m1(boolean r1);

    void n1(boolean r1, long r2);

    @NotNull
    androidx.lifecycle.t<List<Long>> o1();

    void p1(boolean r1);

    void q1(boolean r1);

    void r1(@NotNull String r1, boolean r2);

    void s1(boolean r1);

    @NotNull
    androidx.lifecycle.t<Boolean> t1();

    @NotNull
    LiveData<Long> u1();
}
