package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BigEmoji2DRandomVal extends AndroidMessage<BigEmoji2DRandomVal, Builder> {
    public static final ProtoAdapter<BigEmoji2DRandomVal> ADAPTER = null;
    public static final Parcelable.Creator<BigEmoji2DRandomVal> CREATOR = null;
    public static final String DEFAULT_KEY = "";
    public static final Long DEFAULT_LOWER_BOUND = null;
    public static final Long DEFAULT_UPPER_BOUND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long lower_bound;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long upper_bound;

    public static final class Builder extends Message.Builder<BigEmoji2DRandomVal, Builder> {
        public String key;
        public long lower_bound;
        public long upper_bound;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BigEmoji2DRandomVal build() {
            return new BigEmoji2DRandomVal(this.key, Long.valueOf(this.lower_bound), Long.valueOf(this.upper_bound), super.buildUnknownFields());
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder lower_bound(Long r3) {
            this.lower_bound = r3.longValue();
            return this;
        }

        public Builder upper_bound(Long r3) {
            this.upper_bound = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BigEmoji2DRandomVal> r0 = ProtoAdapter.newMessageAdapter(BigEmoji2DRandomVal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOWER_BOUND = 0L;
        DEFAULT_UPPER_BOUND = 0L;
    }

    public BigEmoji2DRandomVal(String r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BigEmoji2DRandomVal(String r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.key = r2;
        this.lower_bound = r3;
        this.upper_bound = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BigEmoji2DRandomVal) == true) goto L8;
        return false;
    L8:
        BigEmoji2DRandomVal r6 = (BigEmoji2DRandomVal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.key, r6.key) == false) goto L17;
        if (Internal.equals(this.lower_bound, r6.lower_bound) == false) goto L17;
        if (Internal.equals(this.upper_bound, r6.upper_bound) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.key;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.lower_bound;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.upper_bound;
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
        r0.key = this.key;
        r0.lower_bound = this.lower_bound.longValue();
        r0.upper_bound = this.upper_bound.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
