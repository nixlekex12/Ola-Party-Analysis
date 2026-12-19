package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class GameResultDBBean implements com.yy.appbase.data.b {
    String extend;
    String extendMap;
    String extendTwo;
    String gameid;

    @Id
    long id;
    boolean isExitFromGame;
    String loses;

    @Index
    long playTime;
    String users;
    String winners;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private long e;
        private boolean f;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0, String r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ String c(b r0) {
            return r0.b;
        }

        static /* synthetic */ String d(b r0, String r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ String e(b r0) {
            return r0.c;
        }

        static /* synthetic */ String f(b r0, String r1) {
            r0.c = r1;
            return r1;
        }

        static /* synthetic */ String g(b r0) {
            return r0.d;
        }

        static /* synthetic */ String h(b r0, String r1) {
            r0.d = r1;
            return r1;
        }

        static /* synthetic */ long i(b r2) {
            return r2.e;
        }

        static /* synthetic */ long j(b r0, long r1) {
            r0.e = r1;
            return r1;
        }

        static /* synthetic */ boolean k(b r0) {
            return r0.f;
        }

        public GameResultDBBean l() {
            return new GameResultDBBean(this, null);
        }

        public b m(String r1) {
            this.a = r1;
            return this;
        }

        public b n(boolean r1) {
            this.f = r1;
            return this;
        }

        public b o(String r1) {
            this.d = r1;
            return this;
        }

        public b p(long r1) {
            this.e = r1;
            return this;
        }

        public b q(String r1) {
            this.b = r1;
            return this;
        }

        public b r(String r1) {
            this.c = r1;
            return this;
        }
    }

    public GameResultDBBean() {
    }

    private GameResultDBBean(b r3) {
        this.gameid = b.a(r3);
        this.users = b.c(r3);
        this.winners = b.e(r3);
        this.loses = b.g(r3);
        this.playTime = b.i(r3);
        this.isExitFromGame = b.k(r3);
    }

    /* synthetic */ GameResultDBBean(b r1, a r2) {
        this(r1);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public static b newBuilder(GameResultDBBean r3) {
        b r0 = new b(null);
        b.b(r0, r3.getGameid());
        b.d(r0, r3.getUsers());
        b.f(r0, r3.getWinners());
        b.h(r0, r3.getLoses());
        b.j(r0, r3.getPlayTime());
        return r0;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return com.yy.appbase.data.a.a(this);
    }

    public String getGameid() {
        return this.gameid;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(getPlayTime());
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return com.yy.appbase.data.a.b(this);
    }

    public String getLoses() {
        return this.loses;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return com.yy.appbase.data.a.c(this);
    }

    public long getPlayTime() {
        return this.playTime;
    }

    public String getUsers() {
        return this.users;
    }

    public String getWinners() {
        return this.winners;
    }

    public boolean isExitFromGame() {
        return this.isExitFromGame;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
