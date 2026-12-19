package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCInfoListReq extends AndroidMessage<GetCInfoListReq, Builder> {
    public static final ProtoAdapter<GetCInfoListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCInfoListReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_PID = "";
    public static final Boolean DEFAULT_RETURN_ROLES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean return_roles;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 3)
    public final CInfo selector;

    public static final class Builder extends Message.Builder<GetCInfoListReq, Builder> {
        public String cid;
        public String pid;
        public boolean return_roles;
        public CInfo selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCInfoListReq build() {
            return new GetCInfoListReq(this.cid, this.pid, this.selector, Boolean.valueOf(this.return_roles), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder return_roles(Boolean r1) {
            this.return_roles = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCInfoListReq> r0 = ProtoAdapter.newMessageAdapter(GetCInfoListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RETURN_ROLES = Boolean.FALSE;
    }

    public GetCInfoListReq(String r7, String r8, CInfo r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCInfoListReq(String r2, String r3, CInfo r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.pid = r3;
        this.selector = r4;
        this.return_roles = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCInfoListReq) == true) goto L8;
        return false;
    L8:
        GetCInfoListReq r6 = (GetCInfoListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.pid, r6.pid) == false) goto L19;
        if (Internal.equals(this.selector, r6.selector) == false) goto L19;
        if (Internal.equals(this.return_roles, r6.return_roles) == false) goto L19;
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
        String r6 = this.pid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CInfo r9 = this.selector;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.return_roles;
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
        r0.pid = this.pid;
        r0.selector = this.selector;
        r0.return_roles = this.return_roles.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
