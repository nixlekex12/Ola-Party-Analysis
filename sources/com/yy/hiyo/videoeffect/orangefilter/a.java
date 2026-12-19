package com.yy.hiyo.videoeffect.orangefilter;

import com.hgrouter.service.b;
import com.yy.appbase.data.LocalEffectItemBDBean;
import com.yy.appbase.data.LocalEffectMaskBDBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends b {

    /* JADX INFO: renamed from: com.yy.hiyo.videoeffect.orangefilter.a$a, reason: collision with other inner class name */
    public static final class C2430a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, int r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.dl(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: useMask");
        }
    }

    void Dp(int r1);

    @NotNull
    String ED(@Nullable String r1);

    void J4();

    void Nm(int r1);

    void Ov(@NotNull com.yy.hiyo.videoeffect.core.a<LocalEffectItemBDBean> r1);

    @NotNull
    String RB();

    void UF();

    void Vk(int r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    @Nullable
    LocalEffectItemBDBean Z6();

    void cH(int r1);

    void dl(int r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void fd(int r1);

    void gB(int r1, @NotNull com.yy.hiyo.videoeffect.core.b<LocalEffectMaskBDBean> r2);

    void jI();

    void jM();

    void ln(int r1);

    void pO(@NotNull String r1);

    void tH(int r1);

    void uF(int r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void y9(int r1);
}
