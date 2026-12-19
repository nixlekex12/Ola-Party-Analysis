package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullNewFansAndFriendsRes extends AndroidMessage<PullNewFansAndFriendsRes, Builder> {
    public static final ProtoAdapter<PullNewFansAndFriendsRes> ADAPTER = null;
    public static final Parcelable.Creator<PullNewFansAndFriendsRes> CREATOR = null;
    public static final Integer DEFAULT_FANS_NUM = null;
    public static final Long DEFAULT_FANS_TIMESTAMP = null;
    public static final Integer DEFAULT_FRIENDS_NUM = null;
    public static final Long DEFAULT_FRIENDS_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer fans_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long fans_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer friends_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long friends_timestamp;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    public static final class Builder extends Message.Builder<PullNewFansAndFriendsRes, Builder> {
        public int fans_num;
        public long fans_timestamp;
        public int friends_num;
        public long friends_timestamp;
        public Result res;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullNewFansAndFriendsRes build() {
            return new PullNewFansAndFriendsRes(this.res, Long.valueOf(this.fans_timestamp), Long.valueOf(this.friends_timestamp), Integer.valueOf(this.fans_num), Integer.valueOf(this.friends_num), super.buildUnknownFields());
        }

        public Builder fans_num(Integer r1) {
            this.fans_num = r1.intValue();
            return this;
        }

        public Builder fans_timestamp(Long r3) {
            this.fans_timestamp = r3.longValue();
            return this;
        }

        public Builder friends_num(Integer r1) {
            this.friends_num = r1.intValue();
            return this;
        }

        public Builder friends_timestamp(Long r3) {
            this.friends_timestamp = r3.longValue();
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullNewFansAndFriendsRes> r0 = ProtoAdapter.newMessageAdapter(PullNewFansAndFriendsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FANS_TIMESTAMP = 0L;
        DEFAULT_FRIENDS_TIMESTAMP = 0L;
        DEFAULT_FANS_NUM = 0;
        DEFAULT_FRIENDS_NUM = 0;
    }

    public PullNewFansAndFriendsRes(Result r8, Long r9, Long r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullNewFansAndFriendsRes(Result r2, Long r3, Long r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.res = r2;
        this.fans_timestamp = r3;
        this.friends_timestamp = r4;
        this.fans_num = r5;
        this.friends_num = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullNewFansAndFriendsRes) == true) goto L8;
        return false;
    L8:
        PullNewFansAndFriendsRes r6 = (PullNewFansAndFriendsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L21;
        if (Internal.equals(this.fans_timestamp, r6.fans_timestamp) == false) goto L21;
        if (Internal.equals(this.friends_timestamp, r6.friends_timestamp) == false) goto L21;
        if (Internal.equals(this.fans_num, r6.fans_num) == false) goto L21;
        if (Internal.equals(this.friends_num, r6.friends_num) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.fans_timestamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.friends_timestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.fans_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.friends_num;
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
        r0.res = this.res;
        r0.fans_timestamp = this.fans_timestamp.longValue();
        r0.friends_timestamp = this.friends_timestamp.longValue();
        r0.fans_num = this.fans_num.intValue();
        r0.friends_num = this.friends_num.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
