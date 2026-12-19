package net.ihago.room.api.rrec;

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
public final class GetGroupChannelsByTagIDRes extends AndroidMessage<GetGroupChannelsByTagIDRes, Builder> {
    public static final ProtoAdapter<GetGroupChannelsByTagIDRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGroupChannelsByTagIDRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long offset;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long total;

    public static final class Builder extends Message.Builder<GetGroupChannelsByTagIDRes, Builder> {
        public List<RoomTabItem> channels;
        public boolean has_more;
        public long offset;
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
        public GetGroupChannelsByTagIDRes build() {
            return new GetGroupChannelsByTagIDRes(this.result, this.channels, Long.valueOf(this.offset), Boolean.valueOf(this.has_more), Long.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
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
        ProtoAdapter<GetGroupChannelsByTagIDRes> r0 = ProtoAdapter.newMessageAdapter(GetGroupChannelsByTagIDRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0L;
        DEFAULT_HAS_MORE = Boolean.FALSE;
        DEFAULT_TOTAL = 0L;
    }

    public GetGroupChannelsByTagIDRes(Result r8, List<RoomTabItem> r9, Long r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGroupChannelsByTagIDRes(Result r2, List<RoomTabItem> r3, Long r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.channels = Internal.immutableCopyOf("channels", r3);
        this.offset = r4;
        this.has_more = r5;
        this.total = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGroupChannelsByTagIDRes) == true) goto L8;
        return false;
    L8:
        GetGroupChannelsByTagIDRes r6 = (GetGroupChannelsByTagIDRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.channels.equals(r6.channels) == false) goto L21;
        if (Internal.equals(this.offset, r6.offset) == false) goto L21;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L21;
        if (Internal.equals(this.total, r6.total) == false) goto L21;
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
        int r5 = (((r1 + r4) * 37) + this.channels.hashCode()) * 37;
        Long r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.has_more;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total;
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
        r0.channels = Internal.copyOf(this.channels);
        r0.offset = this.offset.longValue();
        r0.has_more = this.has_more.booleanValue();
        r0.total = this.total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
