package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FriendGameInfo extends AndroidMessage<FriendGameInfo, Builder> {
    public static final ProtoAdapter<FriendGameInfo> ADAPTER = null;
    public static final Parcelable.Creator<FriendGameInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.lowactive.GameInfo#ADAPTER", tag = 1)
    public final GameInfo game;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<FriendGameInfo, Builder> {
        public GameInfo game;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendGameInfo build() {
            return new FriendGameInfo(this.game, this.users, super.buildUnknownFields());
        }

        public Builder game(GameInfo r1) {
            this.game = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FriendGameInfo> r0 = ProtoAdapter.newMessageAdapter(FriendGameInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FriendGameInfo(GameInfo r2, List<UserInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FriendGameInfo(GameInfo r2, List<UserInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.game = r2;
        this.users = Internal.immutableCopyOf("users", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendGameInfo) == true) goto L8;
        return false;
    L8:
        FriendGameInfo r6 = (FriendGameInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.game, r6.game) == false) goto L15;
        if (this.users.equals(r6.users) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        GameInfo r2 = this.game;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.users.hashCode();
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
        r0.game = this.game;
        r0.users = Internal.copyOf(this.users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
