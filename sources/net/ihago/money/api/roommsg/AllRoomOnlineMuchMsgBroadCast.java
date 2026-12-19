package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AllRoomOnlineMuchMsgBroadCast extends AndroidMessage<AllRoomOnlineMuchMsgBroadCast, Builder> {
    public static final ProtoAdapter<AllRoomOnlineMuchMsgBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<AllRoomOnlineMuchMsgBroadCast> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.roommsg.MuchMsgItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MuchMsgItem> items;

    public static final class Builder extends Message.Builder<AllRoomOnlineMuchMsgBroadCast, Builder> {
        public List<MuchMsgItem> items;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AllRoomOnlineMuchMsgBroadCast build() {
            return new AllRoomOnlineMuchMsgBroadCast(this.items, super.buildUnknownFields());
        }

        public Builder items(List<MuchMsgItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AllRoomOnlineMuchMsgBroadCast> r0 = ProtoAdapter.newMessageAdapter(AllRoomOnlineMuchMsgBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AllRoomOnlineMuchMsgBroadCast(List<MuchMsgItem> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AllRoomOnlineMuchMsgBroadCast(List<MuchMsgItem> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.items = Internal.immutableCopyOf("items", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AllRoomOnlineMuchMsgBroadCast) == true) goto L8;
        return false;
    L8:
        AllRoomOnlineMuchMsgBroadCast r6 = (AllRoomOnlineMuchMsgBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.items.equals(r6.items) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.items.hashCode();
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
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
