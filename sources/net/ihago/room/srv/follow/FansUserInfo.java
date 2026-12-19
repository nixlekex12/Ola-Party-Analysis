package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FansUserInfo extends AndroidMessage<FansUserInfo, Builder> {
    public static final ProtoAdapter<FansUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<FansUserInfo> CREATOR = null;
    public static final Boolean DEFAULT_IS_NEW = null;
    public static final Integer DEFAULT_PATH = null;
    public static final Long DEFAULT_RELATION = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FansUserInfo, Builder> {
        public boolean is_new;
        public int path;
        public long relation;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FansUserInfo build() {
            return new FansUserInfo(Long.valueOf(this.uid), Long.valueOf(this.relation), Boolean.valueOf(this.is_new), Integer.valueOf(this.path), super.buildUnknownFields());
        }

        public Builder is_new(Boolean r1) {
            this.is_new = r1.booleanValue();
            return this;
        }

        public Builder path(Integer r1) {
            this.path = r1.intValue();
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
        ProtoAdapter<FansUserInfo> r0 = ProtoAdapter.newMessageAdapter(FansUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_RELATION = 0L;
        DEFAULT_IS_NEW = Boolean.FALSE;
        DEFAULT_PATH = 0;
    }

    public FansUserInfo(Long r7, Long r8, Boolean r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FansUserInfo(Long r2, Long r3, Boolean r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.relation = r3;
        this.is_new = r4;
        this.path = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FansUserInfo) == true) goto L8;
        return false;
    L8:
        FansUserInfo r6 = (FansUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.relation, r6.relation) == false) goto L19;
        if (Internal.equals(this.is_new, r6.is_new) == false) goto L19;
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
        Long r6 = this.relation;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_new;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.path;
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
        r0.relation = this.relation.longValue();
        r0.is_new = this.is_new.booleanValue();
        r0.path = this.path.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
