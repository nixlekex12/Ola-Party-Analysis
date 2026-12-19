package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomSeatWheatsReq extends AndroidMessage<GetRoomSeatWheatsReq, Builder> {
    public static final ProtoAdapter<GetRoomSeatWheatsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomSeatWheatsReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uid;

    public static final class Builder extends Message.Builder<GetRoomSeatWheatsReq, Builder> {
        public String cid;
        public List<Long> uid;

        public Builder() {
            this.uid = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomSeatWheatsReq build() {
            return new GetRoomSeatWheatsReq(this.cid, this.uid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder uid(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomSeatWheatsReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomSeatWheatsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRoomSeatWheatsReq(String r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRoomSeatWheatsReq(String r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.uid = Internal.immutableCopyOf("uid", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomSeatWheatsReq) == true) goto L8;
        return false;
    L8:
        GetRoomSeatWheatsReq r6 = (GetRoomSeatWheatsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (this.uid.equals(r6.uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.uid.hashCode();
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
        r0.cid = this.cid;
        r0.uid = Internal.copyOf(this.uid);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
