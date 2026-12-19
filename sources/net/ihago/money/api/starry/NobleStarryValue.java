package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleStarryValue extends AndroidMessage<NobleStarryValue, Builder> {
    public static final ProtoAdapter<NobleStarryValue> ADAPTER = null;
    public static final Parcelable.Creator<NobleStarryValue> CREATOR = null;
    public static final Long DEFAULT_INTIMACY_VALUE = null;
    public static final Integer DEFAULT_NOBLE_TYPE = null;
    public static final Long DEFAULT_STARRY_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long intimacy_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer noble_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long starry_value;

    public static final class Builder extends Message.Builder<NobleStarryValue, Builder> {
        public long intimacy_value;
        public int noble_type;
        public long starry_value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NobleStarryValue build() {
            return new NobleStarryValue(Integer.valueOf(this.noble_type), Long.valueOf(this.starry_value), Long.valueOf(this.intimacy_value), super.buildUnknownFields());
        }

        public Builder intimacy_value(Long r3) {
            this.intimacy_value = r3.longValue();
            return this;
        }

        public Builder noble_type(Integer r1) {
            this.noble_type = r1.intValue();
            return this;
        }

        public Builder starry_value(Long r3) {
            this.starry_value = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NobleStarryValue> r0 = ProtoAdapter.newMessageAdapter(NobleStarryValue.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOBLE_TYPE = 0;
        DEFAULT_STARRY_VALUE = 0L;
        DEFAULT_INTIMACY_VALUE = 0L;
    }

    public NobleStarryValue(Integer r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NobleStarryValue(Integer r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.noble_type = r2;
        this.starry_value = r3;
        this.intimacy_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleStarryValue) == true) goto L8;
        return false;
    L8:
        NobleStarryValue r6 = (NobleStarryValue) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.noble_type, r6.noble_type) == false) goto L17;
        if (Internal.equals(this.starry_value, r6.starry_value) == false) goto L17;
        if (Internal.equals(this.intimacy_value, r6.intimacy_value) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.noble_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.starry_value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.intimacy_value;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.noble_type = this.noble_type.intValue();
        r0.starry_value = this.starry_value.longValue();
        r0.intimacy_value = this.intimacy_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
