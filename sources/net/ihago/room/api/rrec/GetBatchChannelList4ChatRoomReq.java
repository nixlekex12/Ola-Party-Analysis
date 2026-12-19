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
public final class GetBatchChannelList4ChatRoomReq extends AndroidMessage<GetBatchChannelList4ChatRoomReq, Builder> {
    public static final ProtoAdapter<GetBatchChannelList4ChatRoomReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBatchChannelList4ChatRoomReq> CREATOR = null;
    public static final Long DEFAULT_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> categorys;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long count;

    public static final class Builder extends Message.Builder<GetBatchChannelList4ChatRoomReq, Builder> {
        public List<Integer> categorys;
        public long count;

        public Builder() {
            this.categorys = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBatchChannelList4ChatRoomReq build() {
            return new GetBatchChannelList4ChatRoomReq(this.categorys, Long.valueOf(this.count), super.buildUnknownFields());
        }

        public Builder categorys(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.categorys = r1;
            return this;
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetBatchChannelList4ChatRoomReq> r0 = ProtoAdapter.newMessageAdapter(GetBatchChannelList4ChatRoomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT = 0L;
    }

    public GetBatchChannelList4ChatRoomReq(List<Integer> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetBatchChannelList4ChatRoomReq(List<Integer> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.categorys = Internal.immutableCopyOf("categorys", r2);
        this.count = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBatchChannelList4ChatRoomReq) == true) goto L8;
        return false;
    L8:
        GetBatchChannelList4ChatRoomReq r6 = (GetBatchChannelList4ChatRoomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.categorys.equals(r6.categorys) == false) goto L15;
        if (Internal.equals(this.count, r6.count) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.categorys.hashCode()) * 37;
        Long r2 = this.count;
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
        r0.categorys = Internal.copyOf(this.categorys);
        r0.count = this.count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
