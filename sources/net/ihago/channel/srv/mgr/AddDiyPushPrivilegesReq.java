package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddDiyPushPrivilegesReq extends AndroidMessage<AddDiyPushPrivilegesReq, Builder> {
    public static final ProtoAdapter<AddDiyPushPrivilegesReq> ADAPTER = null;
    public static final Parcelable.Creator<AddDiyPushPrivilegesReq> CREATOR = null;
    public static final Long DEFAULT_COUNT_PER_DAY = null;
    public static final Long DEFAULT_DURATION = null;
    public static final String DEFAULT_SEQ = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long count_per_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<AddDiyPushPrivilegesReq, Builder> {
        public long count_per_day;
        public long duration;
        public String seq;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddDiyPushPrivilegesReq build() {
            return new AddDiyPushPrivilegesReq(Long.valueOf(this.uid), Long.valueOf(this.count_per_day), Long.valueOf(this.duration), this.seq, super.buildUnknownFields());
        }

        public Builder count_per_day(Long r3) {
            this.count_per_day = r3.longValue();
            return this;
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddDiyPushPrivilegesReq> r0 = ProtoAdapter.newMessageAdapter(AddDiyPushPrivilegesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_COUNT_PER_DAY = 0L;
        DEFAULT_DURATION = 0L;
    }

    public AddDiyPushPrivilegesReq(Long r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AddDiyPushPrivilegesReq(Long r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.count_per_day = r3;
        this.duration = r4;
        this.seq = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddDiyPushPrivilegesReq) == true) goto L8;
        return false;
    L8:
        AddDiyPushPrivilegesReq r6 = (AddDiyPushPrivilegesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.count_per_day, r6.count_per_day) == false) goto L19;
        if (Internal.equals(this.duration, r6.duration) == false) goto L19;
        if (Internal.equals(this.seq, r6.seq) == false) goto L19;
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
        Long r6 = this.count_per_day;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.duration;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.seq;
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
        r0.count_per_day = this.count_per_day.longValue();
        r0.duration = this.duration.longValue();
        r0.seq = this.seq;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
