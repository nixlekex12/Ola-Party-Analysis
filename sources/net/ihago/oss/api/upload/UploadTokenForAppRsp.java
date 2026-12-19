package net.ihago.oss.api.upload;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadTokenForAppRsp extends AndroidMessage<UploadTokenForAppRsp, Builder> {
    public static final ProtoAdapter<UploadTokenForAppRsp> ADAPTER = null;
    public static final Parcelable.Creator<UploadTokenForAppRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.oss.api.upload.TokenInfo#ADAPTER", tag = 4)
    public final TokenInfo backup_token_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.oss.api.upload.TokenInfo#ADAPTER", tag = 3)
    public final TokenInfo token_info;

    public static final class Builder extends Message.Builder<UploadTokenForAppRsp, Builder> {
        public TokenInfo backup_token_info;
        public Result result;
        public TokenInfo token_info;

        public Builder() {
        }

        public Builder backup_token_info(TokenInfo r1) {
            this.backup_token_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UploadTokenForAppRsp build() {
            return new UploadTokenForAppRsp(this.result, this.token_info, this.backup_token_info, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder token_info(TokenInfo r1) {
            this.token_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UploadTokenForAppRsp> r0 = ProtoAdapter.newMessageAdapter(UploadTokenForAppRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UploadTokenForAppRsp(Result r2, TokenInfo r3, TokenInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UploadTokenForAppRsp(Result r2, TokenInfo r3, TokenInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.token_info = r3;
        this.backup_token_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadTokenForAppRsp) == true) goto L8;
        return false;
    L8:
        UploadTokenForAppRsp r6 = (UploadTokenForAppRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.token_info, r6.token_info) == false) goto L17;
        if (Internal.equals(this.backup_token_info, r6.backup_token_info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        TokenInfo r6 = this.token_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        TokenInfo r9 = this.backup_token_info;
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
        r0.result = this.result;
        r0.token_info = this.token_info;
        r0.backup_token_info = this.backup_token_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
