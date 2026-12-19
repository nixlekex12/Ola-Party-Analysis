package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomTabItems4RealTimeRes extends AndroidMessage<GetRoomTabItems4RealTimeRes, Builder> {
    public static final ProtoAdapter<GetRoomTabItems4RealTimeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomTabItems4RealTimeRes> CREATOR = null;
    public static final Long DEFAULT_INTERVAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long interval;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, RoomTabItem> items;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRoomTabItems4RealTimeRes, Builder> {
        public long interval;
        public Map<String, RoomTabItem> items;
        public Result result;

        public Builder() {
            this.items = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomTabItems4RealTimeRes build() {
            return new GetRoomTabItems4RealTimeRes(this.result, this.items, Long.valueOf(this.interval), super.buildUnknownFields());
        }

        public Builder interval(Long r3) {
            this.interval = r3.longValue();
            return this;
        }

        public Builder items(Map<String, RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomTabItems4RealTimeRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomTabItems4RealTimeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INTERVAL = 0L;
    }

    public GetRoomTabItems4RealTimeRes(Result r2, Map<String, RoomTabItem> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRoomTabItems4RealTimeRes(Result r2, Map<String, RoomTabItem> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.items = Internal.immutableCopyOf("items", r3);
        this.interval = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomTabItems4RealTimeRes) == true) goto L8;
        return false;
    L8:
        GetRoomTabItems4RealTimeRes r6 = (GetRoomTabItems4RealTimeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.items.equals(r6.items) == false) goto L17;
        if (Internal.equals(this.interval, r6.interval) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.items.hashCode()) * 37;
        Long r6 = this.interval;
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
        r0.items = Internal.copyOf(this.items);
        r0.interval = this.interval.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
