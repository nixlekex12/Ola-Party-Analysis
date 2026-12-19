package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchHistoryItem extends AndroidMessage<MatchHistoryItem, Builder> {
    public static final ProtoAdapter<MatchHistoryItem> ADAPTER = null;
    public static final Parcelable.Creator<MatchHistoryItem> CREATOR = null;
    public static final Long DEFAULT_CREATE_AT = null;
    public static final Boolean DEFAULT_IS_FREE = null;
    public static final Integer DEFAULT_MTYPE = null;
    public static final Long DEFAULT_TARGET = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long create_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_free;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer mtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<MatchHistoryItem, Builder> {
        public long create_at;
        public boolean is_free;
        public int mtype;
        public long target;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchHistoryItem build() {
            return new MatchHistoryItem(Long.valueOf(this.uid), Long.valueOf(this.target), Boolean.valueOf(this.is_free), Integer.valueOf(this.mtype), Long.valueOf(this.create_at), super.buildUnknownFields());
        }

        public Builder create_at(Long r3) {
            this.create_at = r3.longValue();
            return this;
        }

        public Builder is_free(Boolean r1) {
            this.is_free = r1.booleanValue();
            return this;
        }

        public Builder mtype(Integer r1) {
            this.mtype = r1.intValue();
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchHistoryItem> r0 = ProtoAdapter.newMessageAdapter(MatchHistoryItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TARGET = 0L;
        DEFAULT_IS_FREE = Boolean.FALSE;
        DEFAULT_MTYPE = 0;
        DEFAULT_CREATE_AT = 0L;
    }

    public MatchHistoryItem(Long r8, Long r9, Boolean r10, Integer r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MatchHistoryItem(Long r2, Long r3, Boolean r4, Integer r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.target = r3;
        this.is_free = r4;
        this.mtype = r5;
        this.create_at = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchHistoryItem) == true) goto L8;
        return false;
    L8:
        MatchHistoryItem r6 = (MatchHistoryItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.target, r6.target) == false) goto L21;
        if (Internal.equals(this.is_free, r6.is_free) == false) goto L21;
        if (Internal.equals(this.mtype, r6.mtype) == false) goto L21;
        if (Internal.equals(this.create_at, r6.create_at) == false) goto L21;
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
        Long r6 = this.target;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_free;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.mtype;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.create_at;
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
        r0.target = this.target.longValue();
        r0.is_free = this.is_free.booleanValue();
        r0.mtype = this.mtype.intValue();
        r0.create_at = this.create_at.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
