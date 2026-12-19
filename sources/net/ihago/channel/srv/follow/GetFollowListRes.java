package net.ihago.channel.srv.follow;

import android.os.Parcelable;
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
public final class GetFollowListRes extends AndroidMessage<GetFollowListRes, Builder> {
    public static final ProtoAdapter<GetFollowListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFollowListRes> CREATOR = null;
    public static final Long DEFAULT_CURSOR = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.follow.ChannelFollowInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ChannelFollowInfo> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long cursor;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long total;

    public static final class Builder extends Message.Builder<GetFollowListRes, Builder> {
        public List<ChannelFollowInfo> channels;
        public long cursor;
        public Page page;
        public Result result;
        public long total;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFollowListRes build() {
            return new GetFollowListRes(this.result, this.page, this.channels, Long.valueOf(this.total), Long.valueOf(this.cursor), super.buildUnknownFields());
        }

        public Builder channels(List<ChannelFollowInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder cursor(Long r3) {
            this.cursor = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFollowListRes> r0 = ProtoAdapter.newMessageAdapter(GetFollowListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL = 0L;
        DEFAULT_CURSOR = 0L;
    }

    public GetFollowListRes(Result r8, Page r9, List<ChannelFollowInfo> r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFollowListRes(Result r2, Page r3, List<ChannelFollowInfo> r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.channels = Internal.immutableCopyOf("channels", r4);
        this.total = r5;
        this.cursor = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFollowListRes) == true) goto L8;
        return false;
    L8:
        GetFollowListRes r6 = (GetFollowListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.channels.equals(r6.channels) == false) goto L21;
        if (Internal.equals(this.total, r6.total) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.channels.hashCode()) * 37;
        Long r9 = this.total;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cursor;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.page = this.page;
        r0.channels = Internal.copyOf(this.channels);
        r0.total = this.total.longValue();
        r0.cursor = this.cursor.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
