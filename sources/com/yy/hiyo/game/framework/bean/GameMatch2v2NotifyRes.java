package com.yy.hiyo.game.framework.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.PkGameResource;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameMatch2v2NotifyRes {

    @SerializedName("gameId")
    String mGameId;
    String matchTips;
    LinkedHashMap<Long, UserInfoKS> myTeamMap;
    LinkedHashMap<Long, UserInfoKS> otherTeamMap;
    PkGameResource resource;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private String b;
        private LinkedHashMap<Long, UserInfoKS> c;
        private LinkedHashMap<Long, UserInfoKS> d;
        private PkGameResource e;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ LinkedHashMap c(b r0) {
            return r0.c;
        }

        static /* synthetic */ LinkedHashMap d(b r0) {
            return r0.d;
        }

        static /* synthetic */ PkGameResource e(b r0) {
            return r0.e;
        }

        public GameMatch2v2NotifyRes f() {
            return new GameMatch2v2NotifyRes(this, null);
        }

        public b g(String r1) {
            this.a = r1;
            return this;
        }

        public b h(String r1) {
            this.b = r1;
            return this;
        }

        public b i(LinkedHashMap<Long, UserInfoKS> r1) {
            this.c = r1;
            return this;
        }

        public b j(LinkedHashMap<Long, UserInfoKS> r1) {
            this.d = r1;
            return this;
        }

        public b k(PkGameResource r1) {
            this.e = r1;
            return this;
        }
    }

    private GameMatch2v2NotifyRes(b r2) {
        this.myTeamMap = new LinkedHashMap();
        this.otherTeamMap = new LinkedHashMap();
        setGameId(b.a(r2));
        setMatchTips(b.b(r2));
        this.myTeamMap = b.c(r2);
        this.otherTeamMap = b.d(r2);
        setResource(b.e(r2));
    }

    /* synthetic */ GameMatch2v2NotifyRes(b r1, a r2) {
        this(r1);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public String getGameId() {
        return this.mGameId;
    }

    public String getMatchTips() {
        return this.matchTips;
    }

    public LinkedHashMap<Long, UserInfoKS> getMyTeamMap() {
        return this.myTeamMap;
    }

    public LinkedHashMap<Long, UserInfoKS> getOtherTeamMap() {
        return this.otherTeamMap;
    }

    public PkGameResource getResource() {
        return this.resource;
    }

    public void setGameId(String r1) {
        this.mGameId = r1;
    }

    public void setMatchTips(String r1) {
        this.matchTips = r1;
    }

    public void setMyTeamMap(LinkedHashMap<Long, UserInfoKS> r1) {
        this.myTeamMap = r1;
    }

    public void setOtherTeamMap(LinkedHashMap<Long, UserInfoKS> r1) {
        this.otherTeamMap = r1;
    }

    public void setResource(PkGameResource r1) {
        this.resource = r1;
    }

    public String toString() {
        return "GameMatch2v2NotifyRes{mGameId='" + this.mGameId + "', matchTips='" + this.matchTips + "', myTeamMap=" + this.myTeamMap + ", otherTeamMap=" + this.otherTeamMap + ", resource=" + this.resource + '}';
    }
}
