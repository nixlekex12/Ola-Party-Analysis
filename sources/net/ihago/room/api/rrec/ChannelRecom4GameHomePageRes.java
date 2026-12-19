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
public final class ChannelRecom4GameHomePageRes extends AndroidMessage<ChannelRecom4GameHomePageRes, Builder> {
    public static final ProtoAdapter<ChannelRecom4GameHomePageRes> ADAPTER = null;
    public static final Parcelable.Creator<ChannelRecom4GameHomePageRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_new_user;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 10)
    public final RoomTabItem recom_channel;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RoomTabItem> recom_channels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ChannelRecom4GameHomePageRes, Builder> {
        public boolean is_new_user;
        public RoomTabItem recom_channel;
        public List<RoomTabItem> recom_channels;
        public Result result;

        public Builder() {
            this.recom_channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelRecom4GameHomePageRes build() {
            return new ChannelRecom4GameHomePageRes(this.result, this.recom_channel, this.recom_channels, Boolean.valueOf(this.is_new_user), super.buildUnknownFields());
        }

        public Builder is_new_user(Boolean r1) {
            this.is_new_user = r1.booleanValue();
            return this;
        }

        public Builder recom_channel(RoomTabItem r1) {
            this.recom_channel = r1;
            return this;
        }

        public Builder recom_channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.recom_channels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelRecom4GameHomePageRes> r0 = ProtoAdapter.newMessageAdapter(ChannelRecom4GameHomePageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_NEW_USER = Boolean.FALSE;
    }

    public ChannelRecom4GameHomePageRes(Result r7, RoomTabItem r8, List<RoomTabItem> r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ChannelRecom4GameHomePageRes(Result r2, RoomTabItem r3, List<RoomTabItem> r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.recom_channel = r3;
        this.recom_channels = Internal.immutableCopyOf("recom_channels", r4);
        this.is_new_user = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelRecom4GameHomePageRes) == true) goto L8;
        return false;
    L8:
        ChannelRecom4GameHomePageRes r6 = (ChannelRecom4GameHomePageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.recom_channel, r6.recom_channel) == false) goto L19;
        if (this.recom_channels.equals(r6.recom_channels) == false) goto L19;
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L19;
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
        RoomTabItem r6 = this.recom_channel;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.recom_channels.hashCode()) * 37;
        Boolean r9 = this.is_new_user;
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
        r0.recom_channel = this.recom_channel;
        r0.recom_channels = Internal.copyOf(this.recom_channels);
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
