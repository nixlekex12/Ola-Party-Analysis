package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class GameLifeBean extends BaseGameDataBean {
    String result;
    int stage;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.GameLifeBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private String context;
        private String result;
        private long seqId;
        private int stage;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0.stage;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0.stage = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.result;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.result = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.context;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.context = r1;
            return r1;
        }

        static /* synthetic */ long access$300(Builder r2) {
            return r2.seqId;
        }

        static /* synthetic */ long access$302(Builder r0, long r1) {
            r0.seqId = r1;
            return r1;
        }

        public GameLifeBean build() {
            return new GameLifeBean(this, null);
        }

        public Builder context(String r1) {
            this.context = r1;
            return this;
        }

        public Builder result(String r1) {
            this.result = r1;
            return this;
        }

        public Builder seqId(long r1) {
            this.seqId = r1;
            return this;
        }

        public Builder stage(int r1) {
            this.stage = r1;
            return this;
        }
    }

    private GameLifeBean(Builder r3) {
        this.stage = Builder.access$000(r3);
        this.result = Builder.access$100(r3);
        this.context = Builder.access$200(r3);
        this.seqId = Builder.access$300(r3);
    }

    /* synthetic */ GameLifeBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameLifeBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getStage());
        Builder.access$102(r0, r3.getResult());
        Builder.access$202(r0, r3.getContext());
        Builder.access$302(r0, r3.getSeqId());
        return r0;
    }

    public String getResult() {
        return this.result;
    }

    public int getStage() {
        return this.stage;
    }
}
