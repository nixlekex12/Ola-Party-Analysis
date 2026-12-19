package net.ihago.money.api.renew;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OpenRenewReq extends AndroidMessage<OpenRenewReq, Builder> {
    public static final ProtoAdapter<OpenRenewReq> ADAPTER = null;
    public static final Parcelable.Creator<OpenRenewReq> CREATOR = null;
    public static final String DEFAULT_SEQ_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.renew.RenewItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RenewItem> renews;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<OpenRenewReq, Builder> {
        public List<RenewItem> renews;
        public String seq_id;
        public long uid;

        public Builder() {
            this.renews = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OpenRenewReq build() {
            return new OpenRenewReq(this.seq_id, Long.valueOf(this.uid), this.renews, super.buildUnknownFields());
        }

        public Builder renews(List<RenewItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.renews = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OpenRenewReq> r0 = ProtoAdapter.newMessageAdapter(OpenRenewReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public OpenRenewReq(String r2, Long r3, List<RenewItem> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public OpenRenewReq(String r2, Long r3, List<RenewItem> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.seq_id = r2;
        this.uid = r3;
        this.renews = Internal.immutableCopyOf("renews", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenRenewReq) == true) goto L8;
        return false;
    L8:
        OpenRenewReq r6 = (OpenRenewReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L17;
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (this.renews.equals(r6.renews) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.renews.hashCode();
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
        r0.seq_id = this.seq_id;
        r0.uid = this.uid.longValue();
        r0.renews = Internal.copyOf(this.renews);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
