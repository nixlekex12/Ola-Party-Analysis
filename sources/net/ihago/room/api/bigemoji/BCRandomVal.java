package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BCRandomVal extends AndroidMessage<BCRandomVal, Builder> {
    public static final ProtoAdapter<BCRandomVal> ADAPTER = null;
    public static final Parcelable.Creator<BCRandomVal> CREATOR = null;
    public static final String DEFAULT_KEY = "";
    public static final String DEFAULT_RAND_VAL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String rand_val;

    public static final class Builder extends Message.Builder<BCRandomVal, Builder> {
        public String key;
        public String rand_val;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BCRandomVal build() {
            return new BCRandomVal(this.key, this.rand_val, super.buildUnknownFields());
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder rand_val(String r1) {
            this.rand_val = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BCRandomVal> r0 = ProtoAdapter.newMessageAdapter(BCRandomVal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BCRandomVal(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BCRandomVal(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.key = r2;
        this.rand_val = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BCRandomVal) == true) goto L8;
        return false;
    L8:
        BCRandomVal r6 = (BCRandomVal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.key, r6.key) == false) goto L15;
        if (Internal.equals(this.rand_val, r6.rand_val) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.key;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.rand_val;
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
        r0.key = this.key;
        r0.rand_val = this.rand_val;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
