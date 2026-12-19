package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftDataReport extends AndroidMessage<GiftDataReport, Builder> {
    public static final ProtoAdapter<GiftDataReport> ADAPTER = null;
    public static final Parcelable.Creator<GiftDataReport> CREATOR = null;
    public static final Integer DEFAULT_GIFT_TYPE = null;
    public static final Long DEFAULT_RECV_ROLE = null;
    public static final Long DEFAULT_SEND_ROLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer gift_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long recv_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long send_role;

    public static final class Builder extends Message.Builder<GiftDataReport, Builder> {
        public int gift_type;
        public long recv_role;
        public long send_role;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftDataReport build() {
            return new GiftDataReport(Integer.valueOf(this.gift_type), Long.valueOf(this.send_role), Long.valueOf(this.recv_role), super.buildUnknownFields());
        }

        public Builder gift_type(Integer r1) {
            this.gift_type = r1.intValue();
            return this;
        }

        public Builder recv_role(Long r3) {
            this.recv_role = r3.longValue();
            return this;
        }

        public Builder send_role(Long r3) {
            this.send_role = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftDataReport> r0 = ProtoAdapter.newMessageAdapter(GiftDataReport.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_TYPE = 0;
        DEFAULT_SEND_ROLE = 0L;
        DEFAULT_RECV_ROLE = 0L;
    }

    public GiftDataReport(Integer r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftDataReport(Integer r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gift_type = r2;
        this.send_role = r3;
        this.recv_role = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftDataReport) == true) goto L8;
        return false;
    L8:
        GiftDataReport r6 = (GiftDataReport) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gift_type, r6.gift_type) == false) goto L17;
        if (Internal.equals(this.send_role, r6.send_role) == false) goto L17;
        if (Internal.equals(this.recv_role, r6.recv_role) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.gift_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.send_role;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.recv_role;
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
        r0.gift_type = this.gift_type.intValue();
        r0.send_role = this.send_role.longValue();
        r0.recv_role = this.recv_role.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
