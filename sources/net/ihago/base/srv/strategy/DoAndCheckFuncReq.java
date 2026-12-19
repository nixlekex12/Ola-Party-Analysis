package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DoAndCheckFuncReq extends AndroidMessage<DoAndCheckFuncReq, Builder> {
    public static final ProtoAdapter<DoAndCheckFuncReq> ADAPTER = null;
    public static final Parcelable.Creator<DoAndCheckFuncReq> CREATOR = null;
    public static final String DEFAULT_EXTMSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String extMsg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<DoAndCheckFuncReq, Builder> {
        public List<String> cids;
        public String extMsg;
        public List<Long> uids;

        public Builder() {
            this.cids = Internal.newMutableList();
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DoAndCheckFuncReq build() {
            return new DoAndCheckFuncReq(this.cids, this.uids, this.extMsg, super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder extMsg(String r1) {
            this.extMsg = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DoAndCheckFuncReq> r0 = ProtoAdapter.newMessageAdapter(DoAndCheckFuncReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public DoAndCheckFuncReq(List<String> r2, List<Long> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DoAndCheckFuncReq(List<String> r2, List<Long> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cids = Internal.immutableCopyOf("cids", r2);
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.extMsg = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DoAndCheckFuncReq) == true) goto L8;
        return false;
    L8:
        DoAndCheckFuncReq r6 = (DoAndCheckFuncReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.cids.equals(r6.cids) == false) goto L17;
        if (this.uids.equals(r6.uids) == false) goto L17;
        if (Internal.equals(this.extMsg, r6.extMsg) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((((unknownFields().hashCode() * 37) + this.cids.hashCode()) * 37) + this.uids.hashCode()) * 37;
        String r2 = this.extMsg;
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
        r0.cids = Internal.copyOf(this.cids);
        r0.uids = Internal.copyOf(this.uids);
        r0.extMsg = this.extMsg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
