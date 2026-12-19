package net.ihago.base.srv.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ListAddrlistFriendNotRegisterReq extends AndroidMessage<ListAddrlistFriendNotRegisterReq, Builder> {
    public static final ProtoAdapter<ListAddrlistFriendNotRegisterReq> ADAPTER = null;
    public static final Parcelable.Creator<ListAddrlistFriendNotRegisterReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    public static final class Builder extends Message.Builder<ListAddrlistFriendNotRegisterReq, Builder> {
        public Page page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListAddrlistFriendNotRegisterReq build() {
            return new ListAddrlistFriendNotRegisterReq(this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListAddrlistFriendNotRegisterReq> r0 = ProtoAdapter.newMessageAdapter(ListAddrlistFriendNotRegisterReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListAddrlistFriendNotRegisterReq(Page r2) {
        this(r2, ByteString.EMPTY);
    }

    public ListAddrlistFriendNotRegisterReq(Page r2, ByteString r3) {
        super(ADAPTER, r3);
        this.page = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListAddrlistFriendNotRegisterReq) == true) goto L8;
        return false;
    L8:
        ListAddrlistFriendNotRegisterReq r6 = (ListAddrlistFriendNotRegisterReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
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
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
