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
public final class GetMemberLvInfoRes extends AndroidMessage<GetMemberLvInfoRes, Builder> {
    public static final ProtoAdapter<GetMemberLvInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberLvInfoRes> CREATOR = null;
    public static final Long DEFAULT_CHANNEL_ACTIVITY = null;
    public static final Long DEFAULT_CONTRIBUTION = null;
    public static final Long DEFAULT_JOIN_CALL_ACTIVITY = null;
    public static final Integer DEFAULT_LV = null;
    public static final Long DEFAULT_MIC_ACTIVITY = null;
    public static final Long DEFAULT_SCORE = null;
    public static final Long DEFAULT_SIGN_IN_ACTIVITY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long channel_activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long contribution;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long join_call_activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long mic_activity;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long sign_in_activity;

    public static final class Builder extends Message.Builder<GetMemberLvInfoRes, Builder> {
        public long channel_activity;
        public long contribution;
        public long join_call_activity;
        public int lv;
        public long mic_activity;
        public Result result;
        public long score;
        public long sign_in_activity;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberLvInfoRes build() {
            return new GetMemberLvInfoRes(this.result, Integer.valueOf(this.lv), Long.valueOf(this.score), Long.valueOf(this.contribution), Long.valueOf(this.channel_activity), Long.valueOf(this.mic_activity), Long.valueOf(this.sign_in_activity), Long.valueOf(this.join_call_activity), super.buildUnknownFields());
        }

        public Builder channel_activity(Long r3) {
            this.channel_activity = r3.longValue();
            return this;
        }

        public Builder contribution(Long r3) {
            this.contribution = r3.longValue();
            return this;
        }

        public Builder join_call_activity(Long r3) {
            this.join_call_activity = r3.longValue();
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder mic_activity(Long r3) {
            this.mic_activity = r3.longValue();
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

        public Builder sign_in_activity(Long r3) {
            this.sign_in_activity = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberLvInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetMemberLvInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_SCORE = 0L;
        DEFAULT_CONTRIBUTION = 0L;
        DEFAULT_CHANNEL_ACTIVITY = 0L;
        DEFAULT_MIC_ACTIVITY = 0L;
        DEFAULT_SIGN_IN_ACTIVITY = 0L;
        DEFAULT_JOIN_CALL_ACTIVITY = 0L;
    }

    public GetMemberLvInfoRes(Result r11, Integer r12, Long r13, Long r14, Long r15, Long r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetMemberLvInfoRes(Result r2, Integer r3, Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.lv = r3;
        this.score = r4;
        this.contribution = r5;
        this.channel_activity = r6;
        this.mic_activity = r7;
        this.sign_in_activity = r8;
        this.join_call_activity = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberLvInfoRes) == true) goto L8;
        return false;
    L8:
        GetMemberLvInfoRes r6 = (GetMemberLvInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.lv, r6.lv) == false) goto L27;
        if (Internal.equals(this.score, r6.score) == false) goto L27;
        if (Internal.equals(this.contribution, r6.contribution) == false) goto L27;
        if (Internal.equals(this.channel_activity, r6.channel_activity) == false) goto L27;
        if (Internal.equals(this.mic_activity, r6.mic_activity) == false) goto L27;
        if (Internal.equals(this.sign_in_activity, r6.sign_in_activity) == false) goto L27;
        if (Internal.equals(this.join_call_activity, r6.join_call_activity) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.contribution;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.channel_activity;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.mic_activity;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.sign_in_activity;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.join_call_activity;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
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
        r0.lv = this.lv.intValue();
        r0.score = this.score.longValue();
        r0.contribution = this.contribution.longValue();
        r0.channel_activity = this.channel_activity.longValue();
        r0.mic_activity = this.mic_activity.longValue();
        r0.sign_in_activity = this.sign_in_activity.longValue();
        r0.join_call_activity = this.join_call_activity.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
