package net.matrix.money.api.adreward;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyADCallback extends AndroidMessage<NotifyADCallback, Builder> {
    public static final ProtoAdapter<NotifyADCallback> ADAPTER = null;
    public static final Parcelable.Creator<NotifyADCallback> CREATOR = null;
    public static final Long DEFAULT_CURRENCY_AMOUNT = null;
    public static final Integer DEFAULT_LOCATION = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VIEWS = null;
    public static final Long DEFAULT_VIEW_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long currency_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long view_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long views;

    public static final class Builder extends Message.Builder<NotifyADCallback, Builder> {
        public long currency_amount;
        public int location;
        public long uid;
        public long view_limit;
        public long views;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyADCallback build() {
            return new NotifyADCallback(Integer.valueOf(this.location), Long.valueOf(this.uid), Long.valueOf(this.views), Long.valueOf(this.view_limit), Long.valueOf(this.currency_amount), super.buildUnknownFields());
        }

        public Builder currency_amount(Long r3) {
            this.currency_amount = r3.longValue();
            return this;
        }

        public Builder location(Integer r1) {
            this.location = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder view_limit(Long r3) {
            this.view_limit = r3.longValue();
            return this;
        }

        public Builder views(Long r3) {
            this.views = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyADCallback> r0 = ProtoAdapter.newMessageAdapter(NotifyADCallback.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION = 0;
        DEFAULT_UID = 0L;
        DEFAULT_VIEWS = 0L;
        DEFAULT_VIEW_LIMIT = 0L;
        DEFAULT_CURRENCY_AMOUNT = 0L;
    }

    public NotifyADCallback(Integer r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NotifyADCallback(Integer r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.location = r2;
        this.uid = r3;
        this.views = r4;
        this.view_limit = r5;
        this.currency_amount = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyADCallback) == true) goto L8;
        return false;
    L8:
        NotifyADCallback r6 = (NotifyADCallback) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.location, r6.location) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.views, r6.views) == false) goto L21;
        if (Internal.equals(this.view_limit, r6.view_limit) == false) goto L21;
        if (Internal.equals(this.currency_amount, r6.currency_amount) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.location;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.views;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.view_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.currency_amount;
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
        r0.location = this.location.intValue();
        r0.uid = this.uid.longValue();
        r0.views = this.views.longValue();
        r0.view_limit = this.view_limit.longValue();
        r0.currency_amount = this.currency_amount.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
