package com.yy.hiyo.game.base.gamemode;

import android.os.Message;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameMessageInterface {

    public interface IGameMessageNotify {
        void onReceiveMessage(String r1, Map<String, Object> r2, int r3);

        Object onReceiveMessageSync(String r1, Map<String, Object> r2, int r3);
    }

    int getLogMinLevel();

    void registerGameMessageNotify(IGameMessageNotify r1);

    void sendMessage(String r1, Map<String, Object> r2, int r3);

    void sendMessageToGameProcess(String r1, Message r2);

    @Nullable
    Object sendMessageToGameProcessSync(String r1, Message r2);

    void unRegisterGameMessageNotify(IGameMessageNotify r1);
}
