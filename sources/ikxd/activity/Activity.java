package ikxd.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Activity extends AndroidMessage<Activity, Builder> {
    public static final ProtoAdapter<Activity> ADAPTER = null;
    public static final Parcelable.Creator<Activity> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.activity.GetInviteFriendTipsReq#ADAPTER", tag = 3)
    public final GetInviteFriendTipsReq invite_friend_tips_req;

    @WireField(adapter = "ikxd.activity.GetInviteFriendTipsRes#ADAPTER", tag = 4)
    public final GetInviteFriendTipsRes invite_friend_tips_res;

    @WireField(adapter = "ikxd.activity.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<Activity, Builder> {
        private int _uri_value;
        public Header header;
        public GetInviteFriendTipsReq invite_friend_tips_req;
        public GetInviteFriendTipsRes invite_friend_tips_res;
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
        public Activity build() {
            return new Activity(this.header, this.uri, this._uri_value, this.invite_friend_tips_req, this.invite_friend_tips_res, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder invite_friend_tips_req(GetInviteFriendTipsReq r1) {
            this.invite_friend_tips_req = r1;
            return this;
        }

        public Builder invite_friend_tips_res(GetInviteFriendTipsRes r1) {
            this.invite_friend_tips_res = r1;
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
        ProtoAdapter<Activity> r0 = ProtoAdapter.newMessageAdapter(Activity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriActivityUriNone;
    }

    public Activity(Header r8, Uri r9, int r10, GetInviteFriendTipsReq r11, GetInviteFriendTipsRes r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Activity(Header r2, Uri r3, int r4, GetInviteFriendTipsReq r5, GetInviteFriendTipsRes r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.invite_friend_tips_req = r5;
        this.invite_friend_tips_res = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Activity) == true) goto L8;
        return false;
    L8:
        Activity r6 = (Activity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L21;
        if (Internal.equals(this.invite_friend_tips_req, r6.invite_friend_tips_req) == false) goto L21;
        if (Internal.equals(this.invite_friend_tips_res, r6.invite_friend_tips_res) == false) goto L21;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        GetInviteFriendTipsReq r9 = this.invite_friend_tips_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetInviteFriendTipsRes r12 = this.invite_friend_tips_res;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.invite_friend_tips_req = this.invite_friend_tips_req;
        r0.invite_friend_tips_res = this.invite_friend_tips_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
