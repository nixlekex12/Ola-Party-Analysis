package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ExposeItem extends AndroidMessage<ExposeItem, Builder> {
    public static final ProtoAdapter<ExposeItem> ADAPTER = null;
    public static final Parcelable.Creator<ExposeItem> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final Integer DEFAULT_T = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer t;

    public static final class Builder extends Message.Builder<ExposeItem, Builder> {
        public String id;
        public int t;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExposeItem build() {
            return new ExposeItem(this.id, Integer.valueOf(this.t), super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder t(Integer r1) {
            this.t = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ExposeItem> r0 = ProtoAdapter.newMessageAdapter(ExposeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_T = 0;
    }

    public ExposeItem(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ExposeItem(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.t = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExposeItem) == true) goto L8;
        return false;
    L8:
        ExposeItem r6 = (ExposeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (Internal.equals(this.t, r6.t) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.t;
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
        r0.id = this.id;
        r0.t = this.t.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
