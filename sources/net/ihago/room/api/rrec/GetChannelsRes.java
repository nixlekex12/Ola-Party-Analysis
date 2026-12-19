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
public final class GetChannelsRes extends AndroidMessage<GetChannelsRes, Builder> {
    public static final ProtoAdapter<GetChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelsRes> CREATOR = null;
    public static final Integer DEFAULT_TAB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 3)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomTabItem> rooms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tab;

    public static final class Builder extends Message.Builder<GetChannelsRes, Builder> {
        public Result result;
        public List<RoomTabItem> rooms;
        public int tab;

        public Builder() {
            this.rooms = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelsRes build() {
            return new GetChannelsRes(this.rooms, Integer.valueOf(this.tab), this.result, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }

        public Builder tab(Integer r1) {
            this.tab = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelsRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB = 0;
    }

    public GetChannelsRes(List<RoomTabItem> r2, Integer r3, Result r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelsRes(List<RoomTabItem> r2, Integer r3, Result r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rooms = Internal.immutableCopyOf("rooms", r2);
        this.tab = r3;
        this.result = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelsRes) == true) goto L8;
        return false;
    L8:
        GetChannelsRes r6 = (GetChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.rooms.equals(r6.rooms) == false) goto L17;
        if (Internal.equals(this.tab, r6.tab) == false) goto L17;
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.rooms.hashCode()) * 37;
        Integer r2 = this.tab;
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
        r0.tab = this.tab.intValue();
        r0.result = this.result;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
