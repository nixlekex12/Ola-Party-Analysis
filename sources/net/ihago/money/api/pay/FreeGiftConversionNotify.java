package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FreeGiftConversionNotify extends AndroidMessage<FreeGiftConversionNotify, Builder> {
    public static final ProtoAdapter<FreeGiftConversionNotify> ADAPTER = null;
    public static final Parcelable.Creator<FreeGiftConversionNotify> CREATOR = null;
    public static final Integer DEFAULT_CONVERSION_COUNT = null;
    public static final Long DEFAULT_PROP_ID = null;
    public static final Boolean DEFAULT_REACH_LIMIT = null;
    public static final Integer DEFAULT_RECV_COUNT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer conversion_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean reach_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer recv_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FreeGiftConversionNotify, Builder> {
        public int conversion_count;
        public long prop_id;
        public boolean reach_limit;
        public int recv_count;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FreeGiftConversionNotify build() {
            return new FreeGiftConversionNotify(Long.valueOf(this.uid), Long.valueOf(this.prop_id), Integer.valueOf(this.recv_count), Integer.valueOf(this.conversion_count), Boolean.valueOf(this.reach_limit), super.buildUnknownFields());
        }

        public Builder conversion_count(Integer r1) {
            this.conversion_count = r1.intValue();
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder reach_limit(Boolean r1) {
            this.reach_limit = r1.booleanValue();
            return this;
        }

        public Builder recv_count(Integer r1) {
            this.recv_count = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FreeGiftConversionNotify> r0 = ProtoAdapter.newMessageAdapter(FreeGiftConversionNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PROP_ID = 0L;
        DEFAULT_RECV_COUNT = 0;
        DEFAULT_CONVERSION_COUNT = 0;
        DEFAULT_REACH_LIMIT = Boolean.FALSE;
    }

    public FreeGiftConversionNotify(Long r8, Long r9, Integer r10, Integer r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FreeGiftConversionNotify(Long r2, Long r3, Integer r4, Integer r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.prop_id = r3;
        this.recv_count = r4;
        this.conversion_count = r5;
        this.reach_limit = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FreeGiftConversionNotify) == true) goto L8;
        return false;
    L8:
        FreeGiftConversionNotify r6 = (FreeGiftConversionNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L21;
        if (Internal.equals(this.recv_count, r6.recv_count) == false) goto L21;
        if (Internal.equals(this.conversion_count, r6.conversion_count) == false) goto L21;
        if (Internal.equals(this.reach_limit, r6.reach_limit) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.prop_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.recv_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.conversion_count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.reach_limit;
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
        r0.uid = this.uid.longValue();
        r0.prop_id = this.prop_id.longValue();
        r0.recv_count = this.recv_count.intValue();
        r0.conversion_count = this.conversion_count.intValue();
        r0.reach_limit = this.reach_limit.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
