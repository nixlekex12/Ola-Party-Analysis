package com.yy.hiyo.game.base;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes8.dex */
public class IMGameCancelReqBean {

    @SerializedName("from_type")
    long fromType;
    String mPkId;
    long mTargetUid;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMGameCancelReqBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private long fromType;
        private String mPkId;
        private long mTargetUid;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String access$000(Builder r0) {
            return r0.mPkId;
        }

        static /* synthetic */ String access$002(Builder r0, String r1) {
            r0.mPkId = r1;
            return r1;
        }

        static /* synthetic */ long access$100(Builder r2) {
            return r2.mTargetUid;
        }

        static /* synthetic */ long access$102(Builder r0, long r1) {
            r0.mTargetUid = r1;
            return r1;
        }

        static /* synthetic */ long access$302(Builder r0, long r1) {
            r0.fromType = r1;
            return r1;
        }

        public IMGameCancelReqBean build() {
            return new IMGameCancelReqBean(this, null);
        }

        public Builder fromType(long r1) {
            this.fromType = r1;
            return this;
        }

        public Builder pkId(String r1) {
            this.mPkId = r1;
            return this;
        }

        public Builder target_uid(long r1) {
            this.mTargetUid = r1;
            return this;
        }
    }

    private IMGameCancelReqBean(Builder r3) {
        this.fromType = GameProDef.IM_PK_REQ;
        this.mPkId = Builder.access$000(r3);
        this.mTargetUid = Builder.access$100(r3);
    }

    /* synthetic */ IMGameCancelReqBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMGameCancelReqBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getPkId());
        Builder.access$102(r0, r3.getTargetUid());
        Builder.access$302(r0, r3.getFromType());
        return r0;
    }

    public long getFromType() {
        return this.fromType;
    }

    public String getPkId() {
        return this.mPkId;
    }

    public long getTargetUid() {
        return this.mTargetUid;
    }

    public void setFromType(long r1) {
        this.fromType = r1;
    }

    public void setPkId(String r1) {
        this.mPkId = r1;
    }

    public void setTargetUid(long r1) {
        this.mTargetUid = r1;
    }
}
