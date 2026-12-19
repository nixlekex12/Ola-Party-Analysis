package net.ihago.money.api.familyparty;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RebateLvChange extends AndroidMessage<RebateLvChange, Builder> {
    public static final ProtoAdapter<RebateLvChange> ADAPTER = null;
    public static final Parcelable.Creator<RebateLvChange> CREATOR = null;
    public static final String DEFAULT_ACTID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String actID;

    @WireField(adapter = "net.ihago.money.api.familyparty.RebateItem#ADAPTER", tag = 11)
    public final RebateItem item;

    @WireField(adapter = "net.ihago.money.api.familyparty.RebateItem#ADAPTER", tag = 12)
    public final RebateItem next;

    public static final class Builder extends Message.Builder<RebateLvChange, Builder> {
        public String actID;
        public RebateItem item;
        public RebateItem next;

        public Builder() {
        }

        public Builder actID(String r1) {
            this.actID = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RebateLvChange build() {
            return new RebateLvChange(this.actID, this.item, this.next, super.buildUnknownFields());
        }

        public Builder item(RebateItem r1) {
            this.item = r1;
            return this;
        }

        public Builder next(RebateItem r1) {
            this.next = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RebateLvChange> r0 = ProtoAdapter.newMessageAdapter(RebateLvChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RebateLvChange(String r2, RebateItem r3, RebateItem r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RebateLvChange(String r2, RebateItem r3, RebateItem r4, ByteString r5) {
        super(ADAPTER, r5);
        this.actID = r2;
        this.item = r3;
        this.next = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RebateLvChange) == true) goto L8;
        return false;
    L8:
        RebateLvChange r6 = (RebateLvChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.actID, r6.actID) == false) goto L17;
        if (Internal.equals(this.item, r6.item) == false) goto L17;
        if (Internal.equals(this.next, r6.next) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.actID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RebateItem r6 = this.item;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RebateItem r9 = this.next;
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
        r0.actID = this.actID;
        r0.item = this.item;
        r0.next = this.next;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
