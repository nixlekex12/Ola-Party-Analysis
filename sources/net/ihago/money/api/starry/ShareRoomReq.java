package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShareRoomReq extends AndroidMessage<ShareRoomReq, Builder> {
    public static final ProtoAdapter<ShareRoomReq> ADAPTER = null;
    public static final Parcelable.Creator<ShareRoomReq> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    public static final class Builder extends Message.Builder<ShareRoomReq, Builder> {
        public long anchor_uid;
        public String room_id;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareRoomReq build() {
            return new ShareRoomReq(this.room_id, Long.valueOf(this.anchor_uid), super.buildUnknownFields());
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ShareRoomReq> r0 = ProtoAdapter.newMessageAdapter(ShareRoomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
    }

    public ShareRoomReq(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ShareRoomReq(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.room_id = r2;
        this.anchor_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareRoomReq) == true) goto L8;
        return false;
    L8:
        ShareRoomReq r6 = (ShareRoomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L15;
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.anchor_uid;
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
        r0.room_id = this.room_id;
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
