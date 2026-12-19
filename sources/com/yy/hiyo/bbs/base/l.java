package com.yy.hiyo.bbs.base;

import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface l {

    public static final class a {
        public static /* synthetic */ void a(l r0, int r1, View.OnClickListener r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.P(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initProgressBar");
        }
    }

    void A();

    void B();

    @Nullable
    List<e0> C();

    void D(@NotNull List<? extends e0> r1, boolean r2);

    void E(int r1, @NotNull e0 r2);

    void F(int r1);

    void G(@NotNull List<? extends e0> r1, boolean r2);

    void H(boolean r1);

    void I();

    void J(int r1);

    void K();

    void L(@NotNull String r1);

    void M(@NotNull BasePostInfo r1);

    void N(boolean r1);

    void O(boolean r1, @Nullable View r2);

    void P(int r1, @Nullable View.OnClickListener r2);

    void Q(@Nullable com.yy.hiyo.bbs.base.callback.q r1);

    void R();

    @Nullable
    ViewGroup a();

    @Nullable
    BasePostInfo getItem(int r1);

    void setChannelPostInfo(@NotNull ChannelPostInfo r1);

    void showError();

    void showLoading();

    @Nullable
    View y(int r1);

    @Nullable
    BasePostInfo z(@NotNull String r1);
}
