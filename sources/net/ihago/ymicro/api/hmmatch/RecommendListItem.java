package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RecommendListItem extends AndroidMessage<RecommendListItem, Builder> {
    public static final ProtoAdapter<RecommendListItem> ADAPTER = null;
    public static final Parcelable.Creator<RecommendListItem> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<RecommendListItem, Builder> {
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecommendListItem build() {
            return new RecommendListItem(this.user, super.buildUnknownFields());
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RecommendListItem> r0 = ProtoAdapter.newMessageAdapter(RecommendListItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RecommendListItem(UserInfo r2) {
        this(r2, ByteString.EMPTY);
    }

    public RecommendListItem(UserInfo r2, ByteString r3) {
        super(ADAPTER, r3);
        this.user = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecommendListItem) == true) goto L8;
        return false;
    L8:
        RecommendListItem r6 = (RecommendListItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.user = this.user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
