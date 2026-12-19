package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCInfoDynamicReq extends AndroidMessage<GetCInfoDynamicReq, Builder> {
    public static final ProtoAdapter<GetCInfoDynamicReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCInfoDynamicReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_GET_ONLINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean get_online;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 2)
    public final CInfo selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetCInfoDynamicReq, Builder> {
        public String cid;
        public boolean get_online;
        public CInfo selector;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCInfoDynamicReq build() {
            return new GetCInfoDynamicReq(this.cid, this.selector, Boolean.valueOf(this.get_online), this.uids, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder get_online(Boolean r1) {
            this.get_online = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCInfoDynamicReq> r0 = ProtoAdapter.newMessageAdapter(GetCInfoDynamicReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GET_ONLINE = Boolean.FALSE;
    }

    public GetCInfoDynamicReq(String r7, CInfo r8, Boolean r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCInfoDynamicReq(String r2, CInfo r3, Boolean r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.selector = r3;
        this.get_online = r4;
        this.uids = Internal.immutableCopyOf("uids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCInfoDynamicReq) == true) goto L8;
        return false;
    L8:
        GetCInfoDynamicReq r6 = (GetCInfoDynamicReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.selector, r6.selector) == false) goto L19;
        if (Internal.equals(this.get_online, r6.get_online) == false) goto L19;
        if (this.uids.equals(r6.uids) == false) goto L19;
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
        CInfo r6 = this.selector;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.get_online;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.uids.hashCode();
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
        r0.selector = this.selector;
        r0.get_online = this.get_online.booleanValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
