package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBadgesAttachedRsp extends AndroidMessage<GetBadgesAttachedRsp, Builder> {
    public static final ProtoAdapter<GetBadgesAttachedRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetBadgesAttachedRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.Badge#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, Badge> data;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetBadgesAttachedRsp, Builder> {
        public Map<Long, Badge> data;
        public Result result;

        public Builder() {
            this.data = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBadgesAttachedRsp build() {
            return new GetBadgesAttachedRsp(this.result, this.data, super.buildUnknownFields());
        }

        public Builder data(Map<Long, Badge> r1) {
            Internal.checkElementsNotNull(r1);
            this.data = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBadgesAttachedRsp> r0 = ProtoAdapter.newMessageAdapter(GetBadgesAttachedRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBadgesAttachedRsp(Result r2, Map<Long, Badge> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetBadgesAttachedRsp(Result r2, Map<Long, Badge> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.data = Internal.immutableCopyOf(RemoteMessageConst.DATA, r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBadgesAttachedRsp) == true) goto L8;
        return false;
    L8:
        GetBadgesAttachedRsp r6 = (GetBadgesAttachedRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.data.equals(r6.data) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.data.hashCode();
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
        r0.data = Internal.copyOf(this.data);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
