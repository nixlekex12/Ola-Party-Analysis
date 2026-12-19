package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QuickMatchOneRes extends AndroidMessage<QuickMatchOneRes, Builder> {
    public static final ProtoAdapter<QuickMatchOneRes> ADAPTER = null;
    public static final Parcelable.Creator<QuickMatchOneRes> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_NEED_SEAT = null;
    public static final Boolean DEFAULT_NEED_SEAT_ENABLED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean need_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean need_seat_enabled;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<QuickMatchOneRes, Builder> {
        public String cid;
        public boolean need_seat;
        public boolean need_seat_enabled;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QuickMatchOneRes build() {
            return new QuickMatchOneRes(this.result, this.cid, Boolean.valueOf(this.need_seat_enabled), Boolean.valueOf(this.need_seat), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder need_seat(Boolean r1) {
            this.need_seat = r1.booleanValue();
            return this;
        }

        public Builder need_seat_enabled(Boolean r1) {
            this.need_seat_enabled = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QuickMatchOneRes> r0 = ProtoAdapter.newMessageAdapter(QuickMatchOneRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEED_SEAT_ENABLED = r1;
        DEFAULT_NEED_SEAT = r1;
    }

    public QuickMatchOneRes(Result r7, String r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public QuickMatchOneRes(Result r2, String r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.cid = r3;
        this.need_seat_enabled = r4;
        this.need_seat = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QuickMatchOneRes) == true) goto L8;
        return false;
    L8:
        QuickMatchOneRes r6 = (QuickMatchOneRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.need_seat_enabled, r6.need_seat_enabled) == false) goto L19;
        if (Internal.equals(this.need_seat, r6.need_seat) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.need_seat_enabled;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.need_seat;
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
        r0.result = this.result;
        r0.cid = this.cid;
        r0.need_seat_enabled = this.need_seat_enabled.booleanValue();
        r0.need_seat = this.need_seat.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
