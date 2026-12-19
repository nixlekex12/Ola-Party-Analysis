package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PurchaseResInfo extends AndroidMessage<PurchaseResInfo, Builder> {
    public static final ProtoAdapter<PurchaseResInfo> ADAPTER = null;
    public static final Parcelable.Creator<PurchaseResInfo> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final Long DEFAULT_CODE = null;
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    public static final class Builder extends Message.Builder<PurchaseResInfo, Builder> {
        public int category;
        public long code;
        public String desc;
        public long id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PurchaseResInfo build() {
            return new PurchaseResInfo(Long.valueOf(this.id), Long.valueOf(this.code), this.desc, Integer.valueOf(this.category), super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder code(Long r3) {
            this.code = r3.longValue();
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PurchaseResInfo> r0 = ProtoAdapter.newMessageAdapter(PurchaseResInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_CODE = 0L;
        DEFAULT_CATEGORY = 0;
    }

    public PurchaseResInfo(Long r7, Long r8, String r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PurchaseResInfo(Long r2, Long r3, String r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.id = r2;
        this.code = r3;
        this.desc = r4;
        this.category = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PurchaseResInfo) == true) goto L8;
        return false;
    L8:
        PurchaseResInfo r6 = (PurchaseResInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(this.code, r6.code) == false) goto L19;
        if (Internal.equals(this.desc, r6.desc) == false) goto L19;
        if (Internal.equals(this.category, r6.category) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.desc;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.category;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.code = this.code.longValue();
        r0.desc = this.desc;
        r0.category = this.category.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
