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
public final class GetLiveRoomMiddleInfosReq extends AndroidMessage<GetLiveRoomMiddleInfosReq, Builder> {
    public static final ProtoAdapter<GetLiveRoomMiddleInfosReq> ADAPTER = null;
    public static final Parcelable.Creator<GetLiveRoomMiddleInfosReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> cids;

    public static final class Builder extends Message.Builder<GetLiveRoomMiddleInfosReq, Builder> {
        public List<String> cids;

        public Builder() {
            this.cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLiveRoomMiddleInfosReq build() {
            return new GetLiveRoomMiddleInfosReq(this.cids, super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLiveRoomMiddleInfosReq> r0 = ProtoAdapter.newMessageAdapter(GetLiveRoomMiddleInfosReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetLiveRoomMiddleInfosReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetLiveRoomMiddleInfosReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.cids = Internal.immutableCopyOf("cids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLiveRoomMiddleInfosReq) == true) goto L8;
        return false;
    L8:
        GetLiveRoomMiddleInfosReq r6 = (GetLiveRoomMiddleInfosReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.cids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cids = Internal.copyOf(this.cids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
