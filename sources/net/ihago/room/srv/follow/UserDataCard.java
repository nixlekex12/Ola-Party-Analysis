package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserDataCard extends AndroidMessage<UserDataCard, Builder> {
    public static final ProtoAdapter<UserDataCard> ADAPTER = null;
    public static final Parcelable.Creator<UserDataCard> CREATOR = null;
    public static final Long DEFAULT_FANS_NUM = null;
    public static final Long DEFAULT_FOLLOWING_NUM = null;
    public static final Long DEFAULT_FRIENDS_NUM = null;
    public static final Long DEFAULT_RELATION = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long fans_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long following_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long friends_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserDataCard, Builder> {
        public long fans_num;
        public long following_num;
        public long friends_num;
        public long relation;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserDataCard build() {
            return new UserDataCard(Long.valueOf(this.uid), Long.valueOf(this.following_num), Long.valueOf(this.fans_num), Long.valueOf(this.relation), Long.valueOf(this.friends_num), super.buildUnknownFields());
        }

        public Builder fans_num(Long r3) {
            this.fans_num = r3.longValue();
            return this;
        }

        public Builder following_num(Long r3) {
            this.following_num = r3.longValue();
            return this;
        }

        public Builder friends_num(Long r3) {
            this.friends_num = r3.longValue();
            return this;
        }

        public Builder relation(Long r3) {
            this.relation = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserDataCard> r0 = ProtoAdapter.newMessageAdapter(UserDataCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_FOLLOWING_NUM = 0L;
        DEFAULT_FANS_NUM = 0L;
        DEFAULT_RELATION = 0L;
        DEFAULT_FRIENDS_NUM = 0L;
    }

    public UserDataCard(Long r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UserDataCard(Long r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.following_num = r3;
        this.fans_num = r4;
        this.relation = r5;
        this.friends_num = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserDataCard) == true) goto L8;
        return false;
    L8:
        UserDataCard r6 = (UserDataCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.following_num, r6.following_num) == false) goto L21;
        if (Internal.equals(this.fans_num, r6.fans_num) == false) goto L21;
        if (Internal.equals(this.relation, r6.relation) == false) goto L21;
        if (Internal.equals(this.friends_num, r6.friends_num) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.following_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.fans_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.relation;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.friends_num;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.following_num = this.following_num.longValue();
        r0.fans_num = this.fans_num.longValue();
        r0.relation = this.relation.longValue();
        r0.friends_num = this.friends_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
