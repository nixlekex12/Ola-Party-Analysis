package net.ihago.money.api.vote;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Long DEFAULT_MAX_NUM = null;
    public static final Long DEFAULT_MAX_OPTION_NUM = null;
    public static final Long DEFAULT_MAX_VOTE_TIME = null;
    public static final Long DEFAULT_MIN_VOTE_TIME = null;
    public static final Long DEFAULT_OWNER_RATE = null;
    public static final Boolean DEFAULT_SUPPORT_DIAMOND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long max_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long max_option_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long max_vote_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long min_vote_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long owner_rate;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean support_diamond;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public long max_num;
        public long max_option_num;
        public long max_vote_time;
        public long min_vote_time;
        public long owner_rate;
        public Result result;
        public boolean support_diamond;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Long.valueOf(this.max_num), Long.valueOf(this.max_vote_time), Long.valueOf(this.min_vote_time), Long.valueOf(this.max_option_num), Long.valueOf(this.owner_rate), Boolean.valueOf(this.support_diamond), super.buildUnknownFields());
        }

        public Builder max_num(Long r3) {
            this.max_num = r3.longValue();
            return this;
        }

        public Builder max_option_num(Long r3) {
            this.max_option_num = r3.longValue();
            return this;
        }

        public Builder max_vote_time(Long r3) {
            this.max_vote_time = r3.longValue();
            return this;
        }

        public Builder min_vote_time(Long r3) {
            this.min_vote_time = r3.longValue();
            return this;
        }

        public Builder owner_rate(Long r3) {
            this.owner_rate = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder support_diamond(Boolean r1) {
            this.support_diamond = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MAX_NUM = 0L;
        DEFAULT_MAX_VOTE_TIME = 0L;
        DEFAULT_MIN_VOTE_TIME = 0L;
        DEFAULT_MAX_OPTION_NUM = 0L;
        DEFAULT_OWNER_RATE = 0L;
        DEFAULT_SUPPORT_DIAMOND = Boolean.FALSE;
    }

    public GetConfigRes(Result r10, Long r11, Long r12, Long r13, Long r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Long r3, Long r4, Long r5, Long r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.max_num = r3;
        this.max_vote_time = r4;
        this.min_vote_time = r5;
        this.max_option_num = r6;
        this.owner_rate = r7;
        this.support_diamond = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.max_num, r6.max_num) == false) goto L25;
        if (Internal.equals(this.max_vote_time, r6.max_vote_time) == false) goto L25;
        if (Internal.equals(this.min_vote_time, r6.min_vote_time) == false) goto L25;
        if (Internal.equals(this.max_option_num, r6.max_option_num) == false) goto L25;
        if (Internal.equals(this.owner_rate, r6.owner_rate) == false) goto L25;
        if (Internal.equals(this.support_diamond, r6.support_diamond) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.max_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.max_vote_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.min_vote_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.max_option_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.owner_rate;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.support_diamond;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.max_num = this.max_num.longValue();
        r0.max_vote_time = this.max_vote_time.longValue();
        r0.min_vote_time = this.min_vote_time.longValue();
        r0.max_option_num = this.max_option_num.longValue();
        r0.owner_rate = this.owner_rate.longValue();
        r0.support_diamond = this.support_diamond.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
