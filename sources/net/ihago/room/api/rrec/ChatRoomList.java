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
public final class ChatRoomList extends AndroidMessage<ChatRoomList, Builder> {
    public static final ProtoAdapter<ChatRoomList> ADAPTER = null;
    public static final Parcelable.Creator<ChatRoomList> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomTabItem> chs;

    public static final class Builder extends Message.Builder<ChatRoomList, Builder> {
        public List<RoomTabItem> chs;

        public Builder() {
            this.chs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatRoomList build() {
            return new ChatRoomList(this.chs, super.buildUnknownFields());
        }

        public Builder chs(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.chs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChatRoomList> r0 = ProtoAdapter.newMessageAdapter(ChatRoomList.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChatRoomList(List<RoomTabItem> r2) {
        this(r2, ByteString.EMPTY);
    }

    public ChatRoomList(List<RoomTabItem> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.chs = Internal.immutableCopyOf("chs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatRoomList) == true) goto L8;
        return false;
    L8:
        ChatRoomList r6 = (ChatRoomList) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.chs.equals(r6.chs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.chs.hashCode();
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
        r0.chs = Internal.copyOf(this.chs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
