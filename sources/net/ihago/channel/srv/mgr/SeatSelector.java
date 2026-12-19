package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SeatSelector extends AndroidMessage<SeatSelector, Builder> {
    public static final ProtoAdapter<SeatSelector> ADAPTER = null;
    public static final Parcelable.Creator<SeatSelector> CREATOR = null;
    public static final Boolean DEFAULT_GAME_READY = null;
    public static final Boolean DEFAULT_LOCK_AND_MIC = null;
    public static final Boolean DEFAULT_SITDOWN_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean game_ready;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean lock_and_mic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean sitdown_time;

    public static final class Builder extends Message.Builder<SeatSelector, Builder> {
        public boolean game_ready;
        public boolean lock_and_mic;
        public boolean sitdown_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SeatSelector build() {
            return new SeatSelector(Boolean.valueOf(this.lock_and_mic), Boolean.valueOf(this.game_ready), Boolean.valueOf(this.sitdown_time), super.buildUnknownFields());
        }

        public Builder game_ready(Boolean r1) {
            this.game_ready = r1.booleanValue();
            return this;
        }

        public Builder lock_and_mic(Boolean r1) {
            this.lock_and_mic = r1.booleanValue();
            return this;
        }

        public Builder sitdown_time(Boolean r1) {
            this.sitdown_time = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SeatSelector> r0 = ProtoAdapter.newMessageAdapter(SeatSelector.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_LOCK_AND_MIC = r1;
        DEFAULT_GAME_READY = r1;
        DEFAULT_SITDOWN_TIME = r1;
    }

    public SeatSelector(Boolean r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SeatSelector(Boolean r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.lock_and_mic = r2;
        this.game_ready = r3;
        this.sitdown_time = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SeatSelector) == true) goto L8;
        return false;
    L8:
        SeatSelector r6 = (SeatSelector) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.lock_and_mic, r6.lock_and_mic) == false) goto L17;
        if (Internal.equals(this.game_ready, r6.game_ready) == false) goto L17;
        if (Internal.equals(this.sitdown_time, r6.sitdown_time) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.lock_and_mic;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.game_ready;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.sitdown_time;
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
        r0.lock_and_mic = this.lock_and_mic.booleanValue();
        r0.game_ready = this.game_ready.booleanValue();
        r0.sitdown_time = this.sitdown_time.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
