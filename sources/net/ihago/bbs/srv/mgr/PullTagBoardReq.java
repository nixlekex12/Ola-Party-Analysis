package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullTagBoardReq extends AndroidMessage<PullTagBoardReq, Builder> {
    public static final ProtoAdapter<PullTagBoardReq> ADAPTER = null;
    public static final Parcelable.Creator<PullTagBoardReq> CREATOR = null;
    public static final String DEFAULT_TID = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    public static final class Builder extends Message.Builder<PullTagBoardReq, Builder> {
        public Page page;
        public String tid;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullTagBoardReq build() {
            return new PullTagBoardReq(this.tid, Integer.valueOf(this.type), this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullTagBoardReq> r0 = ProtoAdapter.newMessageAdapter(PullTagBoardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public PullTagBoardReq(String r2, Integer r3, Page r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PullTagBoardReq(String r2, Integer r3, Page r4, ByteString r5) {
        super(ADAPTER, r5);
        this.tid = r2;
        this.type = r3;
        this.page = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullTagBoardReq) == true) goto L8;
        return false;
    L8:
        PullTagBoardReq r6 = (PullTagBoardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L17;
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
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
        r0.tid = this.tid;
        r0.type = this.type.intValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
