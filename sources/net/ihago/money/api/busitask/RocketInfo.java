package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RocketInfo extends AndroidMessage<RocketInfo, Builder> {
    public static final ProtoAdapter<RocketInfo> ADAPTER = null;
    public static final Parcelable.Creator<RocketInfo> CREATOR = null;
    public static final Long DEFAULT_BEGIN_TS = null;
    public static final Integer DEFAULT_DOUBLE_RATIO = null;
    public static final Long DEFAULT_END_TS = null;
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_REMAIN_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long begin_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer double_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long end_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long remain_seconds;

    public static final class Builder extends Message.Builder<RocketInfo, Builder> {
        public long begin_ts;
        public int double_ratio;
        public long end_ts;
        public String icon;
        public long remain_seconds;

        public Builder() {
        }

        public Builder begin_ts(Long r3) {
            this.begin_ts = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RocketInfo build() {
            return new RocketInfo(Long.valueOf(this.remain_seconds), this.icon, Integer.valueOf(this.double_ratio), Long.valueOf(this.begin_ts), Long.valueOf(this.end_ts), super.buildUnknownFields());
        }

        public Builder double_ratio(Integer r1) {
            this.double_ratio = r1.intValue();
            return this;
        }

        public Builder end_ts(Long r3) {
            this.end_ts = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder remain_seconds(Long r3) {
            this.remain_seconds = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RocketInfo> r0 = ProtoAdapter.newMessageAdapter(RocketInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REMAIN_SECONDS = 0L;
        DEFAULT_DOUBLE_RATIO = 0;
        DEFAULT_BEGIN_TS = 0L;
        DEFAULT_END_TS = 0L;
    }

    public RocketInfo(Long r8, String r9, Integer r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RocketInfo(Long r2, String r3, Integer r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.remain_seconds = r2;
        this.icon = r3;
        this.double_ratio = r4;
        this.begin_ts = r5;
        this.end_ts = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RocketInfo) == true) goto L8;
        return false;
    L8:
        RocketInfo r6 = (RocketInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L21;
        if (Internal.equals(this.icon, r6.icon) == false) goto L21;
        if (Internal.equals(this.double_ratio, r6.double_ratio) == false) goto L21;
        if (Internal.equals(this.begin_ts, r6.begin_ts) == false) goto L21;
        if (Internal.equals(this.end_ts, r6.end_ts) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.remain_seconds;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.double_ratio;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.begin_ts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.end_ts;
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
        r0.remain_seconds = this.remain_seconds.longValue();
        r0.icon = this.icon;
        r0.double_ratio = this.double_ratio.intValue();
        r0.begin_ts = this.begin_ts.longValue();
        r0.end_ts = this.end_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
