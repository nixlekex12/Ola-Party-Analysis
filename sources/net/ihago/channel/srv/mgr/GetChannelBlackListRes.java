package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetChannelBlackListRes extends AndroidMessage<GetChannelBlackListRes, Builder> {
    public static final ProtoAdapter<GetChannelBlackListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelBlackListRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserInfo> user_info;

    public static final class Builder extends Message.Builder<GetChannelBlackListRes, Builder> {
        public Page page;
        public Result result;
        public List<UserInfo> user_info;

        public Builder() {
            this.user_info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelBlackListRes build() {
            return new GetChannelBlackListRes(this.result, this.user_info, this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_info(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelBlackListRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelBlackListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetChannelBlackListRes(Result r2, List<UserInfo> r3, Page r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelBlackListRes(Result r2, List<UserInfo> r3, Page r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.user_info = Internal.immutableCopyOf("user_info", r3);
        this.page = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelBlackListRes) == true) goto L8;
        return false;
    L8:
        GetChannelBlackListRes r6 = (GetChannelBlackListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.user_info.equals(r6.user_info) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.user_info.hashCode()) * 37;
        Page r6 = this.page;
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
        r0.user_info = Internal.copyOf(this.user_info);
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
