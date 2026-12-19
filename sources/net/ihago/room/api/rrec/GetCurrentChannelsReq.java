package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCurrentChannelsReq extends AndroidMessage<GetCurrentChannelsReq, Builder> {
    public static final ProtoAdapter<GetCurrentChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCurrentChannelsReq> CREATOR = null;
    public static final Boolean DEFAULT_NEED_ROOM_ITEMS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean need_room_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetCurrentChannelsReq, Builder> {
        public boolean need_room_items;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCurrentChannelsReq build() {
            return new GetCurrentChannelsReq(this.uids, Boolean.valueOf(this.need_room_items), super.buildUnknownFields());
        }

        public Builder need_room_items(Boolean r1) {
            this.need_room_items = r1.booleanValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCurrentChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetCurrentChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEED_ROOM_ITEMS = Boolean.FALSE;
    }

    public GetCurrentChannelsReq(List<Long> r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetCurrentChannelsReq(List<Long> r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.need_room_items = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCurrentChannelsReq) == true) goto L8;
        return false;
    L8:
        GetCurrentChannelsReq r6 = (GetCurrentChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (Internal.equals(this.need_room_items, r6.need_room_items) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Boolean r2 = this.need_room_items;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.need_room_items = this.need_room_items.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
