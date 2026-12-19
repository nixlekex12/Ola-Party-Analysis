package net.ihago.channel.srv.paidshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PaidStatus extends AndroidMessage<PaidStatus, Builder> {
    public static final ProtoAdapter<PaidStatus> ADAPTER = null;
    public static final Parcelable.Creator<PaidStatus> CREATOR = null;
    public static final Boolean DEFAULT_IS_PAID = null;
    public static final Long DEFAULT_REMAIN_FREE_TIME = null;
    public static final Long DEFAULT_SHOW_ELAPSED = null;
    public static final Long DEFAULT_TICKET = null;
    public static final Long DEFAULT_VIEWER_FREE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_paid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long remain_free_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long show_elapsed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ticket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long viewer_free_time;

    public static final class Builder extends Message.Builder<PaidStatus, Builder> {
        public boolean is_paid;
        public long remain_free_time;
        public long show_elapsed;
        public long ticket;
        public long viewer_free_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PaidStatus build() {
            return new PaidStatus(Boolean.valueOf(this.is_paid), Long.valueOf(this.viewer_free_time), Long.valueOf(this.remain_free_time), Long.valueOf(this.ticket), Long.valueOf(this.show_elapsed), super.buildUnknownFields());
        }

        public Builder is_paid(Boolean r1) {
            this.is_paid = r1.booleanValue();
            return this;
        }

        public Builder remain_free_time(Long r3) {
            this.remain_free_time = r3.longValue();
            return this;
        }

        public Builder show_elapsed(Long r3) {
            this.show_elapsed = r3.longValue();
            return this;
        }

        public Builder ticket(Long r3) {
            this.ticket = r3.longValue();
            return this;
        }

        public Builder viewer_free_time(Long r3) {
            this.viewer_free_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PaidStatus> r0 = ProtoAdapter.newMessageAdapter(PaidStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_PAID = Boolean.FALSE;
        DEFAULT_VIEWER_FREE_TIME = 0L;
        DEFAULT_REMAIN_FREE_TIME = 0L;
        DEFAULT_TICKET = 0L;
        DEFAULT_SHOW_ELAPSED = 0L;
    }

    public PaidStatus(Boolean r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PaidStatus(Boolean r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.is_paid = r2;
        this.viewer_free_time = r3;
        this.remain_free_time = r4;
        this.ticket = r5;
        this.show_elapsed = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PaidStatus) == true) goto L8;
        return false;
    L8:
        PaidStatus r6 = (PaidStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.is_paid, r6.is_paid) == false) goto L21;
        if (Internal.equals(this.viewer_free_time, r6.viewer_free_time) == false) goto L21;
        if (Internal.equals(this.remain_free_time, r6.remain_free_time) == false) goto L21;
        if (Internal.equals(this.ticket, r6.ticket) == false) goto L21;
        if (Internal.equals(this.show_elapsed, r6.show_elapsed) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_paid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.viewer_free_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.remain_free_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ticket;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.show_elapsed;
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
        r0.is_paid = this.is_paid.booleanValue();
        r0.viewer_free_time = this.viewer_free_time.longValue();
        r0.remain_free_time = this.remain_free_time.longValue();
        r0.ticket = this.ticket.longValue();
        r0.show_elapsed = this.show_elapsed.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
