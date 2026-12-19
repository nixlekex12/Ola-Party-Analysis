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
public final class GetTabChannelsRes extends AndroidMessage<GetTabChannelsRes, Builder> {
    public static final ProtoAdapter<GetTabChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabChannelsRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.room.api.rrec.V5SortItem#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<V5SortItem> Items;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long offset;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String token;

    public static final class Builder extends Message.Builder<GetTabChannelsRes, Builder> {
        public List<V5SortItem> Items;
        public List<RoomTabItem> channels;
        public boolean has_more;
        public long offset;
        public Result result;
        public String token;

        public Builder() {
            this.channels = Internal.newMutableList();
            this.Items = Internal.newMutableList();
        }

        public Builder Items(List<V5SortItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.Items = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabChannelsRes build() {
            return new GetTabChannelsRes(this.result, this.channels, Long.valueOf(this.offset), Boolean.valueOf(this.has_more), this.token, this.Items, super.buildUnknownFields());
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

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabChannelsRes> r0 = ProtoAdapter.newMessageAdapter(GetTabChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0L;
        DEFAULT_HAS_MORE = Boolean.FALSE;
    }

    public GetTabChannelsRes(Result r9, List<RoomTabItem> r10, Long r11, Boolean r12, String r13, List<V5SortItem> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTabChannelsRes(Result r2, List<RoomTabItem> r3, Long r4, Boolean r5, String r6, List<V5SortItem> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.channels = Internal.immutableCopyOf("channels", r3);
        this.offset = r4;
        this.has_more = r5;
        this.token = r6;
        this.Items = Internal.immutableCopyOf("Items", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabChannelsRes) == true) goto L8;
        return false;
    L8:
        GetTabChannelsRes r6 = (GetTabChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.channels.equals(r6.channels) == false) goto L23;
        if (Internal.equals(this.offset, r6.offset) == false) goto L23;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L23;
        if (Internal.equals(this.token, r6.token) == false) goto L23;
        if (this.Items.equals(r6.Items) == false) goto L23;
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
        String r12 = this.token;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.Items.hashCode();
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
        r0.token = this.token;
        r0.Items = Internal.copyOf(this.Items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
