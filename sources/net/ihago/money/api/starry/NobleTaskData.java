package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleTaskData extends AndroidMessage<NobleTaskData, Builder> {
    public static final ProtoAdapter<NobleTaskData> ADAPTER = null;
    public static final Parcelable.Creator<NobleTaskData> CREATOR = null;
    public static final Long DEFAULT_OPEN_STARRY = null;
    public static final Long DEFAULT_OPEN_TIMES = null;
    public static final Long DEFAULT_RENEW_STARRY = null;
    public static final Long DEFAULT_RENEW_TIMES = null;
    public static final Long DEFAULT_TOTAL_STARRY = null;
    public static final Long DEFAULT_TOTAL_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long open_starry;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long open_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long renew_starry;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long renew_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long total_starry;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long total_times;

    public static final class Builder extends Message.Builder<NobleTaskData, Builder> {
        public long open_starry;
        public long open_times;
        public long renew_starry;
        public long renew_times;
        public long total_starry;
        public long total_times;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NobleTaskData build() {
            return new NobleTaskData(Long.valueOf(this.open_times), Long.valueOf(this.renew_times), Long.valueOf(this.total_times), Long.valueOf(this.open_starry), Long.valueOf(this.renew_starry), Long.valueOf(this.total_starry), super.buildUnknownFields());
        }

        public Builder open_starry(Long r3) {
            this.open_starry = r3.longValue();
            return this;
        }

        public Builder open_times(Long r3) {
            this.open_times = r3.longValue();
            return this;
        }

        public Builder renew_starry(Long r3) {
            this.renew_starry = r3.longValue();
            return this;
        }

        public Builder renew_times(Long r3) {
            this.renew_times = r3.longValue();
            return this;
        }

        public Builder total_starry(Long r3) {
            this.total_starry = r3.longValue();
            return this;
        }

        public Builder total_times(Long r3) {
            this.total_times = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NobleTaskData> r0 = ProtoAdapter.newMessageAdapter(NobleTaskData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_TIMES = 0L;
        DEFAULT_RENEW_TIMES = 0L;
        DEFAULT_TOTAL_TIMES = 0L;
        DEFAULT_OPEN_STARRY = 0L;
        DEFAULT_RENEW_STARRY = 0L;
        DEFAULT_TOTAL_STARRY = 0L;
    }

    public NobleTaskData(Long r9, Long r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public NobleTaskData(Long r2, Long r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.open_times = r2;
        this.renew_times = r3;
        this.total_times = r4;
        this.open_starry = r5;
        this.renew_starry = r6;
        this.total_starry = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleTaskData) == true) goto L8;
        return false;
    L8:
        NobleTaskData r6 = (NobleTaskData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.open_times, r6.open_times) == false) goto L23;
        if (Internal.equals(this.renew_times, r6.renew_times) == false) goto L23;
        if (Internal.equals(this.total_times, r6.total_times) == false) goto L23;
        if (Internal.equals(this.open_starry, r6.open_starry) == false) goto L23;
        if (Internal.equals(this.renew_starry, r6.renew_starry) == false) goto L23;
        if (Internal.equals(this.total_starry, r6.total_starry) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.open_times;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.renew_times;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.total_times;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.open_starry;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.renew_starry;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.total_starry;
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
        r0.open_times = this.open_times.longValue();
        r0.renew_times = this.renew_times.longValue();
        r0.total_times = this.total_times.longValue();
        r0.open_starry = this.open_starry.longValue();
        r0.renew_starry = this.renew_starry.longValue();
        r0.total_starry = this.total_starry.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
