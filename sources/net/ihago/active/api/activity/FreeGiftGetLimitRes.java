package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FreeGiftGetLimitRes extends AndroidMessage<FreeGiftGetLimitRes, Builder> {
    public static final ProtoAdapter<FreeGiftGetLimitRes> ADAPTER = null;
    public static final Parcelable.Creator<FreeGiftGetLimitRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.active.api.activity.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "net.ihago.active.api.activity.PropOneLimit#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PropOneLimit> props;

    public static final class Builder extends Message.Builder<FreeGiftGetLimitRes, Builder> {
        public Error err;
        public List<PropOneLimit> props;

        public Builder() {
            this.props = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FreeGiftGetLimitRes build() {
            return new FreeGiftGetLimitRes(this.err, this.props, super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder props(List<PropOneLimit> r1) {
            Internal.checkElementsNotNull(r1);
            this.props = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FreeGiftGetLimitRes> r0 = ProtoAdapter.newMessageAdapter(FreeGiftGetLimitRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FreeGiftGetLimitRes(Error r2, List<PropOneLimit> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FreeGiftGetLimitRes(Error r2, List<PropOneLimit> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.err = r2;
        this.props = Internal.immutableCopyOf("props", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FreeGiftGetLimitRes) == true) goto L8;
        return false;
    L8:
        FreeGiftGetLimitRes r6 = (FreeGiftGetLimitRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L15;
        if (this.props.equals(r6.props) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.props.hashCode();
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
        r0.err = this.err;
        r0.props = Internal.copyOf(this.props);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
