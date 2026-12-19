package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Price extends AndroidMessage<Price, Builder> {
    public static final ProtoAdapter<Price> ADAPTER = null;
    public static final Parcelable.Creator<Price> CREATOR = null;
    public static final Long DEFAULT_CRYSTAL = null;
    public static final Long DEFAULT_EXPIRE_SEC = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long crystal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long expire_sec;

    public static final class Builder extends Message.Builder<Price, Builder> {
        public long crystal;
        public long expire_sec;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Price build() {
            return new Price(Long.valueOf(this.expire_sec), Long.valueOf(this.crystal), super.buildUnknownFields());
        }

        public Builder crystal(Long r3) {
            this.crystal = r3.longValue();
            return this;
        }

        public Builder expire_sec(Long r3) {
            this.expire_sec = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Price> r0 = ProtoAdapter.newMessageAdapter(Price.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_SEC = 0L;
        DEFAULT_CRYSTAL = 0L;
    }

    public Price(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Price(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.expire_sec = r2;
        this.crystal = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Price) == true) goto L8;
        return false;
    L8:
        Price r6 = (Price) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.expire_sec, r6.expire_sec) == false) goto L15;
        if (Internal.equals(this.crystal, r6.crystal) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.expire_sec;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.crystal;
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
        r0.expire_sec = this.expire_sec.longValue();
        r0.crystal = this.crystal.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
