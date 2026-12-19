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
public final class GetChannelsInGoodAnchorPoolRes extends AndroidMessage<GetChannelsInGoodAnchorPoolRes, Builder> {
    public static final ProtoAdapter<GetChannelsInGoodAnchorPoolRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelsInGoodAnchorPoolRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RoomTabItem> good_channels;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> new_channels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetChannelsInGoodAnchorPoolRes, Builder> {
        public List<RoomTabItem> good_channels;
        public List<RoomTabItem> new_channels;
        public Result result;

        public Builder() {
            this.new_channels = Internal.newMutableList();
            this.good_channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelsInGoodAnchorPoolRes build() {
            return new GetChannelsInGoodAnchorPoolRes(this.result, this.new_channels, this.good_channels, super.buildUnknownFields());
        }

        public Builder good_channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.good_channels = r1;
            return this;
        }

        public Builder new_channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.new_channels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelsInGoodAnchorPoolRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelsInGoodAnchorPoolRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetChannelsInGoodAnchorPoolRes(Result r2, List<RoomTabItem> r3, List<RoomTabItem> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelsInGoodAnchorPoolRes(Result r2, List<RoomTabItem> r3, List<RoomTabItem> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.new_channels = Internal.immutableCopyOf("new_channels", r3);
        this.good_channels = Internal.immutableCopyOf("good_channels", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelsInGoodAnchorPoolRes) == true) goto L8;
        return false;
    L8:
        GetChannelsInGoodAnchorPoolRes r6 = (GetChannelsInGoodAnchorPoolRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.new_channels.equals(r6.new_channels) == false) goto L17;
        if (this.good_channels.equals(r6.good_channels) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.new_channels.hashCode()) * 37) + this.good_channels.hashCode();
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
        r0.result = this.result;
        r0.new_channels = Internal.copyOf(this.new_channels);
        r0.good_channels = Internal.copyOf(this.good_channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
