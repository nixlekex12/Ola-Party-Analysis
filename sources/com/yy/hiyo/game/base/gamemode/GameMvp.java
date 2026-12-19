package com.yy.hiyo.game.base.gamemode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.GameAvatorLocationBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.service.callback.m;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.game.service.protocol.c;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.g;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface GameMvp {

    public interface IModel {
        void changeReady(boolean r1, com.yy.base.callback.a<Boolean> r2);

        void startPlay(com.yy.base.callback.a<Boolean> r1);
    }

    public interface IPresenter extends e {
        void exit3DGame(String r1, n r2, int r3);

        void exitGame(m r1);

        void gen3dAvatarAndScene();

        /* JADX INFO: renamed from: getLifeCycleOwner */
        /* bridge */ /* synthetic */ i mo770getLifeCycleOwner();

        @Override // com.yy.hiyo.mvp.base.e
        /* synthetic */ h getMvpContext();

        /* bridge */ /* synthetic */ BasePresenter getPresenter(Class r1);

        @Override // com.yy.hiyo.mvp.base.e
        /* bridge */ /* synthetic */ h getPresenterContext();

        void getRoleState(long r1, long r3, IAppCallGameCallback r5);

        t getRoomGameBridge();

        androidx.lifecycle.t<List<GameAvatorLocationBean>> getSeatLocationBeanList();

        androidx.lifecycle.t<GameAvatorLocationBean> getSeatLongClickLocationBean();

        /* bridge */ /* synthetic */ BasePresenter getViewModel(Class r1);

        @Override // com.yy.hiyo.mvp.base.callback.a
        /* synthetic */ LiveData<Boolean> isDestroyData();

        boolean isGaming();

        void onBackKeyPressed();

        void openDiyPage();

        void openPhotoMode();

        void openPvp();

        void openVirtual();

        void playAction(long r1, long r3, int r5);

        void pvpVoucherChange();

        void registerGameLifecycle(c r1);

        void showGameRule(GameInfo r1);

        void showGameRuleViewPage(GameInfo r1);

        void start3DGame(e0 r1, YYFrameLayout r2, GameInfo r3, int r4, String r5);

        @Nullable
        boolean startGame(YYFrameLayout r1, GameInfo r2, String r3, String r4, String r5);

        void unRegisterGameLifecycle(c r1);
    }

    public interface IView extends g<IPresenter> {
        @Override // com.yy.hiyo.mvp.base.g
        /* bridge */ /* synthetic */ void setPresenter(@NonNull e r1);

        @Override // com.yy.hiyo.mvp.base.g
        /* bridge */ /* synthetic */ void setViewModel(@NonNull e r1);
    }
}
