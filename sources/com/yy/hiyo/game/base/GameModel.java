package com.yy.hiyo.game.base;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GameModel {
    Map<String, Object> ext;
    GameInfo gameInfo;
    String gameResult;
    String laugh;
    String mGameUrl;
    int multiMode;
    UserInfoKS myUserInfo;
    UserInfoKS otherInfo;
    String roomid;
    List<TeamUserInfo> teamUserInfoList;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.GameModel$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Map<String, Object> ext;
        private GameInfo gameInfo;
        private String gameResult;
        private String laugh;
        private String mGameUrl;
        private int multiMode;
        private UserInfoKS myUserInfo;
        private UserInfoKS otherInfo;
        private String roomid;
        private List<TeamUserInfo> teamUserInfoList;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ GameInfo access$000(Builder r0) {
            return r0.gameInfo;
        }

        static /* synthetic */ GameInfo access$002(Builder r0, GameInfo r1) {
            r0.gameInfo = r1;
            return r1;
        }

        static /* synthetic */ UserInfoKS access$100(Builder r0) {
            return r0.myUserInfo;
        }

        static /* synthetic */ UserInfoKS access$102(Builder r0, UserInfoKS r1) {
            r0.myUserInfo = r1;
            return r1;
        }

        static /* synthetic */ UserInfoKS access$200(Builder r0) {
            return r0.otherInfo;
        }

        static /* synthetic */ UserInfoKS access$202(Builder r0, UserInfoKS r1) {
            r0.otherInfo = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.mGameUrl;
        }

        static /* synthetic */ String access$302(Builder r0, String r1) {
            r0.mGameUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$400(Builder r0) {
            return r0.roomid;
        }

        static /* synthetic */ String access$402(Builder r0, String r1) {
            r0.roomid = r1;
            return r1;
        }

        static /* synthetic */ String access$500(Builder r0) {
            return r0.laugh;
        }

        static /* synthetic */ String access$502(Builder r0, String r1) {
            r0.laugh = r1;
            return r1;
        }

        static /* synthetic */ List access$600(Builder r0) {
            return r0.teamUserInfoList;
        }

        static /* synthetic */ List access$602(Builder r0, List r1) {
            r0.teamUserInfoList = r1;
            return r1;
        }

        static /* synthetic */ Map access$700(Builder r0) {
            return r0.ext;
        }

        static /* synthetic */ Map access$702(Builder r0, Map r1) {
            r0.ext = r1;
            return r1;
        }

        static /* synthetic */ String access$800(Builder r0) {
            return r0.gameResult;
        }

        static /* synthetic */ String access$802(Builder r0, String r1) {
            r0.gameResult = r1;
            return r1;
        }

        static /* synthetic */ int access$900(Builder r0) {
            return r0.multiMode;
        }

        static /* synthetic */ int access$902(Builder r0, int r1) {
            r0.multiMode = r1;
            return r1;
        }

        public synchronized Builder addExt(String r2, Object r3) {
            monitor-enter(this);
        L15:
            th = move-exception;
            throw th;
        L4:
            if (TextUtils.isEmpty(r2) == true) goto L13;
            if (r3 == null) goto L13;
            if (this.ext != null) goto L10;
            this.ext = new HashMap();     // Catch: Throwable -> L15
        L10:
            this.ext.put(r2, r3);     // Catch: Throwable -> L15
            monitor-exit(this);
            return this;
        L13:
            monitor-exit(this);
            return this;
        }

        public GameModel build() {
            return new GameModel(this, null);
        }

        public synchronized Builder ext(Map<String, Object> r1) {
            monitor-enter(this);
            this.ext = r1;     // Catch: Throwable -> L6
            monitor-exit(this);
            return this;
        L6:
            th = move-exception;
            throw th;
        }

        public Builder gameInfo(GameInfo r1) {
            this.gameInfo = r1;
            return this;
        }

        public Builder gameResult(String r1) {
            this.gameResult = r1;
            return this;
        }

        public Builder game_url(String r1) {
            this.mGameUrl = r1;
            return this;
        }

        public Builder laugh(String r1) {
            this.laugh = r1;
            return this;
        }

        public Builder multiMode(int r1) {
            this.multiMode = r1;
            return this;
        }

        public Builder myUserInfo(UserInfoKS r1) {
            this.myUserInfo = r1;
            return this;
        }

        public Builder otherInfo(UserInfoKS r1) {
            this.otherInfo = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder teamUserInfoList(List<TeamUserInfo> r1) {
            this.teamUserInfoList = r1;
            return this;
        }
    }

    private GameModel(Builder r2) {
        this.gameInfo = Builder.access$000(r2);
        this.myUserInfo = Builder.access$100(r2);
        this.otherInfo = Builder.access$200(r2);
        this.mGameUrl = Builder.access$300(r2);
        this.roomid = Builder.access$400(r2);
        this.laugh = Builder.access$500(r2);
        this.teamUserInfoList = Builder.access$600(r2);
        this.ext = Builder.access$700(r2);
        this.gameResult = Builder.access$800(r2);
        this.multiMode = Builder.access$900(r2);
    }

    /* synthetic */ GameModel(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static boolean checkBean(GameModel r3) {
        if (r3.getGameInfo() != null) goto L5;
    L13:
        m.l("GameModel", "checkBean gameinfo null", new Object[0]);
        return false;
    L5:
        if (r3.getOtherInfo() == null) goto L13;
        if (p1.E(r3.getGameUrl()) == false) goto L11;
        m.l("GameModel", "checkBean getGame_url null", new Object[0]);
        return false;
    L11:
        return true;
    }

    public static boolean checkBeanWithOutUserInfo(GameModel r3) {
        if (r3.getGameInfo() != null) goto L7;
        m.l("GameModel", "checkBean gameinfo null", new Object[0]);
        return false;
    L7:
        if (p1.E(r3.getGameUrl()) == false) goto L10;
        m.l("GameModel", "checkBean getGame_url null", new Object[0]);
        return false;
    L10:
        return true;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameModel r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getGameInfo());
        Builder.access$102(r0, r2.getMyUserInfo());
        Builder.access$202(r0, r2.getOtherInfo());
        Builder.access$302(r0, r2.getGameUrl());
        Builder.access$402(r0, r2.getRoomid());
        Builder.access$502(r0, r2.getLaugh());
        Builder.access$602(r0, r2.getTeamUserInfoList());
        Builder.access$702(r0, r2.getExt());
        Builder.access$802(r0, r2.getGameResult());
        Builder.access$902(r0, r2.getMultiMode());
        return r0;
    }

    public <T> T getExt(String r2, T r3) {
        if (TextUtils.isEmpty(r2) == true) goto L12;
        Map<String, Object> r0 = this.ext;
        if (r0 == null) goto L12;
        T r4 = (T) r0.get(r2);
        if (r4 == null) goto L12;
        if (r4.getClass().isInstance(r3) == false) goto L12;
        return r4;
    L12:
        return r3;
    }

    public Map<String, Object> getExt() {
        return this.ext;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public String getGameResult() {
        return this.gameResult;
    }

    public String getGameUrl() {
        return this.mGameUrl;
    }

    public String getLaugh() {
        return this.laugh;
    }

    public int getMultiMode() {
        return this.multiMode;
    }

    public UserInfoKS getMyUserInfo() {
        return this.myUserInfo;
    }

    public UserInfoKS getOtherInfo() {
        return this.otherInfo;
    }

    public String getRoomid() {
        return this.roomid;
    }

    public List<TeamUserInfo> getTeamUserInfoList() {
        return this.teamUserInfoList;
    }
}
