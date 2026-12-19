package com.yy.hiyo.videorecord;

import android.view.SurfaceView;
import android.view.ViewGroup;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface t extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(t r0, String r1, boolean r2, k r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.xN(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRecord");
        }
    }

    public interface b {
        void a(int r1);

        void onSuccess(int r1);
    }

    public interface c {
        void a(int r1, @NotNull String r2);
    }

    void B1();

    void B8();

    @NotNull
    q BF(@NotNull com.yy.hiyo.videorecord.bean.b r1, @Nullable f r2);

    void Cv(float r1);

    void E2();

    @Nullable
    SurfaceView Fw();

    int H2(@NotNull String r1, long r2, long r4, boolean r6, long r7);

    float H4();

    void HK(@Nullable g r1);

    void JC();

    void Jl(float r1);

    void L1();

    void Ld(int r1);

    void MH(@NotNull String r1, float r2, @Nullable b r3);

    void Ng();

    void Oh();

    void Ol();

    float Pz();

    int Ra(@NotNull String r1);

    void Rs(boolean r1);

    void Sl(@NotNull EffectConfig r1, @Nullable b r2);

    void V9(int r1, @NotNull String r2, float r3);

    void kC();

    void o0(int r1);

    void onPause();

    void onResume();

    void pb(@NotNull String r1, @Nullable Object r2, @Nullable Object r3);

    void qG(@NotNull String r1, @Nullable b r2);

    void qn(int r1);

    void switchCamera();

    void uI(@NotNull c1 r1, @Nullable c r2);

    void x1(int r1, float r2);

    void xN(@NotNull String r1, boolean r2, @Nullable k r3);

    void y4(@NotNull ViewGroup r1, @NotNull k0 r2);
}
