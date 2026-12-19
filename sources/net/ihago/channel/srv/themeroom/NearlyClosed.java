package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NearlyClosed extends AndroidMessage<NearlyClosed, Builder> {
    public static final ProtoAdapter<NearlyClosed> ADAPTER = null;
    public static final Parcelable.Creator<NearlyClosed> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.UpgradeData#ADAPTER", tag = 1)
    public final UpgradeData upgrade_data;

    public static final class Builder extends Message.Builder<NearlyClosed, Builder> {
        public UpgradeData upgrade_data;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NearlyClosed build() {
            return new NearlyClosed(this.upgrade_data, super.buildUnknownFields());
        }

        public Builder upgrade_data(UpgradeData r1) {
            this.upgrade_data = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NearlyClosed> r0 = ProtoAdapter.newMessageAdapter(NearlyClosed.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NearlyClosed(UpgradeData r2) {
        this(r2, ByteString.EMPTY);
    }

    public NearlyClosed(UpgradeData r2, ByteString r3) {
        super(ADAPTER, r3);
        this.upgrade_data = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NearlyClosed) == true) goto L8;
        return false;
    L8:
        NearlyClosed r6 = (NearlyClosed) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.upgrade_data, r6.upgrade_data) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        UpgradeData r2 = this.upgrade_data;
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
        r0.upgrade_data = this.upgrade_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
