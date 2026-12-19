package net.ihago.room.srv.follow;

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
public final class GetFriendRequestRes extends AndroidMessage<GetFriendRequestRes, Builder> {
    public static final ProtoAdapter<GetFriendRequestRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFriendRequestRes> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.room.srv.follow.FriendRequest#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<FriendRequest> FriendReqs;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFriendRequestRes, Builder> {
        public List<FriendRequest> FriendReqs;
        public Result result;

        public Builder() {
            this.FriendReqs = Internal.newMutableList();
        }

        public Builder FriendReqs(List<FriendRequest> r1) {
            Internal.checkElementsNotNull(r1);
            this.FriendReqs = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFriendRequestRes build() {
            return new GetFriendRequestRes(this.result, this.FriendReqs, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFriendRequestRes> r0 = ProtoAdapter.newMessageAdapter(GetFriendRequestRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFriendRequestRes(Result r2, List<FriendRequest> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetFriendRequestRes(Result r2, List<FriendRequest> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.FriendReqs = Internal.immutableCopyOf("FriendReqs", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFriendRequestRes) == true) goto L8;
        return false;
    L8:
        GetFriendRequestRes r6 = (GetFriendRequestRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.FriendReqs.equals(r6.FriendReqs) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.FriendReqs.hashCode();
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
        r0.FriendReqs = Internal.copyOf(this.FriendReqs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
