package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMemberConfigRes extends AndroidMessage<GetMemberConfigRes, Builder> {
    public static final ProtoAdapter<GetMemberConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberConfigRes> CREATOR = null;
    public static final Long DEFAULT_SEND_VIDEO_LIMIT_DAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 10)
    public final ChannelMember members;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long send_video_limit_day;

    public static final class Builder extends Message.Builder<GetMemberConfigRes, Builder> {
        public ChannelMember members;
        public Result result;
        public long send_video_limit_day;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberConfigRes build() {
            return new GetMemberConfigRes(this.result, this.members, Long.valueOf(this.send_video_limit_day), super.buildUnknownFields());
        }

        public Builder members(ChannelMember r1) {
            this.members = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder send_video_limit_day(Long r3) {
            this.send_video_limit_day = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetMemberConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEND_VIDEO_LIMIT_DAY = 0L;
    }

    public GetMemberConfigRes(Result r2, ChannelMember r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMemberConfigRes(Result r2, ChannelMember r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.members = r3;
        this.send_video_limit_day = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberConfigRes) == true) goto L8;
        return false;
    L8:
        GetMemberConfigRes r6 = (GetMemberConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.members, r6.members) == false) goto L17;
        if (Internal.equals(this.send_video_limit_day, r6.send_video_limit_day) == false) goto L17;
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
        ChannelMember r6 = this.members;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.send_video_limit_day;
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
        r0.members = this.members;
        r0.send_video_limit_day = this.send_video_limit_day.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
