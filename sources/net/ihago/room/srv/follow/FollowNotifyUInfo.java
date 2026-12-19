package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FollowNotifyUInfo extends AndroidMessage<FollowNotifyUInfo, Builder> {
    public static final ProtoAdapter<FollowNotifyUInfo> ADAPTER = null;
    public static final Parcelable.Creator<FollowNotifyUInfo> CREATOR = null;
    public static final Boolean DEFAULT_IS_FOLLOW = null;
    public static final Long DEFAULT_PATH = null;
    public static final Integer DEFAULT_RELATION = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_follow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FollowNotifyUInfo, Builder> {
        public boolean is_follow;
        public long path;
        public int relation;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowNotifyUInfo build() {
            return new FollowNotifyUInfo(Long.valueOf(this.uid), Boolean.valueOf(this.is_follow), Integer.valueOf(this.relation), Long.valueOf(this.path), super.buildUnknownFields());
        }

        public Builder is_follow(Boolean r1) {
            this.is_follow = r1.booleanValue();
            return this;
        }

        public Builder path(Long r3) {
            this.path = r3.longValue();
            return this;
        }

        public Builder relation(Integer r1) {
            this.relation = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FollowNotifyUInfo> r0 = ProtoAdapter.newMessageAdapter(FollowNotifyUInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_IS_FOLLOW = Boolean.FALSE;
        DEFAULT_RELATION = 0;
        DEFAULT_PATH = 0L;
    }

    public FollowNotifyUInfo(Long r7, Boolean r8, Integer r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FollowNotifyUInfo(Long r2, Boolean r3, Integer r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.is_follow = r3;
        this.relation = r4;
        this.path = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowNotifyUInfo) == true) goto L8;
        return false;
    L8:
        FollowNotifyUInfo r6 = (FollowNotifyUInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.is_follow, r6.is_follow) == false) goto L19;
        if (Internal.equals(this.relation, r6.relation) == false) goto L19;
        if (Internal.equals(this.path, r6.path) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_follow;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.relation;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.path;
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
        r0.uid = this.uid.longValue();
        r0.is_follow = this.is_follow.booleanValue();
        r0.relation = this.relation.intValue();
        r0.path = this.path.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
