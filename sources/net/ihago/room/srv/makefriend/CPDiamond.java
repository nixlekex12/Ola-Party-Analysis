package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CPDiamond extends AndroidMessage<CPDiamond, Builder> {
    public static final ProtoAdapter<CPDiamond> ADAPTER = null;
    public static final Parcelable.Creator<CPDiamond> CREATOR = null;
    public static final Long DEFAULT_COMMON_GIFT = null;
    public static final Long DEFAULT_CP_GIFT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long common_gift;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cp_gift;

    public static final class Builder extends Message.Builder<CPDiamond, Builder> {
        public long common_gift;
        public long cp_gift;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CPDiamond build() {
            return new CPDiamond(Long.valueOf(this.cp_gift), Long.valueOf(this.common_gift), super.buildUnknownFields());
        }

        public Builder common_gift(Long r3) {
            this.common_gift = r3.longValue();
            return this;
        }

        public Builder cp_gift(Long r3) {
            this.cp_gift = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CPDiamond> r0 = ProtoAdapter.newMessageAdapter(CPDiamond.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CP_GIFT = 0L;
        DEFAULT_COMMON_GIFT = 0L;
    }

    public CPDiamond(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CPDiamond(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cp_gift = r2;
        this.common_gift = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CPDiamond) == true) goto L8;
        return false;
    L8:
        CPDiamond r6 = (CPDiamond) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cp_gift, r6.cp_gift) == false) goto L15;
        if (Internal.equals(this.common_gift, r6.common_gift) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.cp_gift;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.common_gift;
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
        r0.cp_gift = this.cp_gift.longValue();
        r0.common_gift = this.common_gift.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
