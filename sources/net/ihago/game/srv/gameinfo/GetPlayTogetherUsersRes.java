package net.ihago.game.srv.gameinfo;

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
public final class GetPlayTogetherUsersRes extends AndroidMessage<GetPlayTogetherUsersRes, Builder> {
    public static final ProtoAdapter<GetPlayTogetherUsersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPlayTogetherUsersRes> CREATOR = null;
    public static final Long DEFAULT_NEW_USER_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long new_user_count;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.game.srv.gameinfo.PlayTogetherUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PlayTogetherUserInfo> users;

    public static final class Builder extends Message.Builder<GetPlayTogetherUsersRes, Builder> {
        public long new_user_count;
        public Result result;
        public List<PlayTogetherUserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPlayTogetherUsersRes build() {
            return new GetPlayTogetherUsersRes(this.result, this.users, Long.valueOf(this.new_user_count), super.buildUnknownFields());
        }

        public Builder new_user_count(Long r3) {
            this.new_user_count = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder users(List<PlayTogetherUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPlayTogetherUsersRes> r0 = ProtoAdapter.newMessageAdapter(GetPlayTogetherUsersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_USER_COUNT = 0L;
    }

    public GetPlayTogetherUsersRes(Result r2, List<PlayTogetherUserInfo> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPlayTogetherUsersRes(Result r2, List<PlayTogetherUserInfo> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.new_user_count = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPlayTogetherUsersRes) == true) goto L8;
        return false;
    L8:
        GetPlayTogetherUsersRes r6 = (GetPlayTogetherUsersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.users.equals(r6.users) == false) goto L17;
        if (Internal.equals(this.new_user_count, r6.new_user_count) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
        Long r6 = this.new_user_count;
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
        r0.result = this.result;
        r0.users = Internal.copyOf(this.users);
        r0.new_user_count = this.new_user_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
