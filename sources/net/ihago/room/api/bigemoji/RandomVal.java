package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RandomVal extends AndroidMessage<RandomVal, Builder> {
    public static final ProtoAdapter<RandomVal> ADAPTER = null;
    public static final Parcelable.Creator<RandomVal> CREATOR = null;
    public static final String DEFAULT_KEY = "";
    public static final Integer DEFAULT_LOWERBOUND = null;
    public static final Integer DEFAULT_UPPERBOUND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer lowerbound;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer upperbound;

    public static final class Builder extends Message.Builder<RandomVal, Builder> {
        public String key;
        public int lowerbound;
        public int upperbound;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RandomVal build() {
            return new RandomVal(this.key, Integer.valueOf(this.lowerbound), Integer.valueOf(this.upperbound), super.buildUnknownFields());
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder lowerbound(Integer r1) {
            this.lowerbound = r1.intValue();
            return this;
        }

        public Builder upperbound(Integer r1) {
            this.upperbound = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RandomVal> r0 = ProtoAdapter.newMessageAdapter(RandomVal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOWERBOUND = 0;
        DEFAULT_UPPERBOUND = 0;
    }

    public RandomVal(String r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RandomVal(String r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.key = r2;
        this.lowerbound = r3;
        this.upperbound = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RandomVal) == true) goto L8;
        return false;
    L8:
        RandomVal r6 = (RandomVal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.key, r6.key) == false) goto L17;
        if (Internal.equals(this.lowerbound, r6.lowerbound) == false) goto L17;
        if (Internal.equals(this.upperbound, r6.upperbound) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.key;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.lowerbound;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.upperbound;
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
        r0.key = this.key;
        r0.lowerbound = this.lowerbound.intValue();
        r0.upperbound = this.upperbound.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
