package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IntegralInfo extends AndroidMessage<IntegralInfo, Builder> {
    public static final ProtoAdapter<IntegralInfo> ADAPTER = null;
    public static final Parcelable.Creator<IntegralInfo> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ts;

    public static final class Builder extends Message.Builder<IntegralInfo, Builder> {
        public long amount;
        public String gid;
        public long ts;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IntegralInfo build() {
            return new IntegralInfo(Long.valueOf(this.amount), Long.valueOf(this.ts), this.gid, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IntegralInfo> r0 = ProtoAdapter.newMessageAdapter(IntegralInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AMOUNT = 0L;
        DEFAULT_TS = 0L;
    }

    public IntegralInfo(Long r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public IntegralInfo(Long r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.amount = r2;
        this.ts = r3;
        this.gid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IntegralInfo) == true) goto L8;
        return false;
    L8:
        IntegralInfo r6 = (IntegralInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.amount, r6.amount) == false) goto L17;
        if (Internal.equals(this.ts, r6.ts) == false) goto L17;
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.amount;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gid;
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
        r0.amount = this.amount.longValue();
        r0.ts = this.ts.longValue();
        r0.gid = this.gid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
