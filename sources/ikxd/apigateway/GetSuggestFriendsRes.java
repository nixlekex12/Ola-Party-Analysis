package ikxd.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSuggestFriendsRes extends AndroidMessage<GetSuggestFriendsRes, Builder> {
    public static final ProtoAdapter<GetSuggestFriendsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSuggestFriendsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.apigateway.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<GetSuggestFriendsRes, Builder> {
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSuggestFriendsRes build() {
            return new GetSuggestFriendsRes(this.users, super.buildUnknownFields());
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSuggestFriendsRes> r0 = ProtoAdapter.newMessageAdapter(GetSuggestFriendsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSuggestFriendsRes(List<UserInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetSuggestFriendsRes(List<UserInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.users = Internal.immutableCopyOf("users", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSuggestFriendsRes) == true) goto L8;
        return false;
    L8:
        GetSuggestFriendsRes r6 = (GetSuggestFriendsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.users.equals(r6.users) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.users.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.users = Internal.copyOf(this.users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
