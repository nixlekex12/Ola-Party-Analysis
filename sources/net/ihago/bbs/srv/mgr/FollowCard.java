package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FollowCard extends AndroidMessage<FollowCard, Builder> {
    public static final ProtoAdapter<FollowCard> ADAPTER = null;
    public static final Parcelable.Creator<FollowCard> CREATOR = null;
    public static final Long DEFAULT_FANS_NUM = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long fans_num;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserInfo> follower;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<FollowCard, Builder> {
        public long fans_num;
        public List<UserInfo> follower;
        public long total;
        public UserInfo user;

        public Builder() {
            this.follower = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowCard build() {
            return new FollowCard(this.user, this.follower, Long.valueOf(this.fans_num), Long.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder fans_num(Long r3) {
            this.fans_num = r3.longValue();
            return this;
        }

        public Builder follower(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.follower = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FollowCard> r0 = ProtoAdapter.newMessageAdapter(FollowCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FANS_NUM = 0L;
        DEFAULT_TOTAL = 0L;
    }

    public FollowCard(UserInfo r7, List<UserInfo> r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FollowCard(UserInfo r2, List<UserInfo> r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user = r2;
        this.follower = Internal.immutableCopyOf("follower", r3);
        this.fans_num = r4;
        this.total = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowCard) == true) goto L8;
        return false;
    L8:
        FollowCard r6 = (FollowCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (this.follower.equals(r6.follower) == false) goto L19;
        if (Internal.equals(this.fans_num, r6.fans_num) == false) goto L19;
        if (Internal.equals(this.total, r6.total) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.follower.hashCode()) * 37;
        Long r6 = this.fans_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.total;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.follower = Internal.copyOf(this.follower);
        r0.fans_num = this.fans_num.longValue();
        r0.total = this.total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
