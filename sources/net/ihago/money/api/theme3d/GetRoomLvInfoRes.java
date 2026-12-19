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
public final class GetRoomLvInfoRes extends AndroidMessage<GetRoomLvInfoRes, Builder> {
    public static final ProtoAdapter<GetRoomLvInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomLvInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_FULL_FINISH = null;
    public static final Long DEFAULT_SCORE_TARGET = null;
    public static final Long DEFAULT_TOTAL_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomLvDetail#ADAPTER", tag = 11)
    public final RoomLvDetail cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean is_full_finish;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomLvDetail#ADAPTER", tag = 10)
    public final RoomLvDetail last;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomLvDetail#ADAPTER", tag = 12)
    public final RoomLvDetail next;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long score_target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long total_score;

    public static final class Builder extends Message.Builder<GetRoomLvInfoRes, Builder> {
        public RoomLvDetail cur;
        public boolean is_full_finish;
        public RoomLvDetail last;
        public RoomLvDetail next;
        public Result result;
        public long score_target;
        public long total_score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomLvInfoRes build() {
            return new GetRoomLvInfoRes(this.result, this.last, this.cur, this.next, Long.valueOf(this.total_score), Long.valueOf(this.score_target), Boolean.valueOf(this.is_full_finish), super.buildUnknownFields());
        }

        public Builder cur(RoomLvDetail r1) {
            this.cur = r1;
            return this;
        }

        public Builder is_full_finish(Boolean r1) {
            this.is_full_finish = r1.booleanValue();
            return this;
        }

        public Builder last(RoomLvDetail r1) {
            this.last = r1;
            return this;
        }

        public Builder next(RoomLvDetail r1) {
            this.next = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder score_target(Long r3) {
            this.score_target = r3.longValue();
            return this;
        }

        public Builder total_score(Long r3) {
            this.total_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomLvInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomLvInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_SCORE = 0L;
        DEFAULT_SCORE_TARGET = 0L;
        DEFAULT_IS_FULL_FINISH = Boolean.FALSE;
    }

    public GetRoomLvInfoRes(Result r10, RoomLvDetail r11, RoomLvDetail r12, RoomLvDetail r13, Long r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetRoomLvInfoRes(Result r2, RoomLvDetail r3, RoomLvDetail r4, RoomLvDetail r5, Long r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.last = r3;
        this.cur = r4;
        this.next = r5;
        this.total_score = r6;
        this.score_target = r7;
        this.is_full_finish = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomLvInfoRes) == true) goto L8;
        return false;
    L8:
        GetRoomLvInfoRes r6 = (GetRoomLvInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.last, r6.last) == false) goto L25;
        if (Internal.equals(this.cur, r6.cur) == false) goto L25;
        if (Internal.equals(this.next, r6.next) == false) goto L25;
        if (Internal.equals(this.total_score, r6.total_score) == false) goto L25;
        if (Internal.equals(this.score_target, r6.score_target) == false) goto L25;
        if (Internal.equals(this.is_full_finish, r6.is_full_finish) == false) goto L25;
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
        RoomLvDetail r6 = this.last;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomLvDetail r9 = this.cur;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoomLvDetail r12 = this.next;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.total_score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.score_target;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_full_finish;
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
        r0.last = this.last;
        r0.cur = this.cur;
        r0.next = this.next;
        r0.total_score = this.total_score.longValue();
        r0.score_target = this.score_target.longValue();
        r0.is_full_finish = this.is_full_finish.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
