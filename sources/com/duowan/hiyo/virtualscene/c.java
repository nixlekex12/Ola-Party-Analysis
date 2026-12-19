package com.duowan.hiyo.virtualscene;

import com.yy.appbase.soloshow.EnterShowType;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface c {
    void a(long r1);

    void appCallGameWithCallback(@NotNull String r1, @NotNull AppNotifyGameDefine r2, @NotNull IAppCallGameCallback r3);

    void b();

    void c();

    void d(@NotNull String r1, @NotNull AppNotifyGameDefine r2);

    void e(long r1);

    void f(long r1, int r3);

    void g(@NotNull EnterShowType r1, long r2, @NotNull String r4);

    void gen3dAvatarAndScene();

    void getRoleState(long r1, long r3, @Nullable IAppCallGameCallback r5);

    void h();

    void onBackKeyPressed();

    void openPhotoMode();

    void openPvp();

    void playAction(long r1, long r3, int r5);
}
