package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CleanBlacklistScoreRes extends AndroidMessage<CleanBlacklistScoreRes, Builder> {
    public static final ProtoAdapter<CleanBlacklistScoreRes> ADAPTER = null;
    public static final Parcelable.Creator<CleanBlacklistScoreRes> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Long DEFAULT_CONTRIBUTION = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long contribution;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long score;

    public static final class Builder extends Message.Builder<CleanBlacklistScoreRes, Builder> {
        public long activity;
        public long charm;
        public long contribution;
        public Result result;
        public long score;

        public Builder() {
        }

        public Builder activity(Long r3) {
            this.activity = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CleanBlacklistScoreRes build() {
            return new CleanBlacklistScoreRes(this.result, Long.valueOf(this.score), Long.valueOf(this.charm), Long.valueOf(this.contribution), Long.valueOf(this.activity), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder contribution(Long r3) {
            this.contribution = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CleanBlacklistScoreRes> r0 = ProtoAdapter.newMessageAdapter(CleanBlacklistScoreRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_CONTRIBUTION = 0L;
        DEFAULT_ACTIVITY = 0L;
    }

    public CleanBlacklistScoreRes(Result r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CleanBlacklistScoreRes(Result r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.score = r3;
        this.charm = r4;
        this.contribution = r5;
        this.activity = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CleanBlacklistScoreRes) == true) goto L8;
        return false;
    L8:
        CleanBlacklistScoreRes r6 = (CleanBlacklistScoreRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (Internal.equals(this.charm, r6.charm) == false) goto L21;
        if (Internal.equals(this.contribution, r6.contribution) == false) goto L21;
        if (Internal.equals(this.activity, r6.activity) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.charm;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.contribution;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.activity;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.score = this.score.longValue();
        r0.charm = this.charm.longValue();
        r0.contribution = this.contribution.longValue();
        r0.activity = this.activity.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
