package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TryOn extends AndroidMessage<TryOn, Builder> {
    public static final ProtoAdapter<TryOn> ADAPTER = null;
    public static final Parcelable.Creator<TryOn> CREATOR = null;
    public static final Long DEFAULT_STATUS = null;
    public static final Long DEFAULT_TRY_ON_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 2)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long try_on_id;

    public static final class Builder extends Message.Builder<TryOn, Builder> {
        public Reward reward;
        public long status;
        public long try_on_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TryOn build() {
            return new TryOn(Long.valueOf(this.try_on_id), this.reward, Long.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder try_on_id(Long r3) {
            this.try_on_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TryOn> r0 = ProtoAdapter.newMessageAdapter(TryOn.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TRY_ON_ID = 0L;
        DEFAULT_STATUS = 0L;
    }

    public TryOn(Long r2, Reward r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TryOn(Long r2, Reward r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.try_on_id = r2;
        this.reward = r3;
        this.status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TryOn) == true) goto L8;
        return false;
    L8:
        TryOn r6 = (TryOn) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.try_on_id, r6.try_on_id) == false) goto L17;
        if (Internal.equals(this.reward, r6.reward) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.try_on_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Reward r6 = this.reward;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.status;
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
        r0.try_on_id = this.try_on_id.longValue();
        r0.reward = this.reward;
        r0.status = this.status.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
