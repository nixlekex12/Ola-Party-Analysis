package com.yy.hiyo.user.base.photo;

import android.view.View;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.weight.YYPlaceHolderView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void a(boolean r1);

    void b();

    void c(@Nullable UserInfoKS r1);

    void d();

    void e(boolean r1);

    @NotNull
    View f(@NotNull YYPlaceHolderView r1, @NotNull a r2);

    void onBack();

    void onDetach();

    void onHide();

    void onShow();
}
