package com.yy.hiyo.videorecord;

import android.view.View;
import android.view.ViewGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface e {

    public interface a {
        void onError();

        void onSuccess();
    }

    public interface b {
        void onPrepared();
    }

    public interface c {
        void onComplete();

        void onError();

        void onStart();
    }

    void a(@Nullable c r1);

    void b(@NotNull String r1, @NotNull String r2, @NotNull a r3);

    void c(@NotNull ViewGroup r1, @NotNull String r2, @NotNull b r3);

    void d(@NotNull com.yy.hiyo.videorecord.bean.a r1);

    void destroy();

    void pause();

    void setOnClickListener(@NotNull View.OnClickListener r1);
}
