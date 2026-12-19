package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RecordActChannelReq extends AndroidMessage<RecordActChannelReq, Builder> {
    public static final ProtoAdapter<RecordActChannelReq> ADAPTER = null;
    public static final Parcelable.Creator<RecordActChannelReq> CREATOR = null;
    public static final String DEFAULT_ACT_ID = "";
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    public static final class Builder extends Message.Builder<RecordActChannelReq, Builder> {
        public String act_id;
        public String cid;

        public Builder() {
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecordActChannelReq build() {
            return new RecordActChannelReq(this.cid, this.act_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RecordActChannelReq> r0 = ProtoAdapter.newMessageAdapter(RecordActChannelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RecordActChannelReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RecordActChannelReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.act_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecordActChannelReq) == true) goto L8;
        return false;
    L8:
        RecordActChannelReq r6 = (RecordActChannelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.act_id;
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
        r0.cid = this.cid;
        r0.act_id = this.act_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
