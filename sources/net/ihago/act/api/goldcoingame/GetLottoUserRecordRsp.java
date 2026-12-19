package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLottoUserRecordRsp extends AndroidMessage<GetLottoUserRecordRsp, Builder> {
    public static final ProtoAdapter<GetLottoUserRecordRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetLottoUserRecordRsp> CREATOR = null;
    public static final Boolean DEFAULT_HASMORE = null;
    public static final String DEFAULT_SERVER_CONTEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean hasmore;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String server_context;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UserRecordInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserRecordInfo> user_record;

    public static final class Builder extends Message.Builder<GetLottoUserRecordRsp, Builder> {
        public BaseRsp base;
        public boolean hasmore;
        public String server_context;
        public List<UserRecordInfo> user_record;

        public Builder() {
            this.user_record = Internal.newMutableList();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLottoUserRecordRsp build() {
            return new GetLottoUserRecordRsp(this.base, Boolean.valueOf(this.hasmore), this.server_context, this.user_record, super.buildUnknownFields());
        }

        public Builder hasmore(Boolean r1) {
            this.hasmore = r1.booleanValue();
            return this;
        }

        public Builder server_context(String r1) {
            this.server_context = r1;
            return this;
        }

        public Builder user_record(List<UserRecordInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_record = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLottoUserRecordRsp> r0 = ProtoAdapter.newMessageAdapter(GetLottoUserRecordRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HASMORE = Boolean.FALSE;
    }

    public GetLottoUserRecordRsp(BaseRsp r7, Boolean r8, String r9, List<UserRecordInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetLottoUserRecordRsp(BaseRsp r2, Boolean r3, String r4, List<UserRecordInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.hasmore = r3;
        this.server_context = r4;
        this.user_record = Internal.immutableCopyOf("user_record", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLottoUserRecordRsp) == true) goto L8;
        return false;
    L8:
        GetLottoUserRecordRsp r6 = (GetLottoUserRecordRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.hasmore, r6.hasmore) == false) goto L19;
        if (Internal.equals(this.server_context, r6.server_context) == false) goto L19;
        if (this.user_record.equals(r6.user_record) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.hasmore;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.server_context;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.user_record.hashCode();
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
        r0.hasmore = this.hasmore.booleanValue();
        r0.server_context = this.server_context;
        r0.user_record = Internal.copyOf(this.user_record);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
