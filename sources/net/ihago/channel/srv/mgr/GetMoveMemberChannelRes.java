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
public final class GetMoveMemberChannelRes extends AndroidMessage<GetMoveMemberChannelRes, Builder> {
    public static final ProtoAdapter<GetMoveMemberChannelRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMoveMemberChannelRes> CREATOR = null;
    public static final Boolean DEFAULT_SILENT_UPGRADE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CInfo> cinfos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> member_count;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean silent_upgrade;

    public static final class Builder extends Message.Builder<GetMoveMemberChannelRes, Builder> {
        public List<CInfo> cinfos;
        public List<Integer> member_count;
        public Result result;
        public boolean silent_upgrade;

        public Builder() {
            this.cinfos = Internal.newMutableList();
            this.member_count = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMoveMemberChannelRes build() {
            return new GetMoveMemberChannelRes(this.result, this.cinfos, this.member_count, Boolean.valueOf(this.silent_upgrade), super.buildUnknownFields());
        }

        public Builder cinfos(List<CInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cinfos = r1;
            return this;
        }

        public Builder member_count(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_count = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder silent_upgrade(Boolean r1) {
            this.silent_upgrade = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMoveMemberChannelRes> r0 = ProtoAdapter.newMessageAdapter(GetMoveMemberChannelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SILENT_UPGRADE = Boolean.FALSE;
    }

    public GetMoveMemberChannelRes(Result r7, List<CInfo> r8, List<Integer> r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetMoveMemberChannelRes(Result r2, List<CInfo> r3, List<Integer> r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.cinfos = Internal.immutableCopyOf("cinfos", r3);
        this.member_count = Internal.immutableCopyOf("member_count", r4);
        this.silent_upgrade = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMoveMemberChannelRes) == true) goto L8;
        return false;
    L8:
        GetMoveMemberChannelRes r6 = (GetMoveMemberChannelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.cinfos.equals(r6.cinfos) == false) goto L19;
        if (this.member_count.equals(r6.member_count) == false) goto L19;
        if (Internal.equals(this.silent_upgrade, r6.silent_upgrade) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.cinfos.hashCode()) * 37) + this.member_count.hashCode()) * 37;
        Boolean r6 = this.silent_upgrade;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.cinfos = Internal.copyOf(this.cinfos);
        r0.member_count = Internal.copyOf(this.member_count);
        r0.silent_upgrade = this.silent_upgrade.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
