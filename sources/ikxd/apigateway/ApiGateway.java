package ikxd.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ApiGateway extends AndroidMessage<ApiGateway, Builder> {
    public static final ProtoAdapter<ApiGateway> ADAPTER = null;
    public static final Parcelable.Creator<ApiGateway> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.apigateway.GetDiscoverPeopleReq#ADAPTER", tag = 13)
    public final GetDiscoverPeopleReq get_discover_people_req;

    @WireField(adapter = "ikxd.apigateway.GetDiscoverPeopleRes#ADAPTER", tag = 14)
    public final GetDiscoverPeopleRes get_discover_people_res;

    @WireField(adapter = "ikxd.apigateway.GetFriendListReq#ADAPTER", tag = 11)
    public final GetFriendListReq get_friend_list_req;

    @WireField(adapter = "ikxd.apigateway.GetFriendListRes#ADAPTER", tag = 12)
    public final GetFriendListRes get_friend_list_res;

    @WireField(adapter = "ikxd.apigateway.GetHFAFriendsReq#ADAPTER", tag = 17)
    public final GetHFAFriendsReq get_hfa_friends_req;

    @WireField(adapter = "ikxd.apigateway.GetHFAFriendsRes#ADAPTER", tag = 18)
    public final GetHFAFriendsRes get_hfa_friends_res;

    @WireField(adapter = "ikxd.apigateway.GetSuggestFriendsReq#ADAPTER", tag = 15)
    public final GetSuggestFriendsReq get_suggest_friends_req;

    @WireField(adapter = "ikxd.apigateway.GetSuggestFriendsRes#ADAPTER", tag = 16)
    public final GetSuggestFriendsRes get_suggest_friends_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.apigateway.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<ApiGateway, Builder> {
        private int _uri_value;
        public GetDiscoverPeopleReq get_discover_people_req;
        public GetDiscoverPeopleRes get_discover_people_res;
        public GetFriendListReq get_friend_list_req;
        public GetFriendListRes get_friend_list_res;
        public GetHFAFriendsReq get_hfa_friends_req;
        public GetHFAFriendsRes get_hfa_friends_res;
        public GetSuggestFriendsReq get_suggest_friends_req;
        public GetSuggestFriendsRes get_suggest_friends_res;
        public Header header;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ApiGateway build() {
            return new ApiGateway(this.header, this.uri, this._uri_value, this.get_friend_list_req, this.get_friend_list_res, this.get_discover_people_req, this.get_discover_people_res, this.get_suggest_friends_req, this.get_suggest_friends_res, this.get_hfa_friends_req, this.get_hfa_friends_res, super.buildUnknownFields());
        }

        public Builder get_discover_people_req(GetDiscoverPeopleReq r1) {
            this.get_discover_people_req = r1;
            return this;
        }

        public Builder get_discover_people_res(GetDiscoverPeopleRes r1) {
            this.get_discover_people_res = r1;
            return this;
        }

        public Builder get_friend_list_req(GetFriendListReq r1) {
            this.get_friend_list_req = r1;
            return this;
        }

        public Builder get_friend_list_res(GetFriendListRes r1) {
            this.get_friend_list_res = r1;
            return this;
        }

        public Builder get_hfa_friends_req(GetHFAFriendsReq r1) {
            this.get_hfa_friends_req = r1;
            return this;
        }

        public Builder get_hfa_friends_res(GetHFAFriendsRes r1) {
            this.get_hfa_friends_res = r1;
            return this;
        }

        public Builder get_suggest_friends_req(GetSuggestFriendsReq r1) {
            this.get_suggest_friends_req = r1;
            return this;
        }

        public Builder get_suggest_friends_res(GetSuggestFriendsRes r1) {
            this.get_suggest_friends_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ApiGateway> r0 = ProtoAdapter.newMessageAdapter(ApiGateway.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public ApiGateway(Header r14, Uri r15, int r16, GetFriendListReq r17, GetFriendListRes r18, GetDiscoverPeopleReq r19, GetDiscoverPeopleRes r20, GetSuggestFriendsReq r21, GetSuggestFriendsRes r22, GetHFAFriendsReq r23, GetHFAFriendsRes r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ApiGateway(Header r2, Uri r3, int r4, GetFriendListReq r5, GetFriendListRes r6, GetDiscoverPeopleReq r7, GetDiscoverPeopleRes r8, GetSuggestFriendsReq r9, GetSuggestFriendsRes r10, GetHFAFriendsReq r11, GetHFAFriendsRes r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.get_friend_list_req = r5;
        this.get_friend_list_res = r6;
        this.get_discover_people_req = r7;
        this.get_discover_people_res = r8;
        this.get_suggest_friends_req = r9;
        this.get_suggest_friends_res = r10;
        this.get_hfa_friends_req = r11;
        this.get_hfa_friends_res = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApiGateway) == true) goto L8;
        return false;
    L8:
        ApiGateway r6 = (ApiGateway) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L33;
        if (Internal.equals(this.get_friend_list_req, r6.get_friend_list_req) == false) goto L33;
        if (Internal.equals(this.get_friend_list_res, r6.get_friend_list_res) == false) goto L33;
        if (Internal.equals(this.get_discover_people_req, r6.get_discover_people_req) == false) goto L33;
        if (Internal.equals(this.get_discover_people_res, r6.get_discover_people_res) == false) goto L33;
        if (Internal.equals(this.get_suggest_friends_req, r6.get_suggest_friends_req) == false) goto L33;
        if (Internal.equals(this.get_suggest_friends_res, r6.get_suggest_friends_res) == false) goto L33;
        if (Internal.equals(this.get_hfa_friends_req, r6.get_hfa_friends_req) == false) goto L33;
        if (Internal.equals(this.get_hfa_friends_res, r6.get_hfa_friends_res) == false) goto L33;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        GetFriendListReq r9 = this.get_friend_list_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetFriendListRes r12 = this.get_friend_list_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GetDiscoverPeopleReq r15 = this.get_discover_people_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        GetDiscoverPeopleRes r18 = this.get_discover_people_res;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GetSuggestFriendsReq r21 = this.get_suggest_friends_req;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        GetSuggestFriendsRes r24 = this.get_suggest_friends_res;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GetHFAFriendsReq r27 = this.get_hfa_friends_req;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        GetHFAFriendsRes r30 = this.get_hfa_friends_res;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.get_friend_list_req = this.get_friend_list_req;
        r0.get_friend_list_res = this.get_friend_list_res;
        r0.get_discover_people_req = this.get_discover_people_req;
        r0.get_discover_people_res = this.get_discover_people_res;
        r0.get_suggest_friends_req = this.get_suggest_friends_req;
        r0.get_suggest_friends_res = this.get_suggest_friends_res;
        r0.get_hfa_friends_req = this.get_hfa_friends_req;
        r0.get_hfa_friends_res = this.get_hfa_friends_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
