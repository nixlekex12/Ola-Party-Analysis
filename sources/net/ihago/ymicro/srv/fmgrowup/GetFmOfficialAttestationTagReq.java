package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFmOfficialAttestationTagReq extends AndroidMessage<GetFmOfficialAttestationTagReq, Builder> {
    public static final ProtoAdapter<GetFmOfficialAttestationTagReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFmOfficialAttestationTagReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> attestation_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    public static final class Builder extends Message.Builder<GetFmOfficialAttestationTagReq, Builder> {
        public List<Integer> attestation_types;
        public String cid;

        public Builder() {
            this.attestation_types = Internal.newMutableList();
        }

        public Builder attestation_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.attestation_types = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFmOfficialAttestationTagReq build() {
            return new GetFmOfficialAttestationTagReq(this.cid, this.attestation_types, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFmOfficialAttestationTagReq> r0 = ProtoAdapter.newMessageAdapter(GetFmOfficialAttestationTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFmOfficialAttestationTagReq(String r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetFmOfficialAttestationTagReq(String r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.attestation_types = Internal.immutableCopyOf("attestation_types", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFmOfficialAttestationTagReq) == true) goto L8;
        return false;
    L8:
        GetFmOfficialAttestationTagReq r6 = (GetFmOfficialAttestationTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (this.attestation_types.equals(r6.attestation_types) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.attestation_types.hashCode();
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
        r0.cid = this.cid;
        r0.attestation_types = Internal.copyOf(this.attestation_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
