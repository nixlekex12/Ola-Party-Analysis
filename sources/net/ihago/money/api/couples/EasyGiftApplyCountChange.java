package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EasyGiftApplyCountChange extends AndroidMessage<EasyGiftApplyCountChange, Builder> {
    public static final ProtoAdapter<EasyGiftApplyCountChange> ADAPTER = null;
    public static final Parcelable.Creator<EasyGiftApplyCountChange> CREATOR = null;
    public static final Long DEFAULT_WAIT_HANDLE_APPLY_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long wait_handle_apply_count;

    public static final class Builder extends Message.Builder<EasyGiftApplyCountChange, Builder> {
        public long wait_handle_apply_count;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EasyGiftApplyCountChange build() {
            return new EasyGiftApplyCountChange(Long.valueOf(this.wait_handle_apply_count), super.buildUnknownFields());
        }

        public Builder wait_handle_apply_count(Long r3) {
            this.wait_handle_apply_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<EasyGiftApplyCountChange> r0 = ProtoAdapter.newMessageAdapter(EasyGiftApplyCountChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WAIT_HANDLE_APPLY_COUNT = 0L;
    }

    public EasyGiftApplyCountChange(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public EasyGiftApplyCountChange(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.wait_handle_apply_count = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EasyGiftApplyCountChange) == true) goto L8;
        return false;
    L8:
        EasyGiftApplyCountChange r6 = (EasyGiftApplyCountChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.wait_handle_apply_count, r6.wait_handle_apply_count) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.wait_handle_apply_count;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.wait_handle_apply_count = this.wait_handle_apply_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
