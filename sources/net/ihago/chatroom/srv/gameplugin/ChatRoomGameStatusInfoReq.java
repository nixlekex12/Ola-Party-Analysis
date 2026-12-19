package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChatRoomGameStatusInfoReq extends AndroidMessage<ChatRoomGameStatusInfoReq, Builder> {
    public static final ProtoAdapter<ChatRoomGameStatusInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<ChatRoomGameStatusInfoReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> cids;

    public static final class Builder extends Message.Builder<ChatRoomGameStatusInfoReq, Builder> {
        public String cid;
        public List<String> cids;

        public Builder() {
            this.cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatRoomGameStatusInfoReq build() {
            return new ChatRoomGameStatusInfoReq(this.cid, this.cids, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChatRoomGameStatusInfoReq> r0 = ProtoAdapter.newMessageAdapter(ChatRoomGameStatusInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChatRoomGameStatusInfoReq(String r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ChatRoomGameStatusInfoReq(String r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.cids = Internal.immutableCopyOf("cids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatRoomGameStatusInfoReq) == true) goto L8;
        return false;
    L8:
        ChatRoomGameStatusInfoReq r6 = (ChatRoomGameStatusInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (this.cids.equals(r6.cids) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.cids.hashCode();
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
        r0.cids = Internal.copyOf(this.cids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
