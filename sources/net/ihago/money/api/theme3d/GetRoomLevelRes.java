package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomLevelRes extends AndroidMessage<GetRoomLevelRes, Builder> {
    public static final ProtoAdapter<GetRoomLevelRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomLevelRes> CREATOR = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final Long DEFAULT_SCORE_CUR = null;
    public static final Long DEFAULT_SCORE_TARGET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long level;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long score_cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long score_target;

    public static final class Builder extends Message.Builder<GetRoomLevelRes, Builder> {
        public long level;
        public Result result;
        public long score_cur;
        public long score_target;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomLevelRes build() {
            return new GetRoomLevelRes(this.result, Long.valueOf(this.level), Long.valueOf(this.score_cur), Long.valueOf(this.score_target), super.buildUnknownFields());
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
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
    }

    static {
        ProtoAdapter<GetRoomLevelRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomLevelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_SCORE_CUR = 0L;
        DEFAULT_SCORE_TARGET = 0L;
    }

    public GetRoomLevelRes(Result r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRoomLevelRes(Result r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.level = r3;
        this.score_cur = r4;
        this.score_target = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomLevelRes) == true) goto L8;
        return false;
    L8:
        GetRoomLevelRes r6 = (GetRoomLevelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.level, r6.level) == false) goto L19;
        if (Internal.equals(this.score_cur, r6.score_cur) == false) goto L19;
        if (Internal.equals(this.score_target, r6.score_target) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.level;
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
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.level = this.level.longValue();
        r0.score_cur = this.score_cur.longValue();
        r0.score_target = this.score_target.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
