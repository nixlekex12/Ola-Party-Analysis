package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetThemeSummaryRes extends AndroidMessage<GetThemeSummaryRes, Builder> {
    public static final ProtoAdapter<GetThemeSummaryRes> ADAPTER = null;
    public static final Parcelable.Creator<GetThemeSummaryRes> CREATOR = null;
    public static final Integer DEFAULT_DECORATE_CUR = null;
    public static final Integer DEFAULT_DECORATE_TARGET = null;
    public static final Integer DEFAULT_ROOM_LV = null;
    public static final Long DEFAULT_SCORE_CUR = null;
    public static final Long DEFAULT_SCORE_TARGET = null;
    public static final Long DEFAULT_TICKET_CRYSTAL = null;
    public static final Long DEFAULT_TICKET_LEFTOVER = null;
    public static final Long DEFAULT_TICKET_LIMIT = null;
    public static final Long DEFAULT_TICKET_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer decorate_cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer decorate_target;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer room_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long score_cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long score_target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long ticket_crystal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long ticket_leftover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long ticket_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long ticket_num;

    public static final class Builder extends Message.Builder<GetThemeSummaryRes, Builder> {
        public int decorate_cur;
        public int decorate_target;
        public Result result;
        public int room_lv;
        public long score_cur;
        public long score_target;
        public long ticket_crystal;
        public long ticket_leftover;
        public long ticket_limit;
        public long ticket_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemeSummaryRes build() {
            return new GetThemeSummaryRes(this.result, Integer.valueOf(this.room_lv), Long.valueOf(this.score_cur), Long.valueOf(this.score_target), Long.valueOf(this.ticket_num), Long.valueOf(this.ticket_limit), Long.valueOf(this.ticket_crystal), Long.valueOf(this.ticket_leftover), Integer.valueOf(this.decorate_cur), Integer.valueOf(this.decorate_target), super.buildUnknownFields());
        }

        public Builder decorate_cur(Integer r1) {
            this.decorate_cur = r1.intValue();
            return this;
        }

        public Builder decorate_target(Integer r1) {
            this.decorate_target = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_lv(Integer r1) {
            this.room_lv = r1.intValue();
            return this;
        }

        public Builder score_cur(Long r3) {
            this.score_cur = r3.longValue();
            return this;
        }

        public Builder score_target(Long r3) {
            this.score_target = r3.longValue();
            return this;
        }

        public Builder ticket_crystal(Long r3) {
            this.ticket_crystal = r3.longValue();
            return this;
        }

        public Builder ticket_leftover(Long r3) {
            this.ticket_leftover = r3.longValue();
            return this;
        }

        public Builder ticket_limit(Long r3) {
            this.ticket_limit = r3.longValue();
            return this;
        }

        public Builder ticket_num(Long r3) {
            this.ticket_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemeSummaryRes> r0 = ProtoAdapter.newMessageAdapter(GetThemeSummaryRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOM_LV = 0;
        DEFAULT_SCORE_CUR = 0L;
        DEFAULT_SCORE_TARGET = 0L;
        DEFAULT_TICKET_NUM = 0L;
        DEFAULT_TICKET_LIMIT = 0L;
        DEFAULT_TICKET_CRYSTAL = 0L;
        DEFAULT_TICKET_LEFTOVER = 0L;
        DEFAULT_DECORATE_CUR = 0;
        DEFAULT_DECORATE_TARGET = 0;
    }

    public GetThemeSummaryRes(Result r13, Integer r14, Long r15, Long r16, Long r17, Long r18, Long r19, Long r20, Integer r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetThemeSummaryRes(Result r2, Integer r3, Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, Integer r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.room_lv = r3;
        this.score_cur = r4;
        this.score_target = r5;
        this.ticket_num = r6;
        this.ticket_limit = r7;
        this.ticket_crystal = r8;
        this.ticket_leftover = r9;
        this.decorate_cur = r10;
        this.decorate_target = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemeSummaryRes) == true) goto L8;
        return false;
    L8:
        GetThemeSummaryRes r6 = (GetThemeSummaryRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.room_lv, r6.room_lv) == false) goto L31;
        if (Internal.equals(this.score_cur, r6.score_cur) == false) goto L31;
        if (Internal.equals(this.score_target, r6.score_target) == false) goto L31;
        if (Internal.equals(this.ticket_num, r6.ticket_num) == false) goto L31;
        if (Internal.equals(this.ticket_limit, r6.ticket_limit) == false) goto L31;
        if (Internal.equals(this.ticket_crystal, r6.ticket_crystal) == false) goto L31;
        if (Internal.equals(this.ticket_leftover, r6.ticket_leftover) == false) goto L31;
        if (Internal.equals(this.decorate_cur, r6.decorate_cur) == false) goto L31;
        if (Internal.equals(this.decorate_target, r6.decorate_target) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.room_lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score_cur;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.score_target;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.ticket_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.ticket_limit;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.ticket_crystal;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.ticket_leftover;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.decorate_cur;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.decorate_target;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L45:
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
        r0.room_lv = this.room_lv.intValue();
        r0.score_cur = this.score_cur.longValue();
        r0.score_target = this.score_target.longValue();
        r0.ticket_num = this.ticket_num.longValue();
        r0.ticket_limit = this.ticket_limit.longValue();
        r0.ticket_crystal = this.ticket_crystal.longValue();
        r0.ticket_leftover = this.ticket_leftover.longValue();
        r0.decorate_cur = this.decorate_cur.intValue();
        r0.decorate_target = this.decorate_target.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
