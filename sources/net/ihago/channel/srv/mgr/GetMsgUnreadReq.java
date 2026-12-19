package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMsgUnreadReq extends AndroidMessage<GetMsgUnreadReq, Builder> {
    public static final ProtoAdapter<GetMsgUnreadReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMsgUnreadReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MsgUnread#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MsgUnread> unread;

    public static final class Builder extends Message.Builder<GetMsgUnreadReq, Builder> {
        public List<MsgUnread> unread;

        public Builder() {
            this.unread = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMsgUnreadReq build() {
            return new GetMsgUnreadReq(this.unread, super.buildUnknownFields());
        }

        public Builder unread(List<MsgUnread> r1) {
            Internal.checkElementsNotNull(r1);
            this.unread = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMsgUnreadReq> r0 = ProtoAdapter.newMessageAdapter(GetMsgUnreadReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMsgUnreadReq(List<MsgUnread> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetMsgUnreadReq(List<MsgUnread> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.unread = Internal.immutableCopyOf("unread", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMsgUnreadReq) == true) goto L8;
        return false;
    L8:
        GetMsgUnreadReq r6 = (GetMsgUnreadReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.unread.equals(r6.unread) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.unread.hashCode();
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
        r0.unread = Internal.copyOf(this.unread);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
