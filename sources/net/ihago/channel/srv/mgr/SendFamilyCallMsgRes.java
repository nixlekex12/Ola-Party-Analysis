package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.IMMsgItem;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendFamilyCallMsgRes extends AndroidMessage<SendFamilyCallMsgRes, Builder> {
    public static final ProtoAdapter<SendFamilyCallMsgRes> ADAPTER = null;
    public static final Parcelable.Creator<SendFamilyCallMsgRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.IMMsgItem#ADAPTER", tag = 10)
    public final IMMsgItem msg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<SendFamilyCallMsgRes, Builder> {
        public IMMsgItem msg;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendFamilyCallMsgRes build() {
            return new SendFamilyCallMsgRes(this.result, this.msg, super.buildUnknownFields());
        }

        public Builder msg(IMMsgItem r1) {
            this.msg = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendFamilyCallMsgRes> r0 = ProtoAdapter.newMessageAdapter(SendFamilyCallMsgRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SendFamilyCallMsgRes(Result r2, IMMsgItem r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SendFamilyCallMsgRes(Result r2, IMMsgItem r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.msg = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendFamilyCallMsgRes) == true) goto L8;
        return false;
    L8:
        SendFamilyCallMsgRes r6 = (SendFamilyCallMsgRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.msg, r6.msg) == false) goto L15;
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
        int r5 = (r1 + r4) * 37;
        IMMsgItem r6 = this.msg;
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
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
