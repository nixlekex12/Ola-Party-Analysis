package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopAddMsg extends AndroidMessage<PopAddMsg, Builder> {
    public static final ProtoAdapter<PopAddMsg> ADAPTER = null;
    public static final Parcelable.Creator<PopAddMsg> CREATOR = null;
    public static final Long DEFAULT_ADD_POP = null;
    public static final Long DEFAULT_CUR_LEVEL_END = null;
    public static final Long DEFAULT_CUR_LEVEL_START = null;
    public static final Boolean DEFAULT_IS_HIGHEST_LEVEL = null;
    public static final Boolean DEFAULT_IS_LEVEL_UP = null;
    public static final Integer DEFAULT_NEW_LEVEL = null;
    public static final Long DEFAULT_NEW_POP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long add_pop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long cur_level_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long cur_level_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean is_highest_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_level_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer new_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long new_pop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PopAddMsg, Builder> {
        public long add_pop;
        public long cur_level_end;
        public long cur_level_start;
        public boolean is_highest_level;
        public boolean is_level_up;
        public int new_level;
        public long new_pop;
        public long uid;

        public Builder() {
        }

        public Builder add_pop(Long r3) {
            this.add_pop = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopAddMsg build() {
            return new PopAddMsg(Long.valueOf(this.uid), Long.valueOf(this.new_pop), Long.valueOf(this.add_pop), Integer.valueOf(this.new_level), Boolean.valueOf(this.is_level_up), Long.valueOf(this.cur_level_start), Long.valueOf(this.cur_level_end), Boolean.valueOf(this.is_highest_level), super.buildUnknownFields());
        }

        public Builder cur_level_end(Long r3) {
            this.cur_level_end = r3.longValue();
            return this;
        }

        public Builder cur_level_start(Long r3) {
            this.cur_level_start = r3.longValue();
            return this;
        }

        public Builder is_highest_level(Boolean r1) {
            this.is_highest_level = r1.booleanValue();
            return this;
        }

        public Builder is_level_up(Boolean r1) {
            this.is_level_up = r1.booleanValue();
            return this;
        }

        public Builder new_level(Integer r1) {
            this.new_level = r1.intValue();
            return this;
        }

        public Builder new_pop(Long r3) {
            this.new_pop = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PopAddMsg> r0 = ProtoAdapter.newMessageAdapter(PopAddMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_NEW_POP = 0L;
        DEFAULT_ADD_POP = 0L;
        DEFAULT_NEW_LEVEL = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_LEVEL_UP = r1;
        DEFAULT_CUR_LEVEL_START = 0L;
        DEFAULT_CUR_LEVEL_END = 0L;
        DEFAULT_IS_HIGHEST_LEVEL = r1;
    }

    public PopAddMsg(Long r11, Long r12, Long r13, Integer r14, Boolean r15, Long r16, Long r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public PopAddMsg(Long r2, Long r3, Long r4, Integer r5, Boolean r6, Long r7, Long r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.uid = r2;
        this.new_pop = r3;
        this.add_pop = r4;
        this.new_level = r5;
        this.is_level_up = r6;
        this.cur_level_start = r7;
        this.cur_level_end = r8;
        this.is_highest_level = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopAddMsg) == true) goto L8;
        return false;
    L8:
        PopAddMsg r6 = (PopAddMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.new_pop, r6.new_pop) == false) goto L27;
        if (Internal.equals(this.add_pop, r6.add_pop) == false) goto L27;
        if (Internal.equals(this.new_level, r6.new_level) == false) goto L27;
        if (Internal.equals(this.is_level_up, r6.is_level_up) == false) goto L27;
        if (Internal.equals(this.cur_level_start, r6.cur_level_start) == false) goto L27;
        if (Internal.equals(this.cur_level_end, r6.cur_level_end) == false) goto L27;
        if (Internal.equals(this.is_highest_level, r6.is_highest_level) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.new_pop;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.add_pop;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.new_level;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_level_up;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.cur_level_start;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.cur_level_end;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_highest_level;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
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
        r0.new_pop = this.new_pop.longValue();
        r0.add_pop = this.add_pop.longValue();
        r0.new_level = this.new_level.intValue();
        r0.is_level_up = this.is_level_up.booleanValue();
        r0.cur_level_start = this.cur_level_start.longValue();
        r0.cur_level_end = this.cur_level_end.longValue();
        r0.is_highest_level = this.is_highest_level.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
