package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetMySubAccountsResp extends AndroidMessage<GetMySubAccountsResp, Builder> {
    public static final ProtoAdapter<GetMySubAccountsResp> ADAPTER = null;
    public static final Parcelable.Creator<GetMySubAccountsResp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.subaccount.SubAccountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<SubAccountInfo> infos;

    @WireField(adapter = "net.ihago.base.api.subaccount.SubMember#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<SubMember> members;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMySubAccountsResp, Builder> {
        public List<SubAccountInfo> infos;
        public List<SubMember> members;
        public Result result;

        public Builder() {
            this.members = Internal.newMutableList();
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMySubAccountsResp build() {
            return new GetMySubAccountsResp(this.result, this.members, this.infos, super.buildUnknownFields());
        }

        public Builder infos(List<SubAccountInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder members(List<SubMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMySubAccountsResp> r0 = ProtoAdapter.newMessageAdapter(GetMySubAccountsResp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMySubAccountsResp(Result r2, List<SubMember> r3, List<SubAccountInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMySubAccountsResp(Result r2, List<SubMember> r3, List<SubAccountInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.members = Internal.immutableCopyOf("members", r3);
        this.infos = Internal.immutableCopyOf("infos", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMySubAccountsResp) == true) goto L8;
        return false;
    L8:
        GetMySubAccountsResp r6 = (GetMySubAccountsResp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.members.equals(r6.members) == false) goto L17;
        if (this.infos.equals(r6.infos) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.members.hashCode()) * 37) + this.infos.hashCode();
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
        r0.result = this.result;
        r0.members = Internal.copyOf(this.members);
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
