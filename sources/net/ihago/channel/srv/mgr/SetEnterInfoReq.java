package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetEnterInfoReq extends AndroidMessage<SetEnterInfoReq, Builder> {
    public static final ProtoAdapter<SetEnterInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<SetEnterInfoReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_DEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean del;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TransEnterInfo#ADAPTER", tag = 3)
    public final TransEnterInfo info;

    public static final class Builder extends Message.Builder<SetEnterInfoReq, Builder> {
        public String cid;
        public boolean del;
        public TransEnterInfo info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetEnterInfoReq build() {
            return new SetEnterInfoReq(Boolean.valueOf(this.del), this.cid, this.info, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder del(Boolean r1) {
            this.del = r1.booleanValue();
            return this;
        }

        public Builder info(TransEnterInfo r1) {
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetEnterInfoReq> r0 = ProtoAdapter.newMessageAdapter(SetEnterInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DEL = Boolean.FALSE;
    }

    public SetEnterInfoReq(Boolean r2, String r3, TransEnterInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SetEnterInfoReq(Boolean r2, String r3, TransEnterInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.del = r2;
        this.cid = r3;
        this.info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetEnterInfoReq) == true) goto L8;
        return false;
    L8:
        SetEnterInfoReq r6 = (SetEnterInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.del, r6.del) == false) goto L17;
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.del;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        TransEnterInfo r9 = this.info;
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
        r0.del = this.del.booleanValue();
        r0.cid = this.cid;
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
