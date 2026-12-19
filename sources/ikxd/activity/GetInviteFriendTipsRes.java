package ikxd.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetInviteFriendTipsRes extends AndroidMessage<GetInviteFriendTipsRes, Builder> {
    public static final ProtoAdapter<GetInviteFriendTipsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetInviteFriendTipsRes> CREATOR = null;
    public static final Boolean DEFAULT_ACTIVITY = null;
    public static final Boolean DEFAULT_REWARD = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean reward;

    public static final class Builder extends Message.Builder<GetInviteFriendTipsRes, Builder> {
        public boolean activity;
        public boolean reward;

        public Builder() {
        }

        public Builder activity(Boolean r1) {
            this.activity = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetInviteFriendTipsRes build() {
            return new GetInviteFriendTipsRes(Boolean.valueOf(this.activity), Boolean.valueOf(this.reward), super.buildUnknownFields());
        }

        public Builder reward(Boolean r1) {
            this.reward = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetInviteFriendTipsRes> r0 = ProtoAdapter.newMessageAdapter(GetInviteFriendTipsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ACTIVITY = r1;
        DEFAULT_REWARD = r1;
    }

    public GetInviteFriendTipsRes(Boolean r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetInviteFriendTipsRes(Boolean r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.activity = r2;
        this.reward = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetInviteFriendTipsRes) == true) goto L8;
        return false;
    L8:
        GetInviteFriendTipsRes r6 = (GetInviteFriendTipsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.activity, r6.activity) == false) goto L15;
        if (Internal.equals(this.reward, r6.reward) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.activity;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.reward;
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
        r0.activity = this.activity.booleanValue();
        r0.reward = this.reward.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
