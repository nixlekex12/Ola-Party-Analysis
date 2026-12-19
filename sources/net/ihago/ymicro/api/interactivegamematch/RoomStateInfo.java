package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomStateInfo extends AndroidMessage<RoomStateInfo, Builder> {
    public static final ProtoAdapter<RoomStateInfo> ADAPTER = null;
    public static final Parcelable.Creator<RoomStateInfo> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_STATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer state;

    public static final class Builder extends Message.Builder<RoomStateInfo, Builder> {
        public long anchor_uid;
        public String cid;
        public int state;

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
        public RoomStateInfo build() {
            return new RoomStateInfo(Long.valueOf(this.anchor_uid), this.cid, Integer.valueOf(this.state), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder state(Integer r1) {
            this.state = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomStateInfo> r0 = ProtoAdapter.newMessageAdapter(RoomStateInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_STATE = 0;
    }

    public RoomStateInfo(Long r2, String r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RoomStateInfo(Long r2, String r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.anchor_uid = r2;
        this.cid = r3;
        this.state = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomStateInfo) == true) goto L8;
        return false;
    L8:
        RoomStateInfo r6 = (RoomStateInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L17;
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.state, r6.state) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.anchor_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.state;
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
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.cid = this.cid;
        r0.state = this.state.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
