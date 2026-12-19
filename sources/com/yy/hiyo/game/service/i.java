package com.yy.hiyo.game.service;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameCategory;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.ItemGame;

/* JADX INFO: loaded from: classes8.dex */
public interface i extends com.hgrouter.service.b {
    void addGameInfoListener(com.yy.hiyo.game.service.callback.u r1, boolean r2);

    void addOrUpdateNoneModeGameInfo(List<GameInfo> r1);

    void addPkGameInfoListener(com.yy.hiyo.game.service.callback.x r1, boolean r2);

    void deleteGameInfoFile();

    void fetchHomeGameStatics(boolean r1);

    GameInfo get3DSceneGameInfoByGid(String r1);

    List<GameInfo> get3DSceneGameInfoList();

    String getAlgorithmTokenUrlencode();

    @Nonnull
    List<GameInfo> getAllGameInfoList();

    @Nullable
    CoinGradeInfo getCoinGradeInfo(@NonNull com.yy.hiyo.game.service.bean.a r1);

    List<GameInfo> getCreateRoomGameList();

    List<GameInfo> getCreateRoomOuterGameList();

    List<GameInfo> getFloatGameInfoList();

    @Nullable
    GameInfo getGameInfoByGid(String r1);

    @Nullable
    GameInfo getGameInfoByIdWithType(String r1, GameInfoSource r2);

    GameInfo getGameInfoByIdWithTypeOrAll(String r1, GameInfoSource r2);

    @Nullable
    List<GameInfo> getHomeGameInfoList();

    @Nullable
    List<GameInfo> getIMGameInfoList();

    @Nullable
    void getIMMainGameInfoList(com.yy.hiyo.game.service.callback.v r1);

    List<GameInfo> getInVoiceRoomGameInfoList();

    com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> getOriginGameStatic();

    @Nullable
    List<GameCategory> getVoiceRoomGameCategory();

    GameInfo getVoiceRoomGameInfoByGid(String r1);

    @Nullable
    List<GameInfo> getVoiceRoomGameInfoList();

    boolean hasLoadInRoomGameList();

    boolean hasLoadRoomGameList();

    boolean isAllGameListReady();

    boolean isOftenPlayUser(String r1);

    void onAccountChanged();

    com.yy.hiyo.game.service.bean.m readGameParam();

    void removeGameInfoListener(com.yy.hiyo.game.service.callback.u r1);

    void removePkGameInfoListener();

    void resetGame();

    void setRoomGameLoaded();

    void setRoomInGameLoaded();

    void updateHomeGameInfo(List<GameInfo> r1, boolean r2);

    void updateHomeGameInfoDynamicData(Map<Long, ItemGame> r1);

    void updateImGameInfo(List<GameInfo> r1);

    void updateInVoiceRoomGameInfo(List<GameInfo> r1, List<GameInfo> r2);

    void updateSameScreenGameInfo(List<GameInfo> r1);

    void updateSingleGameInfo(List<GameInfo> r1);

    void updateVoiceRoomGameCateInfo(@Nullable List<GameCategory> r1);

    void updateVoiceRoomGameInfo(List<GameInfo> r1);
}
