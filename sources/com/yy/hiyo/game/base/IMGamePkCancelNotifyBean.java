package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class IMGamePkCancelNotifyBean extends IMPKBaseBean {
    String mPkId;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMGamePkCancelNotifyBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private long code;
        private String mPkId;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ long access$000(Builder r2) {
            return r2.code;
        }

        static /* synthetic */ long access$002(Builder r0, long r1) {
            r0.code = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.mPkId;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.mPkId = r1;
            return r1;
        }

        public IMGamePkCancelNotifyBean build() {
            return new IMGamePkCancelNotifyBean(this, null);
        }

        public Builder code(long r1) {
            this.code = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.mPkId = r1;
            return this;
        }
    }

    private IMGamePkCancelNotifyBean(Builder r3) {
        this.code = Builder.access$000(r3);
        this.mPkId = Builder.access$100(r3);
    }

    /* synthetic */ IMGamePkCancelNotifyBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMGamePkCancelNotifyBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getCode());
        Builder.access$102(r0, r3.getPkId());
        return r0;
    }

    public String getPkId() {
        return this.mPkId;
    }
}
