package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTodayRoomDataRes extends AndroidMessage<GetTodayRoomDataRes, Builder> {
    public static final ProtoAdapter<GetTodayRoomDataRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTodayRoomDataRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_EXCELLENT = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_TIME_ZONE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.StatInfo#ADAPTER", tag = 10)
    public final StatInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_excellent;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String time_zone;

    public static final class Builder extends Message.Builder<GetTodayRoomDataRes, Builder> {
        public StatInfo info;
        public boolean is_excellent;
        public Result result;
        public long sequence;
        public String time_zone;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTodayRoomDataRes build() {
            return new GetTodayRoomDataRes(this.result, Long.valueOf(this.sequence), Boolean.valueOf(this.is_excellent), this.info, this.time_zone, super.buildUnknownFields());
        }

        public Builder info(StatInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder is_excellent(Boolean r1) {
            this.is_excellent = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder time_zone(String r1) {
            this.time_zone = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTodayRoomDataRes> r0 = ProtoAdapter.newMessageAdapter(GetTodayRoomDataRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_IS_EXCELLENT = Boolean.FALSE;
    }

    public GetTodayRoomDataRes(Result r8, Long r9, Boolean r10, StatInfo r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetTodayRoomDataRes(Result r2, Long r3, Boolean r4, StatInfo r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.sequence = r3;
        this.is_excellent = r4;
        this.info = r5;
        this.time_zone = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTodayRoomDataRes) == true) goto L8;
        return false;
    L8:
        GetTodayRoomDataRes r6 = (GetTodayRoomDataRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L21;
        if (Internal.equals(this.is_excellent, r6.is_excellent) == false) goto L21;
        if (Internal.equals(this.info, r6.info) == false) goto L21;
        if (Internal.equals(this.time_zone, r6.time_zone) == false) goto L21;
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
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_excellent;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        StatInfo r12 = this.info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.time_zone;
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
        r0.sequence = this.sequence.longValue();
        r0.is_excellent = this.is_excellent.booleanValue();
        r0.info = this.info;
        r0.time_zone = this.time_zone;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
