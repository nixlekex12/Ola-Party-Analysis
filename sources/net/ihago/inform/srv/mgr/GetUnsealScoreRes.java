package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUnsealScoreRes extends AndroidMessage<GetUnsealScoreRes, Builder> {
    public static final ProtoAdapter<GetUnsealScoreRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUnsealScoreRes> CREATOR = null;
    public static final Long DEFAULT_CUR_UNSEAL_TIMES = null;
    public static final Long DEFAULT_MAX_SCORE = null;
    public static final Long DEFAULT_MAX_UNSEAL_TIMES = null;
    public static final Long DEFAULT_MIN_SCORE = null;
    public static final Boolean DEFAULT_OPEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long cur_unseal_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long max_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long max_unseal_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long min_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean open;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUnsealScoreRes, Builder> {
        public long cur_unseal_times;
        public long max_score;
        public long max_unseal_times;
        public long min_score;
        public boolean open;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUnsealScoreRes build() {
            return new GetUnsealScoreRes(this.result, Boolean.valueOf(this.open), Long.valueOf(this.min_score), Long.valueOf(this.max_score), Long.valueOf(this.cur_unseal_times), Long.valueOf(this.max_unseal_times), super.buildUnknownFields());
        }

        public Builder cur_unseal_times(Long r3) {
            this.cur_unseal_times = r3.longValue();
            return this;
        }

        public Builder max_score(Long r3) {
            this.max_score = r3.longValue();
            return this;
        }

        public Builder max_unseal_times(Long r3) {
            this.max_unseal_times = r3.longValue();
            return this;
        }

        public Builder min_score(Long r3) {
            this.min_score = r3.longValue();
            return this;
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUnsealScoreRes> r0 = ProtoAdapter.newMessageAdapter(GetUnsealScoreRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN = Boolean.FALSE;
        DEFAULT_MIN_SCORE = 0L;
        DEFAULT_MAX_SCORE = 0L;
        DEFAULT_CUR_UNSEAL_TIMES = 0L;
        DEFAULT_MAX_UNSEAL_TIMES = 0L;
    }

    public GetUnsealScoreRes(Result r9, Boolean r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUnsealScoreRes(Result r2, Boolean r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.open = r3;
        this.min_score = r4;
        this.max_score = r5;
        this.cur_unseal_times = r6;
        this.max_unseal_times = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUnsealScoreRes) == true) goto L8;
        return false;
    L8:
        GetUnsealScoreRes r6 = (GetUnsealScoreRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.open, r6.open) == false) goto L23;
        if (Internal.equals(this.min_score, r6.min_score) == false) goto L23;
        if (Internal.equals(this.max_score, r6.max_score) == false) goto L23;
        if (Internal.equals(this.cur_unseal_times, r6.cur_unseal_times) == false) goto L23;
        if (Internal.equals(this.max_unseal_times, r6.max_unseal_times) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.open;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.min_score;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.max_score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.cur_unseal_times;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.max_unseal_times;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.open = this.open.booleanValue();
        r0.min_score = this.min_score.longValue();
        r0.max_score = this.max_score.longValue();
        r0.cur_unseal_times = this.cur_unseal_times.longValue();
        r0.max_unseal_times = this.max_unseal_times.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
