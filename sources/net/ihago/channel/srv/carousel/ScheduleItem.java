package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ScheduleItem extends AndroidMessage<ScheduleItem, Builder> {
    public static final ProtoAdapter<ScheduleItem> ADAPTER = null;
    public static final Parcelable.Creator<ScheduleItem> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_END = null;
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_IS_SUPERIOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_superior;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<ScheduleItem, Builder> {
        public long begin;
        public String cid;
        public long end;
        public String id;
        public boolean is_superior;
        public long uid;

        public Builder() {
        }

        public Builder begin(Long r3) {
            this.begin = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ScheduleItem build() {
            return new ScheduleItem(this.cid, Long.valueOf(this.uid), Long.valueOf(this.begin), Long.valueOf(this.end), Boolean.valueOf(this.is_superior), this.id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder is_superior(Boolean r1) {
            this.is_superior = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ScheduleItem> r0 = ProtoAdapter.newMessageAdapter(ScheduleItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
        DEFAULT_IS_SUPERIOR = Boolean.FALSE;
    }

    public ScheduleItem(String r9, Long r10, Long r11, Long r12, Boolean r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ScheduleItem(String r2, Long r3, Long r4, Long r5, Boolean r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.uid = r3;
        this.begin = r4;
        this.end = r5;
        this.is_superior = r6;
        this.id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScheduleItem) == true) goto L8;
        return false;
    L8:
        ScheduleItem r6 = (ScheduleItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.begin, r6.begin) == false) goto L23;
        if (Internal.equals(this.end, r6.end) == false) goto L23;
        if (Internal.equals(this.is_superior, r6.is_superior) == false) goto L23;
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.begin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_superior;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.id;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.uid = this.uid.longValue();
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.is_superior = this.is_superior.booleanValue();
        r0.id = this.id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
