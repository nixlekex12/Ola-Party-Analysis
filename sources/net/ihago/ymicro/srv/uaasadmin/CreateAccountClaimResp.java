package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateAccountClaimResp extends AndroidMessage<CreateAccountClaimResp, Builder> {
    public static final ProtoAdapter<CreateAccountClaimResp> ADAPTER = null;
    public static final Parcelable.Creator<CreateAccountClaimResp> CREATOR = null;
    public static final String DEFAULT_CLAIM_NO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String claim_no;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.UploadParam#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UploadParam> upload_params;

    public static final class Builder extends Message.Builder<CreateAccountClaimResp, Builder> {
        public String claim_no;
        public Result result;
        public List<UploadParam> upload_params;

        public Builder() {
            this.upload_params = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateAccountClaimResp build() {
            return new CreateAccountClaimResp(this.result, this.claim_no, this.upload_params, super.buildUnknownFields());
        }

        public Builder claim_no(String r1) {
            this.claim_no = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder upload_params(List<UploadParam> r1) {
            Internal.checkElementsNotNull(r1);
            this.upload_params = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateAccountClaimResp> r0 = ProtoAdapter.newMessageAdapter(CreateAccountClaimResp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CreateAccountClaimResp(Result r2, String r3, List<UploadParam> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CreateAccountClaimResp(Result r2, String r3, List<UploadParam> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.claim_no = r3;
        this.upload_params = Internal.immutableCopyOf("upload_params", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateAccountClaimResp) == true) goto L8;
        return false;
    L8:
        CreateAccountClaimResp r6 = (CreateAccountClaimResp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.claim_no, r6.claim_no) == false) goto L17;
        if (this.upload_params.equals(r6.upload_params) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.claim_no;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.upload_params.hashCode();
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
        r0.result = this.result;
        r0.claim_no = this.claim_no;
        r0.upload_params = Internal.copyOf(this.upload_params);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
