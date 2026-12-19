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
public final class GetMineCoinLogsRsp extends AndroidMessage<GetMineCoinLogsRsp, Builder> {
    public static final ProtoAdapter<GetMineCoinLogsRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetMineCoinLogsRsp> CREATOR = null;
    public static final Boolean DEFAULT_HASMORE = null;
    public static final String DEFAULT_SERVER_CONTEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean hasmore;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UserCoinLog#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserCoinLog> logs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String server_context;

    public static final class Builder extends Message.Builder<GetMineCoinLogsRsp, Builder> {
        public BaseRsp base;
        public boolean hasmore;
        public List<UserCoinLog> logs;
        public String server_context;

        public Builder() {
            this.logs = Internal.newMutableList();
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
        public GetMineCoinLogsRsp build() {
            return new GetMineCoinLogsRsp(this.base, Boolean.valueOf(this.hasmore), this.logs, this.server_context, super.buildUnknownFields());
        }

        public Builder hasmore(Boolean r1) {
            this.hasmore = r1.booleanValue();
            return this;
        }

        public Builder logs(List<UserCoinLog> r1) {
            Internal.checkElementsNotNull(r1);
            this.logs = r1;
            return this;
        }

        public Builder server_context(String r1) {
            this.server_context = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMineCoinLogsRsp> r0 = ProtoAdapter.newMessageAdapter(GetMineCoinLogsRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HASMORE = Boolean.FALSE;
    }

    public GetMineCoinLogsRsp(BaseRsp r7, Boolean r8, List<UserCoinLog> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetMineCoinLogsRsp(BaseRsp r2, Boolean r3, List<UserCoinLog> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.hasmore = r3;
        this.logs = Internal.immutableCopyOf("logs", r4);
        this.server_context = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMineCoinLogsRsp) == true) goto L8;
        return false;
    L8:
        GetMineCoinLogsRsp r6 = (GetMineCoinLogsRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.hasmore, r6.hasmore) == false) goto L19;
        if (this.logs.equals(r6.logs) == false) goto L19;
        if (Internal.equals(this.server_context, r6.server_context) == false) goto L19;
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
        int r8 = (((r5 + r7) * 37) + this.logs.hashCode()) * 37;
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
        r0.hasmore = this.hasmore.booleanValue();
        r0.logs = Internal.copyOf(this.logs);
        r0.server_context = this.server_context;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
