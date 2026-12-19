package net.ihago.money.api.truthordare;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishmentResult extends AndroidMessage<PunishmentResult, Builder> {
    public static final ProtoAdapter<PunishmentResult> ADAPTER = null;
    public static final Parcelable.Creator<PunishmentResult> CREATOR = null;
    public static final Long DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.truthordare.PunishmentInfo#ADAPTER", tag = 5)
    public final PunishmentInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long seat;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<PunishmentResult, Builder> {
        public PunishmentInfo info;
        public long seat;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishmentResult build() {
            return new PunishmentResult(this.user, this.info, Long.valueOf(this.seat), super.buildUnknownFields());
        }

        public Builder info(PunishmentInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PunishmentResult> r0 = ProtoAdapter.newMessageAdapter(PunishmentResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0L;
    }

    public PunishmentResult(UserInfo r2, PunishmentInfo r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PunishmentResult(UserInfo r2, PunishmentInfo r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.user = r2;
        this.info = r3;
        this.seat = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishmentResult) == true) goto L8;
        return false;
    L8:
        PunishmentResult r6 = (PunishmentResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L17;
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        if (Internal.equals(this.seat, r6.seat) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PunishmentInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seat;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.info = this.info;
        r0.seat = this.seat.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
