package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PayLevelInfo extends AndroidMessage<PayLevelInfo, Builder> {
    public static final ProtoAdapter<PayLevelInfo> ADAPTER = null;
    public static final Parcelable.Creator<PayLevelInfo> CREATOR = null;
    public static final Integer DEFAULT_EXP = null;
    public static final Integer DEFAULT_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer exp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level;

    public static final class Builder extends Message.Builder<PayLevelInfo, Builder> {
        public int exp;
        public int level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PayLevelInfo build() {
            return new PayLevelInfo(Integer.valueOf(this.level), Integer.valueOf(this.exp), super.buildUnknownFields());
        }

        public Builder exp(Integer r1) {
            this.exp = r1.intValue();
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PayLevelInfo> r0 = ProtoAdapter.newMessageAdapter(PayLevelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
        DEFAULT_EXP = 0;
    }

    public PayLevelInfo(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PayLevelInfo(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.level = r2;
        this.exp = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PayLevelInfo) == true) goto L8;
        return false;
    L8:
        PayLevelInfo r6 = (PayLevelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L15;
        if (Internal.equals(this.exp, r6.exp) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.exp;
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
        r0.level = this.level.intValue();
        r0.exp = this.exp.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
