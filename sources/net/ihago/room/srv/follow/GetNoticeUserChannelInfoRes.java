package net.ihago.room.srv.follow;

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
public final class GetNoticeUserChannelInfoRes extends AndroidMessage<GetNoticeUserChannelInfoRes, Builder> {
    public static final ProtoAdapter<GetNoticeUserChannelInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetNoticeUserChannelInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.NoticeChannelInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<NoticeChannelInfo> list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    public static final class Builder extends Message.Builder<GetNoticeUserChannelInfoRes, Builder> {
        public List<NoticeChannelInfo> list;
        public Result res;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNoticeUserChannelInfoRes build() {
            return new GetNoticeUserChannelInfoRes(this.res, this.list, super.buildUnknownFields());
        }

        public Builder list(List<NoticeChannelInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetNoticeUserChannelInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetNoticeUserChannelInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetNoticeUserChannelInfoRes(Result r2, List<NoticeChannelInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetNoticeUserChannelInfoRes(Result r2, List<NoticeChannelInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.res = r2;
        this.list = Internal.immutableCopyOf("list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNoticeUserChannelInfoRes) == true) goto L8;
        return false;
    L8:
        GetNoticeUserChannelInfoRes r6 = (GetNoticeUserChannelInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L15;
        if (this.list.equals(r6.list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.list.hashCode();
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
        r0.res = this.res;
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
