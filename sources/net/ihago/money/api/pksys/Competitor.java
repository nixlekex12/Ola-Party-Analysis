package net.ihago.money.api.pksys;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Competitor extends AndroidMessage<Competitor, Builder> {
    public static final ProtoAdapter<Competitor> ADAPTER = null;
    public static final Parcelable.Creator<Competitor> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Long DEFAULT_EXTRA = null;
    public static final Long DEFAULT_POWER = null;
    public static final Integer DEFAULT_RES = null;
    public static final Integer DEFAULT_TYP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long power;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer typ;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<Competitor, Builder> {
        public long create_time;
        public long extra;
        public long power;
        public int res;
        public int typ;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Competitor build() {
            return new Competitor(this.user, Integer.valueOf(this.res), Long.valueOf(this.power), Long.valueOf(this.extra), Integer.valueOf(this.typ), Long.valueOf(this.create_time), super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder extra(Long r3) {
            this.extra = r3.longValue();
            return this;
        }

        public Builder power(Long r3) {
            this.power = r3.longValue();
            return this;
        }

        public Builder res(Integer r1) {
            this.res = r1.intValue();
            return this;
        }

        public Builder typ(Integer r1) {
            this.typ = r1.intValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Competitor> r0 = ProtoAdapter.newMessageAdapter(Competitor.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RES = 0;
        DEFAULT_POWER = 0L;
        DEFAULT_EXTRA = 0L;
        DEFAULT_TYP = 0;
        DEFAULT_CREATE_TIME = 0L;
    }

    public Competitor(UserInfo r9, Integer r10, Long r11, Long r12, Integer r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Competitor(UserInfo r2, Integer r3, Long r4, Long r5, Integer r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.user = r2;
        this.res = r3;
        this.power = r4;
        this.extra = r5;
        this.typ = r6;
        this.create_time = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Competitor) == true) goto L8;
        return false;
    L8:
        Competitor r6 = (Competitor) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L23;
        if (Internal.equals(this.res, r6.res) == false) goto L23;
        if (Internal.equals(this.power, r6.power) == false) goto L23;
        if (Internal.equals(this.extra, r6.extra) == false) goto L23;
        if (Internal.equals(this.typ, r6.typ) == false) goto L23;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.res;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.power;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.extra;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.typ;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.create_time;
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
        r0.user = this.user;
        r0.res = this.res.intValue();
        r0.power = this.power.longValue();
        r0.extra = this.extra.longValue();
        r0.typ = this.typ.intValue();
        r0.create_time = this.create_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
