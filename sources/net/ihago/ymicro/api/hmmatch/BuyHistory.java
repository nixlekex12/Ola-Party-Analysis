package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyHistory extends AndroidMessage<BuyHistory, Builder> {
    public static final ProtoAdapter<BuyHistory> ADAPTER = null;
    public static final Parcelable.Creator<BuyHistory> CREATOR = null;
    public static final Long DEFAULT_BUY_TIME = null;
    public static final Long DEFAULT_COUNT = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Boolean DEFAULT_IMMINENT = null;
    public static final Integer DEFAULT_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long buy_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean imminent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer source;

    public static final class Builder extends Message.Builder<BuyHistory, Builder> {
        public long buy_time;
        public long count;
        public long expire_time;
        public boolean imminent;
        public int source;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyHistory build() {
            return new BuyHistory(Long.valueOf(this.count), Long.valueOf(this.buy_time), Long.valueOf(this.expire_time), Boolean.valueOf(this.imminent), Integer.valueOf(this.source), super.buildUnknownFields());
        }

        public Builder buy_time(Long r3) {
            this.buy_time = r3.longValue();
            return this;
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder imminent(Boolean r1) {
            this.imminent = r1.booleanValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }
    }

    public static final enum Source extends Enum<Source> implements WireEnum {
        private static final /* synthetic */ Source[] $VALUES = null;
        public static final ProtoAdapter<Source> ADAPTER = null;
        public static final Source BUY_TYPE_GIFT_PACKAGE = null;
        public static final Source BUY_TYPE_NONE = null;
        public static final Source BUY_TYPE_PLATFORM = null;
        public static final Source BUY_TYPE_SINGLE_BUY = null;
        public static final Source UNRECOGNIZED = null;
        private final int value;

        static {
            Source r0 = new Source("BUY_TYPE_NONE", 0, 0);
            BUY_TYPE_NONE = r0;
            Source r1 = new Source("BUY_TYPE_GIFT_PACKAGE", 1, 1);
            BUY_TYPE_GIFT_PACKAGE = r1;
            Source r3 = new Source("BUY_TYPE_SINGLE_BUY", 2, 2);
            BUY_TYPE_SINGLE_BUY = r3;
            Source r5 = new Source("BUY_TYPE_PLATFORM", 3, 3);
            BUY_TYPE_PLATFORM = r5;
            Source r7 = new Source("UNRECOGNIZED", 4, -1);
            UNRECOGNIZED = r7;
            $VALUES = new Source[]{r0, r1, r3, r5, r7};
            ADAPTER = ProtoAdapter.newEnumAdapter(Source.class);
        }

        private Source(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Source fromValue(int r1) {
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L12;
            return UNRECOGNIZED;
        L12:
            return BUY_TYPE_PLATFORM;
        L14:
            return BUY_TYPE_SINGLE_BUY;
        L16:
            return BUY_TYPE_GIFT_PACKAGE;
        L18:
            return BUY_TYPE_NONE;
        }

        public static Source valueOf(String r1) {
            return (Source) Enum.valueOf(Source.class, r1);
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<BuyHistory> r0 = ProtoAdapter.newMessageAdapter(BuyHistory.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT = 0L;
        DEFAULT_BUY_TIME = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_IMMINENT = Boolean.FALSE;
        DEFAULT_SOURCE = 0;
    }

    public BuyHistory(Long r8, Long r9, Long r10, Boolean r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public BuyHistory(Long r2, Long r3, Long r4, Boolean r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.count = r2;
        this.buy_time = r3;
        this.expire_time = r4;
        this.imminent = r5;
        this.source = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyHistory) == true) goto L8;
        return false;
    L8:
        BuyHistory r6 = (BuyHistory) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.count, r6.count) == false) goto L21;
        if (Internal.equals(this.buy_time, r6.buy_time) == false) goto L21;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L21;
        if (Internal.equals(this.imminent, r6.imminent) == false) goto L21;
        if (Internal.equals(this.source, r6.source) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.count;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.buy_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.expire_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.imminent;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.source;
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
        r0.count = this.count.longValue();
        r0.buy_time = this.buy_time.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.imminent = this.imminent.booleanValue();
        r0.source = this.source.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
