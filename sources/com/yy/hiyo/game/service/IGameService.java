package com.yy.hiyo.game.service;

import androidx.annotation.NonNull;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.game.base.GameWinLossResult;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IChannelGameListModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameService extends com.hgrouter.service.b {

    public static final enum GAME_FROM extends Enum<GAME_FROM> {
        private static final /* synthetic */ GAME_FROM[] $VALUES = null;
        public static final GAME_FROM FROM_GAME = null;
        public static final GAME_FROM FROM_H5 = null;
        public static final GAME_FROM FROM_HOME = null;
        public static final GAME_FROM FROM_IM = null;
        public static final GAME_FROM FROM_MATCH = null;
        public static final GAME_FROM FROM_NOTIFY = null;
        public static final GAME_FROM FROM_PLAY_AGAIN = null;
        private int value;

        static {
            GAME_FROM r0 = new GAME_FROM("FROM_IM", 0, 1);
            FROM_IM = r0;
            GAME_FROM r1 = new GAME_FROM("FROM_NOTIFY", 1, 2);
            FROM_NOTIFY = r1;
            GAME_FROM r4 = new GAME_FROM("FROM_MATCH", 2, 3);
            FROM_MATCH = r4;
            GAME_FROM r6 = new GAME_FROM("FROM_HOME", 3, 4);
            FROM_HOME = r6;
            GAME_FROM r8 = new GAME_FROM("FROM_GAME", 4, 5);
            FROM_GAME = r8;
            GAME_FROM r10 = new GAME_FROM("FROM_PLAY_AGAIN", 5, 6);
            FROM_PLAY_AGAIN = r10;
            GAME_FROM r12 = new GAME_FROM("FROM_H5", 6, 7);
            FROM_H5 = r12;
            $VALUES = new GAME_FROM[]{r0, r1, r4, r6, r8, r10, r12};
        }

        private GAME_FROM(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static GAME_FROM valueOf(String r1) {
            return (GAME_FROM) Enum.valueOf(GAME_FROM.class, r1);
        }

        public static GAME_FROM[] values() {
            return (GAME_FROM[]) $VALUES.clone();
        }

        public int value() {
            return this.value;
        }
    }

    void GD(RecycleImageView r1, String r2);

    int GL(@NonNull GameInfo r1);

    void JB(GameInfo r1);

    boolean Jk(@NonNull GameInfo r1);

    com.yy.hiyo.game.source.b L3(com.yy.framework.core.ui.dialog.frame.h r1);

    IChannelGameListModel Lj();

    void Ou(String r1);

    void Pr(long r1);

    void SD(String r1);

    List<String> SK();

    a WL();

    boolean Wf(@NonNull GameInfo r1, GameDownloadInfo.DownloadType r2);

    void X6();

    boolean Zl(@NonNull GameInfo r1, GameDownloadInfo.DownloadType r2, int r3);

    boolean ak(@NonNull GameInfo r1);

    boolean ax(String r1);

    void bK();

    void dE();

    boolean hf(@NonNull GameInfo r1, GameDownloadInfo.DownloadType r2, int r3);

    void init();

    void jj(@NonNull List<String> r1, @NonNull List<List<String>> r2, @NonNull com.yy.appbase.callback.b<List<Map<String, GameWinLossResult>>> r3);

    void lO();

    boolean lb(@NonNull GameInfo r1, boolean r2);

    String mq(@NonNull String r1);

    boolean oC(String r1);

    void on(String r1);

    void onLogout();

    void rB(String r1, String r2);

    boolean ry(@NonNull GameInfo r1);

    void vK(GameInfo r1);

    void w();

    void w7();
}
