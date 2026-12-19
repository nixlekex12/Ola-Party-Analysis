package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Group0 extends AndroidMessage<Group0, Builder> {
    public static final ProtoAdapter<Group0> ADAPTER = null;
    public static final Parcelable.Creator<Group0> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.lowactive.GameInfo#ADAPTER", tag = 2)
    public final GameInfo game;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<Group0, Builder> {
        public GameInfo game;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Group0 build() {
            return new Group0(this.user, this.game, super.buildUnknownFields());
        }

        public Builder game(GameInfo r1) {
            this.game = r1;
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Group0> r0 = ProtoAdapter.newMessageAdapter(Group0.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Group0(UserInfo r2, GameInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Group0(UserInfo r2, GameInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.user = r2;
        this.game = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Group0) == true) goto L8;
        return false;
    L8:
        Group0 r6 = (Group0) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L15;
        if (Internal.equals(this.game, r6.game) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameInfo r6 = this.game;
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
        r0.user = this.user;
        r0.game = this.game;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
