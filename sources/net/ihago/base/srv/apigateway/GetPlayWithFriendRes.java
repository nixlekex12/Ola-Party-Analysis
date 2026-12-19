package net.ihago.base.srv.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import ikxd.apigateway.UserInfo;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPlayWithFriendRes extends AndroidMessage<GetPlayWithFriendRes, Builder> {
    public static final ProtoAdapter<GetPlayWithFriendRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPlayWithFriendRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.apigateway.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<UserInfo> notRelationFriends;

    @WireField(adapter = "ikxd.apigateway.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<UserInfo> offlineFriends;

    @WireField(adapter = "ikxd.apigateway.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserInfo> onlineFriends;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPlayWithFriendRes, Builder> {
        public List<UserInfo> notRelationFriends;
        public List<UserInfo> offlineFriends;
        public List<UserInfo> onlineFriends;
        public Result result;

        public Builder() {
            this.onlineFriends = Internal.newMutableList();
            this.offlineFriends = Internal.newMutableList();
            this.notRelationFriends = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPlayWithFriendRes build() {
            return new GetPlayWithFriendRes(this.result, this.onlineFriends, this.offlineFriends, this.notRelationFriends, super.buildUnknownFields());
        }

        public Builder notRelationFriends(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.notRelationFriends = r1;
            return this;
        }

        public Builder offlineFriends(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.offlineFriends = r1;
            return this;
        }

        public Builder onlineFriends(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.onlineFriends = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPlayWithFriendRes> r0 = ProtoAdapter.newMessageAdapter(GetPlayWithFriendRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPlayWithFriendRes(Result r7, List<UserInfo> r8, List<UserInfo> r9, List<UserInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPlayWithFriendRes(Result r2, List<UserInfo> r3, List<UserInfo> r4, List<UserInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.onlineFriends = Internal.immutableCopyOf("onlineFriends", r3);
        this.offlineFriends = Internal.immutableCopyOf("offlineFriends", r4);
        this.notRelationFriends = Internal.immutableCopyOf("notRelationFriends", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPlayWithFriendRes) == true) goto L8;
        return false;
    L8:
        GetPlayWithFriendRes r6 = (GetPlayWithFriendRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.onlineFriends.equals(r6.onlineFriends) == false) goto L19;
        if (this.offlineFriends.equals(r6.offlineFriends) == false) goto L19;
        if (this.notRelationFriends.equals(r6.notRelationFriends) == false) goto L19;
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
        int r4 = ((((((r1 + r3) * 37) + this.onlineFriends.hashCode()) * 37) + this.offlineFriends.hashCode()) * 37) + this.notRelationFriends.hashCode();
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
        r0.onlineFriends = Internal.copyOf(this.onlineFriends);
        r0.offlineFriends = Internal.copyOf(this.offlineFriends);
        r0.notRelationFriends = Internal.copyOf(this.notRelationFriends);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
