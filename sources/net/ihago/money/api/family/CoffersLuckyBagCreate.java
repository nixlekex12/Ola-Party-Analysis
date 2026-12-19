package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CoffersLuckyBagCreate extends AndroidMessage<CoffersLuckyBagCreate, Builder> {
    public static final ProtoAdapter<CoffersLuckyBagCreate> ADAPTER = null;
    public static final Parcelable.Creator<CoffersLuckyBagCreate> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final String DEFAULT_BAGID = "";
    public static final Long DEFAULT_CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 3)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String bagId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long ts;

    public static final class Builder extends Message.Builder<CoffersLuckyBagCreate, Builder> {
        public long amount;
        public String bagId;
        public long creator;
        public String fid;
        public String icon;
        public long ts;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        public Builder bagId(String r1) {
            this.bagId = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoffersLuckyBagCreate build() {
            return new CoffersLuckyBagCreate(this.bagId, this.fid, Long.valueOf(this.amount), Long.valueOf(this.creator), Long.valueOf(this.ts), this.icon, super.buildUnknownFields());
        }

        public Builder creator(Long r3) {
            this.creator = r3.longValue();
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CoffersLuckyBagCreate> r0 = ProtoAdapter.newMessageAdapter(CoffersLuckyBagCreate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AMOUNT = 0L;
        DEFAULT_CREATOR = 0L;
        DEFAULT_TS = 0L;
    }

    public CoffersLuckyBagCreate(String r9, String r10, Long r11, Long r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CoffersLuckyBagCreate(String r2, String r3, Long r4, Long r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.bagId = r2;
        this.fid = r3;
        this.amount = r4;
        this.creator = r5;
        this.ts = r6;
        this.icon = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoffersLuckyBagCreate) == true) goto L8;
        return false;
    L8:
        CoffersLuckyBagCreate r6 = (CoffersLuckyBagCreate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.bagId, r6.bagId) == false) goto L23;
        if (Internal.equals(this.fid, r6.fid) == false) goto L23;
        if (Internal.equals(this.amount, r6.amount) == false) goto L23;
        if (Internal.equals(this.creator, r6.creator) == false) goto L23;
        if (Internal.equals(this.ts, r6.ts) == false) goto L23;
        if (Internal.equals(this.icon, r6.icon) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.bagId;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.fid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.creator;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.ts;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.icon;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bagId = this.bagId;
        r0.fid = this.fid;
        r0.amount = this.amount.longValue();
        r0.creator = this.creator.longValue();
        r0.ts = this.ts.longValue();
        r0.icon = this.icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
