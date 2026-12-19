package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StarryInfo extends AndroidMessage<StarryInfo, Builder> {
    public static final ProtoAdapter<StarryInfo> ADAPTER = null;
    public static final Parcelable.Creator<StarryInfo> CREATOR = null;
    public static final Boolean DEFAULT_IS_ANCHOR = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final Long DEFAULT_STARRY_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long starry_total;

    public static final class Builder extends Message.Builder<StarryInfo, Builder> {
        public boolean is_anchor;
        public long level;
        public long starry_total;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StarryInfo build() {
            return new StarryInfo(Long.valueOf(this.level), Long.valueOf(this.starry_total), Boolean.valueOf(this.is_anchor), super.buildUnknownFields());
        }

        public Builder is_anchor(Boolean r1) {
            this.is_anchor = r1.booleanValue();
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder starry_total(Long r3) {
            this.starry_total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StarryInfo> r0 = ProtoAdapter.newMessageAdapter(StarryInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_STARRY_TOTAL = 0L;
        DEFAULT_IS_ANCHOR = Boolean.FALSE;
    }

    public StarryInfo(Long r2, Long r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public StarryInfo(Long r2, Long r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.level = r2;
        this.starry_total = r3;
        this.is_anchor = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StarryInfo) == true) goto L8;
        return false;
    L8:
        StarryInfo r6 = (StarryInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L17;
        if (Internal.equals(this.starry_total, r6.starry_total) == false) goto L17;
        if (Internal.equals(this.is_anchor, r6.is_anchor) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.starry_total;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_anchor;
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
        r0.level = this.level.longValue();
        r0.starry_total = this.starry_total.longValue();
        r0.is_anchor = this.is_anchor.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
