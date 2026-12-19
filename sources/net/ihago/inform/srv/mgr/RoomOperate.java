package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomOperate extends AndroidMessage<RoomOperate, Builder> {
    public static final ProtoAdapter<RoomOperate> ADAPTER = null;
    public static final Parcelable.Creator<RoomOperate> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_MEMO = "";
    public static final Long DEFAULT_OPR_TIME = null;
    public static final Integer DEFAULT_OPR_TYPE = null;
    public static final String DEFAULT_OPR_USER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String memo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long opr_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer opr_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String opr_user;

    public static final class Builder extends Message.Builder<RoomOperate, Builder> {
        public String cid;
        public String memo;
        public long opr_time;
        public int opr_type;
        public String opr_user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomOperate build() {
            return new RoomOperate(this.cid, Integer.valueOf(this.opr_type), this.opr_user, Long.valueOf(this.opr_time), this.memo, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder memo(String r1) {
            this.memo = r1;
            return this;
        }

        public Builder opr_time(Long r3) {
            this.opr_time = r3.longValue();
            return this;
        }

        public Builder opr_type(Integer r1) {
            this.opr_type = r1.intValue();
            return this;
        }

        public Builder opr_user(String r1) {
            this.opr_user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomOperate> r0 = ProtoAdapter.newMessageAdapter(RoomOperate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPR_TYPE = 0;
        DEFAULT_OPR_TIME = 0L;
    }

    public RoomOperate(String r8, Integer r9, String r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RoomOperate(String r2, Integer r3, String r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.opr_type = r3;
        this.opr_user = r4;
        this.opr_time = r5;
        this.memo = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomOperate) == true) goto L8;
        return false;
    L8:
        RoomOperate r6 = (RoomOperate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.opr_type, r6.opr_type) == false) goto L21;
        if (Internal.equals(this.opr_user, r6.opr_user) == false) goto L21;
        if (Internal.equals(this.opr_time, r6.opr_time) == false) goto L21;
        if (Internal.equals(this.memo, r6.memo) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.opr_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.opr_user;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.opr_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.memo;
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
        r0.cid = this.cid;
        r0.opr_type = this.opr_type.intValue();
        r0.opr_user = this.opr_user;
        r0.opr_time = this.opr_time.longValue();
        r0.memo = this.memo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
