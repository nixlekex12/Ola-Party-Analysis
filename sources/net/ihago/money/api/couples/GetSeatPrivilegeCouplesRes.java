package net.ihago.money.api.couples;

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
public final class GetSeatPrivilegeCouplesRes extends AndroidMessage<GetSeatPrivilegeCouplesRes, Builder> {
    public static final ProtoAdapter<GetSeatPrivilegeCouplesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSeatPrivilegeCouplesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.couples.CpPrivilegeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CpPrivilegeInfo> privilege_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetSeatPrivilegeCouplesRes, Builder> {
        public List<CpPrivilegeInfo> privilege_list;
        public Result result;

        public Builder() {
            this.privilege_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSeatPrivilegeCouplesRes build() {
            return new GetSeatPrivilegeCouplesRes(this.result, this.privilege_list, super.buildUnknownFields());
        }

        public Builder privilege_list(List<CpPrivilegeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.privilege_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSeatPrivilegeCouplesRes> r0 = ProtoAdapter.newMessageAdapter(GetSeatPrivilegeCouplesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSeatPrivilegeCouplesRes(Result r2, List<CpPrivilegeInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetSeatPrivilegeCouplesRes(Result r2, List<CpPrivilegeInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.privilege_list = Internal.immutableCopyOf("privilege_list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSeatPrivilegeCouplesRes) == true) goto L8;
        return false;
    L8:
        GetSeatPrivilegeCouplesRes r6 = (GetSeatPrivilegeCouplesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.privilege_list.equals(r6.privilege_list) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.privilege_list.hashCode();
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
        r0.privilege_list = Internal.copyOf(this.privilege_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
