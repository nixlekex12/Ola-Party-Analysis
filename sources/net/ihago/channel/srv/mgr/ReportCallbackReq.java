package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportCallbackReq extends AndroidMessage<ReportCallbackReq, Builder> {
    public static final ProtoAdapter<ReportCallbackReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportCallbackReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_PUNISH_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BgiCallback#ADAPTER", tag = 3)
    public final BgiCallback bgi_call_back;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long punish_uid;

    public static final class Builder extends Message.Builder<ReportCallbackReq, Builder> {
        public BgiCallback bgi_call_back;
        public String cid;
        public long punish_uid;

        public Builder() {
        }

        public Builder bgi_call_back(BgiCallback r1) {
            this.bgi_call_back = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportCallbackReq build() {
            return new ReportCallbackReq(this.cid, Long.valueOf(this.punish_uid), this.bgi_call_back, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder punish_uid(Long r3) {
            this.punish_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportCallbackReq> r0 = ProtoAdapter.newMessageAdapter(ReportCallbackReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PUNISH_UID = 0L;
    }

    public ReportCallbackReq(String r2, Long r3, BgiCallback r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ReportCallbackReq(String r2, Long r3, BgiCallback r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cid = r2;
        this.punish_uid = r3;
        this.bgi_call_back = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportCallbackReq) == true) goto L8;
        return false;
    L8:
        ReportCallbackReq r6 = (ReportCallbackReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.punish_uid, r6.punish_uid) == false) goto L17;
        if (Internal.equals(this.bgi_call_back, r6.bgi_call_back) == false) goto L17;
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
        Long r6 = this.punish_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BgiCallback r9 = this.bgi_call_back;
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
        r0.cid = this.cid;
        r0.punish_uid = this.punish_uid.longValue();
        r0.bgi_call_back = this.bgi_call_back;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
