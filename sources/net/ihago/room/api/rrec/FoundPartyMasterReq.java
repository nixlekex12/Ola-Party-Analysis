package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FoundPartyMasterReq extends AndroidMessage<FoundPartyMasterReq, Builder> {
    public static final ProtoAdapter<FoundPartyMasterReq> ADAPTER = null;
    public static final Parcelable.Creator<FoundPartyMasterReq> CREATOR = null;
    public static final Long DEFAULT_MASTER_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long master_uid;

    public static final class Builder extends Message.Builder<FoundPartyMasterReq, Builder> {
        public long master_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FoundPartyMasterReq build() {
            return new FoundPartyMasterReq(Long.valueOf(this.master_uid), super.buildUnknownFields());
        }

        public Builder master_uid(Long r3) {
            this.master_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FoundPartyMasterReq> r0 = ProtoAdapter.newMessageAdapter(FoundPartyMasterReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MASTER_UID = 0L;
    }

    public FoundPartyMasterReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public FoundPartyMasterReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.master_uid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FoundPartyMasterReq) == true) goto L8;
        return false;
    L8:
        FoundPartyMasterReq r6 = (FoundPartyMasterReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.master_uid, r6.master_uid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.master_uid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.master_uid = this.master_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
