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
public final class InitChannelsRes extends AndroidMessage<InitChannelsRes, Builder> {
    public static final ProtoAdapter<InitChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<InitChannelsRes> CREATOR = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long page_size;

    @WireField(adapter = "common.Result#ADAPTER", tag = 4)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> rids;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomTabItem> rooms;

    public static final class Builder extends Message.Builder<InitChannelsRes, Builder> {
        public long page_size;
        public Result result;
        public List<String> rids;
        public List<RoomTabItem> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
            this.rids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InitChannelsRes build() {
            return new InitChannelsRes(this.rooms, this.rids, Long.valueOf(this.page_size), this.result, super.buildUnknownFields());
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InitChannelsRes> r0 = ProtoAdapter.newMessageAdapter(InitChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PAGE_SIZE = 0L;
    }

    public InitChannelsRes(List<RoomTabItem> r7, List<String> r8, Long r9, Result r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public InitChannelsRes(List<RoomTabItem> r2, List<String> r3, Long r4, Result r5, ByteString r6) {
        super(ADAPTER, r6);
        this.rooms = Internal.immutableCopyOf("rooms", r2);
        this.rids = Internal.immutableCopyOf("rids", r3);
        this.page_size = r4;
        this.result = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InitChannelsRes) == true) goto L8;
        return false;
    L8:
        InitChannelsRes r6 = (InitChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.rooms.equals(r6.rooms) == false) goto L19;
        if (this.rids.equals(r6.rids) == false) goto L19;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L19;
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((((unknownFields().hashCode() * 37) + this.rooms.hashCode()) * 37) + this.rids.hashCode()) * 37;
        Long r2 = this.page_size;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Result r6 = this.result;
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
        r0.rooms = Internal.copyOf(this.rooms);
        r0.rids = Internal.copyOf(this.rids);
        r0.page_size = this.page_size.longValue();
        r0.result = this.result;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
