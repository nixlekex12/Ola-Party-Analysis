package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomActsReq extends AndroidMessage<GetRoomActsReq, Builder> {
    public static final ProtoAdapter<GetRoomActsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomActsReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_RET_CHANNEL_ROLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ret_channel_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> status;

    public static final class Builder extends Message.Builder<GetRoomActsReq, Builder> {
        public String cid;
        public Page page;
        public boolean ret_channel_role;
        public List<Integer> status;

        public Builder() {
            this.status = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomActsReq build() {
            return new GetRoomActsReq(this.page, this.cid, this.status, Boolean.valueOf(this.ret_channel_role), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder ret_channel_role(Boolean r1) {
            this.ret_channel_role = r1.booleanValue();
            return this;
        }

        public Builder status(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.status = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomActsReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomActsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET_CHANNEL_ROLE = Boolean.FALSE;
    }

    public GetRoomActsReq(Page r7, String r8, List<Integer> r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRoomActsReq(Page r2, String r3, List<Integer> r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.page = r2;
        this.cid = r3;
        this.status = Internal.immutableCopyOf("status", r4);
        this.ret_channel_role = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomActsReq) == true) goto L8;
        return false;
    L8:
        GetRoomActsReq r6 = (GetRoomActsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (this.status.equals(r6.status) == false) goto L19;
        if (Internal.equals(this.ret_channel_role, r6.ret_channel_role) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.status.hashCode()) * 37;
        Boolean r9 = this.ret_channel_role;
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
        r0.page = this.page;
        r0.cid = this.cid;
        r0.status = Internal.copyOf(this.status);
        r0.ret_channel_role = this.ret_channel_role.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
