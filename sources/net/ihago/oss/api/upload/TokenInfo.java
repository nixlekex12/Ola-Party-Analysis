package net.ihago.oss.api.upload;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TokenInfo extends AndroidMessage<TokenInfo, Builder> {
    public static final ProtoAdapter<TokenInfo> ADAPTER = null;
    public static final Parcelable.Creator<TokenInfo> CREATOR = null;
    public static final Integer DEFAULT_TOKEN_INFO_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.oss.api.upload.AliTokenInfo#ADAPTER", tag = 2)
    public final AliTokenInfo ali_token_info;

    @WireField(adapter = "net.ihago.oss.api.upload.GoogleTokenInfo#ADAPTER", tag = 3)
    public final GoogleTokenInfo google_token_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer token_info_type;

    public static final class Builder extends Message.Builder<TokenInfo, Builder> {
        public AliTokenInfo ali_token_info;
        public GoogleTokenInfo google_token_info;
        public int token_info_type;

        public Builder() {
        }

        public Builder ali_token_info(AliTokenInfo r1) {
            this.ali_token_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TokenInfo build() {
            return new TokenInfo(Integer.valueOf(this.token_info_type), this.ali_token_info, this.google_token_info, super.buildUnknownFields());
        }

        public Builder google_token_info(GoogleTokenInfo r1) {
            this.google_token_info = r1;
            return this;
        }

        public Builder token_info_type(Integer r1) {
            this.token_info_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TokenInfo> r0 = ProtoAdapter.newMessageAdapter(TokenInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOKEN_INFO_TYPE = 0;
    }

    public TokenInfo(Integer r2, AliTokenInfo r3, GoogleTokenInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TokenInfo(Integer r2, AliTokenInfo r3, GoogleTokenInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.token_info_type = r2;
        this.ali_token_info = r3;
        this.google_token_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TokenInfo) == true) goto L8;
        return false;
    L8:
        TokenInfo r6 = (TokenInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.token_info_type, r6.token_info_type) == false) goto L17;
        if (Internal.equals(this.ali_token_info, r6.ali_token_info) == false) goto L17;
        if (Internal.equals(this.google_token_info, r6.google_token_info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.token_info_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AliTokenInfo r6 = this.ali_token_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GoogleTokenInfo r9 = this.google_token_info;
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
        r0.token_info_type = this.token_info_type.intValue();
        r0.ali_token_info = this.ali_token_info;
        r0.google_token_info = this.google_token_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
