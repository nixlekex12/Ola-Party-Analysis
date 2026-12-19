package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPartyInfoReq extends AndroidMessage<GetPartyInfoReq, Builder> {
    public static final ProtoAdapter<GetPartyInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyInfoReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_RET_EMPTY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_empty;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, Long> to_front_partys;

    public static final class Builder extends Message.Builder<GetPartyInfoReq, Builder> {
        public String cid;
        public Page page;
        public boolean ret_empty;
        public Map<String, Long> to_front_partys;

        public Builder() {
            this.to_front_partys = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyInfoReq build() {
            return new GetPartyInfoReq(this.cid, this.page, Boolean.valueOf(this.ret_empty), this.to_front_partys, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder ret_empty(Boolean r1) {
            this.ret_empty = r1.booleanValue();
            return this;
        }

        public Builder to_front_partys(Map<String, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.to_front_partys = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetPartyInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET_EMPTY = Boolean.FALSE;
    }

    public GetPartyInfoReq(String r7, Page r8, Boolean r9, Map<String, Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPartyInfoReq(String r2, Page r3, Boolean r4, Map<String, Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.page = r3;
        this.ret_empty = r4;
        this.to_front_partys = Internal.immutableCopyOf("to_front_partys", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyInfoReq) == true) goto L8;
        return false;
    L8:
        GetPartyInfoReq r6 = (GetPartyInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.ret_empty, r6.ret_empty) == false) goto L19;
        if (this.to_front_partys.equals(r6.to_front_partys) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ret_empty;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.to_front_partys.hashCode();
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
        r0.cid = this.cid;
        r0.page = this.page;
        r0.ret_empty = this.ret_empty.booleanValue();
        r0.to_front_partys = Internal.copyOf(this.to_front_partys);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
