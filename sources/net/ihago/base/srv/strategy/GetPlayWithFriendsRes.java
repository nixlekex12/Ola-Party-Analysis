package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPlayWithFriendsRes extends AndroidMessage<GetPlayWithFriendsRes, Builder> {
    public static final ProtoAdapter<GetPlayWithFriendsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPlayWithFriendsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.srv.strategy.FriendInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<FriendInfo> friends;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<GetPlayWithFriendsRes, Builder> {
        public List<FriendInfo> friends;
        public Result result;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
            this.friends = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPlayWithFriendsRes build() {
            return new GetPlayWithFriendsRes(this.result, this.users, this.friends, super.buildUnknownFields());
        }

        public Builder friends(List<FriendInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.friends = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPlayWithFriendsRes> r0 = ProtoAdapter.newMessageAdapter(GetPlayWithFriendsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPlayWithFriendsRes(Result r2, List<UserInfo> r3, List<FriendInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPlayWithFriendsRes(Result r2, List<UserInfo> r3, List<FriendInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.friends = Internal.immutableCopyOf("friends", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPlayWithFriendsRes) == true) goto L8;
        return false;
    L8:
        GetPlayWithFriendsRes r6 = (GetPlayWithFriendsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.users.equals(r6.users) == false) goto L17;
        if (this.friends.equals(r6.friends) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.users.hashCode()) * 37) + this.friends.hashCode();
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
        r0.users = Internal.copyOf(this.users);
        r0.friends = Internal.copyOf(this.friends);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
