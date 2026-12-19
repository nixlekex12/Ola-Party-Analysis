package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StartSingMsg extends AndroidMessage<StartSingMsg, Builder> {
    public static final ProtoAdapter<StartSingMsg> ADAPTER = null;
    public static final Parcelable.Creator<StartSingMsg> CREATOR = null;
    public static final Long DEFAULT_CUR_LEVEL_END = null;
    public static final Long DEFAULT_CUR_LEVEL_START = null;
    public static final Long DEFAULT_POP = null;
    public static final Integer DEFAULT_POP_LEVEL = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long cur_level_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long cur_level_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long pop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer pop_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<StartSingMsg, Builder> {
        public long cur_level_end;
        public long cur_level_start;
        public long pop;
        public int pop_level;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartSingMsg build() {
            return new StartSingMsg(Long.valueOf(this.uid), Long.valueOf(this.pop), Integer.valueOf(this.pop_level), Long.valueOf(this.cur_level_start), Long.valueOf(this.cur_level_end), super.buildUnknownFields());
        }

        public Builder cur_level_end(Long r3) {
            this.cur_level_end = r3.longValue();
            return this;
        }

        public Builder cur_level_start(Long r3) {
            this.cur_level_start = r3.longValue();
            return this;
        }

        public Builder pop(Long r3) {
            this.pop = r3.longValue();
            return this;
        }

        public Builder pop_level(Integer r1) {
            this.pop_level = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StartSingMsg> r0 = ProtoAdapter.newMessageAdapter(StartSingMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_POP = 0L;
        DEFAULT_POP_LEVEL = 0;
        DEFAULT_CUR_LEVEL_START = 0L;
        DEFAULT_CUR_LEVEL_END = 0L;
    }

    public StartSingMsg(Long r8, Long r9, Integer r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public StartSingMsg(Long r2, Long r3, Integer r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.pop = r3;
        this.pop_level = r4;
        this.cur_level_start = r5;
        this.cur_level_end = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartSingMsg) == true) goto L8;
        return false;
    L8:
        StartSingMsg r6 = (StartSingMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.pop, r6.pop) == false) goto L21;
        if (Internal.equals(this.pop_level, r6.pop_level) == false) goto L21;
        if (Internal.equals(this.cur_level_start, r6.cur_level_start) == false) goto L21;
        if (Internal.equals(this.cur_level_end, r6.cur_level_end) == false) goto L21;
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
        Long r6 = this.pop;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.pop_level;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cur_level_start;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.cur_level_end;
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
        r0.pop = this.pop.longValue();
        r0.pop_level = this.pop_level.intValue();
        r0.cur_level_start = this.cur_level_start.longValue();
        r0.cur_level_end = this.cur_level_end.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
