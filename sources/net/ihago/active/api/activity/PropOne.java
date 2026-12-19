package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PropOne extends AndroidMessage<PropOne, Builder> {
    public static final ProtoAdapter<PropOne> ADAPTER = null;
    public static final Parcelable.Creator<PropOne> CREATOR = null;
    public static final Boolean DEFAULT_CHECK_CURRENT = null;
    public static final Integer DEFAULT_CURRENT_LIMIT = null;
    public static final Long DEFAULT_MAX_CNT = null;
    public static final Long DEFAULT_MIN_CNT = null;
    public static final Long DEFAULT_PROP_ID = null;
    public static final String DEFAULT_PROP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean check_current;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer current_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long max_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long min_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String prop_url;

    public static final class Builder extends Message.Builder<PropOne, Builder> {
        public boolean check_current;
        public int current_limit;
        public long max_cnt;
        public long min_cnt;
        public long prop_id;
        public String prop_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PropOne build() {
            return new PropOne(Long.valueOf(this.prop_id), Long.valueOf(this.min_cnt), Long.valueOf(this.max_cnt), this.prop_url, Boolean.valueOf(this.check_current), Integer.valueOf(this.current_limit), super.buildUnknownFields());
        }

        public Builder check_current(Boolean r1) {
            this.check_current = r1.booleanValue();
            return this;
        }

        public Builder current_limit(Integer r1) {
            this.current_limit = r1.intValue();
            return this;
        }

        public Builder max_cnt(Long r3) {
            this.max_cnt = r3.longValue();
            return this;
        }

        public Builder min_cnt(Long r3) {
            this.min_cnt = r3.longValue();
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder prop_url(String r1) {
            this.prop_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PropOne> r0 = ProtoAdapter.newMessageAdapter(PropOne.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROP_ID = 0L;
        DEFAULT_MIN_CNT = 0L;
        DEFAULT_MAX_CNT = 0L;
        DEFAULT_CHECK_CURRENT = Boolean.FALSE;
        DEFAULT_CURRENT_LIMIT = 0;
    }

    public PropOne(Long r9, Long r10, Long r11, String r12, Boolean r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PropOne(Long r2, Long r3, Long r4, String r5, Boolean r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.prop_id = r2;
        this.min_cnt = r3;
        this.max_cnt = r4;
        this.prop_url = r5;
        this.check_current = r6;
        this.current_limit = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PropOne) == true) goto L8;
        return false;
    L8:
        PropOne r6 = (PropOne) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L23;
        if (Internal.equals(this.min_cnt, r6.min_cnt) == false) goto L23;
        if (Internal.equals(this.max_cnt, r6.max_cnt) == false) goto L23;
        if (Internal.equals(this.prop_url, r6.prop_url) == false) goto L23;
        if (Internal.equals(this.check_current, r6.check_current) == false) goto L23;
        if (Internal.equals(this.current_limit, r6.current_limit) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.prop_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.min_cnt;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.max_cnt;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.prop_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.check_current;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.current_limit;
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
        r0.prop_id = this.prop_id.longValue();
        r0.min_cnt = this.min_cnt.longValue();
        r0.max_cnt = this.max_cnt.longValue();
        r0.prop_url = this.prop_url;
        r0.check_current = this.check_current.booleanValue();
        r0.current_limit = this.current_limit.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
