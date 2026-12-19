package net.ihago.channel.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FollowResult extends AndroidMessage<FollowResult, Builder> {
    public static final ProtoAdapter<FollowResult> ADAPTER = null;
    public static final Parcelable.Creator<FollowResult> CREATOR = null;
    public static final String DEFAULT_CIDS = "";
    public static final Boolean DEFAULT_IS_FOLLOWS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_follows;

    public static final class Builder extends Message.Builder<FollowResult, Builder> {
        public String cids;
        public boolean is_follows;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowResult build() {
            return new FollowResult(this.cids, Boolean.valueOf(this.is_follows), super.buildUnknownFields());
        }

        public Builder cids(String r1) {
            this.cids = r1;
            return this;
        }

        public Builder is_follows(Boolean r1) {
            this.is_follows = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FollowResult> r0 = ProtoAdapter.newMessageAdapter(FollowResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_FOLLOWS = Boolean.FALSE;
    }

    public FollowResult(String r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FollowResult(String r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cids = r2;
        this.is_follows = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowResult) == true) goto L8;
        return false;
    L8:
        FollowResult r6 = (FollowResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cids, r6.cids) == false) goto L15;
        if (Internal.equals(this.is_follows, r6.is_follows) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cids;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_follows;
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
        r0.cids = this.cids;
        r0.is_follows = this.is_follows.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
