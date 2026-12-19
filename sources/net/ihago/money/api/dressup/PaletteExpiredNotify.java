package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PaletteExpiredNotify extends AndroidMessage<PaletteExpiredNotify, Builder> {
    public static final ProtoAdapter<PaletteExpiredNotify> ADAPTER = null;
    public static final Parcelable.Creator<PaletteExpiredNotify> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final String DEFAULT_INVALID_DESC = "";
    public static final Long DEFAULT_INVALID_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String invalid_desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long invalid_ts;

    public static final class Builder extends Message.Builder<PaletteExpiredNotify, Builder> {
        public int category;
        public long commodity_id;
        public String invalid_desc;
        public long invalid_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PaletteExpiredNotify build() {
            return new PaletteExpiredNotify(Long.valueOf(this.commodity_id), Integer.valueOf(this.category), Long.valueOf(this.invalid_ts), this.invalid_desc, super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder invalid_desc(String r1) {
            this.invalid_desc = r1;
            return this;
        }

        public Builder invalid_ts(Long r3) {
            this.invalid_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PaletteExpiredNotify> r0 = ProtoAdapter.newMessageAdapter(PaletteExpiredNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_CATEGORY = 0;
        DEFAULT_INVALID_TS = 0L;
    }

    public PaletteExpiredNotify(Long r7, Integer r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PaletteExpiredNotify(Long r2, Integer r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.commodity_id = r2;
        this.category = r3;
        this.invalid_ts = r4;
        this.invalid_desc = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PaletteExpiredNotify) == true) goto L8;
        return false;
    L8:
        PaletteExpiredNotify r6 = (PaletteExpiredNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L19;
        if (Internal.equals(this.category, r6.category) == false) goto L19;
        if (Internal.equals(this.invalid_ts, r6.invalid_ts) == false) goto L19;
        if (Internal.equals(this.invalid_desc, r6.invalid_desc) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.commodity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.category;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.invalid_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.invalid_desc;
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
        r0.commodity_id = this.commodity_id.longValue();
        r0.category = this.category.intValue();
        r0.invalid_ts = this.invalid_ts.longValue();
        r0.invalid_desc = this.invalid_desc;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
