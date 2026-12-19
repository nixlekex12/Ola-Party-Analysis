package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceConfigReq extends AndroidMessage<GetEntranceConfigReq, Builder> {
    public static final ProtoAdapter<GetEntranceConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceConfigReq> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_ROOM_TAG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_tag;

    public static final class Builder extends Message.Builder<GetEntranceConfigReq, Builder> {
        public String gameid;
        public String room_tag;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceConfigReq build() {
            return new GetEntranceConfigReq(this.room_tag, this.gameid, super.buildUnknownFields());
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder room_tag(String r1) {
            this.room_tag = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetEntranceConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEntranceConfigReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetEntranceConfigReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.room_tag = r2;
        this.gameid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceConfigReq) == true) goto L8;
        return false;
    L8:
        GetEntranceConfigReq r6 = (GetEntranceConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.room_tag, r6.room_tag) == false) goto L15;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_tag;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gameid;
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
        r0.room_tag = this.room_tag;
        r0.gameid = this.gameid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
