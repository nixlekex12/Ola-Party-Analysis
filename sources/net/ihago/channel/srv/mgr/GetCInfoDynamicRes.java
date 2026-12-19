package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCInfoDynamicRes extends AndroidMessage<GetCInfoDynamicRes, Builder> {
    public static final ProtoAdapter<GetCInfoDynamicRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCInfoDynamicRes> CREATOR = null;
    public static final Integer DEFAULT_ONLINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer online;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetCInfoDynamicRes, Builder> {
        public CInfo cinfo;
        public int online;
        public Result result;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCInfoDynamicRes build() {
            return new GetCInfoDynamicRes(this.result, this.cinfo, Integer.valueOf(this.online), this.uids, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder online(Integer r1) {
            this.online = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCInfoDynamicRes> r0 = ProtoAdapter.newMessageAdapter(GetCInfoDynamicRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINE = 0;
    }

    public GetCInfoDynamicRes(Result r7, CInfo r8, Integer r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCInfoDynamicRes(Result r2, CInfo r3, Integer r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.cinfo = r3;
        this.online = r4;
        this.uids = Internal.immutableCopyOf("uids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCInfoDynamicRes) == true) goto L8;
        return false;
    L8:
        GetCInfoDynamicRes r6 = (GetCInfoDynamicRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L19;
        if (Internal.equals(this.online, r6.online) == false) goto L19;
        if (this.uids.equals(r6.uids) == false) goto L19;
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
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.online;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.uids.hashCode();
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
        r0.cinfo = this.cinfo;
        r0.online = this.online.intValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
