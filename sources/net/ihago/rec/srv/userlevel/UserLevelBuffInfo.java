package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserLevelBuffInfo extends AndroidMessage<UserLevelBuffInfo, Builder> {
    public static final ProtoAdapter<UserLevelBuffInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserLevelBuffInfo> CREATOR = null;
    public static final Double DEFAULT_TIMES = null;
    public static final Long DEFAULT_VALID_REMAIN_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long valid_remain_time;

    public static final class Builder extends Message.Builder<UserLevelBuffInfo, Builder> {
        public double times;
        public long valid_remain_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserLevelBuffInfo build() {
            return new UserLevelBuffInfo(Long.valueOf(this.valid_remain_time), Double.valueOf(this.times), super.buildUnknownFields());
        }

        public Builder times(Double r3) {
            this.times = r3.doubleValue();
            return this;
        }

        public Builder valid_remain_time(Long r3) {
            this.valid_remain_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserLevelBuffInfo> r0 = ProtoAdapter.newMessageAdapter(UserLevelBuffInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VALID_REMAIN_TIME = 0L;
        DEFAULT_TIMES = Double.valueOf(0.0d);
    }

    public UserLevelBuffInfo(Long r2, Double r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UserLevelBuffInfo(Long r2, Double r3, ByteString r4) {
        super(ADAPTER, r4);
        this.valid_remain_time = r2;
        this.times = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserLevelBuffInfo) == true) goto L8;
        return false;
    L8:
        UserLevelBuffInfo r6 = (UserLevelBuffInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.valid_remain_time, r6.valid_remain_time) == false) goto L15;
        if (Internal.equals(this.times, r6.times) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.valid_remain_time;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.times;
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
        r0.valid_remain_time = this.valid_remain_time.longValue();
        r0.times = this.times.doubleValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
