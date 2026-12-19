package net.ihago.recommend.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabFamilyReq extends AndroidMessage<GetTabFamilyReq, Builder> {
    public static final ProtoAdapter<GetTabFamilyReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTabFamilyReq> CREATOR = null;
    public static final Integer DEFAULT_TID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tid;

    public static final class Builder extends Message.Builder<GetTabFamilyReq, Builder> {
        public Page page;
        public int tid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabFamilyReq build() {
            return new GetTabFamilyReq(Integer.valueOf(this.tid), this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder tid(Integer r1) {
            this.tid = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabFamilyReq> r0 = ProtoAdapter.newMessageAdapter(GetTabFamilyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0;
    }

    public GetTabFamilyReq(Integer r2, Page r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTabFamilyReq(Integer r2, Page r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tid = r2;
        this.page = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabFamilyReq) == true) goto L8;
        return false;
    L8:
        GetTabFamilyReq r6 = (GetTabFamilyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L15;
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tid = this.tid.intValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
