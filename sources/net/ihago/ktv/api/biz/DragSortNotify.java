package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DragSortNotify extends AndroidMessage<DragSortNotify, Builder> {
    public static final ProtoAdapter<DragSortNotify> ADAPTER = null;
    public static final Parcelable.Creator<DragSortNotify> CREATOR = null;
    public static final Long DEFAULT_OPT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long opt_uid;

    @WireField(adapter = "net.ihago.ktv.api.biz.GetRoomKaraokeInfoRsp#ADAPTER", tag = 1)
    public final GetRoomKaraokeInfoRsp room_info;

    public static final class Builder extends Message.Builder<DragSortNotify, Builder> {
        public long opt_uid;
        public GetRoomKaraokeInfoRsp room_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DragSortNotify build() {
            return new DragSortNotify(this.room_info, Long.valueOf(this.opt_uid), super.buildUnknownFields());
        }

        public Builder opt_uid(Long r3) {
            this.opt_uid = r3.longValue();
            return this;
        }

        public Builder room_info(GetRoomKaraokeInfoRsp r1) {
            this.room_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DragSortNotify> r0 = ProtoAdapter.newMessageAdapter(DragSortNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPT_UID = 0L;
    }

    public DragSortNotify(GetRoomKaraokeInfoRsp r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public DragSortNotify(GetRoomKaraokeInfoRsp r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.room_info = r2;
        this.opt_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DragSortNotify) == true) goto L8;
        return false;
    L8:
        DragSortNotify r6 = (DragSortNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.room_info, r6.room_info) == false) goto L15;
        if (Internal.equals(this.opt_uid, r6.opt_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        GetRoomKaraokeInfoRsp r2 = this.room_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.opt_uid;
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
        r0.room_info = this.room_info;
        r0.opt_uid = this.opt_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
