package com.yy.socialplatformbase.callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface c extends e {
    void a();

    void b(@NonNull com.yy.socialplatformbase.data.a r1);

    void c(long r1, long r3);

    void d();

    void e(long r1, long r3);

    void f(long r1, long r3);

    @Nullable
    Map<String, String> g();

    void h();

    String i();

    void j();

    void k(@Nullable com.yy.socialplatformbase.data.a r1);

    int l();

    void m();

    void onAdClicked();

    void onInterstitialDismissed();

    void onRewardedVideoClosed();

    void onRewardedVideoCompleted();
}
