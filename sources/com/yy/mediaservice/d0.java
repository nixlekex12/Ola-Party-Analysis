package com.yy.mediaservice;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d0 extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(d0 r1, ViewGroup r2, boolean r3, boolean r4, boolean r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 4) == 0) goto L7;
            r4 = false;
        L7:
            if ((r6 & 8) == 0) goto L9;
            r5 = false;
        L9:
            r1.Tv(r2, r3, r4, r5);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPreview");
        }
    }

    @Nullable
    Bitmap Fp();

    void I4(@NotNull PreviewMode r1);

    void JH(boolean r1);

    void Kn(boolean r1);

    void LH(@NotNull com.yy.hiyo.voice.base.bean.g r1);

    void NB(@NotNull PreviewQuality r1);

    void Nv(@NotNull com.yy.hiyo.voice.base.channelvoice.e r1);

    void O5(@Nullable com.yy.appbase.callback.b<Bitmap> r1);

    void ON();

    void TE(@NotNull ViewGroup r1, @NotNull com.yy.mediaservice.rtc.bean.b r2);

    void Tv(@NotNull ViewGroup r1, boolean r2, boolean r3, boolean r4);

    void Ve(@NotNull com.yy.hiyo.voice.base.bean.c r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void W7(int r1);

    void eE(@NotNull e0 r1);

    void hL(@NotNull com.yy.hiyo.voice.base.bean.h r1);

    boolean isStreaming();

    void jy(@NotNull e0 r1);

    void ld();

    void mm();

    void oF(@NotNull com.yy.hiyo.voice.base.channelvoice.e r1);

    void q1();

    void qt(@NotNull String r1, @NotNull FragmentActivity r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void stopPreview();

    void zA(@NotNull String r1, @Nullable com.yy.appbase.callback.b<String> r2);
}
