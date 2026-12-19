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
public final class DeliverUsersRes extends AndroidMessage<DeliverUsersRes, Builder> {
    public static final ProtoAdapter<DeliverUsersRes> ADAPTER = null;
    public static final Parcelable.Creator<DeliverUsersRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.UserChannels#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserChannels> user_channels;

    public static final class Builder extends Message.Builder<DeliverUsersRes, Builder> {
        public Result result;
        public List<UserChannels> user_channels;

        public Builder() {
            this.user_channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeliverUsersRes build() {
            return new DeliverUsersRes(this.result, this.user_channels, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_channels(List<UserChannels> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_channels = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DeliverUsersRes> r0 = ProtoAdapter.newMessageAdapter(DeliverUsersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public DeliverUsersRes(Result r2, List<UserChannels> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public DeliverUsersRes(Result r2, List<UserChannels> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.user_channels = Internal.immutableCopyOf("user_channels", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeliverUsersRes) == true) goto L8;
        return false;
    L8:
        DeliverUsersRes r6 = (DeliverUsersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.user_channels.equals(r6.user_channels) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.user_channels.hashCode();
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
        r0.user_channels = Internal.copyOf(this.user_channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
