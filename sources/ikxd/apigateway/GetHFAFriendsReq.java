package ikxd.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetHFAFriendsReq extends AndroidMessage<GetHFAFriendsReq, Builder> {
    public static final ProtoAdapter<GetHFAFriendsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHFAFriendsReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_NEED_BIFOLLOW = null;
    public static final Boolean DEFAULT_NEED_IS_FOLLOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean need_bifollow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean need_is_follow;

    public static final class Builder extends Message.Builder<GetHFAFriendsReq, Builder> {
        public String game_id;
        public long limit;
        public boolean need_bifollow;
        public boolean need_is_follow;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHFAFriendsReq build() {
            return new GetHFAFriendsReq(Long.valueOf(this.limit), Boolean.valueOf(this.need_bifollow), Boolean.valueOf(this.need_is_follow), this.game_id, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder need_bifollow(Boolean r1) {
            this.need_bifollow = r1.booleanValue();
            return this;
        }

        public Builder need_is_follow(Boolean r1) {
            this.need_is_follow = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHFAFriendsReq> r0 = ProtoAdapter.newMessageAdapter(GetHFAFriendsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEED_BIFOLLOW = r1;
        DEFAULT_NEED_IS_FOLLOW = r1;
    }

    public GetHFAFriendsReq(Long r7, Boolean r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetHFAFriendsReq(Long r2, Boolean r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.limit = r2;
        this.need_bifollow = r3;
        this.need_is_follow = r4;
        this.game_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHFAFriendsReq) == true) goto L8;
        return false;
    L8:
        GetHFAFriendsReq r6 = (GetHFAFriendsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.need_bifollow, r6.need_bifollow) == false) goto L19;
        if (Internal.equals(this.need_is_follow, r6.need_is_follow) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.need_bifollow;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.need_is_follow;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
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
        r0.limit = this.limit.longValue();
        r0.need_bifollow = this.need_bifollow.booleanValue();
        r0.need_is_follow = this.need_is_follow.booleanValue();
        r0.game_id = this.game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
