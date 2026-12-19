package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAdminCpInfosReq extends AndroidMessage<GetAdminCpInfosReq, Builder> {
    public static final ProtoAdapter<GetAdminCpInfosReq> ADAPTER = null;
    public static final Parcelable.Creator<GetAdminCpInfosReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.couples.AdminCpInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<AdminCpInfo> req_cps;

    public static final class Builder extends Message.Builder<GetAdminCpInfosReq, Builder> {
        public List<AdminCpInfo> req_cps;

        public Builder() {
            this.req_cps = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAdminCpInfosReq build() {
            return new GetAdminCpInfosReq(this.req_cps, super.buildUnknownFields());
        }

        public Builder req_cps(List<AdminCpInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.req_cps = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAdminCpInfosReq> r0 = ProtoAdapter.newMessageAdapter(GetAdminCpInfosReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAdminCpInfosReq(List<AdminCpInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetAdminCpInfosReq(List<AdminCpInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.req_cps = Internal.immutableCopyOf("req_cps", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAdminCpInfosReq) == true) goto L8;
        return false;
    L8:
        GetAdminCpInfosReq r6 = (GetAdminCpInfosReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.req_cps.equals(r6.req_cps) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.req_cps.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.req_cps = Internal.copyOf(this.req_cps);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
