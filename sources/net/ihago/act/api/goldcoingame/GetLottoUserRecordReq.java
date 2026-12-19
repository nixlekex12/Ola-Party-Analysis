package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLottoUserRecordReq extends AndroidMessage<GetLottoUserRecordReq, Builder> {
    public static final ProtoAdapter<GetLottoUserRecordReq> ADAPTER = null;
    public static final Parcelable.Creator<GetLottoUserRecordReq> CREATOR = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final String DEFAULT_SERVER_CONTEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String server_context;

    public static final class Builder extends Message.Builder<GetLottoUserRecordReq, Builder> {
        public BaseReq base;
        public int limit;
        public String server_context;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLottoUserRecordReq build() {
            return new GetLottoUserRecordReq(this.base, Integer.valueOf(this.limit), this.server_context, super.buildUnknownFields());
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder server_context(String r1) {
            this.server_context = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLottoUserRecordReq> r0 = ProtoAdapter.newMessageAdapter(GetLottoUserRecordReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0;
    }

    public GetLottoUserRecordReq(BaseReq r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetLottoUserRecordReq(BaseReq r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.limit = r3;
        this.server_context = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLottoUserRecordReq) == true) goto L8;
        return false;
    L8:
        GetLottoUserRecordReq r6 = (GetLottoUserRecordReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.limit, r6.limit) == false) goto L17;
        if (Internal.equals(this.server_context, r6.server_context) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.server_context;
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
        r0.base = this.base;
        r0.limit = this.limit.intValue();
        r0.server_context = this.server_context;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
