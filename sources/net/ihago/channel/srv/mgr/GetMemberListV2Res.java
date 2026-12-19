package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMemberListV2Res extends AndroidMessage<GetMemberListV2Res, Builder> {
    public static final ProtoAdapter<GetMemberListV2Res> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberListV2Res> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MemberListInfo#ADAPTER", tag = 10)
    public final MemberListInfo cid_info;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MemberListInfo#ADAPTER", tag = 11)
    public final MemberListInfo pid_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMemberListV2Res, Builder> {
        public MemberListInfo cid_info;
        public MemberListInfo pid_info;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberListV2Res build() {
            return new GetMemberListV2Res(this.result, this.cid_info, this.pid_info, super.buildUnknownFields());
        }

        public Builder cid_info(MemberListInfo r1) {
            this.cid_info = r1;
            return this;
        }

        public Builder pid_info(MemberListInfo r1) {
            this.pid_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberListV2Res> r0 = ProtoAdapter.newMessageAdapter(GetMemberListV2Res.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMemberListV2Res(Result r2, MemberListInfo r3, MemberListInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMemberListV2Res(Result r2, MemberListInfo r3, MemberListInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.cid_info = r3;
        this.pid_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberListV2Res) == true) goto L8;
        return false;
    L8:
        GetMemberListV2Res r6 = (GetMemberListV2Res) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.cid_info, r6.cid_info) == false) goto L17;
        if (Internal.equals(this.pid_info, r6.pid_info) == false) goto L17;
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
        MemberListInfo r6 = this.cid_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        MemberListInfo r9 = this.pid_info;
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
        r0.cid_info = this.cid_info;
        r0.pid_info = this.pid_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
