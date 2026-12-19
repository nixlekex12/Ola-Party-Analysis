package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBanInfoRes extends AndroidMessage<GetBanInfoRes, Builder> {
    public static final ProtoAdapter<GetBanInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBanInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.inform.srv.mgr.BanInfo#ADAPTER", tag = 12)
    public final BanInfo dev_ban_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.inform.srv.mgr.BanInfo#ADAPTER", tag = 11)
    public final BanInfo uid_ban_info;

    public static final class Builder extends Message.Builder<GetBanInfoRes, Builder> {
        public BanInfo dev_ban_info;
        public Result result;
        public BanInfo uid_ban_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBanInfoRes build() {
            return new GetBanInfoRes(this.result, this.uid_ban_info, this.dev_ban_info, super.buildUnknownFields());
        }

        public Builder dev_ban_info(BanInfo r1) {
            this.dev_ban_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uid_ban_info(BanInfo r1) {
            this.uid_ban_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBanInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetBanInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBanInfoRes(Result r2, BanInfo r3, BanInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetBanInfoRes(Result r2, BanInfo r3, BanInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.uid_ban_info = r3;
        this.dev_ban_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBanInfoRes) == true) goto L8;
        return false;
    L8:
        GetBanInfoRes r6 = (GetBanInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.uid_ban_info, r6.uid_ban_info) == false) goto L17;
        if (Internal.equals(this.dev_ban_info, r6.dev_ban_info) == false) goto L17;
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
        BanInfo r6 = this.uid_ban_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BanInfo r9 = this.dev_ban_info;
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
        r0.uid_ban_info = this.uid_ban_info;
        r0.dev_ban_info = this.dev_ban_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
