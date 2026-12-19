package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomPrivilege extends AndroidMessage<RoomPrivilege, Builder> {
    public static final ProtoAdapter<RoomPrivilege> ADAPTER = null;
    public static final Parcelable.Creator<RoomPrivilege> CREATOR = null;
    public static final Boolean DEFAULT_IS_TIME_LIMIT = null;
    public static final Long DEFAULT_REMAIN_SECS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean is_time_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long remain_secs;

    public static final class Builder extends Message.Builder<RoomPrivilege, Builder> {
        public boolean is_time_limit;
        public long remain_secs;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomPrivilege build() {
            return new RoomPrivilege(Boolean.valueOf(this.is_time_limit), Long.valueOf(this.remain_secs), super.buildUnknownFields());
        }

        public Builder is_time_limit(Boolean r1) {
            this.is_time_limit = r1.booleanValue();
            return this;
        }

        public Builder remain_secs(Long r3) {
            this.remain_secs = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomPrivilege> r0 = ProtoAdapter.newMessageAdapter(RoomPrivilege.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_TIME_LIMIT = Boolean.FALSE;
        DEFAULT_REMAIN_SECS = 0L;
    }

    public RoomPrivilege(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomPrivilege(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.is_time_limit = r2;
        this.remain_secs = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomPrivilege) == true) goto L8;
        return false;
    L8:
        RoomPrivilege r6 = (RoomPrivilege) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.is_time_limit, r6.is_time_limit) == false) goto L15;
        if (Internal.equals(this.remain_secs, r6.remain_secs) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_time_limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.remain_secs;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_time_limit = this.is_time_limit.booleanValue();
        r0.remain_secs = this.remain_secs.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
