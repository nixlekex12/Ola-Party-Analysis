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
public final class GetChannelsByContentTagRes extends AndroidMessage<GetChannelsByContentTagRes, Builder> {
    public static final ProtoAdapter<GetChannelsByContentTagRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelsByContentTagRes> CREATOR = null;
    public static final String DEFAULT_DESCRIPTION = "";
    public static final Integer DEFAULT_OFFSET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer offset;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetChannelsByContentTagRes, Builder> {
        public List<RoomTabItem> channels;
        public String description;
        public int offset;
        public Result result;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelsByContentTagRes build() {
            return new GetChannelsByContentTagRes(this.result, this.channels, Integer.valueOf(this.offset), this.description, super.buildUnknownFields());
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder description(String r1) {
            this.description = r1;
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelsByContentTagRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelsByContentTagRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0;
    }

    public GetChannelsByContentTagRes(Result r7, List<RoomTabItem> r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetChannelsByContentTagRes(Result r2, List<RoomTabItem> r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.channels = Internal.immutableCopyOf("channels", r3);
        this.offset = r4;
        this.description = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelsByContentTagRes) == true) goto L8;
        return false;
    L8:
        GetChannelsByContentTagRes r6 = (GetChannelsByContentTagRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.channels.equals(r6.channels) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.description, r6.description) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.channels.hashCode()) * 37;
        Integer r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.description;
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
        r0.channels = Internal.copyOf(this.channels);
        r0.offset = this.offset.intValue();
        r0.description = this.description;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
