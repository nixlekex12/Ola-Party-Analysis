package com.yy.hiyo.game.base;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GameMatchEvent {
    Map<String, String> ext;
    String gid;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.GameMatchEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Map<String, String> ext;
        private String gid;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String access$000(Builder r0) {
            return r0.gid;
        }

        static /* synthetic */ String access$002(Builder r0, String r1) {
            r0.gid = r1;
            return r1;
        }

        static /* synthetic */ Map access$100(Builder r0) {
            return r0.ext;
        }

        static /* synthetic */ Map access$102(Builder r0, Map r1) {
            r0.ext = r1;
            return r1;
        }

        public GameMatchEvent build() {
            return new GameMatchEvent(this, null);
        }

        public Builder ext(Map<String, String> r1) {
            this.ext = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }
    }

    private GameMatchEvent(Builder r2) {
        setGid(Builder.access$000(r2));
        setExt(Builder.access$100(r2));
    }

    /* synthetic */ GameMatchEvent(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameMatchEvent r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getGid());
        Builder.access$102(r0, r2.getExt());
        return r0;
    }

    public Map<String, String> getExt() {
        return this.ext;
    }

    public String getGid() {
        return this.gid;
    }

    public void setExt(Map<String, String> r1) {
        this.ext = r1;
    }

    public void setGid(String r1) {
        this.gid = r1;
    }
}
