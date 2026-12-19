package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PublishResultNotify extends AndroidMessage<PublishResultNotify, Builder> {
    public static final ProtoAdapter<PublishResultNotify> ADAPTER = null;
    public static final Parcelable.Creator<PublishResultNotify> CREATOR = null;
    public static final Boolean DEFAULT_CAN_START_NEW_ROUND = null;
    public static final Integer DEFAULT_RANDOM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean can_start_new_round;

    @WireField(adapter = "net.ihago.room.srv.makefriend.FriendInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<FriendInfo> match_results;

    @WireField(adapter = "net.ihago.room.srv.makefriend.FriendInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FriendInfo> publish_friends;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer random;

    public static final class Builder extends Message.Builder<PublishResultNotify, Builder> {
        public boolean can_start_new_round;
        public List<FriendInfo> match_results;
        public List<FriendInfo> publish_friends;
        public int random;

        public Builder() {
            this.publish_friends = Internal.newMutableList();
            this.match_results = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PublishResultNotify build() {
            return new PublishResultNotify(this.publish_friends, Boolean.valueOf(this.can_start_new_round), this.match_results, Integer.valueOf(this.random), super.buildUnknownFields());
        }

        public Builder can_start_new_round(Boolean r1) {
            this.can_start_new_round = r1.booleanValue();
            return this;
        }

        public Builder match_results(List<FriendInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.match_results = r1;
            return this;
        }

        public Builder publish_friends(List<FriendInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.publish_friends = r1;
            return this;
        }

        public Builder random(Integer r1) {
            this.random = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PublishResultNotify> r0 = ProtoAdapter.newMessageAdapter(PublishResultNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAN_START_NEW_ROUND = Boolean.FALSE;
        DEFAULT_RANDOM = 0;
    }

    public PublishResultNotify(List<FriendInfo> r7, Boolean r8, List<FriendInfo> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PublishResultNotify(List<FriendInfo> r2, Boolean r3, List<FriendInfo> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.publish_friends = Internal.immutableCopyOf("publish_friends", r2);
        this.can_start_new_round = r3;
        this.match_results = Internal.immutableCopyOf("match_results", r4);
        this.random = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PublishResultNotify) == true) goto L8;
        return false;
    L8:
        PublishResultNotify r6 = (PublishResultNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.publish_friends.equals(r6.publish_friends) == false) goto L19;
        if (Internal.equals(this.can_start_new_round, r6.can_start_new_round) == false) goto L19;
        if (this.match_results.equals(r6.match_results) == false) goto L19;
        if (Internal.equals(this.random, r6.random) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.publish_friends.hashCode()) * 37;
        Boolean r2 = this.can_start_new_round;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.match_results.hashCode()) * 37;
        Integer r6 = this.random;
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
        r0.publish_friends = Internal.copyOf(this.publish_friends);
        r0.can_start_new_round = this.can_start_new_round.booleanValue();
        r0.match_results = Internal.copyOf(this.match_results);
        r0.random = this.random.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
