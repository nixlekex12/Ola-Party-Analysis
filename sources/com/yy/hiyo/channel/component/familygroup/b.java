package com.yy.hiyo.channel.component.familygroup;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, boolean r1, FamilyNoticeType r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = FamilyNoticeType.None;
        L6:
            r0.g0(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: familyHalfWindowShow");
        }
    }

    boolean W();

    void X();

    @Nullable
    Boolean Y();

    void Z(@NotNull FamilyNoticeType r1);

    @NotNull
    Map<String, String> a0();

    void b0(@NotNull String r1);

    void c0(boolean r1);

    void d0();

    void e0();

    void f0(@NotNull String r1, @Nullable Map<String, String> r2);

    void g();

    void g0(boolean r1, @NotNull FamilyNoticeType r2);

    void h0();
}
