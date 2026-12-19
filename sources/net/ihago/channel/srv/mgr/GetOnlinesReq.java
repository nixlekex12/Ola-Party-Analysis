package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetOnlinesReq extends AndroidMessage<GetOnlinesReq, Builder> {
    public static final ProtoAdapter<GetOnlinesReq> ADAPTER = null;
    public static final Parcelable.Creator<GetOnlinesReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_ONLY_HUMAN_UIDS = null;
    public static final Boolean DEFAULT_ONLY_POTENTIAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean only_human_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean only_potential;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    public static final class Builder extends Message.Builder<GetOnlinesReq, Builder> {
        public String cid;
        public boolean only_human_uids;
        public boolean only_potential;
        public Page page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetOnlinesReq build() {
            return new GetOnlinesReq(this.cid, this.page, Boolean.valueOf(this.only_potential), Boolean.valueOf(this.only_human_uids), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder only_human_uids(Boolean r1) {
            this.only_human_uids = r1.booleanValue();
            return this;
        }

        public Builder only_potential(Boolean r1) {
            this.only_potential = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetOnlinesReq> r0 = ProtoAdapter.newMessageAdapter(GetOnlinesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLY_POTENTIAL = r1;
        DEFAULT_ONLY_HUMAN_UIDS = r1;
    }

    public GetOnlinesReq(String r7, Page r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetOnlinesReq(String r2, Page r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.page = r3;
        this.only_potential = r4;
        this.only_human_uids = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetOnlinesReq) == true) goto L8;
        return false;
    L8:
        GetOnlinesReq r6 = (GetOnlinesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.only_potential, r6.only_potential) == false) goto L19;
        if (Internal.equals(this.only_human_uids, r6.only_human_uids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Boolean r9 = this.only_potential;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.only_human_uids;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.only_potential = this.only_potential.booleanValue();
        r0.only_human_uids = this.only_human_uids.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
